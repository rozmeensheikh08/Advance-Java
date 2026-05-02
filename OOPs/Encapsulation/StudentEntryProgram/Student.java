package OOPs.Encapsulation.StudentEntryProgram;

public class Student {
    private String name ;
    private int rollNum ;
    private int marks;

    //Setter
    String setName(String n) {
        return name = n;
    }
    int setRollNum(int r){
        return rollNum = r;
    }
    int setMarks(int m){
        if (m > 0 && m < 100){
            return marks = m;
        }else {
            return marks = 0;
        }
    }

    //getter
    void getDetails(){
        System.out.println("Name = " + name);
        System.out.println("Roll number = " + rollNum);
        System.out.println("marks = " + marks);
    }
}
