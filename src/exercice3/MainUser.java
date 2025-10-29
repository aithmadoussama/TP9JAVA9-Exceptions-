package exercice3;

public class MainUser {
	public static void main(String[] args) {
		User[] users = { new User("Alice", 30), // valide
				new User("", 25), // nom vide → invalide
				new User("Bob", 16) // âge < 18 → invalide
		};

		for (User user : users) {
			try {
				user.validate();
				System.out.println("Utilisateur validé : " + user);
			} catch (InvalidUserException e) {
				System.err.println("Validation échouée : " + e.getMessage());
			}
		}
	}
}
