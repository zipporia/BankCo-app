package ciicc.bank.util;

import ciicc.bank.exception.InvalidPinException;
import org.mindrot.jbcrypt.BCrypt;

public class PinHasher {

    public static String hash(String pin){
        return BCrypt.hashpw(pin, BCrypt.gensalt());
    }

    public static boolean verify(String pin, String hashedPin) throws InvalidPinException {
        try {
            return BCrypt.checkpw(pin, hashedPin);
        } catch (IllegalArgumentException e) {
            throw new InvalidPinException("PIN hash is invalid.");
        }
    }

}
