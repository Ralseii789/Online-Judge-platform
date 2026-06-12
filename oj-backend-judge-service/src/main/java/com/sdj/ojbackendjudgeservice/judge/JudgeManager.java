package com.sdj.ojbackendjudgeservice.judge;

import com.sdj.ojbackendjudgeservice.judge.strategy.DefaultJudgeStrategy;
import com.sdj.ojbackendjudgeservice.judge.strategy.JavaJudgeStrategy;
import com.sdj.ojbackendjudgeservice.judge.strategy.JudgeContext;
import com.sdj.ojbackendjudgeservice.judge.strategy.JudgeStrategy;
import com.sdj.ojbackendmodel.model.codesandbox.JudgeInfo;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

/**
 * @author 沈德俊2022217204
 * 判题管理（简化调用）
 */
@Service
public class JudgeManager {
    /**
     * 执行判题
     * @return
     */
    JudgeInfo doJudge(JudgeContext judgeContext){
        QuestionSubmit questionSubmit = judgeContext.getQuestionSubmit();
        String language = questionSubmit.getLanguage();
        JudgeStrategy judgeStrategy = new DefaultJudgeStrategy();
        if("java".equals(language)){
            judgeStrategy = new JavaJudgeStrategy();
        }
        return judgeStrategy.doJudge(judgeContext);
    }
}
