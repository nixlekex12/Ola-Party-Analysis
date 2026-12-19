package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class vr {
    private static final Pattern c = null;
    private static final Pattern d = null;
    private final yg a;
    private final StringBuilder b;

    static {
        c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
        d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    }

    public vr() {
        this.a = new yg();
        this.b = new StringBuilder();
    }

    private static char a(yg r0, int r1) {
        return (char) r0.c()[r1];
    }

    private static String a(yg r5, StringBuilder r6) {
        boolean r0 = false;
        r6.setLength(0);
        int r1 = r5.d();
        int r2 = r5.e();
    L3:
        if (r1 >= r2) goto L28;
        if (r0 == true) goto L28;
        char r3 = (char) r5.c()[r1];
        if (r3 < 'A') goto L10;
        if (r3 > 'Z') goto L10;
    L27:
        r1 = r1 + 1;
        r6.append(r3);
    L10:
        if (r3 < 'a') goto L14;
        if (r3 <= 'z') goto L27;
    L14:
        if (r3 < '0') goto L18;
        if (r3 <= '9') goto L27;
    L18:
        if (r3 == '#') goto L27;
        if (r3 == '-') goto L27;
        if (r3 == '.') goto L27;
        if (r3 == '_') goto L27;
        r0 = true;
    L28:
        r5.g(r1 - r5.d());
        return r6.toString();
    }

    private void a(wr r7, String r8) {
        if ("".equals(r8) == false) goto L5;
        return;
    L5:
        int r0 = r8.indexOf(91);
        if (r0 == (-1)) goto L11;
        Matcher r4 = c.matcher(r8.substring(r0));
        if (r4.matches() == false) goto L10;
        r7.d((String) a1.a(r4.group(1)));
    L10:
        r8 = r8.substring(0, r0);
    L11:
        String[] r9 = yp.a(r8, "\\.");
        String r1 = r9[0];
        int r5 = r1.indexOf(35);
        if (r5 == (-1)) goto L14;
        r7.c(r1.substring(0, r5));
        r7.b(r1.substring(r5 + 1));
    L16:
        if (r9.length <= 1) goto L19;
        r7.a((String[]) yp.a(r9, 1, r9.length));
        return;
    L19:
        return;
    L14:
        r7.c(r1);
        goto L16
    }

    private static void a(yg r4, wr r5, StringBuilder r6) {
        f(r4);
        String r0 = a(r4, r6);
        if ("".equals(r0) == false) goto L6;
        return;
    L6:
        if (":".equals(b(r4, r6)) == true) goto L8;
        return;
    L8:
        f(r4);
        String r2 = c(r4, r6);
        if (r2 != null) goto L11;
        return;
    L11:
        if ("".equals(r2) == true) goto L80;
        int r1 = r4.d();
        String r7 = b(r4, r6);
        if (";".equals(r7) == true) goto L20;
        if ("}".equals(r7) == false) goto L65;
        r4.f(r1);
        goto L20
    L65:
        return;
    L20:
        if (RemoteMessageConst.Notification.COLOR.equals(r0) == false) goto L23;
        r5.b(q3.a(r2));
        return;
    L23:
        if ("background-color".equals(r0) == false) goto L25;
        r5.a(q3.a(r2));
        return;
    L25:
        boolean r8 = true;
        if ("ruby-position".equals(r0) == false) goto L34;
        if ("over".equals(r2) == false) goto L31;
        r5.d(1);
        return;
    L31:
        if ("under".equals(r2) == false) goto L69;
        r5.d(2);
        return;
    L69:
        return;
    L34:
        if ("text-combine-upright".equals(r0) == false) goto L43;
        if ("all".equals(r2) == false) goto L38;
    L41:
        r5.b(r8);
        return;
    L38:
        if (r2.startsWith("digits") == true) goto L41;
        r8 = false;
        goto L41
    L43:
        if ("text-decoration".equals(r0) == false) goto L48;
        if ("underline".equals(r2) == false) goto L72;
        r5.d(true);
        return;
    L72:
        return;
    L48:
        if ("font-family".equals(r0) == false) goto L51;
        r5.a(r2);
        return;
    L51:
        if ("font-weight".equals(r0) == false) goto L56;
        if ("bold".equals(r2) == false) goto L75;
        r5.a(true);
        return;
    L75:
        return;
    L56:
        if ("font-style".equals(r0) == false) goto L61;
        if ("italic".equals(r2) == false) goto L77;
        r5.c(true);
        return;
    L77:
        return;
    L61:
        if ("font-size".equals(r0) == false) goto L79;
        a(r2, r5);
        return;
    L79:
        return;
    }

    private static void a(String r5, wr r6) {
        Matcher r0 = d.matcher(Ascii.toLowerCase(r5));
        if (r0.matches() == true) goto L6;
        kc.d("WebvttCssParser", "Invalid font-size: '" + r5 + "'.");
        return;
    L6:
        int r7 = 2;
        String r1 = (String) a1.a(r0.group(2));
        r1.hashCode();
        byte r2 = -1;
        switch(r1.hashCode()) {
            case 37: goto L18;
            case 3240: goto L14;
            case 3592: goto L10;
            default: goto L21;
        };
    L21:
        switch(r2) {
            case 0: goto L25;
            case 1: goto L26;
            case 2: goto L24;
            default: goto L23;
        };
    L24:
        r6.c(1);
    L27:
        r6.a(Float.parseFloat((String) a1.a(r0.group(1))));
        return;
    L25:
        r7 = 3;
    L26:
        r6.c(r7);
        goto L27
    L23:
        throw new IllegalStateException();
    L10:
        if (r1.equals("px") == false) goto L21;
        r2 = 2;
        goto L21
    L14:
        if (r1.equals("em") == false) goto L21;
        r2 = 1;
        goto L21
    L18:
        if (r1.equals("%") == false) goto L21;
        r2 = 0;
        goto L21
    }

    private static boolean a(yg r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        byte[] r2 = r7.c();
        int r3 = r0 + 2;
        if (r3 > r1) goto L18;
        int r4 = r0 + 1;
        if (r2[r0] == 47) goto L7;
        return false;
    L7:
        if (r2[r4] != 42) goto L28;
    L8:
        int r5 = r3 + 1;
        if (r5 >= r1) goto L16;
        if (((char) r2[r3]) != '*') goto L15;
        if (((char) r2[r5]) != '/') goto L15;
        r3 = r3 + 2;
        r1 = r3;
    L15:
        r3 = r5;
        goto L8
    L16:
        r7.g(r1 - r7.d());
        return true;
    L28:
        return false;
    L18:
        return false;
    }

    static String b(yg r2, StringBuilder r3) {
        f(r2);
        if (r2.a() != 0) goto L6;
        return null;
    L6:
        String r4 = a(r2, r3);
        if ("".equals(r4) == true) goto L10;
        return r4;
    L10:
        return "" + ((char) r2.w());
    }

    private static boolean b(yg r2) {
        char r0 = a(r2, r2.d());
        if (r0 != '\t') goto L5;
    L14:
        r2.g(1);
        return true;
    L5:
        if (r0 == '\n') goto L14;
        if (r0 == '\f') goto L14;
        if (r0 == '\r') goto L14;
        if (r0 == ' ') goto L14;
        return false;
    }

    private static String c(yg r5, StringBuilder r6) {
        StringBuilder r0 = new StringBuilder();
        boolean r1 = false;
    L3:
        if (r1 == true) goto L16;
        int r2 = r5.d();
        String r3 = b(r5, r6);
        if (r3 == null) goto L6;
        if ("}".equals(r3) == true) goto L14;
        if (";".equals(r3) == true) goto L14;
        r0.append(r3);
    L14:
        r5.f(r2);
        r1 = true;
        goto L3
    L6:
        return null;
    L16:
        return r0.toString();
    }

    private static String d(yg r5) {
        int r0 = r5.d();
        int r1 = r5.e();
    L3:
        boolean r3 = false;
    L4:
        if (r0 >= r1) goto L11;
        if (r3 == true) goto L11;
        int r4 = r0 + 1;
        if (((char) r5.c()[r0]) != ')') goto L9;
        r3 = true;
        r0 = r4;
        goto L4
    L9:
        r0 = r4;
    L11:
        return r5.c((r0 - 1) - r5.d()).trim();
    }

    private static String d(yg r4, StringBuilder r5) {
        f(r4);
        if (r4.a() >= 5) goto L6;
        return null;
    L6:
        if ("::cue".equals(r4.c(5)) == true) goto L8;
        return null;
    L8:
        int r0 = r4.d();
        String r1 = b(r4, r5);
        if (r1 != null) goto L12;
        return null;
    L12:
        if ("{".equals(r1) == false) goto L16;
        r4.f(r0);
        return "";
    L16:
        if ("(".equals(r1) == false) goto L18;
        String r2 = d(r4);
    L20:
        if (")".equals(b(r4, r5)) == true) goto L22;
        return null;
    L22:
        return r2;
    L18:
        r2 = null;
        goto L20
    }

    static void e(yg r1) {
    L3:
        if (TextUtils.isEmpty(r1.l()) == false) goto L3;
    }

    static void f(yg r3) {
    L3:
        boolean r1 = true;
    L5:
        if (r3.a() <= 0) goto L13;
        if (r1 == false) goto L19;
        if (b(r3) == true) goto L3;
        if (a(r3) == true) goto L3;
        r1 = false;
        goto L5
    L19:
        return;
    }

    public List c(yg r7) {
        this.b.setLength(0);
        int r0 = r7.d();
        e(r7);
        this.a.a(r7.c(), r7.d());
        this.a.f(r0);
        ArrayList r8 = new ArrayList();
    L3:
        String r1 = d(this.a, this.b);
        if (r1 == null) goto L24;
        if ("{".equals(b(this.a, this.b)) == false) goto L7;
        wr r2 = new wr();
        a(r2, r1);
        String r3 = null;
        boolean r4 = false;
    L10:
        if (r4 == true) goto L22;
        int r5 = this.a.d();
        String r6 = b(this.a, this.b);
        if (r6 != null) goto L14;
    L17:
        boolean r9 = true;
    L18:
        if (r9 == true) goto L20;
        this.a.f(r5);
        a(this.a, r2, this.b);
    L20:
        r3 = r6;
        r4 = r9;
        goto L10
    L14:
        if ("}".equals(r6) == true) goto L17;
        r9 = false;
        goto L18
    L22:
        if ("}".equals(r3) == false) goto L3;
        r8.add(r2);
        goto L3
    L7:
        return r8;
    L24:
        return r8;
    }
}
