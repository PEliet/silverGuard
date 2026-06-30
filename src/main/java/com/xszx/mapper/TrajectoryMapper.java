package com.xszx.mapper;

import com.xszx.beans.Trajectory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TrajectoryMapper {
    List<Trajectory> getTrajectoryList(@Param("name") String name,
                                       @Param("type") String type,
                                       @Param("date") String date);

    List<Trajectory> getElderTrajectory(@Param("t_name") String t_name,
                                        @Param("date") String date);

    void addTrajectory(Trajectory trajectory);

    void deleteTrajectoryById(int t_id);
}
