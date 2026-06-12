package com.sdj.ojbackendmodel.model.dto.question;

import lombok.Data;

/**
 * @author 沈德俊2022217204
 * 题目配置
 */
@Data
public class JudgeConfig {

    /**
     * 时间限制(ms)
     */
    private Long timeLimit;

    /**
     * 内存限制(KB)
     */
    private Long memoryLimit;

    /**
     * 堆栈限制(KB)
     */
    private Long stackLimit;
}
