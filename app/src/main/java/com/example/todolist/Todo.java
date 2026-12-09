package com.example.todolist;

//할 일 1개가 저장될 DTO
public class Todo {
    private int id; //할일 번호
    private String title; //할일 내용
    private boolean completed; //할일의 완료 여부


    public Todo() {
    }

    public Todo(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
