package com.heytap.mcssdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class LogUtil {
    private static boolean sD = true;
    private static boolean sE = true;
    private static boolean sI = false;
    private static boolean sIsDebug = true;
    private static String sSeparator = "-->";
    private static boolean sV = false;
    private static boolean sW = true;
    private static String special = "MCS";

    static {
    }

    public LogUtil() {
    }

    public static void d(String r0) {
    }

    public static void d(String r0, String r1) {
    }

    public static void e(Exception r1) {
        if (sE == false) goto L6;
        r1.printStackTrace();
        return;
    }

    public static void e(String r2) {
        if (sE == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.e("mcssdk---", special + sSeparator + r2);
        return;
    }

    public static void e(String r2, String r3) {
        if (sE == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.e(r2, special + sSeparator + r3);
        return;
    }

    public static void e(String r1, Throwable r2) {
        if (sE == false) goto L6;
        Log.e(r1, r2.toString());
        return;
    }

    public static String getSeprateor() {
        return sSeparator;
    }

    public static String getSpecial() {
        return special;
    }

    public static void i(String r2) {
        if (sI == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.i("mcssdk---", special + sSeparator + r2);
        return;
    }

    public static void i(String r2, String r3) {
        if (sI == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.i(r2, special + sSeparator + r3);
        return;
    }

    public static boolean isD() {
        return sD;
    }

    public static boolean isDebugs() {
        return sIsDebug;
    }

    public static boolean isE() {
        return sE;
    }

    public static boolean isI() {
        return sI;
    }

    public static boolean isV() {
        return sV;
    }

    public static boolean isW() {
        return sW;
    }

    public static void setD(boolean r0) {
        sD = r0;
    }

    public static void setDebugs(boolean r0) {
        sIsDebug = r0;
        if (r0 == false) goto L7;
        boolean r1 = true;
    L5:
        sV = r1;
        sD = r1;
        sI = r1;
        sW = r1;
        sE = r1;
        return;
    L7:
        r1 = false;
        goto L5
    }

    public static void setE(boolean r0) {
        sE = r0;
    }

    public static void setI(boolean r0) {
        sI = r0;
    }

    public static void setSeprateor(String r0) {
        sSeparator = r0;
    }

    public static void setSpecial(String r0) {
        special = r0;
    }

    public static void setV(boolean r0) {
        sV = r0;
    }

    public static void setW(boolean r0) {
        sW = r0;
    }

    public static void v(String r0) {
    }

    public static void v(String r0, String r1) {
    }

    public static void w(String r2) {
        if (sW == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.w("mcssdk---", special + sSeparator + r2);
        return;
    }

    public static void w(String r2, String r3) {
        if (sW == true) goto L5;
        return;
    L5:
        if (sIsDebug == false) goto L9;
        Log.w(r2, special + sSeparator + r3);
        return;
    }
}
