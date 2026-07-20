package com.tianji.learning.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tianji.common.utils.BeanUtils;
import com.tianji.common.utils.UserContext;
import com.tianji.learning.constants.LessonConstants;
import com.tianji.learning.domain.query.LessonPageQuery;
import com.tianji.learning.domain.po.LearningLesson;
import com.tianji.learning.domain.dto.LessonPageDTO;
import com.tianji.learning.domain.vo.LessonPageVO;
import com.tianji.learning.mapper.LearningLessonMapper;
import com.tianji.learning.service.ILearningLessonService;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class LearningLessonServiceImpl extends ServiceImpl<LearningLessonMapper, LearningLesson>
        implements ILearningLessonService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public LessonPageDTO<LessonPageVO> queryPage(LessonPageQuery query) {
        Long userId = UserContext.getUser();

        LambdaQueryWrapper<LearningLesson> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LearningLesson::getUserId, userId);
        wrapper.eq(query.getStatus() != null, LearningLesson::getStatus, query.getStatus());

        Page<LearningLesson> page = buildPage(query);
        page(page, wrapper);

        if (page.getRecords() == null || page.getRecords().isEmpty()) {
            return LessonPageDTO.of(page, null);
        }

        List<LessonPageVO> voList = BeanUtils.copyList(page.getRecords(), LessonPageVO.class,
                this::fillExtraFields);

        return LessonPageDTO.of(page, voList);
    }

    private Page<LearningLesson> buildPage(LessonPageQuery query) {
        Page<LearningLesson> page = new Page<>(query.getPageNo(), query.getPageSize());
        String sortBy = query.getSortBy();
        boolean asc = query.getIsAsc() != null && query.getIsAsc();

        if ("create_time".equals(sortBy)) {
            page.addOrder(asc
                    ? OrderItem.asc("create_time")
                    : OrderItem.desc("create_time"));
        } else {
            page.addOrder(asc
                    ? OrderItem.asc("last_learn_time")
                    : OrderItem.desc("last_learn_time"));
        }
        return page;
    }

    private void fillExtraFields(LearningLesson lesson, LessonPageVO vo) {
        vo.setStatus(LessonConstants.LessonStatus.getDesc(lesson.getStatus()));
        vo.setPlanStatus(LessonConstants.PlanStatus.getDesc(lesson.getPlanStatus()));
        if (lesson.getCreateTime() != null) {
            vo.setCreateTime(lesson.getCreateTime().format(FORMATTER));
        }
        if (lesson.getExpireTime() != null) {
            vo.setExpireTime(lesson.getExpireTime().format(FORMATTER));
        }
    }
}
