package com.example.demo.entity;

// Learning Jackson data binding

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;

// if you want to guarantee the order in which the JSON is serialized use this
@JsonPropertyOrder({
        "likes",
        "comments",
        "createdDate",
        "content"
})

public class Post {

    // THIS is sensitive data, and we don't want to publish it
    @JsonIgnore
    private int id;

    // Changed the json value to posted at
   // @JsonProperty("postedAt")
    private Date createdDate;
    private String content;
    private int likes;
    private List<String> comments;

    // No-ARGS Constructor for json deserialization
    public Post(){

    }
    public Post(int id, Date createdDate, String content, int likes, List<String> comments) {
        this.id = id;
        this.createdDate = createdDate;
        this.content = content;
        this.likes = likes;
        this.comments = comments;
    }

    // private constructor
  /*
   SCRAPED BECAUSE IT VIOLATES YAGNI (YOU ARENT GONNA NEED IT)
  private Post(Builder builder) {
        this.id = builder.id != 0 ? builder.id : 1; // default id
        this.createdDate = builder.createdDate1 != null ? builder.createdDate1 : new Date(); // default createdDate
        this.content = builder.content != null ? builder.content : ""; // default content
        this.likes = builder.likes;
        this.comments = builder.comments != null ? builder.comments : Collections.emptyList(); // default comments
    }

*/

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public List<String> getComments() {
        return comments;
    }

    public void setComments(List<String> comments) {
        this.comments = comments;
    }


    // Builder pattern
/*
    public static class Builder {
        private int id;
        private Date createdDate1;
        private String content;
        private int likes;
        private List<String> comments;

        public Builder withId(int id){
            this.id = id;
            return this;
        }

        public Builder withCreatedDate(Date createdDate1){
            this.createdDate1 = createdDate1;
            return this;
        }

        public Builder withContent(String content){
            this.content = content;
            return this;
        }

        public Builder withLikes(int likes ){
            this.likes = likes;
            return this;
        }

        public Builder withComments(List<String> comments){
            this.comments = comments;
            return this;
        }

        public Post build(){

            return new Post(this);
        }
    }
     */



}
