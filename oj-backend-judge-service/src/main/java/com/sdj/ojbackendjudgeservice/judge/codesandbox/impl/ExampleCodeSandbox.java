package com.sdj.ojbackendjudgeservice.judge.codesandbox.impl;

import com.sdj.ojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import com.sdj.ojbackendmodel.model.codesandbox.JudgeInfo;
import com.sdj.ojbackendmodel.model.enums.JudgeInfoMessageEnum;
import com.sdj.ojbackendmodel.model.enums.QuestionSubmitStatusEnum;

import java.util.List;

/**
 * @author 沈德俊2022217204
 * 示例代码沙箱（跑通业务流程）
 */
public class ExampleCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest) {
        List<String> inputList = executeCodeRequest.getInputList();
        ExecuteCodeResponse executeCodeResponse = new ExecuteCodeResponse();
        executeCodeResponse.setOutputList(inputList);
        executeCodeResponse.setMessage("测试执行成功");
        executeCodeResponse.setStatus(QuestionSubmitStatusEnum.SUCCESSD.getValue());
        JudgeInfo judgeInfo = new JudgeInfo();
        judgeInfo.setMessage(JudgeInfoMessageEnum.ACCEPTED.getValue());
        judgeInfo.setMemory(100L);
        judgeInfo.setTime(100L);
        executeCodeResponse.setJudgeInfo(judgeInfo);
        return executeCodeResponse;
    }
}
