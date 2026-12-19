package com.huawei.secure.android.common.util;

import android.util.Base64;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class SafeBase64 {
    static {
    }

    private SafeBase64() {
    }

    public static byte[] decode(String r1, int r2) {
        return Base64.decode(r1, r2);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message2 : " + e.getMessage());
        return new byte[0];
    }

    public static byte[] decode(byte[] r1, int r2) {
        return Base64.decode(r1, r2);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message0 : " + e.getMessage());
        return new byte[0];
    }

    public static byte[] decode(byte[] r0, int r1, int r2, int r3) {
        return Base64.decode(r0, r1, r2, r3);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message1 : " + e.getMessage());
        return new byte[0];
    }

    public static byte[] encode(byte[] r1, int r2) {
        return Base64.encode(r1, r2);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message3 : " + e.getMessage());
        return new byte[0];
    }

    public static byte[] encode(byte[] r0, int r1, int r2, int r3) {
        return Base64.encode(r0, r1, r2, r3);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message4 : " + e.getMessage());
        return new byte[0];
    }

    public static String encodeToString(byte[] r1, int r2) {
        return Base64.encodeToString(r1, r2);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message5 : " + e.getMessage());
        return "";
    }

    public static String encodeToString(byte[] r0, int r1, int r2, int r3) {
        return Base64.encodeToString(r0, r1, r2, r3);
    L4:
        e = move-exception;
        Log.e("SafeBase64", e.getClass().getSimpleName() + " , message6 : " + e.getMessage());
        return "";
    }
}
