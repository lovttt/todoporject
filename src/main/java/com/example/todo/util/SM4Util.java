package com.example.todo.util;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.encoders.Base64;

import java.nio.charset.StandardCharsets;

public class SM4Util {
    private static final String DEFAULT_KEY = "0123456789abcdeffedcba9876543210";
    private static final int BLOCK_SIZE = 16;

    public static String encrypt(String plaintext, String key) {
        try {
            byte[] keyBytes = hexStringToBytes(key);
            SM4Engine engine = new SM4Engine();
            engine.init(true, new KeyParameter(keyBytes));

            byte[] plainBytes = plaintext.getBytes(StandardCharsets.UTF_8);
            byte[] paddedPlainBytes = pkcs7Pad(plainBytes, BLOCK_SIZE);

            byte[] cipherBytes = new byte[paddedPlainBytes.length];
            for (int i = 0; i < paddedPlainBytes.length; i += BLOCK_SIZE) {
                engine.processBlock(paddedPlainBytes, i, cipherBytes, i);
            }

            return Base64.toBase64String(cipherBytes);
        } catch (Exception e) {
            throw new RuntimeException("SM4加密失败", e);
        }
    }

    public static String decrypt(String ciphertext, String key) {
        try {
            byte[] keyBytes = hexStringToBytes(key);
            SM4Engine engine = new SM4Engine();
            engine.init(false, new KeyParameter(keyBytes));

            byte[] cipherBytes = Base64.decode(ciphertext);

            byte[] plainBytes = new byte[cipherBytes.length];
            for (int i = 0; i < cipherBytes.length; i += BLOCK_SIZE) {
                engine.processBlock(cipherBytes, i, plainBytes, i);
            }

            byte[] unpaddedBytes = pkcs7Unpad(plainBytes);
            return new String(unpaddedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("SM4解密失败", e);
        }
    }

    public static String encrypt(String plaintext) {
        return encrypt(plaintext, DEFAULT_KEY);
    }

    public static String decrypt(String ciphertext) {
        return decrypt(ciphertext, DEFAULT_KEY);
    }

    private static byte[] hexStringToBytes(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        }
        return data;
    }

    private static byte[] pkcs7Pad(byte[] data, int blockSize) {
        int paddingLength = blockSize - (data.length % blockSize);
        byte[] padded = new byte[data.length + paddingLength];
        System.arraycopy(data, 0, padded, 0, data.length);
        for (int i = data.length; i < padded.length; i++) {
            padded[i] = (byte) paddingLength;
        }
        return padded;
    }

    private static byte[] pkcs7Unpad(byte[] data) {
        int paddingLength = data[data.length - 1] & 0xFF;
        if (paddingLength < 1 || paddingLength > BLOCK_SIZE) {
            throw new RuntimeException("PKCS7填充无效");
        }
        for (int i = data.length - paddingLength; i < data.length; i++) {
            if ((data[i] & 0xFF) != paddingLength) {
                throw new RuntimeException("PKCS7填充无效");
            }
        }
        byte[] unpadded = new byte[data.length - paddingLength];
        System.arraycopy(data, 0, unpadded, 0, unpadded.length);
        return unpadded;
    }
}
