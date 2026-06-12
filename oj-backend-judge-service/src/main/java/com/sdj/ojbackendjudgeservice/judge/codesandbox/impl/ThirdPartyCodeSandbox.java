package com.sdj.ojbackendjudgeservice.judge.codesandbox.impl;

import com.sdj.ojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeResponse;

/**
 * @author 沈德俊2022217204
 * 第三方代码沙箱（调用网上现成的代码沙箱）
 */
public class ThirdPartyCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest) {
        System.out.println("第三方代码沙箱");
        return null;
    }
}
