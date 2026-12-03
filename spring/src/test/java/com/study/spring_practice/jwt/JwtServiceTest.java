package com.study.spring_practice.jwt;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class JwtServiceTest {
    @Autowired
    JwtService jwtService;

    @Test
    void encodeTest() {
        String header = """
        {"alg":"HS256","typ":"JWT"}
        """.strip();
        String payload = """
        {"sub":"user001","role":"USER"}
        """.strip();

        String encoded = jwtService.encode(header+'.'+payload);
        System.out.println(encoded);
        String decoded = jwtService.decode(encoded);
        System.out.println(decoded);
        assertEquals(header+'.'+payload, decoded);
    }

    @Test
    void authTest() throws NoSuchAlgorithmException, InvalidKeyException {
        String userId = "USERID!";
        String[] jwtTokens = jwtService.generateToken(userId);
        System.out.println(jwtTokens);

        String originalSign = jwtService.sign(jwtService.encode(jwtTokens[0]+'.'+jwtTokens[1]));
        System.out.println("originalSign: " + originalSign);

        boolean noChange = jwtService.validateToken(jwtTokens);
        assertTrue(noChange);

        jwtTokens[1] = """
        {"sub":"%s","role":"ADMIN"}
        """.strip().formatted(userId);
        String changedSign = jwtService.sign(jwtService.encode(jwtTokens[0]+'.'+jwtTokens[1]));
        System.out.println("changedSign: " + changedSign);


        boolean changed = jwtService.validateToken(jwtTokens);
        assertFalse(changed);
    }
}
