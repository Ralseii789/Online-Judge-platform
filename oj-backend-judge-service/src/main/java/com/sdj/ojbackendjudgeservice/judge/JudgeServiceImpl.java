package com.sdj.ojbackendjudgeservice.judge;

import cn.hutool.json.JSONUtil;
import com.sdj.ojbackendcommon.common.ErrorCode;
import com.sdj.ojbackendcommon.exception.BusinessException;
import com.sdj.ojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.sdj.ojbackendjudgeservice.judge.codesandbox.CodeSandboxProxy;
import com.sdj.ojbackendjudgeservice.judge.strategy.JudgeContext;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import com.sdj.ojbackendmodel.model.codesandbox.JudgeInfo;
import com.sdj.ojbackendmodel.model.dto.question.JudgeCase;
import com.sdj.ojbackendmodel.model.entity.Question;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import com.sdj.ojbackendmodel.model.enums.JudgeInfoMessageEnum;
import com.sdj.ojbackendmodel.model.enums.QuestionSubmitStatusEnum;
import com.sdj.ojbackendserviceclient.service.QuestionFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 沈德俊2022217204
 */
@Service
public class JudgeServiceImpl implements JudgeService {
    @Autowired
    private CodeSandbox codeSandbox;

    @Autowired
    private QuestionFeignClient questionFeignClient;


    @Autowired
    private JudgeManager judgeManager;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public QuestionSubmit doJudge(long quesionSubmitId) {
        QuestionSubmit questionSubmit = questionFeignClient.getQuestionSubmitById(quesionSubmitId);
        if (questionSubmit == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "提交信息不存在");
        }
        Long questionId = questionSubmit.getQuestionId();
        Question question = questionFeignClient.getQuestionById(questionId);
        if (question == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "题目不存在");
        }
        //如果不为等待状态，不重复判题
        if (!questionSubmit.getStatus().equals(QuestionSubmitStatusEnum.WAITING.getValue())) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "题目正在判题中");
        }
        QuestionSubmit questionSubmitUpdate = new QuestionSubmit();
        questionSubmitUpdate.setId(quesionSubmitId);
        questionSubmitUpdate.setStatus(QuestionSubmitStatusEnum.RUNNING.getValue());
        boolean update = questionFeignClient.updateQuestionSubmitById(questionSubmitUpdate);
        if (!update) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "题目状态更新错误");
        }
        //调用代码沙箱，获取到执行结果
        CodeSandboxProxy codeSandboxProxy = new CodeSandboxProxy(codeSandbox);
        List<JudgeCase> judgeCaseList = JSONUtil.toList(question.getJudgeCase(), JudgeCase.class);
        List<String> inputList = judgeCaseList.stream().map(JudgeCase::getInput).collect(Collectors.toList());
        ExecuteCodeRequest executeCodeRequest = ExecuteCodeRequest.builder()
                .code(questionSubmit.getCode())
                .language(questionSubmit.getLanguage())
                .inputList(inputList).build();
        ExecuteCodeResponse executeCodeResponse = codeSandboxProxy.executeCode(executeCodeRequest);
        Integer finalStatus;
        JudgeInfo finalJudgeInfo;
        boolean accepted = false;
        if (executeCodeResponse.getStatus() == 1) {
            //沙箱执行成功
            JudgeContext judgeContext = new JudgeContext();
            judgeContext.setJudgeInfo(executeCodeResponse.getJudgeInfo());
            judgeContext.setInputList(inputList);
            judgeContext.setOutputList(executeCodeResponse.getOutputList());
            judgeContext.setJudgeCaseList(judgeCaseList);
            judgeContext.setQuestion(question);
            judgeContext.setQuestionSubmit(questionSubmit);
            JudgeInfo judgeInfo = judgeManager.doJudge(judgeContext);
            finalJudgeInfo = judgeInfo;
            finalStatus = QuestionSubmitStatusEnum.SUCCESSD.getValue();
            accepted = JudgeInfoMessageEnum.ACCEPTED.getValue().equals(judgeInfo.getMessage());
        }else{
            //沙箱执行失败
            finalStatus = QuestionSubmitStatusEnum.FAILED.getValue();
            finalJudgeInfo = executeCodeResponse != null ? executeCodeResponse.getJudgeInfo() : new JudgeInfo(JudgeInfoMessageEnum.SYSTEM_ERROR.getValue(),0L,0L);
        }
        questionSubmitUpdate = new QuestionSubmit();
        questionSubmitUpdate.setId(quesionSubmitId);
        questionSubmitUpdate.setStatus(finalStatus);
        questionSubmitUpdate.setJudgeInfo(JSONUtil.toJsonStr(finalJudgeInfo));
        update = questionFeignClient.updateQuestionSubmitById(questionSubmitUpdate);
        if (!update) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "题目状态更新错误");
        }
        int acceptIsIncr = accepted ? 1 : 0;
        questionFeignClient.updateSubmitNumAndAcceptedNumInt(questionId, acceptIsIncr);
        QuestionSubmit questionSubmitResult = questionFeignClient.getQuestionSubmitById(quesionSubmitId);
        return questionSubmitResult;
    }
}
