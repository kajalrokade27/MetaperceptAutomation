import java.security.SecureRandom;

public class RandomNum {
    public static int randomNum() {
        SecureRandom r = new SecureRandom();
        return r.nextInt(100);
    }
}
