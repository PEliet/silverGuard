package com.xszx.mapper;

import com.xszx.beans.Medication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MedicationMapper {

    public List<Medication> getMedicationList();

    public void addMedication(Medication medication);

    public void updateStatus(@Param("m_name") String m_name, @Param("m_sta") String m_sta);

    public List<Medication> searchMedication(@Param("keyword") String keyword, @Param("status") String status);
}
