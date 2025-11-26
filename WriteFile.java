import java.io.FileWriter;  
import java.io.IOException;

public class WriteFile 
{
    public static void main(String[] args) 
	{
        try
		{
            FileWriter file = new FileWriter("student_data.txt");
			
            file.write("This file has information of Students\n");
            file.write("Name: Mohit, Age: 20\n");
            file.write("Name: Parth, Age: 19\n");
            file.close();
            System.out.println("File has been written into.");
        } 
		catch (IOException e) 
		{
            System.out.println("Error......");
            e.printStackTrace();
        }
    }
}