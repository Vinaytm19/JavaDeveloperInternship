class Student {
    private String name;
    private int age;

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class OOPDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Vinay");
        s1.setAge(20);

        s1.display();
    }
}