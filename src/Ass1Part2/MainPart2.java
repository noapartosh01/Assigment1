//Noa Levi-214506396, Hila Ivgi- 326138377
package Ass1Part2;

import java.io.*;


public class MainPart2 {

    public static void main(String[] args) {

        // Check if enough parameters provided
        if (args.length < 2) {
            System.out.println("Usage: java MainPart2 <CS file> <Course file>");
            return;
        }

        String csFile = args[0];
        String courseFile = args[1];
        String reportFile = "report.txt";

        try (
                BufferedReader csReader = new BufferedReader(new FileReader(csFile));
                BufferedReader courseReader = new BufferedReader(new FileReader(courseFile));
                FileWriter reportWriter = new FileWriter(reportFile)
        ) {

            // Read first line from each file
            String csLine = csReader.readLine();
            String courseLine = courseReader.readLine();

            // Merge algorithm - compare IDs and process accordingly
            while (csLine != null && courseLine != null) {

                // Parse CS file line
                String[] csParts = csLine.split(" ");
                String csFirstName = csParts[0];
                String csLastName = csParts[1];
                int csID = Integer.parseInt(csParts[2]);

                // Parse course file line
                String[] courseParts = courseLine.split(" ");
                int courseID = Integer.parseInt(courseParts[0]);
                int grade1 = Integer.parseInt(courseParts[1]);
                int grade2 = Integer.parseInt(courseParts[2]);

                if (csID == courseID) {
                    // Student in both class and course - write to report
                    int avg = (grade1 + grade2) / 2;
                    reportWriter.write(csID + " " + csFirstName + " " + csLastName + " " + avg + "\n");

                    // Advance both files
                    csLine = csReader.readLine();
                    courseLine = courseReader.readLine();

                } else if (csID < courseID) {
                    // Student in class but not in course - skip CS line
                    csLine = csReader.readLine();
                } else {
                    // Student in course but not in class - skip course line
                    courseLine = courseReader.readLine();
                }
            }

            System.out.println("Report generated successfully!");

        } catch (IOException e) {
            System.out.println("Error while processing files: " + e.getMessage());
        }
    }
}