package com.sdj.online_judging.judge.codesandbox;

import com.sdj.online_judging.judge.codesandbox.model.ExecuteCodeRequest;
import com.sdj.online_judging.judge.codesandbox.model.ExecuteCodeResponse;
import com.sdj.online_judging.model.enums.QuestionSubmitLanguageEnum;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author 沈德俊2022217204
 */
@SpringBootTest
class CodeSandboxTest {

    @Autowired
    private CodeSandbox codeSandbox;

    @Test
    void executeCodeByProxy(){
        CodeSandboxProxy codeSandboxProxy = new CodeSandboxProxy(codeSandbox);
        String code = "public class Main {\n" +
                "public static void main(String[] args) {\n"+
                "int a = Integer.parseInt(args[0]);\n"+
                "int b = Integer.parseInt(args[1]);\n"+
                "System.out.println(\"结果：\"+(a+b));\n"+
                "}\n"+
                "}";
        String language = QuestionSubmitLanguageEnum.JAVA.getValue();
        List<String> inputList = Arrays.asList("1 3", "7 8");
        ExecuteCodeRequest executeCodeRequest = ExecuteCodeRequest.builder()
                .code(code)
                .language(language)
                .inputList(inputList)
                .build();
        ExecuteCodeResponse executeCodeResponse = codeSandboxProxy.executeCode(executeCodeRequest);
        // 修复 outputList 中的每个元素
        List<String> fixedOutputList = new ArrayList<>();
        for (String garbled : executeCodeResponse.getOutputList()) {
            // 将乱码字符串转回原始字节，再用 GBK 解码
            byte[] bytes = garbled.getBytes(StandardCharsets.ISO_8859_1);
            String fixed = new String(bytes, Charset.forName("GBK"));
            fixedOutputList.add(fixed);
        }
// 可选：创建一个新的 ExecuteCodeResponse 对象或直接打印
        System.out.println("修复后的输出：" + fixedOutputList);
        Assertions.assertNotNull(executeCodeResponse);
    }
}