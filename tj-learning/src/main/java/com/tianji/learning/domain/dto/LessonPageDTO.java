package com.tianji.learning.domain.dto;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tianji.common.utils.CollUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "课表分页结果")
public class LessonPageDTO<T> {

    @ApiModelProperty("总条数")
    private Long total;

    @ApiModelProperty("总页码数")
    private Long totalPage;

    @ApiModelProperty("当前页数据")
    private List<T> list;

    public static <T> LessonPageDTO<T> of(Page<?> mpPage, List<T> list) {
        if (mpPage == null) {
            return new LessonPageDTO<>(0L, 0L, CollUtils.emptyList());
        }
        if (CollUtils.isEmpty(list)) {
            return new LessonPageDTO<>(mpPage.getTotal(), mpPage.getPages(), CollUtils.emptyList());
        }
        return new LessonPageDTO<>(mpPage.getTotal(), mpPage.getPages(), list);
    }
}
