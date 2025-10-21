package fileHandling78;

import java.io.File;
import java.io.IOException;

public class FileUploadingInSystem {

	public static void main(String[] args) throws IOException
	{
		File f1 =new File(System.getProperty("user.dir")+"\\CreatingNewFolder");
		System.out.println(f1.createNewFile());
		
	}
	
	
	
	
}
