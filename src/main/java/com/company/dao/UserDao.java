package com.company.dao;

public interface UserDao {

	boolean isValidUser(String username, String password);

	String getEmail();

	boolean addUser(User user);

}
