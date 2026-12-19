package com.yy.mediaframework.utils;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes9.dex */
public class StringUtils {
    public StringUtils() {
    }

    public static String bytesToHexString(byte[] r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        int r3 = r5[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 >= 16) goto L10;
        r0.append("0");
    L10:
        r0.append(Integer.toHexString(r3));
        r2 = r2 + 1;
        goto L6
    L12:
        return r0.toString();
    }

    public static int compare(String r0, String r1) {
        return FP.ref(r0).compareTo(FP.ref(r1));
    }

    public static boolean equal(String r1, String r2) {
        return equal(r1, r2, false);
    }

    public static boolean equal(String r0, String r1, boolean r2) {
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        if (r2 == false) goto L8;
        return r0.equalsIgnoreCase(r1);
    L8:
        return r0.equals(r1);
    L9:
        if (r0 != null) goto L12;
        if (r1 != null) goto L12;
        return true;
    L12:
        return false;
    }

    public static int find(String r1, String r2) {
        return find(r1, r2, false);
    }

    public static int find(String r1, String r2, boolean r3) {
        return find(r1, r2, r3, false);
    }

    public static int find(String r1, String r2, boolean r3, boolean r4) {
        if (FP.empty(r2) == false) goto L6;
        return -1;
    L6:
        String r5 = FP.ref(r1);
        if (r3 == false) goto L9;
        r5 = r5.toLowerCase();
        r2 = r2.toLowerCase();
    L9:
        if (r4 == false) goto L12;
        r5 = narrow(r5);
        r2 = narrow(r2);
    L12:
        return r2.indexOf(r5);
    }

    public static <A, B> String fromPair(Pair<A, B> r2) {
        return r2.first + ":" + r2.second;
    }

    public static String getHashIfPassIsPlainText(String r2) {
        if (isNullOrEmpty(r2) == false) goto L5;
        return r2;
    L5:
        if (r2.length() < 40) goto L7;
        return r2;
    L7:
        return sha1(r2);
    }

    public static String getMobileFromName(String r5) {
        YMFLog.debug(null, "[Util    ]", "mobile user name:%s", new Object[]{r5});
        if (r5 != null) goto L6;
        return "";
    L6:
        if (r5.startsWith("1") == true) goto L8;
    L12:
        return "";
    L8:
        if (r5.length() < 11) goto L12;
        String r6 = r5.substring(0, 11);
        if (isValidMobileNumber(r6) == false) goto L12;
        return r6;
    }

    public static boolean isAllDigits(String r4) {
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L12;
        char r2 = r4.charAt(r1);
        if (r2 < '0') goto L11;
        if (r2 > '9') goto L11;
        r1 = r1 + 1;
    L11:
        return false;
    L12:
        return true;
    }

    public static boolean isAllWhitespaces(String r3) {
        int r1 = 0;
    L4:
        if (r1 >= r3.length()) goto L9;
        if (Character.isWhitespace(r3.charAt(r1)) == false) goto L13;
        r1 = r1 + 1;
        goto L4
    L13:
        return false;
    L9:
        return true;
    }

    public static boolean isIpv4Addr(String r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.matches("(\\d{1,3}\\.){3}\\d{1,3}") == false) goto L6;
        return true;
    }

    public static boolean isNameMatchMobilePattern(String r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.matches("1\\d{10}(y*|s*)") == false) goto L6;
        return true;
    }

    public static boolean isNullOrEmpty(String r0) {
        return FP.empty(r0);
    }

    public static boolean isValidMobileNumber(String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.length() == 11) goto L6;
        return false;
    L6:
        if (r2.startsWith("1") == true) goto L9;
        return false;
    L9:
        return isAllDigits(r2);
    }

    public static <E> String join(CharSequence r0, SparseArray<E> r1) {
        return join(r0, FP.toList(r1));
    }

    public static String join(CharSequence r0, SparseIntArray r1) {
        return join(r0, FP.toList(r1));
    }

    public static <A, B> String join(CharSequence r1, List<Pair<A, B>> r2) {
        return TextUtils.join(r1, FP.map(new AnonymousClass1(), r2));
    }

    public static char narrow(char r2) {
        if (r2 < 65281) goto L10;
        if (r2 > 65373) goto L10;
        int r3 = r2 - 65248;
    L8:
        return (char) r3;
    L10:
        if (r2 != 12288) goto L13;
        r3 = (r2 - 12288) + 32;
        goto L8
    L13:
        if (r2 != 65377) goto L17;
        return 12290;
    L17:
        if (r2 != 12539) goto L20;
        return 183;
    L20:
        if (r2 != 8226) goto L22;
        return 183;
    L22:
        return r2;
    }

    public static String narrow(String r2) {
        if (FP.empty(r2) == false) goto L6;
        return "";
    L6:
        char[] r3 = r2.toCharArray();
        int r0 = 0;
    L8:
        if (r0 >= r3.length) goto L11;
        r3[r0] = narrow(r3[r0]);
        r0 = r0 + 1;
        goto L8
    L11:
        return new String(r3);
    }

    public static int ord(char r3) {
        if ('a' > r3) goto L8;
        if (r3 > 'z') goto L8;
        return r3;
    L8:
        if ('A' <= r3) goto L10;
        return 0;
    L10:
        if (r3 <= 'Z') goto L12;
        return 0;
    L12:
        return (r3 - 'A') + 97;
    }

    public static Vector<String> parseMediaUrls(String r6, String r7, String r8) {
        Vector<String> r0 = new Vector();
        if (isNullOrEmpty(r6) == true) goto L15;
        int r2 = r6.indexOf(r7, 0);
        int r3 = r6.indexOf(r8, 0);
    L6:
        if (r2 == (-1)) goto L15;
        if (r3 == (-1)) goto L15;
        if (r3 <= r2) goto L15;
        String r4 = r6.substring(r2 + r7.length(), r3);
        if (isNullOrEmpty(r4) == true) goto L14;
        if (r4.charAt(0) == '[') goto L14;
        r0.add(r4);
    L14:
        int r5 = r3 + (r8.length() + r3);
        r2 = r6.indexOf(r7, r5);
        r3 = r6.indexOf(r8, r5);
    L15:
        return r0;
    }

    public static String sha1(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(bytesToHexString(MessageDigest.getInstance("SHA1").digest(r4.getBytes())));     // Catch: NoSuchAlgorithmException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "sha1 exception:" + e.toString());
        goto L8
    }
}
