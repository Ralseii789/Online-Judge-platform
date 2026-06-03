package com.sdj.online_judging.service;

import com.sdj.online_judging.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.sdj.online_judging.model.entity.QuestionSubmit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sdj.online_judging.model.entity.User;

/**
* @author 86198
* @description 针对表【question_submit(题目提交)】的数据库操作Service
* @createDate 2026-06-02 09:10:30
*/
public interface QuestionSubmitService extends IService<QuestionSubmit> {


    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);

}
