package exercice2;

import java.util.ArrayList;
import java.util.List;

public class MainFile {
	public static void main(String[] args) {
		List<Integer> list = FileUtil.readNumbers("src/exercice2/file.txt");
		System.out.println(list);
	}
}
