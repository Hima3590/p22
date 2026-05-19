package final2;

public class Result {
	
	public static String validate(String username,String password) {
		if(username==null||password==null) {
			return "invalid login";
		}
		else if(username.equals("admin") && password.equals("admin123")) {
			return "Login successfull";
		}
		else {
			return "login failed";
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(validate("admin","gdt"));

	}

}
