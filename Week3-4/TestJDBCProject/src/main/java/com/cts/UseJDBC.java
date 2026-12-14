package com.cts;

import java.util.*;
import java.sql.Connection;


public class UseJDBC {

	public static void main(String[] args) {
		JavaUtil util = new JavaUtil();
		
		Connection conn = util.getConnection();
		System.out.println(conn);
		
		List<UserDTO> users = util.getAllUsers();
		System.out.println(users);
		
		UserDTO userByID = util.getUserById(1);
		System.out.println(userByID);
		
		UserDTO userUpdate = new UserDTO(
		    1,
		    "Stephanie",
		    "sdf",
		    "sdf@gmail.com"
		);
		util.updateRecord(userUpdate);
		System.out.println("DONE UPDATING -> " + userUpdate);
		
		UserDTO userToDelete = util.getUserById(1);
		util.deleteRecord(userToDelete);
		System.out.println("DONE DELETING -> " + userToDelete);
		
		UserDTO userToInsert = new UserDTO(
			1,
		    "Hephanie",
		    "sdf",
		    "asdfasfsadf@gmail.com"
		);
		util.insertUser(userToInsert);
		System.out.println("DONE INSERTING -> " + userToInsert);
		
		util.addNumber(5, 10);
		
		util.printMetaData();
	}
}
