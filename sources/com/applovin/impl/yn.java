package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class yn {
    private static final Pattern d = null;
    private static final eb e = null;
    private static final eb f = null;
    private static final eb g = null;
    private static final eb h = null;
    public final int a;
    public final int b;
    public final int c;

    static {
        d = Pattern.compile("\\s+");
        e = eb.a("auto", "none");
        f = eb.a("dot", "sesame", "circle");
        g = eb.a("filled", "open");
        h = eb.a("after", "before", "outside");
    }

    private yn(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private static yn a(eb r9) {
        String r0 = (String) rb.a(nj.a(h, r9), "outside");
        int r2 = r0.hashCode();
        int r3 = -1;
        int r5 = 2;
        if (r2 == (-1392885889)) goto L16;
        if (r2 == (-1106037339)) goto L13;
        if (r2 == 92734940) goto L10;
    L18:
        byte r1 = -1;
    L19:
        if (r1 == 0) goto L23;
        if (r1 == 1) goto L22;
        int r4 = 1;
    L24:
        nj.c r6 = nj.a(e, r9);
        if (r6.isEmpty() == true) goto L37;
        String r10 = (String) r6.iterator().next();
        int r7 = r10.hashCode();
        if (r7 != 3005871) goto L29;
        r10.equals("auto");
    L36:
        return new yn(r3, 0, r4);
    L29:
        if (r7 != 3387192) goto L36;
        if (r10.equals("none") == false) goto L36;
        r3 = 0;
        goto L36
    L37:
        nj.c r8 = nj.a(g, r9);
        nj.c r11 = nj.a(f, r9);
        if (r8.isEmpty() == true) goto L40;
    L43:
        String r12 = (String) rb.a(r8, "filled");
        int r13 = r12.hashCode();
        if (r13 != (-1274499742)) goto L46;
        r12.equals("filled");
    L52:
        int r14 = 1;
    L53:
        String r15 = (String) rb.a(r11, "circle");
        int r16 = r15.hashCode();
        if (r16 == (-1360216880)) goto L67;
        if (r16 == (-905816648)) goto L64;
        if (r16 == 99657) goto L61;
    L69:
        if (r3 == 0) goto L74;
        if (r3 == 1) goto L72;
        r5 = 1;
        goto L74
    L72:
        r5 = 3;
    L74:
        return new yn(r5, r14, r4);
    L61:
        if (r15.equals("dot") == false) goto L69;
        r3 = 0;
        goto L69
    L64:
        if (r15.equals("sesame") == false) goto L69;
        r3 = 1;
        goto L69
    L67:
        if (r15.equals("circle") == false) goto L69;
        r3 = 2;
        goto L69
    L46:
        if (r13 != 3417674) goto L52;
        if (r12.equals("open") == false) goto L52;
        r14 = 2;
        goto L53
    L40:
        if (r11.isEmpty() == false) goto L43;
        return new yn(-1, 0, r4);
    L22:
        r4 = -2;
        goto L24
    L23:
        r4 = 2;
        goto L24
    L10:
        if (r0.equals("after") == false) goto L18;
        r1 = 0;
        goto L19
    L13:
        if (r0.equals("outside") == false) goto L18;
        r1 = 1;
        goto L19
    L16:
        if (r0.equals("before") == false) goto L18;
        r1 = 2;
        goto L19
    }

    public static yn a(String r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        String r3 = Ascii.toLowerCase(r2.trim());
        if (r3.isEmpty() == false) goto L9;
        return null;
    L9:
        return a(eb.a(TextUtils.split(r3, d)));
    }
}
