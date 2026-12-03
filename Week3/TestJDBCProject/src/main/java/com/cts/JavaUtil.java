package com.cts;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;;

public class JavaUtil {
	public Connection getConnection() {
		// db.properties setup
		Properties props = new Properties();

		try (InputStream input = JavaUtil.class
		        .getClassLoader()
		        .getResourceAsStream("db.properties")) {

		    if (input == null) {
		        System.out.println("Could not find db.properties");
		        return null;
		    }

		    props.load(input);

		} catch (IOException e) {
		    e.printStackTrace();
		    return null;
		}

		// actual Connection
        String dbURL = props.getProperty("db.url");
        String dbUsername = props.getProperty("db.username");
        String dbPasswd = props.getProperty("db.password");
        
        try {
			Connection conn = DriverManager.getConnection( dbURL, dbUsername, dbPasswd );
			
			if (conn != null) {
				return conn;
			} else {
				System.out.println( "Incorrect credentials" );
			}
		} catch ( SQLException e ) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<UserDTO> getAllUsers() {
		String sql = "SELECT id, firstname, lastname, email FROM users";
		List<UserDTO> users = new ArrayList<>();
		
		try (Connection conn = getConnection();
				Statement statement = conn.createStatement()) {
			ResultSet res = statement.executeQuery(sql);
			
			while (res.next()) {
				User user = mapRow(res);
				UserDTO userDTO = toDTO(user);
				users.add(userDTO);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return users;
	}
	
	public UserDTO getUserById(long id) {
		String sql = "SELECT id, email, firstname, lastname FROM users WHERE id=?";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
			
			statement.setLong(1, id);
			try (ResultSet res = statement.executeQuery()) {
				if (res.next()) {
					User user = mapRow(res);
					UserDTO userDTO = toDTO(user);
					return userDTO;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void updateRecord(UserDTO userDTO) {
		String sql = "UPDATE Users SET firstname=?, lastname=?, email=? WHERE id=?";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
			
			statement.setString(1, userDTO.getFirstname());
	        statement.setString(2, userDTO.getLastname());
	        statement.setString(3, userDTO.getEmail());
	        statement.setLong(4, userDTO.getId());
			
	        statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void printMetaData() {
		String sql = "SELECT id, email, firstname, lastname FROM users";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
			
			try (ResultSet res = statement.executeQuery()) {
				ResultSetMetaData meta = res.getMetaData();
				int n = meta.getColumnCount();
				for (int i = 1; i <= n; i++) {
					System.out.println("Column label: " + meta.getColumnLabel(i));
					System.out.println("Column name: " + meta.getColumnName(i));
					System.out.println("Column type: " + meta.getColumnTypeName(i));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public int addNumber(int num1, int num2) {
		String sql = "{? = call add_numbers(?, ?)}";
		
		try (Connection conn = getConnection();
				CallableStatement statement = conn.prepareCall(sql)) {
			
			statement.registerOutParameter(1, Types.INTEGER);
			statement.setInt(2, num1);
			statement.setInt(3, num2);
			
			statement.execute();
			
			int result = statement.getInt(1);
			System.out.println(result);
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}
	
	public void deleteRecord(UserDTO userDTO) {
		if (userDTO == null) {
	        System.out.println("Cannot delete: user not found.");
	        return;
	    }
		
		String sql = "DELETE FROM Users WHERE firstname=? AND lastname=? AND email=? AND id=?";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
			
			statement.setString(1, userDTO.getFirstname());
	        statement.setString(2, userDTO.getLastname());
	        statement.setString(3, userDTO.getEmail());
	        statement.setLong(4, userDTO.getId());
			
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void insertUser(UserDTO userDTO) {
		String sql = "INSERT INTO Users (id, firstname, lastname, email) VALUES (?, ?, ?, ?)";
		
		try (Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql)) {
			
	        statement.setLong(1, userDTO.getId());
			statement.setString(2, userDTO.getFirstname());
	        statement.setString(3, userDTO.getLastname());
	        statement.setString(4, userDTO.getEmail());
			
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	// Converts the current ResultSet row into a User ENTITY (DB row -> entity)
	private User mapRow(ResultSet result) throws SQLException {
		User user = new User();
		user.setId(result.getLong("id"));
		user.setEmail(result.getString("email"));
		user.setFirstname(result.getString("firstname"));
		user.setLastname(result.getString("lastname"));
		return user;
	}

	// Entity -> DTO : used when sending data OUT of the DAO to callers
	private UserDTO toDTO(User user) {
		if (user == null) return null;
		return new UserDTO(user.getId(), user.getFirstname(), user.getLastname(), user.getEmail());
	}

	// DTO -> Entity : used when data comes IN from callers to be saved
	private User toEntity(UserDTO dto) {
		if (dto == null) return null;
		return new User(dto.getId(), dto.getFirstname(), dto.getLastname(), dto.getEmail());
	}
}