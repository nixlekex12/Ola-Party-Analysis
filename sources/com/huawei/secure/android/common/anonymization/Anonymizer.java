package com.huawei.secure.android.common.anonymization;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class Anonymizer {
    static {
    }

    public Anonymizer() {
    }

    public static String maskAccountId(String r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length() > 0) goto L7;
        return "";
    L7:
        if (r4.length() > 1) goto L11;
        return "*";
    L11:
        if (r4.length() >= 8) goto L15;
        return maskCommonString(r4, 0, 1);
    L15:
        return maskCommonString(r4, 0, 4);
    }

    public static String maskBankAccount(String r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.length() > 0) goto L7;
        return "";
    L7:
        if (r3.length() > 2) goto L11;
        return a.a(r3, '*');
    L11:
        if (r3.length() < 11) goto L17;
        if (r3.length() >= 20) goto L17;
        return maskCommonString(r3, 4, 4);
    L17:
        return maskCommonString(r3, 6, 4);
    }

    public static String maskBirthday(String r5) {
        if (r5 != null) goto L5;
    L13:
        return "";
    L5:
        if (r5.length() <= 0) goto L13;
        if (r5.length() <= 4) goto L10;
        String[] r6 = a.a(r5, 4);
        return a.a("", new String[]{a.a(r6, 0), a.a(a.a(r6, 1), "0123456789", "*")});
    L10:
        return a.a(r5, '*');
    }

    public static String maskCommonString(String r5, int r6, int r7) {
        if (r5 != null) goto L5;
    L18:
        return "";
    L5:
        if (r5.length() <= 0) goto L18;
        if (r6 >= 0) goto L10;
        r6 = 0;
    L10:
        if (r7 >= 0) goto L13;
        r7 = 0;
    L13:
        if (r5.length() > (r6 + r7)) goto L15;
        int r8 = r5.length() - 1;
        r6 = 1;
    L16:
        String[] r9 = a.a(r5, r6, r8);
        return a.a("", new String[]{a.a(r9, 0), a.a(a.a(r9, 1), '*'), a.a(r9, 2)});
    L15:
        r8 = r5.length() - r7;
        goto L16
    }

    public static String maskEmail(String r8) {
        if (r8 != null) goto L5;
    L17:
        return "";
    L5:
        if (r8.length() <= 0) goto L17;
        if (r8.length() > 1) goto L11;
        return "*";
    L11:
        int r1 = r8.indexOf(64);
        if (r1 >= 0) goto L15;
        String[] r9 = a.a(r8, 1);
        return a.a("", new String[]{a.a(r9, 0), a.a(a.a(r9, 1), '*')});
    L15:
        String[] r10 = a.a(r8, r1, r1 + 1, r8.lastIndexOf(46));
        return a.a("", new String[]{a.a(a.a(r10, 0), '*'), a.a(r10, 1), a.a(a.a(r10, 2), '*'), a.a(r10, 3)});
    }

    public static String maskId(String r2) {
        if (r2 != null) goto L4;
        return "";
    L4:
        if (r2.length() > 0) goto L7;
        return "";
    L7:
        return maskCommonString(r2, r2.length() - 12, 0);
    }

    public static String maskImeiImsi(String r2) {
        if (r2 != null) goto L4;
        return "";
    L4:
        if (r2.length() > 0) goto L7;
        return "";
    L7:
        return maskCommonString(r2, r2.length() - 4, 0);
    }

    public static String maskIpV4(String r6) {
        if (r6 != null) goto L5;
    L13:
        return "";
    L5:
        if (r6.length() <= 0) goto L13;
        int r1 = r6.lastIndexOf(46);
        if (r1 < 0) goto L10;
        String[] r7 = a.a(r6, r1 + 1);
        return a.a("", new String[]{a.a(r7, 0), a.a(a.a(r7, 1), '*')});
    L10:
        return a.a(r6, '*');
    }

    public static String maskIpV6(String r8) {
        if (r8 != null) goto L5;
    L21:
        return "";
    L5:
        if (r8.length() <= 0) goto L21;
        String[] r2 = a.b(r8, ':');
        if (r2.length > 1) goto L12;
        return a.a(r8, '*');
    L12:
        if (r2.length == 8) goto L15;
        String[] r9 = a.a(r8, r8.indexOf(58) + 1);
        return a.a("", new String[]{a.a(r9, 0), a.a(a.a(r9, 1), "0123456789ABCDEFabcdef", "*")});
    L15:
        r2[2] = maskLower8Bit(r2[2]);
        int r10 = 3;
    L17:
        if (r10 >= r2.length) goto L20;
        r2[r10] = a.a(r2[r10], '*');
        r10 = r10 + 1;
        goto L17
    L20:
        return a.a(":", r2);
    }

    public static String maskLower8Bit(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        Log.e("Anonymizer", "maskLower8Bit: s is null");
        return "";
    L7:
        if (r5.length() <= 2) goto L9;
        String[] r6 = a.a(r5, r5.length() - 2);
        return a.a("", new String[]{a.a(r6, 0), a.a(a.a(r6, 1), '*')});
    L9:
        return a.a(r5, '*');
    }

    public static String maskMac(String r6) {
        if (r6 != null) goto L5;
    L13:
        return "";
    L5:
        if (r6.length() <= 0) goto L13;
        int r1 = a.a(r6, '-', 2);
        if (r1 < 0) goto L10;
        String[] r7 = a.a(r6, r1);
        return a.a("", new String[]{a.a(r7, 0), a.a(a.a(r7, 1), "0123456789ABCDEFabcdef", "*")});
    L10:
        return a.a(r6, "0123456789ABCDEFabcdef", "*");
    }

    public static String maskName(String r2) {
        if (r2 != null) goto L4;
        return "";
    L4:
        if (r2.length() > 0) goto L7;
        return "";
    L7:
        if (r2.length() > 1) goto L11;
        return "*";
    L11:
        return maskCommonString(r2, 1, 0);
    }

    public static String maskPhone(String r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.length() > 0) goto L7;
        return "";
    L7:
        if (r3.length() > 2) goto L11;
        return a.a(r3, '*');
    L11:
        if (r3.length() < 8) goto L17;
        if (r3.length() >= 11) goto L17;
        return maskCommonString(r3, 2, 2);
    L17:
        return maskCommonString(r3, 3, 4);
    }
}
