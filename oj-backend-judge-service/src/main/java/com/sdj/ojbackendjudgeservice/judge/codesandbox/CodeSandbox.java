package com.sdj.ojbackendjudgeservice.judge.codesandbox;

import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import org.springframework.stereotype.Service;

/**
 * @author 沈德俊2022217204
 * 代码沙箱接口
 */
@Service
public interface CodeSandbox {
    /**
     * 执行代码
     * @param executeCodeRequest
     * @return
     */
    ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest);
}
