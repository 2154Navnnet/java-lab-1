import java.util.Scanner;
class studentsdetails{
    String Name;
    int roll;
    String section;
    String branch;

    void display() {
        System.out.println("The name is:- " + Name);
        System.out.println(" The sec is:- " + section);
        System.out.println(" The roll no is:-" + roll);
        System.out.println(" The Branch is:-" + branch);
    }

    }
    public class students{
    public static void main( String [] args){

        Scanner sc= new Scanner (System.in);
        studentsdetails name=new studentsdetails();
        System.out.println(" Enter your Name:-");
        studentsdetails roll= new  studentsdetails();
        System.out.println(" Enter your roll:-");
        studentsdetails section= new studentsdetails();
        System.out.println("Enter your section:- ");
        studentsdetails branch = new studentsdetails();
        System.out.println(" Enter your Branch:-");

    }





}