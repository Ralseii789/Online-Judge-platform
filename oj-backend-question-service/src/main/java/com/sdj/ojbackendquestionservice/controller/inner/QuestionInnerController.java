package com.sdj.ojbackendquestionservice.controller.inner;

import com.sdj.ojbackendmodel.model.entity.Question;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import com.sdj.ojbackendquestionservice.mapper.QuestionMapper;
import com.sdj.ojbackendquestionservice.service.QuestionService;
import com.sdj.ojbackendquestionservice.service.QuestionSubmitService;
import com.sdj.ojbackendserviceclient.service.QuestionFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 沈德俊2022217204
 * 内部题目接口
 */
@RestController
@RequestMapping("/inner")
public class QuestionInnerController implements QuestionFeignClient {

    @Autowired
    private QuestionMapper questionMapper;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuestionSubmitService questionSubmitService;

    @Override
    @GetMapping("/get/id")
    public Question getQuestionById(@RequestParam("questionId") long questionId){
        return questionService.getById(questionId);
    }

    @Override
    @GetMapping("/question_submit/get/id")
    public QuestionSubmit getQuestionSubmitById(@RequestParam("questionSubmitId") long questionSubmitId){
        return questionSubmitService.getById(questionSubmitId);
    }

    @Override
    @PostMapping("/question_submit/update")
    public boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit){
        return questionSubmitService.updateById(questionSubmit);
    }

    /**
     * 更新提交数与通过数
     * @param questionId
     * @param acceptIsIncr
     */
    @Override
    @PostMapping("/update/submitNumAndAcceptedNum")
    public void updateSubmitNumAndAcceptedNumInt(@RequestParam("questionId") Long questionId,
                                          @RequestParam("acceptIsIncr") int acceptIsIncr){
        questionMapper.updateSubmitNumAndAcceptedNumInt(questionId,acceptIsIncr);
    }
}
