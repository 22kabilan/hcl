public class Student {
    int id;
    String name;
<<<<<<< HEAD
    String department = "IT";
=======
    String department = "IT";
>>>>>>> feature/department-update
    String email;

    public Student(int id, String name, String department, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public void displayStudent() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
    }
}