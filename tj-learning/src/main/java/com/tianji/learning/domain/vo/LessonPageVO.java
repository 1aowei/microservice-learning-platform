package com.tianji.learning.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "课表分页数据")
public class LessonPageVO {

    @ApiModelProperty("课表id")
    private Long id;

    @ApiModelProperty("课程id")
    private Long courseId;

    @ApiModelProperty("课程名称")
    private String courseName;

    @ApiModelProperty("课程封面")
    private String courseCoverUrl;

    @ApiModelProperty("加入课表时间")
    private String createTime;

    @ApiModelProperty("过期时间")
    private String expireTime;

    @ApiModelProperty("已经学习小节数")
    private Integer learnedSections;

    @ApiModelProperty("总小节数")
    private Integer sections;

    @ApiModelProperty("课程状态")
    private String status;

    @ApiModelProperty("学习计划频率")
    private Integer weekFreq;

    @ApiModelProperty("学习计划状态")
    private String planStatus;
}
