package com.xszx.mapper;

import com.xszx.beans.Camera;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CameraMapper {
    public List<Camera> getCameraList();

    public void addCamera(Camera elder);

    public void deleteCamera(String c_name);

    public List<Camera> searchCamera(String c_keyword);
}
