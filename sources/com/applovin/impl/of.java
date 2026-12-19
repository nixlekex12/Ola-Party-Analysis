package com.applovin.impl;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes.dex */
public abstract class of {
    private static final String[] a = null;
    private static final int[] b = null;
    private static final int[] c = null;
    private static final int[] d = null;
    private static final int[] e = null;
    private static final int[] f = null;
    private static final int[] g = null;

    public static final class a {
        public int a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a() {
        }

        public boolean a(int r9) {
            if (of.a(r9) == true) goto L5;
            return false;
        L5:
            int r0 = (r9 >>> 19) & 3;
            if (r0 != 1) goto L8;
            return false;
        L8:
            int r4 = (r9 >>> 17) & 3;
            if (r4 != 0) goto L11;
            return false;
        L11:
            int r5 = (r9 >>> 12) & 15;
            if (r5 == 0) goto L46;
            if (r5 == 15) goto L46;
            int r6 = (r9 >>> 10) & 3;
            if (r6 != 3) goto L18;
            return false;
        L18:
            this.a = r0;
            this.b = of.a()[3 - r4];
            int r1 = of.b()[r6];
            this.d = r1;
            int r7 = 2;
            if (r0 != 2) goto L22;
            int r2 = r1 / 2;
        L21:
            this.d = r2;
        L24:
            int r3 = (r9 >>> 9) & 1;
            this.g = of.a(r0, r4);
            if (r4 != 3) goto L31;
            if (r0 != 3) goto L28;
            int r8 = of.c()[r5 - 1];
        L29:
            this.f = r8;
            int r10 = (((r8 * 12) / this.d) + r3) * 4;
        L30:
            this.c = r10;
        L42:
            if (((r9 >> 6) & 3) != 3) goto L44;
            r7 = 1;
        L44:
            this.e = r7;
            return true;
        L28:
            r8 = of.d()[r5 - 1];
            goto L29
        L31:
            int r11 = 144;
            if (r0 != 3) goto L37;
            if (r4 != 2) goto L35;
            int r12 = of.e()[r5 - 1];
        L36:
            this.f = r12;
            r10 = ((r12 * 144) / this.d) + r3;
            goto L30
        L35:
            r12 = of.f()[r5 - 1];
            goto L36
        L37:
            int r13 = of.g()[r5 - 1];
            this.f = r13;
            if (r4 != 1) goto L40;
            r11 = 72;
        L40:
            this.c = ((r11 * r13) / this.d) + r3;
            goto L42
        L22:
            if (r0 != 0) goto L24;
            r2 = r1 / 4;
        L46:
            return false;
        }
    }

    static {
        a = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        b = new int[]{44100, 48000, 32000};
        c = new int[]{32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
        d = new int[]{32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
        e = new int[]{32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
        f = new int[]{32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
        g = new int[]{JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    }

    static /* synthetic */ int a(int r0, int r1) {
        return b(r0, r1);
    }

    static /* synthetic */ boolean a(int r0) {
        return c(r0);
    }

    static /* synthetic */ String[] a() {
        return a;
    }

    public static int b(int r7) {
        if (c(r7) == true) goto L5;
        return -1;
    L5:
        int r0 = (r7 >>> 19) & 3;
        if (r0 != 1) goto L8;
        return -1;
    L8:
        int r4 = (r7 >>> 17) & 3;
        if (r4 != 0) goto L11;
        return -1;
    L11:
        int r5 = (r7 >>> 12) & 15;
        if (r5 == 0) goto L43;
        if (r5 == 15) goto L43;
        int r6 = (r7 >>> 10) & 3;
        if (r6 != 3) goto L18;
        return -1;
    L18:
        int r1 = b[r6];
        if (r0 != 2) goto L21;
        r1 = r1 / 2;
    L23:
        int r8 = (r7 >>> 9) & 1;
        if (r4 != 3) goto L30;
        if (r0 != 3) goto L27;
        int r2 = c[r5 - 1];
    L29:
        return (((r2 * 12) / r1) + r8) * 4;
    L27:
        r2 = d[r5 - 1];
        goto L29
    L30:
        if (r0 != 3) goto L34;
        if (r4 != 2) goto L33;
        int r9 = e[r5 - 1];
    L35:
        int r10 = 144;
        if (r0 == 3) goto L38;
        if (r4 != 1) goto L42;
        r10 = 72;
    L42:
        return ((r10 * r9) / r1) + r8;
    L38:
        return ((r9 * 144) / r1) + r8;
    L33:
        r9 = f[r5 - 1];
        goto L35
    L34:
        r9 = g[r5 - 1];
        goto L35
    L21:
        if (r0 != 0) goto L23;
        r1 = r1 / 4;
    L43:
        return -1;
    }

    private static int b(int r3, int r4) {
        if (r4 != 1) goto L5;
        if (r3 == 3) goto L16;
        return 576;
    L16:
        return 1152;
    L5:
        if (r4 == 2) goto L11;
        if (r4 != 3) goto L10;
        return 384;
    L10:
        throw new IllegalArgumentException();
    L11:
        return 1152;
    }

    static /* synthetic */ int[] b() {
        return b;
    }

    private static boolean c(int r1) {
        if ((r1 & (-2097152)) != (-2097152)) goto L5;
        return true;
    L5:
        return false;
    }

    static /* synthetic */ int[] c() {
        return c;
    }

    public static int d(int r6) {
        if (c(r6) == true) goto L5;
        return -1;
    L5:
        int r0 = (r6 >>> 19) & 3;
        if (r0 != 1) goto L8;
        return -1;
    L8:
        int r3 = (r6 >>> 17) & 3;
        if (r3 != 0) goto L11;
        return -1;
    L11:
        int r4 = (r6 >>> 12) & 15;
        int r7 = (r6 >>> 10) & 3;
        if (r4 == 0) goto L18;
        if (r4 == 15) goto L18;
        if (r7 == 3) goto L18;
        return b(r0, r3);
    L18:
        return -1;
    }

    static /* synthetic */ int[] d() {
        return d;
    }

    static /* synthetic */ int[] e() {
        return e;
    }

    static /* synthetic */ int[] f() {
        return f;
    }

    static /* synthetic */ int[] g() {
        return g;
    }
}
