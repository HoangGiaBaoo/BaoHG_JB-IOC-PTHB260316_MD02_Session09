class Student {

    private String id;
    private String fullName;
    private int age;
    private double gpa;

    private static int count = 0;

    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 4.0;

    public Student(String id, String fullName, int age, double gpa) {

        this.id = id;
        this.fullName = fullName;
        this.age = age;

        if (gpa >= MIN_GPA && gpa <= MAX_GPA) {
            this.gpa = gpa;
        } else {
            this.gpa = 0;
        }

        count++;
    }

    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println();
    }

    public static int getCount() {
        return count;
    }
    public static void main(String[] args) {

        Student s1 = new Student("SV01", "Nguyen Van A", 20, 3.5);
        Student s2 = new Student("SV02", "Tran Thi B", 21, 3.8);
        Student s3 = new Student("SV03", "Le Van C", 19, 3.2);

        s1.printInfo();
        s2.printInfo();
        s3.printInfo();

        System.out.println("Total students: " + Student.getCount());
    }
}