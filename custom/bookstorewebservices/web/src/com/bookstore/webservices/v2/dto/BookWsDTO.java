package com.bookstore.webservices.v2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Book DTO")
public class BookWsDTO {
    private String title;
    private String isbn;
    private String publisher;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
}
