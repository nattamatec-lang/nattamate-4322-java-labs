package chaibanjongwat.nattamate.lab2;

public class StudentCard {
    
    public static void main(String[] args) {
        if(args.length == 3){
            String fullname = args[0];
            String name = fullname.toUpperCase();
            String studentid = args[1];
            String yearofbirth = args[2];
            int birth = Integer.parseInt(yearofbirth);
            int CURRENT_YEAR = 2026;
            int age = (int)CURRENT_YEAR-birth;
            System.out.println("Name: " + name);
            System.out.println("Student ID: " +  studentid);
            System.out.println("Age: " + age);
        }
        else{System.err.println("Error: Invalid number of arguments. Please provide exactly three arguments");
            System.exit(1);}
        }
}