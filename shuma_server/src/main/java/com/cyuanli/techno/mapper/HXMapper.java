package com.cyuanli.techno.mapper;

import com.cyuanli.techno.pojo.HX;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HXMapper {
    List<HX> selectHX();
}
