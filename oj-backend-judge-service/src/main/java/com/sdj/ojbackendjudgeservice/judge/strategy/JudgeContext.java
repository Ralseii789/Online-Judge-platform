package com.sdj.ojbackendjudgeservice.judge.strategy;

import com.sdj.ojbackendmodel.model.codesandbox.JudgeInfo;
import com.sdj.ojbackendmodel.model.dto.question.JudgeCase;
import com.sdj.ojbackendmodel.model.entity.Question;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import lombok.Data;

import java.util.List;

/**
 * @author 沈德俊2022217204
 * 上下文（用于定义在策略中传递的参数）
 */
@Data
public class JudgeContext {

    private JudgeInfo judgeInfo;

    private List<String> inputList;

    private List<String> outputList;

    private List<JudgeCase> judgeCaseList;

    private Question question;

    private QuestionSubmit questionSubmit;
}
