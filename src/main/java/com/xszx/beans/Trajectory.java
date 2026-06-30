package com.xszx.beans;

public class Trajectory {
    private int t_id;
    private String t_name;
    private String t_type;
    private String t_location;
    private double t_lat;
    private double t_lng;
    private String t_start;
    private String t_end;
    private String t_desc;
    private String t_status;

    public Trajectory() {}

    public Trajectory(int t_id, String t_name, String t_type, String t_location, double t_lat, double t_lng, String t_start, String t_end, String t_desc, String t_status) {
        this.t_id = t_id;
        this.t_name = t_name;
        this.t_type = t_type;
        this.t_location = t_location;
        this.t_lat = t_lat;
        this.t_lng = t_lng;
        this.t_start = t_start;
        this.t_end = t_end;
        this.t_desc = t_desc;
        this.t_status = t_status;
    }

    public int getT_id() { return t_id; }
    public void setT_id(int t_id) { this.t_id = t_id; }
    public String getT_name() { return t_name; }
    public void setT_name(String t_name) { this.t_name = t_name; }
    public String getT_type() { return t_type; }
    public void setT_type(String t_type) { this.t_type = t_type; }
    public String getT_location() { return t_location; }
    public void setT_location(String t_location) { this.t_location = t_location; }
    public double getT_lat() { return t_lat; }
    public void setT_lat(double t_lat) { this.t_lat = t_lat; }
    public double getT_lng() { return t_lng; }
    public void setT_lng(double t_lng) { this.t_lng = t_lng; }
    public String getT_start() { return t_start; }
    public void setT_start(String t_start) { this.t_start = t_start; }
    public String getT_end() { return t_end; }
    public void setT_end(String t_end) { this.t_end = t_end; }
    public String getT_desc() { return t_desc; }
    public void setT_desc(String t_desc) { this.t_desc = t_desc; }
    public String getT_status() { return t_status; }
    public void setT_status(String t_status) { this.t_status = t_status; }

    @Override
    public String toString() {
        return "Trajectory{" + "t_id=" + t_id + ", t_name='" + t_name + '\'' + ", t_type='" + t_type + '\'' + '}';
    }


}
