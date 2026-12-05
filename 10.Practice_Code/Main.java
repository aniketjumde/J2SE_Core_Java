import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();

            // Your code goes here s
            StringBuilder ans=new StringBuilder();
            for(int i=0;i<n;i+=2)
            {
                String pair=""+s.charAt(i)+s.charAt(i+1);
                
                if(pair.equals("00"))
                {
                    ans.append("A");
                }
                else if(pair.equals("11"))
                {
                    ans.append("G");
                }
                else if(pair.equals("10"))
                {
                    ans.append("C");
                }
                else if(pair.equals("01"))
                {
                    ans.append("T");
                }
                

            }
            
            System.out.println(ans.toString());

            
        }
    }
}
