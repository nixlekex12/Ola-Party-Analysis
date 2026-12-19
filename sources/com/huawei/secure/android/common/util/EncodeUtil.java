package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class EncodeUtil {
    private static final char[] b = null;
    private static final String[] c = null;

    static {
        b = new char[]{',', '.', '-'};
        c = new String[256];
        char r0 = 0;
    L4:
        if (r0 >= 255) goto L21;
        if (r0 < '0') goto L10;
        if (r0 > '9') goto L10;
    L18:
        c[r0] = null;
    L20:
        r0 = (char) (r0 + 1);
    L10:
        if (r0 < 'A') goto L14;
        if (r0 <= 'Z') goto L18;
    L14:
        if (r0 >= 'a') goto L16;
    L19:
        c[r0] = b(r0).intern();
        goto L20
    L16:
        if (r0 <= 'z') goto L18;
    }

    public EncodeUtil() {
    }

    private static Character a(a r7) {
        r7.c();
        Character r0 = r7.d();
        if (r0 != null) goto L7;
        r7.i();
        return null;
    L7:
        if (r0.charValue() == '\\') goto L10;
        r7.i();
        return null;
    L10:
        Character r1 = r7.d();
        if (r1 != null) goto L15;
        r7.i();
        return null;
    L15:
        if (r1.charValue() != 'b') goto L19;
        return '\b';
    L19:
        if (r1.charValue() != 't') goto L24;
        char r8 = '\t';
    L22:
        return Character.valueOf(r8);
    L24:
        if (r1.charValue() != 'n') goto L27;
        r8 = '\n';
        goto L22
    L27:
        if (r1.charValue() != 'v') goto L30;
        r8 = 11;
        goto L22
    L30:
        if (r1.charValue() != 'f') goto L33;
        r8 = '\f';
        goto L22
    L33:
        if (r1.charValue() != 'r') goto L36;
        r8 = '\r';
        goto L22
    L36:
        if (r1.charValue() != '\"') goto L40;
        return '\"';
    L40:
        if (r1.charValue() != '\'') goto L44;
        return '\'';
    L44:
        if (r1.charValue() == '\\') goto L46;
        int r6 = 0;
        if (Character.toLowerCase(r1.charValue()) != 'x') goto L64;
        StringBuilder r2 = new StringBuilder();
    L51:
        if (r6 >= 2) goto L95;
        Character r3 = r7.e();
        if (r3 == null) goto L55;
        r2.append(r3);
        r6 = r6 + 1;
        goto L51
    L55:
        r7.i();
        return null;
    L95:
        int r4 = Integer.parseInt(r2.toString(), 16);     // Catch: NumberFormatException -> L61
        if (Character.isValidCodePoint(r4) == false) goto L94;
        return Character.valueOf((char) r4);
    L94:
        return r1;
    L61:
        r7.i();
        return null;
    L64:
        if (Character.toLowerCase(r1.charValue()) != 'u') goto L80;
        StringBuilder r5 = new StringBuilder();
    L67:
        if (r6 >= 4) goto L99;
        Character r9 = r7.e();
        if (r9 == null) goto L71;
        r5.append(r9);
        r6 = r6 + 1;
        goto L67
    L71:
        r7.i();
        return null;
    L99:
        int r10 = Integer.parseInt(r5.toString(), 16);     // Catch: NumberFormatException -> L77
        if (Character.isValidCodePoint(r10) == false) goto L94;
        return Character.valueOf((char) r10);
    L77:
        r7.i();
        return null;
    L80:
        if (a.c(r1) == false) goto L94;
        StringBuilder r11 = new StringBuilder();
        r11.append(r1);
        Character r12 = r7.d();
        if (a.c(r12) == true) goto L84;
    L83:
        r7.a(r12);
    L97:
        int r13 = Integer.parseInt(r11.toString(), 8);     // Catch: NumberFormatException -> L92
        if (Character.isValidCodePoint(r13) == false) goto L94;
        return Character.valueOf((char) r13);
    L92:
        r7.i();
        return null;
    L84:
        r11.append(r12);
        r12 = r7.d();
        if (a.c(r12) == false) goto L83;
        r11.append(r12);
        goto L97
    L46:
        return '\\';
    }

    private static String a(char r1) {
        if (r1 >= 255) goto L7;
        return c[r1];
    L7:
        return b(r1);
    }

    private static String a(char[] r2, Character r3) {
        if (a(r3.charValue(), r2) == false) goto L7;
        return "" + r3;
    L7:
        if (a(r3.charValue()) == null) goto L9;
        String r4 = Integer.toHexString(r3.charValue());
        if (r3.charValue() >= 256) goto L15;
        return "\\x" + "00".substring(r4.length()) + r4.toUpperCase(Locale.ENGLISH);
    L15:
        return "\\u" + "0000".substring(r4.length()) + r4.toUpperCase(Locale.ENGLISH);
    L9:
        return "" + r3;
    }

    private static String a(char[] r3, String r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L7;
        r0.append(a(r3, Character.valueOf(r4.charAt(r1))));
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.toString();
    }

    private static boolean a(char r4, char[] r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r4 == r5[r2]) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static String b(char r0) {
        return Integer.toHexString(r0);
    }

    public static String decodeForJavaScript(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L17;
        return "";
    L17:
        StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L14
        a r2 = new a(r3);     // Catch: Exception -> L14
    L7:
        if (r2.a() == false) goto L12;
        Character r4 = a(r2);     // Catch: Exception -> L14
        if (r4 != null) goto L10;
        r4 = r2.d();     // Catch: Exception -> L14
    L10:
        r0.append(r4);     // Catch: Exception -> L14
        goto L7
    L12:
        return r0.toString();
    L14:
        e = move-exception;
        Log.e("EncodeUtil", "decode js: " + e.getMessage());
        return "";
    }

    public static String encodeForJavaScript(String r1) {
        return encodeForJavaScript(r1, b);
    }

    public static String encodeForJavaScript(String r2, char[] r3) {
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return "";
    L10:
        return a(r3, r2);
    L7:
        e = move-exception;
        Log.e("EncodeUtil", "encode js: " + e.getMessage());
        return "";
    }
}
