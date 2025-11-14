class Student {
    private String uid;
    private String name;
    private double cgpa;

    public Student(String uid, String name, double cgpa) {
        this.uid = uid;
        this.name = name;
        this.cgpa = cgpa;
    }

    public void displayDetails() {
        System.out.println("UID: " + uid);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
    }
}

class UndergraduateStudent extends Student {
    private String major;

    public UndergraduateStudent(String uid, String name, double cgpa, String major) {
        super(uid, name, cgpa);
        this.major = major;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Major: " + major);
    }
}

class PostgraduateStudent extends Student {
    private String specialization;

    public PostgraduateStudent(String uid, String name, double cgpa, String specialization) {
        super(uid, name, cgpa);
        this.specialization = specialization;
    }


    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
    }
}

    class StudentDetails {
    public static void main(String[] args) {
        Student student1 = new UndergraduateStudent("U123", "Abhinav", 8.5, "Computer Science");
        Student student2 = new PostgraduateStudent("P456", "Anshik", 9.2, "Machine Learning");

        System.out.println("Undergraduate Student Details:");
        student1.displayDetails();
        System.out.println();

        System.out.println("Postgraduate Student Details:");
        student2.displayDetails();
    }
}

