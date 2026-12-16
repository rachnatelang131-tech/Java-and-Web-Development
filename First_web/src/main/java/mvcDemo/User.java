package mvcDemo;

public class User {
	String name;
	String password;
	
	public boolean validate( ) {
		if(password.equals("admin")) {
			return true;
		}
		else 
			return false;
	}
	
	public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}


