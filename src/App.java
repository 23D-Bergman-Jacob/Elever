import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner tb = new Scanner(System.in);
        int i = 0;
        Elev[] s = new Elev[250];
        while (true)
        {
            String namn = tb.nextLine();    
            String personnummer = tb.nextLine();
            String mailaddress = tb.nextLine();
            String telefonnummer = tb.nextLine();
            String klass = tb.nextLine();
            String program = tb.nextLine();
            s[i] = new Elev(namn,personnummer,mailaddress,telefonnummer,klass,program);
            i++;
            for(int k = 0; k<i; k++)
            {
                System.out.println(s[k].tilltext());   
            }
            System.out.println("Letar du efter en specefik elev? om ja svara ja");
            String svar = tb.nextLine();
            if (svar.equals("ja")) {
                System.out.println("Skriv in elevens namn");
                svar = tb.nextLine();
                for (int k = 0; k<i; k++)
                {
                    if(svar.equals(s[k].namn))
                    {
                        System.out.println(s[k].tilltext());
                    }
                }
            }
        }
    }
}
