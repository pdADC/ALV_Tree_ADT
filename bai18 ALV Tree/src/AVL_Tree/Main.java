package AVL_Tree;

import java.util.Scanner;

public class Main {
    static StudentAVL StM = new StudentAVL();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        StM.loadFormFile("addStudent.txt");
        Menu();
    }
    public static Student createStd(){
        Scanner sc = new Scanner(System.in);
        while (true){
            try{
                System.out.println("Enter id");
                int id= sc.nextInt();
                sc.nextLine();
                System.out.println("Enter name");
                String name= sc.nextLine();
                System.out.println("Enter Mark");
                float mark= sc.nextFloat();
                Student s = new Student(id,name,mark);
                return s;
            }
            catch(Exception e){
                System.out.println("Invalid input format. Please enter correct data.");
                sc.nextLine();
            }
        }
    }
    public static boolean repeat(){
        System.out.println("ban muon tiep tuc khong? 1.co - 0.khong");
        int choice = sc.nextInt();
        if(choice==1){return true;}
        else{return false;}
    }
    public static void Menu()  {
        boolean exit = false;
        while(!exit) {
            try{
                System.out.println("Choose your preference.");
                System.out.println("0.End of program");
                System.out.println("1.Add a new student");
                System.out.println("2.Update a student's information.");
                System.out.println("3.delete a student");
                System.out.println("4.Sort using Tree Sort");
                System.out.println("5.Search using Linear Search");
                System.out.println("6.search using Binary Search Tree Search");
                System.out.println("7.View the list of students");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice){
                    case 0:
                        System.out.println("The program has ended.");
                        exit=true;
                        return;
                    case 1:
                        StM.addStudent(createStd());
                        break;
                    case 2:
                        StM.UpdateStudent();
                        break;
                    case 3:
                        StM.deleteStudent();
                        break;
                    case 4:
                        StM.Sort();
                        break;
                    case 5:
                        System.out.println("Enter ID ");
                        int id = sc.nextInt();
                        Student result= StM.linearSearch(StM.getTree().getRoot(),id);
                        System.out.println(result);
                        break;
                    case 6:
                        System.out.println(StM.BSTSearch());
                        break;
                    case 7:
                        StM.printTree();
                        break;
                    case 8:
                        StM.InOS();
                        break;
                    case 9:
                        StM.PostOS();
                        break;
                    default: break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid menu option");
                sc.nextLine(); // clear buffer
            }
        }

    }
}
