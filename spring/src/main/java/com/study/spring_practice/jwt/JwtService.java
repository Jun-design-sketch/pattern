package com.study.spring_practice.jwt;

import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

// jsonWebToken(HS256, symmetric-key cryptography)

// Client submit == (header, payload, signature)
// Server validate == secretAlgorithm(header, payload) == submit.signature
@Service
public class JwtService {
    private final byte[] secretKey;

    public JwtService() {
        this.secretKey = new byte[32];
        new SecureRandom().nextBytes(secretKey);
    }


    public String[] generateToken(String userId) throws NoSuchAlgorithmException, InvalidKeyException {
        String header = """
        {"alg":"HS256","typ":"JWT"}
        """.strip();
        String payload = """
        {"sub":"%s","role":"USER"}
        """.strip().formatted(userId);

        return new String[]{
                header, payload, sign(encode(header+'.'+payload))
        };
    }

    public boolean validateToken(String[] token) throws NoSuchAlgorithmException, InvalidKeyException {
        String header = token[0];
        String payload = token[1];
        String signature = token[2];

        String calculatedSign = sign(encode(header + '.' + payload));

        return calculatedSign.equals(signature);
    }

    // package-private
    String sign(String encodedData) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secretKey, "HmacSHA256"));
        byte[] signature = mac.doFinal(
                encodedData.getBytes(StandardCharsets.UTF_8)
        );

        String encodedSignature = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(signature);

        return encodedSignature;
    }

    // String > byte[] > String
    public String encode(String data) {
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(
                        data.getBytes(StandardCharsets.UTF_8)
                );
    }
    public String decode(String data) {
        byte[] decoded = Base64.getUrlDecoder().decode(data);
        String decodedStr = new String(decoded, StandardCharsets.UTF_8);
        return decodedStr;
    }
}