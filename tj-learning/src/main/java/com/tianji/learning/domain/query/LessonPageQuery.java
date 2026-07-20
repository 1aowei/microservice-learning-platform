package com.tianji.learning.domain.query;

import com.tianji.common.domain.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(description = "课表分页查询条件")
public class LessonPageQuery extends PageQuery {

    @ApiModelProperty("课程状态：1-学习中 2-已过期 3-已完成")
    private Integer status;
}
