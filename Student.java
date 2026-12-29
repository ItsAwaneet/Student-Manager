public class Student{
    private int adno;
    private String name;
    private int rollno;
    private String branch;

    public Student(int adno,String name,int rollno,String branch ){
        this.adno=adno;
        this.name=name;
        this.rollno=rollno;
        this.branch=branch;
    }
    public int getadno()
   {
        return adno;
   } 
   public void setadno(int adno){
   this.adno=adno;
   }
   public String getname(){
   return name;
}
    public void setname(String name){
        this.name=name;
    }
    public String getbranch(){
    return branch;
    }
    public void setbranch(String branch){
        this.branch=branch;
    }

    public int getroll(){
        return rollno;
    }
    public void setroll(int rollno){
        this.rollno=rollno;
    }

    public void display(){
        System.out.println("Admission no. "+adno);
        System.out.println("name : "+name);
        System.out.println("roll no: "+rollno);
        System.out.println("branch : "+branch);
    }
}