import java.util.Set;

import static java.lang.System.out;

public class Programer extends Employee{
    private String programingLanguage;

    public  Programer (String name, int age,double salary,String programingLanguage){
        super(name,age,salary);
        this.programingLanguage = programingLanguage;

    }
    public  String getProgramingLanguage(){
        return programingLanguage;
    }
    public  void setProgramingLanguage(String programingLanguage){
        this.programingLanguage = programingLanguage;
    }

    @Override
    public void info() {
        out.println("~~~~Programer~~~~");
        out.println("Name: " + getName());
        out.println("Age: " + getAge());
        out.println("Salary: " + getSalary() );
        out.println("Programer language: " + programingLanguage);

    }
}
