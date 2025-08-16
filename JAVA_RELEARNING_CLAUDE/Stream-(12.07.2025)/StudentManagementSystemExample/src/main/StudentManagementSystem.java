package main;
import java.util.*;
import java.util.stream.Collectors;

class Student {
    private String name;
    private String department;
    private int grade;
    
    public Student(String name, String department, int grade) {
        this.name = name;
        this.department = department;
        this.grade = grade;
    }
    
    // Getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getGrade() { return grade; }
    
    @Override
    public String toString() {
        return String.format("%-10s | %-10s | %3d", name, department, grade);
    }
}

// Bonus: Lambda ile kendi Functional Interface'imiz
@FunctionalInterface
interface StudentFilter {
    boolean test(Student student);
}

// Kullanım örneği
class CustomFilterExample {
    public static void filterStudents(List<Student> students, StudentFilter filter) {
        students.stream()
                .filter(filter::test)
                .forEach(System.out::println);
    }
    
    public static void example() {
        List<Student> students = Arrays.asList(
            new Student("Ali", "Bilgisayar", 85),
            new Student("Ayşe", "Matematik", 92)
        );
        
        // Lambda ile custom filter
        filterStudents(students, student -> student.getGrade() > 80);
        
        // Method reference ile
        filterStudents(students, CustomFilterExample::isHighGrade);
    }
    
    private static boolean isHighGrade(Student student) {
        return student.getGrade() > 80;
    }
}

public class StudentManagementSystem {
    private static List<Student> createStudents() {
        return Arrays.asList(
            new Student("Ali", "Bilgisayar", 85),
            new Student("Ayşe", "Matematik", 92),
            new Student("Mehmet", "Bilgisayar", 78),
            new Student("Fatma", "Fizik", 88),
            new Student("Ahmet", "Matematik", 65),
            new Student("Zeynep", "Bilgisayar", 95),
            new Student("Murat", "Fizik", 45),
            new Student("Elif", "Matematik", 90),
            new Student("Okan", "Bilgisayar", 72),
            new Student("Selin", "Fizik", 55)
        );
    }
    
    private static Optional<Student> findStudentByName(List<Student> students, String name) {
        return students.stream()
                .filter(s -> s.getName().equals(name))
                .findFirst();
    }
    
	public static void main(String[] args) {
		
		List<Student> students =  createStudents();
		
		System.out.println("\n Notu 80'den yüksek olan öğrenciler:");
		students.stream()
		.filter(student -> student.getGrade() > 80)
		.forEach(System.out::println);
		
		System.out.println("\n Sadece öğrenci isimleri (büyük harfli):");
		students.stream().
		map(Student::getName).
		map(String::toUpperCase).
		forEach(System.out::println);
		
		System.out.println("\n Bilgisayar bölümünde olup notu 75+ olan öğrenciler: ");
		List<String> csStudents = students.stream()
				.filter(student->student.getDepartment().equals("Bilgisayar"))
				.filter(student->student.getGrade() >= 75)
				.map(student -> student.getName() + " - " + student.getGrade())
				.collect(Collectors.toList());
		csStudents.forEach(System.out::println);
		
		System.out.println("\n Bölümlere göre gruplandırma:");
		Map<String, List<Student>> byDepartment = students.stream()
				.collect(Collectors.groupingBy(Student::getDepartment));
		
		byDepartment.forEach((dept, studentList)->{
			System.out.println("\nBölüm: " + dept);
			studentList.forEach(s->System.out.println(s));
		});
		
		Optional<Student> topStudent = students.stream()
				.max(Comparator.comparingInt(Student::getGrade));
		
		OptionalDouble avgGrade = students.stream().mapToDouble(Student::getGrade).average();
		avgGrade.ifPresent(avg -> System.out.println("\n Ortalama not: " + avg));
		
		long totalStudents = students.stream().count();
		
		boolean allPassed = students.stream().
				allMatch(student -> student.getGrade() >= 50);
		
	    students.stream().sorted(Comparator.comparingInt(Student::getGrade)
	    		.reversed()).limit(3).forEach(System.out::println);
	    
	    Optional<Student> foundStudent = findStudentByName(students, "Ali");
		foundStudent.ifPresentOrElse(student -> System.out.println("\n Öğrenci bulundu: " + student),
				() -> System.out.println("\n Öğrenci bulunamadı."));
		
		Map<String, Optional<Student>> topByDep = students.stream().
				collect(Collectors.groupingBy(Student::getDepartment, Collectors.maxBy(Comparator.comparingInt(Student::getGrade))));
	}
}
