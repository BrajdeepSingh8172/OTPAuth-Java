/* import java.util.Random; */
import java.security.SecureRandom;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import io.github.cdimascio.dotenv.Dotenv;


public class OTPAuth {
    private static final SecureRandom secureRandom = new SecureRandom();

    // Your Twilio credentials from environment variables
    private static final Dotenv dotenv = Dotenv.load();
    public static final String ACCOUNT_SID = dotenv.get("ACCOUNT_SID");
    public static final String AUTH_TOKEN = dotenv.get("AUTH_TOKEN");
    public static final String TWILIO_PHONE = dotenv.get("TWILIO_PHONE"); // Twilio phone number

    // generate a 6-digit OTP
    public static String generateOTP() {
        int otp = 100000 + secureRandom.nextInt(900000);
        return String.valueOf(otp);
    }

    // Send SMS via Twilio
    public static void sendOTP(String toPhone, String otp) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        Message message = Message.creator(
                new PhoneNumber(toPhone),
                new PhoneNumber(TWILIO_PHONE),
                "Your OTP is: " + otp + ". It will expire in 5 minutes."
        ).create();

        System.out.println("OTP sent! SID: " + message.getSid());
    }



    public static void main(String[] args) {
        String otp = generateOTP();
        System.out.println("Generated OTP: " + otp);

        // Change this to your phone number in E.164 format (e.g., +9198XXXXXXXX)
        String userPhone = "+919548059341";

        sendOTP(userPhone, otp);
    }
    
}
