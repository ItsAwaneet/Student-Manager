
import java.util.ArrayList;

public class StudentManager{
    ArrayList<Student> list=new ArrayList<>();
    public void addstudent(Student bache){
        list.add(bache);
        System.out.println("bacha added");
    }
    public void viewstudent(){
        for(Student a: list){
            a.display();
        }
    }
    public void search(int adid){
        for(Student s:list){
            if(adid==s.getadno()){
                s.display();

                return;
            }
        }
        System.out.println("bacha not found ");
    }
    public void update(int adno,String name,int rollno,String branch){
        for(Student s:list){
            if(adno==s.getadno()){
                s.setname(name);
                s.setroll(rollno);
                s.setbranch(branch);
                return;
            }
        }
        System.out.println("bacha not found ");
    }
    public void delete(int adno){
        for(Student s: list){
            if(adno==s.getadno()){
                list.remove(s);
                return;
        }
    }
    System.out.println("user not found");
    }

    
}
