import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExcep1 {
    public static void main(String[] args) {

        FileReader fileReader = null;  // Declaring the Object
        try
        {
            // Open and read the Specified file
            fileReader = new FileReader("C:/Users/offic/OneDrive/Desktop/Prompt.txt");
            System.out.println("File Opened....");
        }

        catch (FileNotFoundException e) // Exception Handled if a specified file cannot be found
        {
            e.printStackTrace();  // Just for Developer Purpose to get Exception Details
            System.out.println("File Not Found.....!!!");  // Meaning full MSG for User
        }
        finally {
            try
            {
                // Condition if true: File close / if False: IOException(Prints StackTrace)
                if(fileReader!=null);
                {
                    fileReader.close();  // Closes the opened file
                    System.out.println("File Closed...!!!!");
                }
            } catch (IOException e) // Exception handled which occured when the file is closing
            {
                e.printStackTrace();  // Prints the Detail of the Exception
            }
        }
    }
}
