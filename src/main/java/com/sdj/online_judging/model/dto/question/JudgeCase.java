package com.sdj.online_judging.model.dto.question;

import lombok.Data;

/**
 * @author 沈德俊2022217204
 * 题目用例
 */
@Data
public class JudgeCase {

    /**
     * 输入用例
     */
    private String input;

    /**
     * 输出用例
     */
    private String output;
}
