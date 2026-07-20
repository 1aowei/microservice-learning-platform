package com.tianji.learning.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("learning_lesson")
public class LearningLesson {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long userId;

    private Long courseId;

    private String courseName;

    private String courseCoverUrl;

    private Integer sections;

    private Integer learnedSections;

    private Integer status;

    private Integer weekFreq;

    private Integer planStatus;

    private LocalDateTime createTime;

    private LocalDateTime expireTime;

    private LocalDateTime lastLearnTime;

    @TableLogic
    private Integer deleted;
}
