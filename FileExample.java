package world;
import java.io.*;
import java.util.Scanner;
public class FileExample {
    public void f1()throws IOException{
        int i;
        FileOutputStream fout;
        fout=new FileOutputStream("C:\\Users\\Vivek\\java\\Java Programs\\HelloWorld\\Files\\myData.txt");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your company name");
        String name=sc.nextLine();
        for (i=0;i<name.length();i++) {
            fout.write(name.charAt(i));
        }
        fout.close();
        System.out.println("Data Stored in file");

    }
    public void f2()throws IOException{
        int i;
        FileOutputStream fout;
        fout=new FileOutputStream("C:\\Users\\Vivek\\java\\Java Programs\\HelloWorld\\Files\\myData.txt",true);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your company name");
        String name=sc.nextLine();
        for (i=0;i<name.length();i++) {
            fout.write(name.charAt(i));
        }
        fout.close();
        System.out.println("Data Stored in file");

    }
    public void f3()throws IOException{
        int i;
        FileInputStream fin=new FileInputStream("C:\\Users\\Vivek\\java\\Java Programs\\HelloWorld\\Files\\myData.txt");
        do{
            i=fin.read();
            if(i!=-1){
                System.out.print((char) i);
            }
        }
        while (i!=-1);
        fin.close();
    }
}
