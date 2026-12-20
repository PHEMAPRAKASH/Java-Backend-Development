package Day_2;

public class studentManagement {

	public static void main(String[] args) {
		char[] grades = { 'A', 'B', 'C', 'D', 'F' };
		String names = new String(grades);
		grades[1] = 'V';
		System.out.println(names);

	}

}
