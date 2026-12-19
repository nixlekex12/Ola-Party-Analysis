package com.applovin.impl;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class wk {
    public final String a;
    public final int b;
    public final Integer c;
    public final float d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;

        private a(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        public static a a(String r14) {
            String[] r15 = TextUtils.split(r14.substring(7), ",");
            int r3 = 0;
            int r5 = -1;
            int r6 = -1;
            int r7 = -1;
            int r8 = -1;
            int r9 = -1;
            int r10 = -1;
            int r11 = -1;
            int r12 = -1;
        L4:
            if (r3 >= r15.length) goto L51;
            String r4 = Ascii.toLowerCase(r15[r3].trim());
            r4.hashCode();
            switch(r4.hashCode()) {
                case -1178781136: goto L37;
                case -1026963764: goto L33;
                case -192095652: goto L29;
                case -70925746: goto L25;
                case 3029637: goto L21;
                case 3373707: goto L17;
                case 366554320: goto L13;
                case 1767875043: goto L9;
                default: goto L7;
            };
        L7:
            byte r13 = -1;
        L40:
            switch(r13) {
                case 0: goto L49;
                case 1: goto L48;
                case 2: goto L47;
                case 3: goto L46;
                case 4: goto L45;
                case 5: goto L44;
                case 6: goto L43;
                case 7: goto L42;
                default: goto L50;
            };
        L42:
            r6 = r3;
            goto L50
        L43:
            r8 = r3;
            goto L50
        L44:
            r5 = r3;
            goto L50
        L45:
            r9 = r3;
            goto L50
        L46:
            r7 = r3;
            goto L50
        L47:
            r12 = r3;
            goto L50
        L48:
            r11 = r3;
            goto L50
        L49:
            r10 = r3;
        L50:
            r3 = r3 + 1;
            goto L4
        L9:
            if (r4.equals("alignment") == false) goto L7;
            r13 = 7;
            goto L40
        L13:
            if (r4.equals("fontsize") == false) goto L7;
            r13 = 6;
            goto L40
        L17:
            if (r4.equals("name") == false) goto L7;
            r13 = 5;
            goto L40
        L21:
            if (r4.equals("bold") == false) goto L7;
            r13 = 4;
            goto L40
        L25:
            if (r4.equals("primarycolour") == false) goto L7;
            r13 = 3;
            goto L40
        L29:
            if (r4.equals("strikeout") == false) goto L7;
            r13 = 2;
            goto L40
        L33:
            if (r4.equals("underline") == false) goto L7;
            r13 = 1;
            goto L40
        L37:
            if (r4.equals("italic") == false) goto L7;
            r13 = 0;
            goto L40
        L51:
            if (r5 != (-1)) goto L65;
            return null;
        L65:
            return new a(r5, r6, r7, r8, r9, r10, r11, r12, r15.length);
        }
    }

    static final class b {
        private static final Pattern c = null;
        private static final Pattern d = null;
        private static final Pattern e = null;
        private static final Pattern f = null;
        public final int a;
        public final PointF b;

        static {
            c = Pattern.compile("\\{([^}]*)\\}");
            d = Pattern.compile(yp.a("\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
            e = Pattern.compile(yp.a("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
            f = Pattern.compile("\\\\an(\\d+)");
        }

        private b(int r1, PointF r2) {
            this.a = r1;
            this.b = r2;
        }

        private static int a(String r1) {
            Matcher r2 = f.matcher(r1);
            if (r2.find() == true) goto L7;
            return -1;
        L7:
            return wk.a((String) a1.a(r2.group(1)));
        }

        public static b b(String r5) {
            Matcher r6 = c.matcher(r5);
            PointF r1 = null;
            int r2 = -1;
        L4:
            if (r6.find() == false) goto L14;
            String r3 = (String) a1.a(r6.group(1));
            PointF r4 = c(r3);     // Catch: RuntimeException -> L15
            if (r4 == null) goto L18;
            r1 = r4;
        L18:
            int r7 = a(r3);     // Catch: RuntimeException -> L12
            if (r7 == (-1)) goto L4;
            r2 = r7;
            goto L4
        L14:
            return new b(r2, r1);
        }

        private static PointF c(String r6) {
            Matcher r0 = d.matcher(r6);
            Matcher r1 = e.matcher(r6);
            boolean r2 = r0.find();
            boolean r3 = r1.find();
            if (r2 == false) goto L7;
            if (r3 == false) goto L6;
            kc.c("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + r6 + "'");
        L6:
            String r7 = r0.group(1);
            String r4 = r0.group(2);
        L10:
            return new PointF(Float.parseFloat(((String) a1.a(r7)).trim()), Float.parseFloat(((String) a1.a(r4)).trim()));
        L7:
            if (r3 == false) goto L11;
            r7 = r1.group(1);
            r4 = r1.group(2);
            goto L10
        L11:
            return null;
        }

        public static String d(String r1) {
            return c.matcher(r1).replaceAll("");
        }
    }

    private wk(String r1, int r2, Integer r3, float r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
    }

    static /* synthetic */ int a(String r0) {
        return b(r0);
    }

    public static wk a(String r14, a r15) {
        a1.a(r14.startsWith("Style:"));
        String[] r0 = TextUtils.split(r14.substring(6), ",");
        int r1 = r0.length;
        int r2 = r15.i;
        if (r1 == r2) goto L47;
        kc.d("SsaStyle", yp.a("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[]{Integer.valueOf(r2), Integer.valueOf(r0.length), r14}));
        return null;
    L47:
        String r3 = r0[r15.a].trim();     // Catch: RuntimeException -> L44
        int r7 = r15.b;     // Catch: RuntimeException -> L44
        if (r7 == (-1)) goto L9;
        int r8 = b(r0[r7].trim());     // Catch: RuntimeException -> L44
    L10:
        int r9 = r15.c;     // Catch: RuntimeException -> L44
        if (r9 == (-1)) goto L13;
        Integer r10 = d(r0[r9].trim());     // Catch: RuntimeException -> L44
    L14:
        int r11 = r15.d;     // Catch: RuntimeException -> L44
        if (r11 == (-1)) goto L17;
        float r12 = e(r0[r11].trim());     // Catch: RuntimeException -> L44
    L18:
        int r13 = r15.e;     // Catch: RuntimeException -> L44
        if (r13 != (-1)) goto L21;
    L23:
        boolean r16 = false;
    L24:
        int r17 = r15.f;     // Catch: RuntimeException -> L44
        if (r17 != (-1)) goto L27;
    L29:
        boolean r18 = false;
    L30:
        int r19 = r15.g;     // Catch: RuntimeException -> L44
        if (r19 != (-1)) goto L33;
    L35:
        boolean r110 = false;
    L36:
        int r111 = r15.h;     // Catch: RuntimeException -> L44
        if (r111 != (-1)) goto L39;
    L41:
        boolean r112 = false;
    L42:
        return new wk(r3, r8, r10, r12, r16, r18, r110, r112);
    L39:
        if (c(r0[r111].trim()) == false) goto L41;
        r112 = true;
        goto L42
    L33:
        if (c(r0[r19].trim()) == false) goto L35;
        r110 = true;
        goto L36
    L27:
        if (c(r0[r17].trim()) == false) goto L29;
        r18 = true;
        goto L30
    L21:
        if (c(r0[r13].trim()) == false) goto L23;
        r16 = true;
        goto L24
    L17:
        r12 = -3.4028235E38f;
        goto L18
    L13:
        r10 = null;
        goto L14
    L9:
        r8 = -1;
    L44:
        e = move-exception;
        kc.c("SsaStyle", "Skipping malformed 'Style:' line: '" + r14 + "'", e);
        return null;
    }

    private static boolean a(int r0) {
        switch(r0) {
            case 1: goto L5;
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        return true;
    }

    private static int b(String r2) {
        int r0 = Integer.parseInt(r2.trim());     // Catch: NumberFormatException -> L7
        if (a(r0) == false) goto L5;
        return r0;
    L5:
        kc.d("SsaStyle", "Ignoring unknown alignment: " + r2);
        return -1;
    }

    private static boolean c(String r4) {
        int r5 = Integer.parseInt(r4);     // Catch: NumberFormatException -> L10
        if (r5 != 1) goto L7;
    L8:
        return true;
    L7:
        if (r5 == (-1)) goto L8;
        return false;
    L10:
        e = move-exception;
        kc.c("SsaStyle", "Failed to parse boolean value: '" + r4 + "'", e);
        return false;
    }

    public static Integer d(String r8) {
    L13:
        e = move-exception;
        kc.c("SsaStyle", "Failed to parse color expression: '" + r8 + "'", e);
        return null;
    L3:
        if (r8.startsWith("&H") == false) goto L5;
        long r2 = Long.parseLong(r8.substring(2), 16);     // Catch: IllegalArgumentException -> L13
    L7:
        if (r2 > 4294967295L) goto L9;
        boolean r0 = true;
    L10:
        a1.a(r0);     // Catch: IllegalArgumentException -> L13
        int r9 = pb.a(((r2 >> 24) & 255) ^ 255);
        int r1 = pb.a((r2 >> 16) & 255);
        return Integer.valueOf(Color.argb(r9, pb.a(r2 & 255), pb.a((r2 >> 8) & 255), r1));
    L9:
        r0 = false;
        goto L10
    L5:
        r2 = Long.parseLong(r8);     // Catch: IllegalArgumentException -> L13
        goto L7
    }

    private static float e(String r3) {
        return Float.parseFloat(r3);
    L4:
        e = move-exception;
        kc.c("SsaStyle", "Failed to parse font size: '" + r3 + "'", e);
        return -3.4028235E38f;
    }
}
