package CrashCourse.JavaScannerChallenge;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;


public class ReciptReader{

    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> Parts = new ArrayList<String>();
        String currentCategory = "";
        String part = "";
        boolean work = false;

            while (s.hasNext()) {
                part = s.next();
                System.out.println();
                System.out.print(part);
                currentCategory = s.next();
                System.out.print(" ");
                System.out.print("[");
                System.out.print(currentCategory);
                System.out.print("]");

                if (s.nextBoolean() == true) {
                    System.out.print("OK");
                    work = true;
                } else {
                    System.out.print("DEAD");
                    work = false;
                }

                if (currentCategory.equals(category)) {
                    if (work == false) {
                        Parts.add(part);
                    }
                }
            
                
            }
    s.close();
    return Parts;

    }
}

