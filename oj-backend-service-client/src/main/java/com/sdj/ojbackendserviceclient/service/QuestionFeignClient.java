package com.sdj.ojbackendserviceclient.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sdj.ojbackendmodel.model.dto.question.QuestionQueryRequest;
import com.sdj.ojbackendmodel.model.entity.Question;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import com.sdj.ojbackendmodel.model.vo.QuestionVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
* @author 86198
* @description 针对表【question(题目)】的数据库操作Service
* @createDate 2026-06-02 09:07:01
*/
@FeignClient(name = "oj-backend-question-service",path = "/api/question/inner")
public interface QuestionFeignClient {

    @GetMapping("/get/id")
    Question getQuestionById(@RequestParam("questionId") long questionId);

    @GetMapping("/question_submit/get/id")
    QuestionSubmit getQuestionSubmitById(@RequestParam("questionSubmitId") long questionSubmitId);

    @PostMapping("/question_submit/update")
    boolean updateQuestionSubmitById(@RequestBody QuestionSubmit questionSubmit);

    /**
     * 更新提交数与通过数
     * @param questionId
     * @param acceptIsIncr
     */
    @PostMapping("/update/submitNumAndAcceptedNum")
    void updateSubmitNumAndAcceptedNumInt(@RequestParam("questionId") Long questionId,
                                             @RequestParam("acceptIsIncr") int acceptIsIncr);
}
