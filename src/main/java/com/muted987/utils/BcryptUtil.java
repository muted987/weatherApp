package com.muted987.utils;

import org.mindrot.jbcrypt.BCrypt;

public class BcryptUtil {

    public static String hashPassword(String password){
        String salt = BCrypt.gensalt();
        return BCrypt.hashpw(password, salt);
    }

    public static boolean checkPassword(String loginPassword, String userPassword){
        return BCrypt.checkpw(loginPassword, userPassword);
    }

}
