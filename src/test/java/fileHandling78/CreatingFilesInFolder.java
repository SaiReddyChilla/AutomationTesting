package fileHandling78;

import java.io.File;
import java.io.IOException;

public class CreatingFilesInFolder {

	public static void main(String[] args) throws IOException {

		String projectFolder = System.getProperty("user.dir");
		
		System.out.println(projectFolder);
		
		File interviewQuestionsFolder = new File(projectFolder+"\\InterviewQuestions");
		
		 interviewQuestionsFolder.mkdir();
		
	//	File text = new File("interviewQuestionsFolder"+"\\Questions.txt");
		File text = new File(interviewQuestionsFolder+"\\Questions.txt");
		
		System.out.println(text.createNewFile());
		
		
	}

}
