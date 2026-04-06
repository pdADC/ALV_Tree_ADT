package AVL_Tree;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentAVL {
    static Scanner sc = new Scanner(System.in);
    private AVL_Tree<Student> tree;
    public StudentAVL() {
        this.tree = new AVL_Tree<Student>();
    }

    public AVL_Tree<Student> getTree() {
        return tree;
    }
    public void setTree(AVL_Tree<Student> tree) {
        this.tree = tree;
    }
    public void loadFormFile(String fileName) {
        try{
            File file = new File(fileName);  //tạo đối tượng trỏ tới file
            Scanner scf =new Scanner(file);
            while(scf.hasNextLine()){
                String line = scf.nextLine(); // đọc 1 dòng
                if(line.trim().isEmpty()){continue;}  //bỏ qua dòng trống
                try{
                    String[] data =line.split(",");  // tách dữ liệu bằng dấu ","
                    int id =Integer.parseInt(data[0]);
                    String name =data[1];
                    float gpa =Float.parseFloat(data[2]);
                    Student s=new  Student(id,name,gpa);
                    addStudent(s);
                }
                catch (Exception e){
                    System.out.println("Invalid data format"+ line);
                }
            }
            scf.close();
            System.out.println("load data Successful");
        }
        catch(FileNotFoundException e){
            System.out.println("File not found"+ fileName);}
    }
    //================CRUD============
    public void addStudent(Student st){
        try{tree.setRoot(tree.insertRecursive(tree.getRoot(), st));
            System.out.println("Student successfully added");}
        catch(Exception e){
            System.out.println("Error inserting student");
        }
    }
    public void deleteStudent(){
        System.out.println("Enter the ID of the student you want to delete.");
        int id = sc.nextInt();
        Student key=new Student(id,"",0);
        try{tree.setRoot(tree.delete(tree.getRoot(), key));}
        catch(Exception e){throw new RuntimeException("Error deleting student");}
    }
    public void UpdateStudent()  {
        try{
            System.out.println("enter ID");
            int id = sc.nextInt();
            Student key=new Student(id,"",0);
            TreeNode<Student> node=tree.Search(tree.getRoot(),key);
            if(node==null){
                System.out.println("Student not found");
            }
            else{
                while(true){
                    try{
                        System.out.println("Enter the Student's Name");
                        String name =sc.nextLine();
                        System.out.println("Enter Mark");
                        float mark =sc.nextFloat();
                        node.getData().setMark(mark);
                    }
                    catch(Exception e){
                        System.out.println("Invalid input format. Please enter correct data.");
                        sc.nextLine();
                    }
                }
            }
        }catch(Exception e){
            throw new RuntimeException("Error Update student");
        }
    }
    //================Sort===============
    public void Sort(){
        try{tree.InOrder(tree.getRoot());}
        catch(Exception e){throw new RuntimeException("Error sorting student");}
    }
    //===============Search===============
    public Student BSTSearch(){
        System.out.println("Enter the HS ID you want to search for.");
        int id = sc.nextInt();
        Student key=new Student(id,"",0);
        try{TreeNode<Student> node=tree.Search(tree.getRoot(),key);
            if(node!=null){
                return node.getData();
            }}
        catch(Exception e){throw new RuntimeException("Error BSTSearch student");}
        return null;
    }
    public Student linearSearch(TreeNode<Student> node,int id ){
        if(node==null){return null;}
        if(node.getData().getId()==id){
            return node.getData();
        }
        Student left=linearSearch(node.getLeft(),id);
        if(left!=null){return left;} //nếu tìm thấy ở bên trái thì return luôn
        return linearSearch(node.getRight(),id);
    }
    public void printTree(){
        tree.PreOrder(tree.getRoot());
    }
    public void InOS(){tree.InOrder(tree.getRoot());}
    public void PostOS() {tree.PostOrder(tree.getRoot());}
}
