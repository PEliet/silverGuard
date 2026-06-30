package com.xszx.beans;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

public class Medication {
    private String m_name;
    private String m_aid_name;
    private String m_dosage;//剂量
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private Date m_time;
    private String m_sta;
    private String m_remark;

    public String getM_name() {
        return m_name;
    }

    public void setM_name(String m_name) {
        this.m_name = m_name;
    }

    public String getM_aid_name() {
        return m_aid_name;
    }

    public void setM_aid_name(String m_aid_name) {
        this.m_aid_name = m_aid_name;
    }

    public String getM_dosage() {
        return m_dosage;
    }

    public void setM_dosage(String m_dosage) {
        this.m_dosage = m_dosage;
    }

    public Date getM_time() {
        return m_time;
    }

    public void setM_time(Date m_time) {
        this.m_time = m_time;
    }

    public String getM_sta() {
        return m_sta;
    }

    public void setM_sta(String m_sta) {
        this.m_sta = m_sta;
    }

    public String getM_remark() {
        return m_remark;
    }

    public void setM_remark(String m_remark) {
        this.m_remark = m_remark;
    }

    public Medication(String m_name, String m_aid_name, String m_dosage, Date m_time, String m_sta, String m_remark) {
        this.m_name = m_name;
        this.m_aid_name = m_aid_name;
        this.m_dosage = m_dosage;
        this.m_time = m_time;
        this.m_sta = m_sta;
        this.m_remark = m_remark;
    }

    public Medication() {
    }

    @Override
    public String toString() {
        return "Medication{" +
                "m_name='" + m_name + '\'' +
                ", m_aid_name='" + m_aid_name + '\'' +
                ", m_dosage='" + m_dosage + '\'' +
                ", m_time=" + m_time +
                ", m_sta='" + m_sta + '\'' +
                ", m_remark='" + m_remark + '\'' +
                '}';
    }
}
