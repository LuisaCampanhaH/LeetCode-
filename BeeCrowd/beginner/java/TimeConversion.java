// Problem 1019: link: https://judge.beecrowd.com/en/problems/view/1019
// Read an integer value, which is the duration in seconds of a certain event in a factory, and inform it expressed in hours:minutes:seconds.

// Input
// The input file contains an integer N.

// Output
// Print the read time in the input file (seconds) converted in hours:minutes:seconds like the following example.

// Solution
import java.io.*;
import java.util.Scanner;
public class TimeConversion {

    public  static void  main (String[] args ) throws IOException
    {
        int seconds;
        int minutes = 0;
        int hours = 0;
        Scanner sc = new Scanner(System.in);
        seconds = sc.nextInt();
        boolean flag = false;
        minutes = seconds / 60;
        seconds = seconds % 60;
        hours = minutes / 60;
        minutes = minutes % 60;
        System.out.println(hours + ":" + minutes+ ":" + seconds);
    }
    
}
