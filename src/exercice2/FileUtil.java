package exercice2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

	public FileUtil() {
		super();
	}

	public static List<Integer> readNumbers(String path) {
		List<Integer> list = new ArrayList<Integer>();
		try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
			String line;
			while ((line = reader.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty())
					continue;
				list.add(Integer.parseInt(line));
			}
		} catch (NumberFormatException e) {
			System.err.println("Format invalide dans le fichier: " + e.getMessage());
		} catch (IOException e) {
			System.err.println("Format invalide dans le fichier: " + e.getMessage());
		}
		return list;
	}
}
