package Day_1;

public class Employee {

	int empId;

	int empSalary;

	int empAge;

	int empExp;

	int empBonus;

	int empTax;

	String empName;

	String empDesignation;

	String empAddress;

	String empEmail;

	boolean empIsMarried;

	boolean empIsPermanent;

	boolean empIsActive;

	String empGender;

	long empPhoneNumber;

	double empHeight;

	/**
	 * 
	 * @param empId
	 * 
	 * @param empSalary
	 * 
	 * @param empAge
	 * 
	 * @param empExp
	 * 
	 * @param empBonus
	 * 
	 * @param empTax
	 * 
	 * @param empName
	 * 
	 * @param empDesignation
	 * 
	 * @param empAddress
	 * 
	 * @param empEmail
	 * 
	 * @param empIsMarried
	 * 
	 * @param empIsPermanent
	 * 
	 * @param empIsActive
	 * 
	 * @param empGender
	 * 
	 * @param empPhoneNumber
	 * 
	 * @param empHeight
	 * 
	 */

	public Employee(int empId, int empSalary, int empAge, int empExp, int empBonus, int empTax, String empName,

			String empDesignation, String empAddress, String empEmail, boolean empIsMarried, boolean empIsPermanent,

			boolean empIsActive, String empGender, long empPhoneNumber, double empHeight) {

		super();

		this.empId = empId;

		this.empSalary = empSalary;

		this.empAge = empAge;

		this.empExp = empExp;

		this.empBonus = empBonus;

		this.empTax = empTax;

		this.empName = empName;

		this.empDesignation = empDesignation;

		this.empAddress = empAddress;

		this.empEmail = empEmail;

		this.empIsMarried = empIsMarried;

		this.empIsPermanent = empIsPermanent;

		this.empIsActive = empIsActive;

		this.empGender = empGender;

		this.empPhoneNumber = empPhoneNumber;

		this.empHeight = empHeight;

	}

	public static void main(String[] args) {

		Employee emp = new Employee(1, 50000, 30, 5, 5000, 10000, "John Doe", "Software Engineer", "123 Main St",
				"empAddress", true, false, false, "Male", 868896292, 6);

		System.out.println(emp.empId + " " + emp.empSalary + " " + emp.empAge + " " + emp.empExp + " " + emp.empBonus
				+ " " + emp.empTax + " " + emp.empName + " " + emp.empDesignation + " " + emp.empAddress + " "
				+ emp.empEmail + " " + emp.empIsMarried + " " + emp.empIsPermanent + " " + emp.empIsActive + " "
				+ emp.empGender + " " + emp.empPhoneNumber + " " + emp.empHeight);

	}

}