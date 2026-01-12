import java.time.LocalDate;

public class Main
{
    public static void main(String[] args)
    {
        User john = new User();
        john.setName("john");
        john.setDob(LocalDate.of(2000, 1, 12));
        john.displayInfo();
        john.displayHappyBirthday();
        System.out.println("----------------------------------");

        Admin nicolas = new Admin("nicolas",2005,1,12);
        nicolas.displayInfo();
        nicolas.displayHappyBirthday();
        System.out.println("----------------------------------");
        nicolas.displayInfo(true);
        System.out.println("----------------------------------");
        nicolas.displayInfo(false);




    }
}
