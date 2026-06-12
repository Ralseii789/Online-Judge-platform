package com.sdj.ojbackendjudgeservice.judge.codesandbox;

import com.sdj.ojbackendjudgeservice.judge.codesandbox.impl.ExampleCodeSandbox;
import com.sdj.ojbackendjudgeservice.judge.codesandbox.impl.RemoteCodeSandbox;
import com.sdj.ojbackendjudgeservice.judge.codesandbox.impl.ThirdPartyCodeSandbox;
import com.sdj.ojbackendmodel.model.enums.SandBoxEnum;

/**
 * @author 沈德俊2022217204
 * 代码沙箱工厂（根据字符串参数创建指定的代码沙箱示例）
 */
public class CodeSandboxFactory {

    /**
     * 创建代码沙箱实例
     * @param type 沙箱类型
     * @return
     */
    public static CodeSandbox newInstance(SandBoxEnum type) {
        if(type == null){
            return new ExampleCodeSandbox();
        }
        switch (type) {
            case EXAMPLE: {
                return new ExampleCodeSandbox();
            }
            case REMOTE: {
                return new RemoteCodeSandbox();
            }
            case THIRDPARTY: {
                return new ThirdPartyCodeSandbox();
            }
            default:{
                return new ExampleCodeSandbox();
            }
        }
    }
}
