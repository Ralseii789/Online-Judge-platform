package com.sdj.ojbackendjudgeservice.judge.codesandbox.impl;

import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.sdj.ojbackendcommon.common.ErrorCode;
import com.sdj.ojbackendcommon.exception.BusinessException;
import com.sdj.ojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.sdj.ojbackendmodel.model.codesandbox.ExecuteCodeResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * @author 沈德俊2022217204
 * 远程代码沙箱（实际调用接口的沙箱）
 */
@Service
public class RemoteCodeSandbox implements CodeSandbox {

    // 定义鉴权请求头和密钥，保证安全
    private static final String AUTH_REQUEST_HEADER = "auth";

    private static final String AUTH_REQUEST_SECRET = "secretKey";

    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest) {
        System.out.println("远程代码沙箱");
        String url = "http://localhost:8606/executeCode";
        String jsonStr = JSONUtil.toJsonStr(executeCodeRequest);
        //计算签名：SHA256(密钥+请求体)
        String sign = DigestUtil.sha256Hex(AUTH_REQUEST_SECRET+jsonStr);
        String responseStr = HttpUtil.createPost(url)
                .header(AUTH_REQUEST_HEADER, sign)
                .body(jsonStr)
                .execute()
                .body();
        if (StringUtils.isBlank(responseStr)) {
            throw new BusinessException(ErrorCode.API_REQUEST_ERROR, "调用代码沙箱错误：" + responseStr);
        }
        return JSONUtil.toBean(responseStr, ExecuteCodeResponse.class);
    }
}
