package com.sdj.online_judging.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sdj.online_judging.common.ErrorCode;
import com.sdj.online_judging.constant.CommonConstant;
import com.sdj.online_judging.exception.BusinessException;
import com.sdj.online_judging.exception.ThrowUtils;
import com.sdj.online_judging.model.dto.question.QuestionQueryRequest;
import com.sdj.online_judging.model.entity.*;
import com.sdj.online_judging.model.vo.QuestionVO;
import com.sdj.online_judging.model.vo.UserVO;
import com.sdj.online_judging.service.QuestionService;
import com.sdj.online_judging.mapper.QuestionMapper;
import com.sdj.online_judging.service.UserService;
import com.sdj.online_judging.utils.SqlUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
* @author 86198
* @description 针对表【question(题目)】的数据库操作Service实现
* @createDate 2026-06-02 09:07:01
*/
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>
    implements QuestionService{
    @Resource
    private UserService userService;

//    @Resource
//    private ElasticsearchOperations elasticsearchOperations;

    /**
     * 校验题目是否合法
     * @param question
     * @param add
     */
    @Override
    public void validQuestion(Question question, boolean add) {
        if (question == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        String title = question.getTitle();
        String content = question.getContent();
        String tags = question.getTags();
        String answer = question.getAnswer();
        String judgeCase = question.getJudgeCase();
        String judgeConfig = question.getJudgeConfig();

        // 创建时，参数不能为空
        if (add) {
            ThrowUtils.throwIf(StringUtils.isAnyBlank(title, content, tags), ErrorCode.PARAMS_ERROR);
        }
        // 有参数则校验
        if (StringUtils.isNotBlank(title) && title.length() > 80) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "标题过长");
        }
        if (StringUtils.isNotBlank(content) && content.length() > 8192) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "内容过长");
        }
        if (StringUtils.isNotBlank(answer) && answer.length() > 8192) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "答案过长");
        }
        if (StringUtils.isNotBlank(judgeCase) && judgeCase.length() > 8192) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "判题用例过长");
        }
        if (StringUtils.isNotBlank(judgeConfig) && judgeConfig.length() > 8192) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "判题配置过长");
        }
    }

    /**
     * 获取查询包装类（用户根据哪些字段查询，根据前端传来的请求对象，得到mybatis框架支持的查询QueryWrapper类）
     *
     * @param questionQueryRequest
     * @return
     */
    @Override
    public QueryWrapper<Question> getQueryWrapper(QuestionQueryRequest questionQueryRequest) {
        QueryWrapper<Question> queryWrapper = new QueryWrapper<>();
        if (questionQueryRequest == null) {
            return queryWrapper;
        }
        Long id = questionQueryRequest.getId();
        String title = questionQueryRequest.getTitle();
        String content = questionQueryRequest.getContent();
        List<String> tags = questionQueryRequest.getTags();
        String answer = questionQueryRequest.getAnswer();
        Long userId = questionQueryRequest.getUserId();
        String sortField = questionQueryRequest.getSortField();
        String sortOrder = questionQueryRequest.getSortOrder();

        // 拼接查询条件
        queryWrapper.like(StringUtils.isNotBlank(title), "title", title);
        queryWrapper.like(StringUtils.isNotBlank(content), "content", content);
        queryWrapper.like(StringUtils.isNotBlank(answer), "answer", answer);
        if (CollUtil.isNotEmpty(tags)) {
            for (String tag : tags) {
                queryWrapper.like("tags", "\"" + tag + "\"");
            }
        }
        queryWrapper.eq(ObjectUtils.isNotEmpty(id), "id", id);
        queryWrapper.eq(ObjectUtils.isNotEmpty(userId), "userId", userId);
        queryWrapper.orderBy(SqlUtils.validSortField(sortField), sortOrder.equals(CommonConstant.SORT_ORDER_ASC),
                sortField);
        return queryWrapper;
    }

//    @Override
//    public Page<Question> searchFromEs(QuestionQueryRequest questionQueryRequest) {
//        Long id = questionQueryRequest.getId();
//        Long notId = questionQueryRequest.getNotId();
//        String searchText = questionQueryRequest.getSearchText();
//        String title = questionQueryRequest.getTitle();
//        String content = questionQueryRequest.getContent();
//        List<String> tagList = questionQueryRequest.getTags();
//        List<String> orTagList = questionQueryRequest.getOrTags();
//        Long userId = questionQueryRequest.getUserId();
//        long current = questionQueryRequest.getCurrent() - 1;
//        long pageSize = questionQueryRequest.getPageSize();
//        String sortField = questionQueryRequest.getSortField();
//        String sortOrder = questionQueryRequest.getSortOrder();
//
//        // ---------- 构建新 API 的 BoolQuery ----------
//        var boolQuery = new co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery.Builder();
//
//        // 过滤已删除
//        boolQuery.filter(f -> f.term(t -> t.field("isDelete").value(0)));
//
//        if (id != null) {
//            boolQuery.filter(f -> f.term(t -> t.field("id").value(id)));
//        }
//        if (notId != null) {
//            boolQuery.mustNot(m -> m.term(t -> t.field("id").value(notId)));
//        }
//        if (userId != null) {
//            boolQuery.filter(f -> f.term(t -> t.field("userId").value(userId)));
//        }
//
//        // 必须包含所有标签
//        if (CollUtil.isNotEmpty(tagList)) {
//            for (String tag : tagList) {
//                boolQuery.filter(f -> f.term(t -> t.field("tags").value(tag)));
//            }
//        }
//
//        // 包含任一标签
//        if (CollUtil.isNotEmpty(orTagList)) {
//            var orTagBoolQuery = new co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery.Builder();
//            for (String tag : orTagList) {
//                orTagBoolQuery.should(s -> s.term(t -> t.field("tags").value(tag)));
//            }
//            orTagBoolQuery.minimumShouldMatch("1");
//            boolQuery.filter(f -> f.bool(orTagBoolQuery.build()));
//        }
//
//        // 关键词检索
//        if (StringUtils.isNotBlank(searchText)) {
//            boolQuery.should(s -> s.match(m -> m.field("title").query(searchText)));
//            boolQuery.should(s -> s.match(m -> m.field("description").query(searchText)));
//            boolQuery.should(s -> s.match(m -> m.field("content").query(searchText)));
//            boolQuery.minimumShouldMatch("1");
//        }
//
//        // 标题检索
//        if (StringUtils.isNotBlank(title)) {
//            boolQuery.should(s -> s.match(m -> m.field("title").query(title)));
//            boolQuery.minimumShouldMatch("1");
//        }
//
//        // 内容检索
//        if (StringUtils.isNotBlank(content)) {
//            boolQuery.should(s -> s.match(m -> m.field("content").query(content)));
//            boolQuery.minimumShouldMatch("1");
//        }
//
//        // ---------- 排序 ----------
//        Sort sort = Sort.by(Sort.Order.desc("_score"));
//        if (StringUtils.isNotBlank(sortField)) {
//            Sort.Direction direction = CommonConstant.SORT_ORDER_ASC.equals(sortOrder)
//                    ? Sort.Direction.ASC : Sort.Direction.DESC;
//            sort = Sort.by(new Sort.Order(direction, sortField));
//        }
//
//        // ---------- 分页 ----------
//        PageRequest pageRequest = PageRequest.of((int) current, (int) pageSize);
//
//        // ---------- 构造 NativeQuery ----------
//        NativeQuery searchQuery = NativeQuery.builder()
//                .withQuery(q -> q.bool(boolQuery.build()))
//                .withPageable(pageRequest)
//                .withSort(sort)
//                .build();
//
//        // ---------- 执行搜索 ----------
//        SearchHits<QuestionEsDTO> searchHits = elasticsearchOperations.search(searchQuery, QuestionEsDTO.class);
//
//        // ---------- 结果处理 ----------
//        Page<Question> page = new Page<>();
//        page.setTotal(searchHits.getTotalHits());
//        List<Question> resourceList = new ArrayList<>();
//
//        if (searchHits.hasSearchHits()) {
//            List<SearchHit<QuestionEsDTO>> searchHitList = searchHits.getSearchHits();
//            List<Long> questionIdList = searchHitList.stream()
//                    .map(hit -> hit.getContent().getId())
//                    .collect(Collectors.toList());
//            List<Question> questionList = baseMapper.selectBatchIds(questionIdList);
//            if (questionList != null) {
//                Map<Long, List<Question>> idQuestionMap = questionList.stream()
//                        .collect(Collectors.groupingBy(Question::getId));
//                questionIdList.forEach(questionId -> {
//                    if (idQuestionMap.containsKey(questionId)) {
//                        resourceList.add(idQuestionMap.get(questionId).get(0));
//                    } else {
//                        // 从 es 清空 db 已物理删除的数据
//                        elasticsearchOperations.delete(
//                                elasticsearchOperations.delete(String.valueOf(questionId), QuestionEsDTO.class)
//                        );
//                        log.info("delete question {}", questionId);
//                    }
//                });
//            }
//        }
//        page.setRecords(resourceList);
//        return page;
//    }
    @Override
    public QuestionVO getQuestionVO(Question question, HttpServletRequest request) {
        QuestionVO questionVO = QuestionVO.objToVo(question);
        long questionId = question.getId();
        // 1. 关联查询用户信息
        Long userId = question.getUserId();
        User user = null;
        if (userId != null && userId > 0) {
            user = userService.getById(userId);
        }
        UserVO userVO = userService.getUserVO(user);
        questionVO.setUserVO(userVO);
        return questionVO;
    }

    @Override
    public Page<QuestionVO> getQuestionVOPage(Page<Question> questionPage, HttpServletRequest request) {
        List<Question> questionList = questionPage.getRecords();
        Page<QuestionVO> questionVOPage = new Page<>(questionPage.getCurrent(), questionPage.getSize(), questionPage.getTotal());
        if (CollUtil.isEmpty(questionList)) {
            return questionVOPage;
        }
        // 1. 关联查询用户信息
        Set<Long> userIdSet = questionList.stream().map(Question::getUserId).collect(Collectors.toSet());
        Map<Long, List<User>> userIdUserListMap = userService.listByIds(userIdSet).stream()
                .collect(Collectors.groupingBy(User::getId));

        // 填充信息
        List<QuestionVO> questionVOList = questionList.stream().map(question -> {
            QuestionVO questionVO = QuestionVO.objToVo(question);
            Long userId = question.getUserId();
            User user = null;
            if (userIdUserListMap.containsKey(userId)) {
                user = userIdUserListMap.get(userId).get(0);
            }
            questionVO.setUserVO(userService.getUserVO(user));
            return questionVO;
        }).collect(Collectors.toList());
        questionVOPage.setRecords(questionVOList);
        return questionVOPage;
    }
}




