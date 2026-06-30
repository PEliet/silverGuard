package com.xszx.mapper;

import com.xszx.beans.Elder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ElderMapper {
    public List<Elder> getElderList();

    public void addElder(Elder elder);

    public Elder getElderById(int id);

    public void deleteElderById(int id);

    public Elder getElder(int id);

    public List<Elder> searchElder(String keyword);
}
