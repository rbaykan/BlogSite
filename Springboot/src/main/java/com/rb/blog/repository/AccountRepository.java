package com.rb.blog.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rb.blog.entity.Account;


public interface AccountRepository extends JpaRepository<Account, Long> {
	 Optional<Account> findByUsername(String username);
}
