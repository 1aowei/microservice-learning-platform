package com.tianji.learning.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tianji.learning.domain.query.LessonPageQuery;
import com.tianji.learning.domain.po.LearningLesson;
import com.tianji.learning.domain.dto.LessonPageDTO;
import com.tianji.learning.domain.vo.LessonPageVO;

public interface ILearningLessonService extends IService<LearningLesson> {

    LessonPageDTO<LessonPageVO> queryPage(LessonPageQuery query);
}
