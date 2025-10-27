package com.souf.javaya.service;

import java.util.List;

import com.souf.javaya.entity.User;

import lombok.Data;

@Data
public class PageResponse {
	 private List<User> content;
	    private int totalPages;
	    private long totalElements;
	    private int size;
	    private int number;
}
