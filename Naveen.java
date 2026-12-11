class Person {
    String name;
    int age;
    void displayPerson(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }}

class Student extends Person{
    int rollNumber;
    void displayStudents(String name,int age,int rollNumber){
        this.name=name;
        this.age=age;
        this.rollNumber=rollNumber;
        System.out.println("Name: "+name+"\nAge: "+age+"\nRoll Number: "+rollNumber);
    }}
public class Naveen{

    public static void main(String args[]){
        Student sc=new Student();
        sc.displayStudents("Naveen",20,101);
        
    }
}





/*Task 1 – Your first inheritance program
Beginner · 10 marks
Create two classes: Person and Student.

Person class (Parent):
1. Declare String name.
2. Declare int age.
3. Create a method displayPerson() to print name and age.
Student class (Child):
1. Extend Person.
2. Declare int rollNumber.
3. Create a method displayStudent() to print roll number.
4. Create a main() method.
5. Create one Student object and initialize all three variables.
6. Call both display methods.*/