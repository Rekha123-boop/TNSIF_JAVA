package org.tnsif.cgc2tc.userdefinedinput;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BuffereadReader  {
	public static void main(String[] args) throws IOException{
		BuffereadReader br=new BuffereadReader(new FileReader());
		String data=("C:\\\\Users\\\\REKHA\\\\Downloads\\\\web technology (1)\\\\web technology\\\\html");
		while((data=br.readLine())!=null) {
			System.out.println(data);
		}
		br.close();
		}

}
