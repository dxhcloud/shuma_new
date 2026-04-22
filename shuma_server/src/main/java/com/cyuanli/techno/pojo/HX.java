package com.cyuanli.techno.pojo;

public class HX {
    private String id;
    private String name;
    private String comments;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getComments() {
        return comments;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "HX{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", comments='" + comments + '\'' +
                '}';
    }
}
