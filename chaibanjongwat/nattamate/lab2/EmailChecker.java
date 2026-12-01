package chaibanjongwat.nattamate.lab2;

public class EmailChecker{

    public static void main(String[] args) {
        if(args.length == 1){
        String name = args[0];
        String lowername = name.toLowerCase();
            if(lowername.endsWith("@kkumail.com")) {
                System.out.println(name + " is a KKU student email");
            }
            else if(lowername.endsWith("@kkumail.ac.th")){
                System.out.println(name + " is a KKU staff email");
            }
            else{System.out.println(name + " is not a KKU email");}
        }
        else{System.err.println("Error: Invalid number of arguments. Please provide exactly one argument");
            System.exit(1);}
        }
    }