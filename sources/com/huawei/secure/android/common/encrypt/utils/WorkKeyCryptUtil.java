package com.huawei.secure.android.common.encrypt.utils;

import com.huawei.secure.android.common.encrypt.aes.AesCbc;
import com.huawei.secure.android.common.encrypt.aes.AesGcm;

/* JADX INFO: loaded from: classes4.dex */
public class WorkKeyCryptUtil {
    private WorkKeyCryptUtil() {
    }

    public static String decryptWorkKey(String r0, RootKeyUtil r1) {
        return AesCbc.decrypt(r0, r1.getRootKey());
    }

    public static String decryptWorkKey(String r0, byte[] r1) {
        return AesCbc.decrypt(r0, r1);
    }

    public static byte[] decryptWorkKey2Byte(byte[] r0, RootKeyUtil r1, byte[] r2) {
        return AesCbc.decrypt(r0, r1.getRootKey(), r2);
    }

    public static byte[] decryptWorkKey2Byte(byte[] r0, byte[] r1, byte[] r2) {
        return AesCbc.decrypt(r0, r1, r2);
    }

    public static byte[] decryptWorkKey2ByteGcm(byte[] r0, RootKeyUtil r1, byte[] r2) {
        return AesGcm.decrypt(r0, r1.getRootKey(), r2);
    }

    public static byte[] decryptWorkKey2ByteGcm(byte[] r0, byte[] r1, byte[] r2) {
        return AesGcm.decrypt(r0, r1, r2);
    }

    public static String decryptWorkKeyGcm(String r0, RootKeyUtil r1) {
        return AesGcm.decrypt(r0, r1.getRootKey());
    }

    public static String decryptWorkKeyGcm(String r0, byte[] r1) {
        return AesGcm.decrypt(r0, r1);
    }

    public static String encryptWorkKey(String r0, RootKeyUtil r1) {
        return AesCbc.encrypt(r0, r1.getRootKey());
    }

    public static String encryptWorkKey(String r0, byte[] r1) {
        return AesCbc.encrypt(r0, r1);
    }

    public static byte[] encryptWorkKey2Byte(byte[] r0, RootKeyUtil r1, byte[] r2) {
        return AesCbc.encrypt(r0, r1.getRootKey(), r2);
    }

    public static byte[] encryptWorkKey2Byte(byte[] r0, byte[] r1, byte[] r2) {
        return AesCbc.encrypt(r0, r1, r2);
    }

    public static byte[] encryptWorkKey2ByteGcm(byte[] r0, RootKeyUtil r1, byte[] r2) {
        return AesGcm.encrypt(r0, r1.getRootKey(), r2);
    }

    public static byte[] encryptWorkKey2ByteGcm(byte[] r0, byte[] r1, byte[] r2) {
        return AesGcm.encrypt(r0, r1, r2);
    }

    public static String encryptWorkKeyGcm(String r0, RootKeyUtil r1) {
        return AesGcm.encrypt(r0, r1.getRootKey());
    }

    public static String encryptWorkKeyGcm(String r0, byte[] r1) {
        return AesGcm.encrypt(r0, r1);
    }
}
