package com.xszx.beans;

public class Elder {
    private int id;
    private String name;
    private int age;
    private int gender;//0男 1女
    private String healthcondition;//健康状况
    private String relation;//紧急联系人
    private String kinsfolk;//亲属
    private String phone;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getKinsfolk() {
        return kinsfolk;
    }

    public void setKinsfolk(String kinsfolk) {
        this.kinsfolk = kinsfolk;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public String getHealthcondition() {
        return healthcondition;
    }

    public void setHealthcondition(String healthcondition) {
        this.healthcondition = healthcondition;
    }

    public int getGender() {
        return gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Elder(int id, String name, int age, int gender, String healthcondition, String relation, String kinsfolk, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.healthcondition = healthcondition;
        this.relation = relation;
        this.kinsfolk = kinsfolk;
        this.phone = phone;
    }

    public Elder() {
    }

    @Override
    public String toString() {
        return "Elder{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", healthcondition='" + healthcondition + '\'' +
                ", relation='" + relation + '\'' +
                ", kinsfolk='" + kinsfolk + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
