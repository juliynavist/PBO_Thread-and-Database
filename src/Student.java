// MODEL: data satu mahasiswa
public class Student {
    private String nim;
    private String name;
    private int age;

    public Student(String nim, String name, int age) {
        this.nim = nim;
        this.name = name;
        this.age = age;
    }

    public String getNim() { return nim; }
    public String getName() { return name; }
    public int getAge() { return age; }
}