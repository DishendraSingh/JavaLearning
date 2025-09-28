import java.io.*;
class Hello
{
    public static void main(String args[])
    {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int nn = 0;
        String name="";

        try {
            System.out.println("Enter the Number");
            nn = Integer.parseInt(in.readLine());
            System.out.println("Enter the Name");
            name=in.readLine();
        } catch (IOException e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
       //literals
        int num = 10_00_00_000;
        System.out.println("Dishendra Singh " + num+ nn  +"  "+name);
    }
}