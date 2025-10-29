package exercice4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TestException {

    public static void saisirEntier() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("entrez un entier : ");
            String saisie = sc.nextLine();
            int nombre = Integer.parseInt(saisie);
            System.out.println("vous avez saisi : " + nombre);
        } catch (NumberFormatException e) {
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("erreur de format : " + e.getMessage() + "\n");
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        } catch (Exception e) {
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("erreur inattendue : " + e.getMessage() + "\n");
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        saisirEntier();
    }
}

