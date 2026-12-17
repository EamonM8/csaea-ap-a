import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {
        //Scanner s = new Scanner(System.in);
        //System.out.print("Enter a name and a score: ");  

        Scanner s = new Scanner(new File(filename));

       String name = s.next();
        int score = s.nextInt();
        //Ada 92

        System.out.println(name + " scored " + score);

        s.close();

    }
     public static void printAllLines(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            // loop over all lines 
            while (s.hasNext()) {
                System.out.println(s.nextLine());
                // s.next for just tokens
            }
            s.close();
        }
        /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */
    public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        while (s.hasNext()) {
            if (s.next().equals(target)) {
                s.close();
                return true;
            }
        }
        s.close();
        return false;
    }

    public static int countTokensLongerThan(String filename, int minlength) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            String token =s.next(); //read the line and doesnt return anything
            if (s.next().length() > minlength) {
                count++;
            }
        }
        s.close();
        System.out.println(count);
        return count;
    }

    public static String topStudent(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    String topStudent = "";
    int bestScore = 0;

    while (s.hasNext()) {
        String name = s.next();
        int score = s.nextInt();

        if (score > bestScore) {
            bestScore = score;
            topStudent = name;
        }
    }
    s.close();
    return topStudent;
  }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        while (s.hasNext()) {
            String line = s.nextLine(); //store the whole line as one string
            String[] parts = line.split(" "); // Split at each space {"Ada", 92}

            String name = parts[0];
            int score = Integer.parseInt(parts[1]);
            System.out.println(name + " -> " + (score + 3) + " with curve");
        }
        s.close();

    }

    // read the file all once, work with the list after that
    // Return an arraylist of all the scores
     public static ArrayList<Integer> readScores(String filename) throws IOException{
            Scanner s = new Scanner(new File(filename));
            ArrayList<Integer> scores = new ArrayList<Integer>();
            while (s.hasNext()){
                s.next();
                scores.add(s.nextInt());
            }
            s.close();
            System.out.println(scores);
            return scores;

    }

    // create helper function
    public static double averageScore(ArrayList<Integer> scores){
        int sum = 0;
        for (int score : scores){
            sum += score;
        }
        return (double) sum / scores.size();
    }
    // checkpoint 3
    // Write passing(String filename, int cutoff) that returns a new arraylist that includes every name with a score >= cutoff
    // hasNext(), next(), nextInt(), building a new list
    public static ArrayList<String> passing(String filename, int cutoff) throws IOException{
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> passers = new ArrayList<String>();

        while (s.hasNext()){
            String name = s.next();
            int score = s.nextInt();
            if (score >= cutoff) {
                passers.add(name);
            }
        }
        s.close();
        return passers;
    }
}  