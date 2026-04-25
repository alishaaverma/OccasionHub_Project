package com.example.eventmanagementsystem;

public class Model {
    String id,name,feedback,reply;

    public Model() {

    }

    public Model(String id, String name, String feedback, String reply) {
        this.id = id;
        this.name = name;
        this.feedback = feedback;
        this.reply=reply;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }


    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {this.reply = reply;}
}
