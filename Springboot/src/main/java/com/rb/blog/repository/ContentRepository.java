package com.rb.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rb.blog.entity.Content;

public interface ContentRepository extends JpaRepository<Content, Long>{

}
