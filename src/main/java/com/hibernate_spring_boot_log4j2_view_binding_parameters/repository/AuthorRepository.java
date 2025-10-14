package com.hibernate_spring_boot_log4j2_view_binding_parameters.repository;

import com.hibernate_spring_boot_log4j2_view_binding_parameters.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Transactional(readOnly = true)
    public Author findByName(String name);
}
