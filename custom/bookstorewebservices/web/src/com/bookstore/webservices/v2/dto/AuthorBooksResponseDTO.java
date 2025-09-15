package com.bookstore.webservices.v2.dto;

import java.util.List;

public class AuthorBooksResponseDTO {
    private List<BookWsDTO> books;
    private Integer authorBooksDisplayCount;

    public List<BookWsDTO> getBooks() { return books; }
    public void setBooks(List<BookWsDTO> books) { this.books = books; }

    public Integer getAuthorBooksDisplayCount() { return authorBooksDisplayCount; }
    public void setAuthorBooksDisplayCount(Integer authorBooksDisplayCount) { this.authorBooksDisplayCount = authorBooksDisplayCount; }
}