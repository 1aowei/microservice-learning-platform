package com.tianji.learning.controller;

import com.tianji.learning.domain.query.LessonPageQuery;
import com.tianji.learning.domain.dto.LessonPageDTO;
import com.tianji.learning.domain.vo.LessonPageVO;
import com.tianji.learning.service.ILearningLessonService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("lessons")
@Api(tags = "我的课表")
public class LearningLessonController {

    @Autowired
    private ILearningLessonService lessonService;

    @GetMapping("/page")
    @ApiOperation("分页查询我的课表")
    public LessonPageDTO<LessonPageVO> queryPage(LessonPageQuery query) {
        return lessonService.queryPage(query);
    }
}
