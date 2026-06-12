package com.sdj.ojbackendjudgeservice.judge;

import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;

/**
 * @author 沈德俊2022217204
 * 判题服务
 */
public interface JudgeService {

    /**
     * 判题
     * @param quesionSubmitId
     * @return
     */
    QuestionSubmit doJudge(long quesionSubmitId);

}
