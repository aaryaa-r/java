import java.io.*;

public class FileReadWriteMain
 {
    public static void main(String[] args) throws Exception 
	{
        String filename = "lab7.txt";
		
        FileWriter fw = new FileWriter(filename);
        fw.write("Lab 7-read write");
        fw.close();
		
        BufferedReader br = new BufferedReader(new FileReader(filename));
        System.out.println(br.readLine());
        br.close();
    }
}
