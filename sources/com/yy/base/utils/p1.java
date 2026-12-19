package com.yy.base.utils;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 {
    public static boolean a;
    private static HashMap<String, DecimalFormat> b;
    private static HashMap<String, DecimalFormat> c;
    private static androidx.collection.i<NumberFormat> d;
    private static androidx.collection.i<NumberFormat> e;

    class a implements InputFilter {
        a() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence r3, int r4, int r5, Spanned r6, int r7, int r8) {
            com.yy.base.a.l("StringUtils", "source:%s, start:%d, end:%d", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5)});
            int r9 = r4;
        L4:
            if (r9 >= r5) goto L9;
            if (r3.charAt(r9) == '\n') goto L9;
            r9 = r9 + 1;
        L9:
            if (r9 != r5) goto L12;
            return null;
        L12:
            int r0 = r5 - r4;
            if (r0 != 1) goto L16;
            return "";
        L16:
            SpannableStringBuilder r1 = new SpannableStringBuilder(r3, r4, r5);
            int r10 = r9 - r4;
            int r2 = r0 - 1;
        L17:
            if (r2 < r10) goto L22;
            if (r3.charAt(r2) != '\n') goto L21;
            r1.delete(r2, r2 + 1);
        L21:
            r2 = r2 - 1;
            goto L17
        L22:
            return r1;
        }
    }

    static {
        b = new HashMap();
        c = new HashMap();
        d = new androidx.collection.i();
        e = new androidx.collection.i();
    }

    public static int A(String r2) {
        if (E(r2) == false) goto L6;
        return 0;
    L6:
        return r2.codePointCount(0, r2.length());
    }

    public static int B(String r10, String r11, int r12) {
        if (r10 == null) goto L31;
        if (r11 == null) goto L31;
        int r1 = r10.length();
        int r2 = r11.length();
        int r3 = r1 - r2;
        if (r12 < r1) goto L13;
        if (r1 != 0) goto L12;
        if (r12 != 0) goto L12;
        if (r2 != 0) goto L12;
        return 0;
    L12:
        return -1;
    L13:
        if (r12 >= 0) goto L15;
        r12 = 0;
    L15:
        if (r2 != 0) goto L17;
        return r12;
    L17:
        char r4 = Character.toLowerCase(r11.charAt(0));
    L18:
        if (r12 > r3) goto L22;
        if (Character.toLowerCase(r10.charAt(r12)) == r4) goto L22;
        r12 = r12 + 1;
    L22:
        if (r12 > r3) goto L23;
        int r5 = r12 + 1;
        int r6 = 1;
        int r7 = (r5 + r2) - 1;
        int r8 = r5;
    L25:
        if (r8 >= r7) goto L30;
        int r9 = r8 + 1;
        int r13 = r6 + 1;
        if (Character.toLowerCase(r10.charAt(r8)) != Character.toLowerCase(r11.charAt(r6))) goto L28;
        r8 = r9;
        r6 = r13;
        goto L25
    L28:
        r12 = r5;
        goto L18
    L30:
        return r12;
    L23:
        return -1;
    L31:
        return -1;
    }

    public static boolean C(String r4) {
        if (E(r4) == false) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.length()) goto L15;
        char r2 = r4.charAt(r0);
        if (r2 < '0') goto L14;
        if (r2 > '9') goto L14;
        r0 = r0 + 1;
    L14:
        return false;
    L15:
        return true;
    }

    public static boolean D(char r1) {
        if (r1 != 0) goto L4;
    L22:
        return false;
    L4:
        if (r1 == '\t') goto L22;
        if (r1 == '\n') goto L22;
        if (r1 == '\r') goto L22;
        if (r1 < ' ') goto L14;
        if (r1 <= 55295) goto L22;
    L14:
        if (r1 < 57344) goto L18;
        if (r1 <= 65533) goto L22;
    L18:
        if (r1 >= 0) goto L20;
    L21:
        return true;
    L20:
        if (r1 <= 65535) goto L22;
        goto L21
    }

    public static boolean E(String r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.trim().length() == 0) goto L7;
        return false;
    }

    public static boolean F(String r1, int r2) {
        if (G(r1) == true) goto L5;
        return false;
    L5:
        if (r2 < r1.length()) goto L7;
        return false;
    L7:
        return Character.isHighSurrogate(r1.charAt(r2));
    }

    public static boolean G(String r0) {
        return !E(r0);
    }

    public static String H(List<String> r4, String r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        if (r4 != null) goto L7;
    L16:
        return "";
    L7:
        if (r4.isEmpty() == true) goto L16;
        int r0 = r4.size();
        StringBuilder r1 = new StringBuilder();
        if (r0 <= 0) goto L15;
        r1.append(r4.get(0));
        int r2 = 1;
    L12:
        if (r2 >= r0) goto L15;
        r1.append(r5);
        r1.append(r4.get(r2));
        r2 = r2 + 1;
    L15:
        return r1.toString();
    }

    @NonNull
    public static String I(String r0) {
        return h(r0);
    }

    public static boolean J(String r1) {
        return K(r1, false);
    }

    public static boolean K(String r0, boolean r1) {
        if (r0 != null) goto L5;
        return r1;
    L5:
        if ("1".endsWith(r0) == false) goto L7;
        return true;
    L7:
        if ("true".equalsIgnoreCase(r0) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public static double L(String r2) {
        return M(r2, 0.0d);
    }

    public static double M(String r1, double r2) {
        if (r1 != null) goto L4;
        return r2;
    L4:
        if (r1.length() == 0) goto L14;
        return Double.parseDouble(r1);
    L8:
        e = move-exception;
        com.yy.base.a.d("StringUtils", e);
        return r2;
    L14:
        return r2;
    }

    public static int N(String r1) {
        return O(r1, 0);
    }

    public static int O(String r2, int r3) {
        if (r2 != null) goto L4;
    L15:
        return r3;
    L4:
        if (r2.length() == 0) goto L15;
        boolean r0 = r2.startsWith("0x");
        if (r0 == false) goto L17;
        r2 = r2.substring(2);
    L17:
        if (r0 == true) goto L12;
        r3 = Integer.parseInt(r2);     // Catch: Exception -> L13
    L16:
        goto L15
    L12:
        r3 = (int) Long.parseLong(r2, 16);
    L13:
        e = move-exception;
        com.yy.base.a.d("StringUtils", e);
        goto L15
    }

    public static long P(String r2) {
        return Q(r2, 0);
    }

    public static long Q(String r2, long r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        if (r2.length() == 0) goto L20;
        boolean r0 = r2.startsWith("0x");
        if (r0 == false) goto L16;
        r2 = r2.substring(2);
    L16:
        if (r0 == true) goto L11;
        long r4 = Long.parseLong(r2);     // Catch: Exception -> L13
    L12:
        r3 = r4;
        return r3;
    L11:
        r4 = Long.parseLong(r2, 16);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.yy.base.a.d("StringUtils", e);
        return r3;
    L20:
        return r3;
    }

    public static String R(Object... r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        Object r3 = r4[r2];
        if (r3 != null) goto L7;
        String r5 = "";
    L8:
        r0.append(r5);
        r2 = r2 + 1;
        goto L3
    L7:
        r5 = r3.toString();
        goto L8
    L10:
        return r0.toString();
    }

    public static boolean S(String r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.length() == 0) goto L15;
        return Boolean.valueOf(r4).booleanValue();
    L9:
        th = move-exception;
        com.yy.base.a.c("StringUtils", "safeParseLong " + r4, new Object[]{th});
        return false;
    L15:
        return false;
    }

    public static double T(String r5) {
        if (r5 != null) goto L5;
        return 0.0d;
    L5:
        if (r5.length() == 0) goto L15;
        return Double.valueOf(r5).doubleValue();
    L9:
        th = move-exception;
        com.yy.base.a.c("StringUtils", "safeParseDouble " + r5, new Object[]{th});
        return 0.0d;
    L15:
        return 0.0d;
    }

    public static float U(String r4) {
        if (r4 != null) goto L5;
        return 0.0f;
    L5:
        if (r4.length() == 0) goto L15;
        return Float.valueOf(r4).floatValue();
    L9:
        th = move-exception;
        com.yy.base.a.c("StringUtils", "safeParseFloat " + r4, new Object[]{th});
        return 0.0f;
    L15:
        return 0.0f;
    }

    public static int V(String r1) {
        return W(r1, 0);
    }

    public static int W(String r3, int r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        if (r3.length() == 0) goto L14;
        return Integer.valueOf(r3).intValue();
    L8:
        th = move-exception;
        com.yy.base.a.c("StringUtils", "safeParseInt " + r3, new Object[]{th});
        return r4;
    L14:
        return r4;
    }

    public static long X(String r5) {
        if (r5 != null) goto L5;
        return 0;
    L5:
        if (r5.length() == 0) goto L15;
        return Long.valueOf(r5).longValue();
    L9:
        th = move-exception;
        com.yy.base.a.c("StringUtils", "safeParseLong " + r5, new Object[]{th});
        return 0;
    L15:
        return 0;
    }

    public static String[] Y(String r1, String r2) {
        return Z(r1, r2, true);
    }

    public static String[] Z(String r9, String r10, boolean r11) {
        if (E(r9) == false) goto L7;
        return new String[0];
    L7:
        if (r10 == null) goto L45;
        if (r10.length() == 0) goto L45;
        int r2 = r9.length();
        int r3 = r9.indexOf(r10, 0);
        int r4 = 0;
        int r5 = 0;
    L13:
        if (r3 == (-1)) goto L25;
        if (r3 >= r2) goto L25;
        if (r11 == true) goto L19;
        if (r5 != r3) goto L19;
        int r6 = 0;
    L20:
        r4 = r4 + r6;
        if (r3 < 0) goto L23;
        int r7 = r10.length();
    L24:
        r5 = r7 + r3;
        r3 = r9.indexOf(r10, r5);
        goto L13
    L23:
        r7 = 0;
    L19:
        r6 = 1;
    L25:
        if (r11 == true) goto L29;
        if (r5 != r2) goto L29;
        int r8 = 0;
    L30:
        int r12 = r4 + r8;
        String[] r13 = new String[r12];
        int r14 = r9.indexOf(r10, 0);
        int r15 = 0;
        int r16 = 0;
    L31:
        if (r14 == (-1)) goto L40;
        if (r14 >= r2) goto L40;
        if (r11 == true) goto L35;
        if (r15 != r14) goto L35;
    L36:
        if (r14 < 0) goto L38;
        int r17 = r10.length();
    L39:
        r15 = r17 + r14;
        r14 = r9.indexOf(r10, r15);
        goto L31
    L38:
        r17 = 0;
    L35:
        r13[r16] = r9.substring(r15, r14);
        r16 = r16 + 1;
    L40:
        if (r11 == true) goto L42;
        if (r15 != r2) goto L42;
    L43:
        return r13;
    L42:
        r13[r12 - 1] = r9.substring(r15);
    L29:
        r8 = 1;
    L45:
        return new String[]{r9};
    }

    public static final String a(byte[] r2) {
        return new String(r2, "utf-8");
    L4:
        e = move-exception;
        com.yy.base.a.c("StringUtils", "byteToStringUtf8", new Object[]{e});
        return "";
    }

    public static boolean a0(String r0, String r1) {
        if (r0 != null) goto L4;
        if (r1 != null) goto L4;
    L8:
        return true;
    L4:
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        if (r0.toLowerCase().startsWith(r1.toLowerCase()) == true) goto L8;
    L9:
        return false;
    }

    public static String b(String r4) {
        if (r.e(r4) == true) goto L21;
        char[] r5 = r4.toLowerCase().toCharArray();
        int r1 = 0;
        boolean r2 = false;
    L6:
        if (r1 >= r5.length) goto L16;
        if (r2 == true) goto L12;
        if (Character.isLetter(r5[r1]) == false) goto L12;
        r5[r1] = Character.toUpperCase(r5[r1]);
        r2 = true;
    L14:
        r1 = r1 + 1;
    L12:
        if (Character.isWhitespace(r5[r1]) == false) goto L14;
        r2 = false;
        goto L14
    L16:
        return String.valueOf(r5);
    L21:
        return r4;
    }

    public static String b0(String r7, int r8) {
        int r0 = r7.length();
        StringBuffer r1 = new StringBuffer();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L12;
        if (r3 >= (r8 - 1)) goto L12;
        int r5 = r2 + 1;
        String r4 = r7.substring(r2, r5);
        if (r4.getBytes().length != 1) goto L9;
        r3 = r3 + 1;
    L10:
        r1.append(r4);
        r2 = r5;
        goto L3
    L9:
        r3 = r3 + 2;
    L12:
        return r1.toString();
    }

    public static String c(Context r6, String r7) {
        if (r7 == null) goto L21;
        char[] r8 = r7.toCharArray();
        StringBuilder r9 = new StringBuilder();
        int r0 = r8.length;
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L13;
        char r3 = r8[r2];
        if ("%".equals(String.valueOf(r3)) == true) goto L12;
        if (Character.isWhitespace(r3) == true) goto L10;
    L11:
        r9.append(r3);
        goto L12
    L10:
        if (f(String.valueOf(r3)) == true) goto L11;
    L12:
        r2 = r2 + 1;
        goto L4
    L13:
        int r4 = r8.length;
    L14:
        if (r1 >= r4) goto L20;
        if (Character.isWhitespace(r8[r1]) == false) goto L20;
        r1 = r1 + 1;
    L20:
        return r9.toString();
    L21:
        return "";
    }

    public static String c0(Spanned r2) {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return o1.a(r2, 63);
    L6:
        return Html.toHtml(r2);
    }

    public static String d(String r8) {
        if (r8 == null) goto L25;
        char[] r9 = r8.toCharArray();
        StringBuilder r1 = new StringBuilder();
        int r2 = r9.length;
        boolean r3 = false;
        int r4 = 0;
    L5:
        if (r4 >= r2) goto L14;
        char r5 = r9[r4];
        if ("%".equals(String.valueOf(r5)) == true) goto L13;
        if (Character.isWhitespace(r5) == true) goto L11;
    L12:
        r1.append(r5);
        goto L13
    L11:
        if (f(String.valueOf(r5)) == true) goto L12;
    L13:
        r4 = r4 + 1;
        goto L5
    L14:
        int r6 = r9.length;
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L20;
        if (Character.isWhitespace(r9[r7]) == false) goto L21;
        r7 = r7 + 1;
    L21:
        if (r3 == false) goto L24;
        return "";
    L24:
        return r1.toString();
    L20:
        r3 = true;
        goto L21
    L25:
        return "";
    }

    public static String e(Object... r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append(r4[r2].toString());
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static boolean f(CharSequence r1) {
        return Pattern.compile("\\s+").matcher(r1).find();
    }

    public static boolean g(String r0, String r1) {
        if (r0 != null) goto L4;
        if (r1 != null) goto L4;
    L8:
        return true;
    L4:
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        if (r0.toLowerCase().endsWith(r1.toLowerCase()) == true) goto L8;
    L9:
        return false;
    }

    @NonNull
    public static String h(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    public static InputFilter i() {
        return new a();
    }

    public static boolean j(Integer r0, Integer r1) {
        if (r0 == null) goto L7;
        if (r1 != null) goto L6;
        return false;
    L6:
        return r0.equals(r1);
    L7:
        return false;
    }

    public static boolean k(String r1, String r2) {
        return l(r1, r2, false);
    }

    public static boolean l(String r0, String r1, boolean r2) {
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

    public static boolean m(String r0, String r1) {
        if (r0 != null) goto L8;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L8:
        return r0.equals(r1);
    }

    public static boolean n(String r2, String r3) {
        if (r2 == null) goto L9;
        if (r3 == null) goto L9;
        if (r2.length() != r3.length()) goto L9;
        if (r2.equalsIgnoreCase(r3) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static String o(String r1, Object... r2) {
        return String.format(w(), r1, r2);
    L4:
        e = move-exception;
        com.yy.base.a.c("StringUtils", "string format", new Object[]{e});
        return "";
    }

    public static String p(String r2, Object... r3) {
        return String.format(Locale.US, r2, r3);
    L4:
        e = move-exception;
        com.yy.base.a.c("StringUtils", "string format " + r2, new Object[]{e});
        return "";
    }

    public static Spanned q(String r2) {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return com.bytedance.adsdk.ugeno.component.text.a.a(r2, 63);
    L6:
        return Html.fromHtml(r2);
    }

    public static String r(String r2) {
        if (r2 != null) goto L4;
        return r2;
    L4:
        if (r2.length() <= 0) goto L12;
        int r0 = r2.lastIndexOf(46);
        if (r0 > (-1)) goto L8;
        return r2;
    L8:
        if (r0 < (r2.length() - 1)) goto L10;
        return r2;
    L10:
        return r2.substring(r0 + 1);
    L12:
        return r2;
    }

    public static String s(CharSequence r10) {
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return "";
    L6:
        int r0 = r10.length();
        StringBuilder r1 = new StringBuilder();
        int r2 = -1;
        int r4 = 0;
        boolean r5 = false;
    L8:
        if (r4 >= r0) goto L23;
        int r8 = Character.codePointAt(r10, r4);
        if (Character.isDigit(r8) == true) goto L19;
        if (r5 == true) goto L17;
        if (r1.length() <= 0) goto L17;
        if (r8 == 46) goto L19;
    L17:
        if (r1.length() > 0) goto L23;
    L22:
        r4 = r4 + Character.charCount(r8);
    L19:
        r1.append((char) r8);
        r2 = r8;
        if (r8 != 46) goto L22;
        r5 = true;
    L23:
        if (r2 != 46) goto L27;
        return r1.substring(0, r1.length() - 1);
    L27:
        return r1.toString();
    }

    public static String t(long r0, int r2) {
        return u(r0, x(r2));
    }

    public static String u(long r8, NumberFormat r10) {
        double r0 = r8;
        if (r0 < 1.0E9d) goto L11;
        String r9 = r10.format(r0 / 1.0E9d);
        if (e0.e() == false) goto L9;
        return p("%sM", new Object[]{r9});
    L9:
        return p("%sB", new Object[]{r9});
    L11:
        if (r0 < 1000000.0d) goto L19;
        String r11 = r10.format(r0 / 1000000.0d);
        if (e0.e() == false) goto L17;
        return p("%sJT", new Object[]{r11});
    L17:
        return p("%sM", new Object[]{r11});
    L19:
        if (r0 < 1000.0d) goto L27;
        String r12 = r10.format(r0 / 1000.0d);
        if (e0.e() == false) goto L25;
        return p("%sRB", new Object[]{r12});
    L25:
        return p("%sK", new Object[]{r12});
    L27:
        return r10.format(r8);
    }

    public static Spanned v(@StringRes int r2, Object... r3) {
        int r0 = Build.VERSION.SDK_INT;
        String r4 = x0.l(r2, r3);
        if (r0 < 24) goto L6;
        return com.bytedance.adsdk.ugeno.component.text.a.a(r4, 0);
    L6:
        return Html.fromHtml(r4);
    }

    public static Locale w() {
        Locale r0 = Locale.getDefault();
        if (a == true) goto L5;
        return r0;
    L5:
        if (n(r0.getLanguage(), "ar") == true) goto L7;
        return r0;
    L7:
        return Locale.US;
    }

    public static NumberFormat x(int r2) {
        if (com.yy.base.f.o() == true) goto L6;
        NumberFormat r0 = NumberFormat.getNumberInstance(w());
        r0.setMaximumFractionDigits(r2);
        return r0;
    L6:
        NumberFormat r1 = d.g(r2);
        if (r1 != null) goto L10;
        NumberFormat r3 = NumberFormat.getNumberInstance(w());
        r3.setMaximumFractionDigits(r2);
        r3.setGroupingUsed(true);
        r3.setRoundingMode(RoundingMode.HALF_EVEN);
        d.l(r2, r3);
        return r3;
    L10:
        return r1;
    }

    public static NumberFormat y(int r2) {
        if (com.yy.base.f.o() == true) goto L6;
        NumberFormat r0 = NumberFormat.getNumberInstance(Locale.US);
        r0.setMaximumFractionDigits(r2);
        return r0;
    L6:
        NumberFormat r1 = e.g(r2);
        if (r1 != null) goto L10;
        NumberFormat r3 = NumberFormat.getNumberInstance(Locale.US);
        r3.setMaximumFractionDigits(r2);
        r3.setGroupingUsed(true);
        r3.setRoundingMode(RoundingMode.HALF_EVEN);
        e.l(r2, r3);
        return r3;
    L10:
        return r1;
    }

    public static String z(int r4, @PluralsRes int r5) {
        return com.yy.base.b.a().getResources().getQuantityString(r5, r4, new Object[]{Integer.valueOf(r4)});
    L5:
        e = move-exception;
        com.yy.base.a.d("StringUtils", e);
        return "";
    }
}
