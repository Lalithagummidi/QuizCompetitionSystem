package quizcompetitionsystem;

public class Admin extends User {
	private String USERNAME = "admin";
	private String PASSWORD = "admin234";
	
    public Admin( int userId, String name) {
    	super(userId, name);
    }
    
    public boolean login(String username, String password) {
    	return USERNAME.equals(username)
    			&& PASSWORD.equals(password);
    }
	        
}


