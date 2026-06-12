package com.sdj.ojbackendquestionservice.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sdj.ojbackendmodel.model.dto.question.QuestionQueryRequest;
import com.sdj.ojbackendmodel.model.entity.Question;
import com.sdj.ojbackendmodel.model.vo.QuestionVO;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author 86198
* @description 针对表【question(题目)】的数据库操作Service
* @createDate 2026-06-02 09:07:01
*/
public interface QuestionService extends IService<Question> {
    /**
     * 校验
     *
     * @param Question
     * @param add
     */
    void validQuestion(Question Question, boolean add);

    /**
     * 获取查询条件
     *
     * @param QuestionQueryRequest
     * @return
     */
    QueryWrapper<Question> getQueryWrapper(QuestionQueryRequest QuestionQueryRequest);

//    /**
//     * 从 ES 查询
//     *
//     * @param QuestionQueryRequest
//     * @return
//     */
//    Page<Question> searchFromEs(QuestionQueryRequest QuestionQueryRequest);

    /**
     * 获取题目封装
     *
     * @param Question
     * @param request
     * @return
     */
    QuestionVO getQuestionVO(Question Question, HttpServletRequest request);

    /**
     * 分页获取题目封装
     *
     * @param QuestionPage
     * @param request
     * @return
     */
    Page<QuestionVO> getQuestionVOPage(Page<Question> QuestionPage, HttpServletRequest request);
}
