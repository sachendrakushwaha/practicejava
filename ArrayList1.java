import java.util.ArrayList;

class Abc {
    int id;
    String name;
    int age;
    int salary;

    
    Abc(int id, String name, int age, int salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Salary: " + salary;
    }
}

public class ArrayList1 {
    public static void main(String[] args) { 
        ArrayList<Abc> list = new ArrayList<Abc>();

        
        list.add(new Abc(1, "sachin", 30, 50000));
        list.add(new Abc(2, "rahul", 28, 60000)); 

        System.out.println(list.get(0) );
    }
}