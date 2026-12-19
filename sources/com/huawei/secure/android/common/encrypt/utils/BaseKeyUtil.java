package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;

/* JADX INFO: loaded from: classes4.dex */
public class BaseKeyUtil {
    static {
    }

    public BaseKeyUtil() {
    }

    private static int a(int r0, int r1, int r2) {
        if (r1 >= r0) goto L4;
        r0 = r1;
    L4:
        if (r2 >= r0) goto L7;
        return r2;
    L7:
        return r0;
    }

    private static boolean a(int r1) {
        if (r1 < 16) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean a(int r0, byte[] r1) {
        return a(r0) & a(r1);
    }

    private static boolean a(byte[] r1) {
        if (r1.length < 16) goto L5;
        return true;
    L5:
        return false;
    }

    public static String exportHexRootKey(String r0, String r1, String r2, byte[] r3, int r4, boolean r5) {
        return HexUtil.byteArray2HexStr(exportRootKey(r0, r1, r2, r3, r4, r5));
    }

    public static byte[] exportRootKey(String r6, String r7, String r8, String r9, int r10, boolean r11) {
        return exportRootKey(r6, r7, r8, HexUtil.hexStr2ByteArray(r9), r10, r11);
    }

    public static byte[] exportRootKey(String r5, String r6, String r7, byte[] r8, int r9, int r10, boolean r11) {
        byte[] r12 = HexUtil.hexStr2ByteArray(r5);
        byte[] r13 = HexUtil.hexStr2ByteArray(r6);
        byte[] r14 = HexUtil.hexStr2ByteArray(r7);
        int r0 = a(r12.length, r13.length, r14.length);
        if (a(r0, r8) == false) goto L14;
        char[] r1 = new char[r0];
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L8;
        r1[r2] = (char) ((r12[r2] ^ r13[r2]) ^ r14[r2]);
        r2 = r2 + 1;
        goto L5
    L8:
        if (r11 == true) goto L11;
        b.c("BaseKeyUtil", "exportRootKey: sha1");
        return PBKDF2.pbkdf2(r1, r8, r9, r10 * 8);
    L11:
        b.c("BaseKeyUtil", "exportRootKey: sha256");
        return PBKDF2.pbkdf2SHA256(r1, r8, r9, r10 * 8);
    L14:
        throw new IllegalArgumentException("key length must be more than 128bit.");
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String r7, String r8, String r9, byte[] r10, int r11, boolean r12) {
        return exportRootKey(r7, r8, r9, r10, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, r11, r12);
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String r6, String r7, String r8, byte[] r9, boolean r10) {
        return exportRootKey(r6, r7, r8, r9, 16, r10);
    }

    public static byte[] exportRootKey32(String r6, String r7, String r8, byte[] r9, boolean r10) {
        return exportRootKey(r6, r7, r8, r9, 32, r10);
    }

    public static byte[] exportRootKey32Iteration1(String r7, String r8, String r9, byte[] r10, boolean r11) {
        return exportRootKey(r7, r8, r9, r10, 1, 32, r11);
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKeyIteration1(String r7, String r8, String r9, byte[] r10, boolean r11) {
        return exportRootKey(r7, r8, r9, r10, 1, 16, r11);
    }
}
