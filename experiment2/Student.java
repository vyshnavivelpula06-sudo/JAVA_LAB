class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        int number = 101;

        Student s1 = new Student("Rahul", 22);

        Student s2 = new Student("Amit", 23);

        s1.display();
        s2.display();

    }
}