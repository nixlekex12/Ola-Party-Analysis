package com.zing.zalo.zalosdk.core.servicemap;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
class ServiceMapTools {
    private static String AES_KEY = "zalo@123";
    private static String USER_NAME = "ZALO";

    static {
    }

    ServiceMapTools() {
    }

    private static byte[] decompress(byte[] r2) throws IOException {
        return zipInputToByteArrayOutputStream(new GZIPInputStream(new ByteArrayInputStream(r2))).toByteArray();
    }

    private static byte[] decryptPass(String r1, String r2, String r3) throws NoSuchAlgorithmException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, IllegalArgumentException {
        String r4 = r3 + r2;
        MessageDigest r5 = MessageDigest.getInstance("MD5");
        r5.update(r4.getBytes());
        SecretKeySpec r6 = new SecretKeySpec(r5.digest(), "AES");
        byte[] r7 = hexToByte(r1);
        Cipher r8 = Cipher.getInstance("AES/ECB/NoPadding");
        r8.init(2, r6);
        return r8.doFinal(r7);
    }

    static String decryptString(String r2) throws IOException, NoSuchAlgorithmException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        return new String(decompress(decryptPass(r2, USER_NAME, AES_KEY)));
    }

    private static byte[] hexToByte(String r4) throws IllegalArgumentException {
        if (r4 == null) goto L12;
        if ((r4.length() % 2) != 0) goto L12;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        int r1 = 0;
    L7:
        if (r1 >= r4.length()) goto L10;
        int r2 = r1 + 2;
        r0.write((byte) Integer.parseInt(r4.substring(r1, r2), 16));
        r1 = r2;
        goto L7
    L10:
        return r0.toByteArray();
    L12:
        throw new IllegalArgumentException("Invalid hex string :" + r4);
    }

    private static ByteArrayOutputStream zipInputToByteArrayOutputStream(GZIPInputStream r4) throws IOException {
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
    L3:
        int r2 = r4.read(r0);
        if (r2 <= 0) goto L6;
        r1.write(r0, 0, r2);
        goto L3
    L6:
        r4.close();
        r1.close();
        return r1;
    }
}
