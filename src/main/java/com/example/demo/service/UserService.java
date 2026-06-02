package com.example.demo.service;


import com.example.demo.domain.User;

/**
 * @author diego
 * 27, may 2026
 */

public interface UserService {

	User getUser(long id);

	User saveUser(User user);


	

}
