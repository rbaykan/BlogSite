package com.rb.blog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rb.blog.entityDTO.AccountDTO;
import com.rb.blog.entityDTO.Login;


@Service
public interface AccountService {

	List<AccountDTO> getAccounts();
	
	AccountDTO getAccount(Long id);
	
	AccountDTO createAccount(AccountDTO accountDTO);
	
	public void delete(Long id);
	
	public AccountDTO update(Long id, AccountDTO accountDTO);
	
	public Login signin(Login login);
	
	AccountDTO getAccountDTO(String username);
	
	
	
	
}
