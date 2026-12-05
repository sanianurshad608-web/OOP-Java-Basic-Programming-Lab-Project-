
public class BackOption {

    public static boolean goBack(int choice) {

        if (choice == 0) {
            System.out.println("Going Back to Previous Menu...");
            return true;
        }

        return false;
    }
}