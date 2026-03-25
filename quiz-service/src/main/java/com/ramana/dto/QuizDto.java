package com.ramana.dto;

import lombok.Data;

@Data
public class QuizDto {
	private int noOfQues;
	private String category;
	private String title;
	public int getNoOfques() {
		return noOfQues;
	}
	public void setNoOfques(int noOfques) {
		this.noOfQues = noOfques;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	
}
