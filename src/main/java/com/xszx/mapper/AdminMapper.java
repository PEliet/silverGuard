package com.xszx.mapper;

import com.xszx.beans.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.PathVariable;

@Mapper//控制反转
public interface AdminMapper {

    public Admin login(@Param("username") String username, @Param("password") String password);
}
