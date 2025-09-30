public class Elev {
    String namn;
    String personnummer;
    String mailaddress;
    String telefonnummer;
    String klass;
    String program;
    public static int elever = 0;

    public Elev(String namn, String personnummer, String mailaddress, String telefonnummer, String klass, String program){
        this.namn = namn;
        this.personnummer = personnummer;
        this.mailaddress = mailaddress;
        this.telefonnummer = telefonnummer;
        this.klass = klass;
        this.program = program;
        elever++;
    }



    String tilltext()
    {
        String s = "Namn: " + this.namn+ ", Personnummer: "+ this.personnummer + ", Email: " + this.mailaddress+ ", Telefonnummer: " + this.telefonnummer + ", Klass: " + this.klass + ", Linje: " + this.program;
        return s;
    }
}
