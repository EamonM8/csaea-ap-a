import java.io.IOException;
public class ReadFilesTester {


public static void main(String[] args) throws IOException{

    //ReadFiles.printFirstRecord("grades.txt");
    //ReadFiles.printAllLines("grades.txt");
    //ReadFiles.fileContains("lorem.txt", "cat");

    // ReadFiles.countTokensLongerThan("lorem.txt", 3);

    System.out.println(ReadFiles.topStudent("grades.txt"));
}
  /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * (Why does readScores alone not answer this?)
     */

}