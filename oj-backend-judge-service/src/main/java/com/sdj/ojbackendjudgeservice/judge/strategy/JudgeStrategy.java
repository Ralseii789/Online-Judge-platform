package com.sdj.ojbackendjudgeservice.judge.strategy;

import com.sdj.ojbackendmodel.model.codesandbox.JudgeInfo;

/**
 * @author 沈德俊2022217204
 * 判题策略
 */
public interface JudgeStrategy {

    /**
     * 执行判题
     * @return
     */
    JudgeInfo doJudge(JudgeContext judgeContext);
}
