package com.tianji.learning.constants;

import lombok.Getter;

public class LessonConstants {

    @Getter
    public enum LessonStatus {
        LEARNING(1, "学习中"),
        EXPIRED(2, "已过期"),
        FINISHED(3, "已完成");

        private final int value;
        private final String desc;

        LessonStatus(int value, String desc) {
            this.value = value;
            this.desc = desc;
        }

        public static String getDesc(Integer value) {
            if (value == null) return "";
            for (LessonStatus status : values()) {
                if (status.value == value) {
                    return status.desc;
                }
            }
            return "";
        }
    }

    @Getter
    public enum PlanStatus {
        NONE(0, "无计划"),
        IN_PROGRESS(1, "进行中");

        private final int value;
        private final String desc;

        PlanStatus(int value, String desc) {
            this.value = value;
            this.desc = desc;
        }

        public static String getDesc(Integer value) {
            if (value == null) return "";
            for (PlanStatus status : values()) {
                if (status.value == value) {
                    return status.desc;
                }
            }
            return "";
        }
    }
}
