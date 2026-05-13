package StudentManagementSystem;

public class Features {

    Student[] arr = new Student[10];
    int studentcount = 0;
    void add(Student s0){
        if(studentcount > 9){
            System.out.println("The Size is now Full)");
            return;
        }
        arr[studentcount] = s0;
        studentcount++;
    }
    void search(String ID){
        for(int i=0; i<studentcount; i++){
            if(ID.equals(arr[i].ID)) {
                System.out.println("The Student "+ ID +" is found");
                System.out.println("Name: " + arr[i].Name);
                System.out.println("Age: " + arr[i].Age);
                System.out.println("Course: " + arr[i].Course);
                System.out.println("CGPA: " + arr[i].CGPA);
                return;
            }
        }
        System.out.println("The match for student does not found");
    }
    void update(String ID, double data){
        for(int i=0; i<studentcount; i++){
            if(ID.equals(arr[i].ID)){
                arr[i].CGPA = data;
                System.out.println("The Update in CGPA has been happened for Student "+ID);
                return;
            }
        }
        System.out.println("The ID is not found");
    }
    void delete(String Name){
        for(int i=0; i<studentcount; i++){
            if(Name.equals(arr[i].Name)){
                for(int j=i; j<studentcount-1; j++){
                    arr[j] = arr[j + 1];
                }
                arr[studentcount-1] = null;
                studentcount--;
                System.out.println("Student deleted succesfully!");
                return;
            }
        }
        System.out.println("Student do not exist");
    }
    void view(){
        for(int i=0; i<studentcount; i++){
            System.out.println("The Student "+ i +" details are given below: ");
            System.out.println("Name: "+arr[i].Name);
            System.out.println("ID: "+arr[i].ID);
            System.out.println("Age: "+arr[i].Age);
            System.out.println("Course: "+arr[i].Course);
            System.out.println("CGPA: "+arr[i].CGPA);
        }
    }
}
