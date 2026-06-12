package com.sdj.ojbackendjudgeservice.controller.inner;

import com.sdj.ojbackendjudgeservice.judge.JudgeService;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import com.sdj.ojbackendserviceclient.service.JudgeFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 沈德俊2022217204
 */
@RestController
@RequestMapping("/inner")
public class JudgeInnerController implements JudgeFeignClient {

    @Autowired
    private JudgeService judgeService;

    /**
     * 判题
     * @param quesionSubmitId
     * @return
     */
    @Override
    @PostMapping("/do")
    public QuestionSubmit doJudge(@RequestParam("quesionSubmitId") long quesionSubmitId){
        return judgeService.doJudge(quesionSubmitId);
    }
}
