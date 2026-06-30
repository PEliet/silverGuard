package com.xszx.beans;

public class Camera {
    private String c_name;
    private String c_loc;
    private String c_condition;
    private String c_last_online_time;
    private String c_IP_loc;

    public String getC_name() {
        return c_name;
    }

    public void setC_name(String c_name) {
        this.c_name = c_name;
    }

    public String getC_loc() {
        return c_loc;
    }

    public void setC_loc(String c_loc) {
        this.c_loc = c_loc;
    }

    public String getC_condition() {
        return c_condition;
    }

    public void setC_condition(String c_condition) {
        this.c_condition = c_condition;
    }

    public String getC_last_online_time() {
        return c_last_online_time;
    }

    public void setC_last_online_time(String c_last_online_time) {
        this.c_last_online_time = c_last_online_time;
    }

    public String getC_IP_loc() {
        return c_IP_loc;
    }

    public void setC_IP_loc(String c_IP_loc) {
        this.c_IP_loc = c_IP_loc;
    }

    public Camera(String c_name, String c_loc, String c_condition, String c_last_online_time, String c_IP_loc) {
        this.c_name = c_name;
        this.c_loc = c_loc;
        this.c_condition = c_condition;
        this.c_last_online_time = c_last_online_time;
        this.c_IP_loc = c_IP_loc;
    }

    public Camera() {
    }

    @Override
    public String toString() {
        return "Camera{" +
                "c_name='" + c_name + '\'' +
                ", c_loc='" + c_loc + '\'' +
                ", c_condition='" + c_condition + '\'' +
                ", c_last_online_time='" + c_last_online_time + '\'' +
                ", c_IP_loc='" + c_IP_loc + '\'' +
                '}';
    }
}
