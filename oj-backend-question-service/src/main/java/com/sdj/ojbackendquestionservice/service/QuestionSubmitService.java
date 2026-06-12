package com.sdj.ojbackendquestionservice.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sdj.ojbackendmodel.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.sdj.ojbackendmodel.model.dto.questionsubmit.QuestionSubmitQueryRequest;
import com.sdj.ojbackendmodel.model.entity.QuestionSubmit;
import com.sdj.ojbackendmodel.model.entity.User;
import com.sdj.ojbackendmodel.model.vo.QuestionSubmitVO;

/**
* @author 86198
* @description 针对表【question_submit(题目提交)】的数据库操作Service
* @createDate 2026-06-02 09:10:30
*/
public interface QuestionSubmitService extends IService<QuestionSubmit> {

    /**
     * 提交题目
     * @param questionSubmitAddRequest
     * @param loginUser
     * @return
     */
    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);

    /**
     * 获取查询条件
     *
     * @param questionSubmitQueryRequest
     * @return
     */
    QueryWrapper<QuestionSubmit> getQueryWrapper(QuestionSubmitQueryRequest questionSubmitQueryRequest);

    /**
     * 获取题目封装
     *
     * @param questionSubmit
     * @param loginUser
     * @return
     */
    QuestionSubmitVO getQuestionSubmitVO(QuestionSubmit questionSubmit, User loginUser);

    /**
     * 分页获取题目封装
     *
     * @param QuestionSubmitPage
     * @param loginUser
     * @return
     */
    Page<QuestionSubmitVO> getQuestionSubmitVOPage(Page<QuestionSubmit> QuestionSubmitPage, User loginUser);
}
