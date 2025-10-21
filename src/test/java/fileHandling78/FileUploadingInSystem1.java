package fileHandling78;

import java.io.File;
import java.io.IOException;

public class FileUploadingInSystem1 {

	public static void main(String[] args) throws IOException
	{
		File f1 =new File("D:\\Download\\DownloadsFILES\\adc.txt");
		System.out.println(f1.createNewFile());
		
	}
	
	
	
	
}
