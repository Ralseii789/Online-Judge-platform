package com.sdj.ojbackendquestionservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sdj.ojbackendmodel.model.entity.Question;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
* @author 86198
* @description 针对表【question(题目)】的数据库操作Mapper
* @createDate 2026-06-02 09:07:01
* @Entity com.sdj.online_judging.model.entity.Question
*/
public interface QuestionMapper extends BaseMapper<Question> {

    @Update("UPDATE question SET submitNum = submitNum + 1,acceptedNum = acceptedNum + #{acceptIsIncr} WHERE id = #{questionId}")
    int updateSubmitNumAndAcceptedNumInt(@Param("questionId") Long questionId,
                                         @Param("acceptIsIncr") int acceptIsIncr);
}




