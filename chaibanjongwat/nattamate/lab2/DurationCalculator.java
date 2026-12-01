package chaibanjongwat.nattamate.lab2;

public class DurationCalculator {

    public static void main(String[] args) {
        if(args.length == 6){
            int starthour = Integer.parseInt(args[0]);
            int startminute = Integer.parseInt(args[1]);
            int startsecond = Integer.parseInt(args[2]);
            int endhour = Integer.parseInt(args[3]);
            int endminute = Integer.parseInt(args[4]);
            int endsecond = Integer.parseInt(args[5]);
            int h = (int)endhour - starthour;
            int m = (int)endminute - startminute;
            int s = (int)endsecond - startsecond;
            int hh = (int)h * 3600;
            int mm = (int)m * 60;
            Double duration = (double)(hh + mm + s) / 60;
            System.out.println("Duration is " + duration + " minutes");
            System.out.println("That is " + h + " hours " + m + " minutes " + s + " second");
        }
        else{System.err.println("Error: Invalid number of arguments. Please provide exactly six arguments");
            System.exit(1);}
    }
}