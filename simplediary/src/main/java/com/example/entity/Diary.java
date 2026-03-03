package com.example.entity;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class Diary {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime upddate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public LocalDateTime getUpddate() {
		return upddate;
	}
	public void setUpddate(LocalDateTime upddate) {
		this.upddate = upddate;
	}
}
