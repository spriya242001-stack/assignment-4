package ArraysTest;

public class Student1 {
	int rollno;
	String name;
	int age;
	String course;

	public Student1(int rollno, String name, int age, String course) {
		this.rollno = rollno;
		this.name = name;
		this.age = age;
		this.course = course;
	}

	public static void main(String[] args) throws Exception {
	
		Student1 s = new Student1(1, "Abc13", 81, "ai");
		
		if (!s.name.matches("[a-zA-Z]+")) {
			throw new NamenotwithException("namenotwithException");
		}
		System.out.println("Test3");
		if (s.age <= 15 || s.age >= 21) {
			throw new Agenotwithinrange("agenotwithinrange");
		}
	}

}
