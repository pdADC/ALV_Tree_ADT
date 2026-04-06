package AVL_Tree;
public class Student implements Comparable<Student> {

        private int id;
        private String name;
        private float mark;

        //Constructor
        public Student(){}

        public Student(int id, String name, float gpa) {
            this.id = id;
            this.name = name;
            this.mark = gpa;
        }
        public String getRank(){
            if(mark>-1 && mark<5.0) return " Fail";
            if(mark>=5.0 && mark<6.5) return " Medium";
            if(mark>=6.5 && mark<7.5) return " Good";
            if(mark>=7.5 && mark<9.0) return " Very Good";
            if(mark>=9.0 && mark<=10.0) return " Excellent";
            else return "Poor";
        }
        public float getMark() {
            return mark;
        }
        public String getName() {
            return name;
        }
        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }
        public void setMark(float gpa) {
            this.mark = gpa;
        }
        public void setName(String name) {
            this.name = name;
        }
        @Override
        public String toString() {
            return "Student{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", mark=" + mark +
                    ", Rank=" + getRank() +
                    '}';
        }
        @Override
        public int compareTo(Student o) {
            return Integer.compare(this.id, o.id);
        }
}
