package com.hibernate_spring_boot_log4j2_view_binding_parameters.service;

import org.springframework.stereotype.Service;

import com.hibernate_spring_boot_log4j2_view_binding_parameters.entity.Author;
import com.hibernate_spring_boot_log4j2_view_binding_parameters.repository.AuthorRepository;

@Service
public class BookstoreService {
    private final AuthorRepository authorRepository;

    public BookstoreService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public void persistAuthor() {
        Author author = new Author();
        author.setName("Vinod");
        author.setGenre("History");
        author.setAge(34);

        authorRepository.save(author);
    }

    public void displayAuthor() {

        Author author = authorRepository.findById(1L).orElseThrow();

        System.out.println(author);
    }
}
