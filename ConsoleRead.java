import java.io.*;
public class ConsoleRead {
   public static void main(String args[])
   throws IOException
{
        InputStreamReader inp = null;
        inp = new InputStreamReader(System.in);
        System.out.println("Enter Characters (Enter '0' to quit):");
        char c;
        do {
            c = (char)inp.read();
            System.out.println(c);
        } while (c != '0');
        System.out.println("Exiting The Program..");
      } 
    }
