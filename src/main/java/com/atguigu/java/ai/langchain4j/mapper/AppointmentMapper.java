package com.atguigu.java.ai.langchain4j.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.atguigu.java.ai.langchain4j.entity.Appointment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

@Mapper
public interface AppointmentMapper extends BaseMapper<Appointment> {
}