package com.yy.appbase.util;

import android.text.InputFilter;
import android.text.Spanned;
import com.yy.base.utils.p1;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static /* synthetic */ CharSequence a(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return d(r0, r1, r2, r3, r4, r5);
    }

    public static InputFilter[] b() {
        return new InputFilter[]{new b()};
    }

    public static boolean c() {
        Locale r0 = Locale.getDefault();
        if (r0 != null) goto L7;
        return false;
    L7:
        return "ar".equalsIgnoreCase(r0.getLanguage());
    }

    private static /* synthetic */ CharSequence d(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
    L2:
        if (r1 >= r2) goto L7;
        if ("0123456789٠۰١٢٣٤۴٥۵٦۶٧٨٩".contains(r0.charAt(r1) + "") == false) goto L5;
        r1 = r1 + 1;
        goto L2
    L5:
        return "";
    L7:
        return null;
    }

    private static String e(String r5) {
        if (p1.E(r5) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
    L8:
        if (r2 >= r5.length()) goto L79;
        char r3 = r5.charAt(r2);
        if (r3 != 1632) goto L12;
    L76:
        r0.append(0);
    L77:
        r2 = r2 + 1;
        goto L8
    L12:
        if (r3 == 1776) goto L76;
        if (r3 == '0') goto L76;
        if (r3 != 1633) goto L19;
    L74:
        int r4 = 1;
    L75:
        r0.append(r4);
        goto L77
    L19:
        if (r3 == '1') goto L74;
        if (r3 != 1634) goto L24;
    L73:
        r4 = 2;
        goto L75
    L24:
        if (r3 == '2') goto L73;
        if (r3 != 1635) goto L29;
    L72:
        r4 = 3;
        goto L75
    L29:
        if (r3 == '3') goto L72;
        if (r3 != 1636) goto L34;
    L71:
        r4 = 4;
        goto L75
    L34:
        if (r3 == 1780) goto L71;
        if (r3 == '4') goto L71;
        if (r3 != 1637) goto L41;
    L70:
        r4 = 5;
        goto L75
    L41:
        if (r3 == 1781) goto L70;
        if (r3 == '5') goto L70;
        if (r3 != 1638) goto L48;
    L69:
        r4 = 6;
        goto L75
    L48:
        if (r3 == 1782) goto L69;
        if (r3 == '6') goto L69;
        if (r3 != 1639) goto L55;
    L68:
        r4 = 7;
        goto L75
    L55:
        if (r3 == '7') goto L68;
        if (r3 != 1640) goto L60;
    L67:
        r4 = 8;
        goto L75
    L60:
        if (r3 == '8') goto L67;
        if (r3 != 1641) goto L65;
    L66:
        r4 = 9;
        goto L75
    L65:
        if (r3 != '9') goto L77;
    L79:
        return r0.toString();
    }

    public static String f(String r1) {
        if (c() == true) goto L5;
        return r1;
    L5:
        return e(r1);
    }

    private static String g(String r4) {
        if (p1.E(r4) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L8:
        if (r1 >= r4.length()) goto L42;
        char r2 = r4.charAt(r1);
        if (r2 != '0') goto L14;
        char r3 = 1776;
    L12:
        r0.append(r3);
    L40:
        r1 = r1 + 1;
        goto L8
    L14:
        if (r2 != '1') goto L17;
        r3 = 1633;
        goto L12
    L17:
        if (r2 != '2') goto L20;
        r3 = 1634;
        goto L12
    L20:
        if (r2 != '3') goto L23;
        r3 = 1635;
        goto L12
    L23:
        if (r2 != '4') goto L26;
        r3 = 1636;
        goto L12
    L26:
        if (r2 != '5') goto L29;
        r3 = 1637;
        goto L12
    L29:
        if (r2 != '6') goto L32;
        r3 = 1638;
        goto L12
    L32:
        if (r2 != '7') goto L35;
        r3 = 1639;
        goto L12
    L35:
        if (r2 != '8') goto L38;
        r3 = 1640;
        goto L12
    L38:
        if (r2 != '9') goto L40;
        r3 = 1641;
        goto L12
    L42:
        return r0.toString();
    }

    public static String h(String r1) {
        if (c() == true) goto L5;
        return r1;
    L5:
        return g(r1);
    }
}
