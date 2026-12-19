package com.applovin.impl;

import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    private static final int[] a = null;

    static /* synthetic */ class a {
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private b(int r1, int r2, int r3, int r4, int r5) {
            this.a = r1;
            this.c = r2;
            this.b = r3;
            this.d = r4;
            this.e = r5;
        }

        /* synthetic */ b(int r1, int r2, int r3, int r4, int r5, a r6) {
            this(r1, r2, r3, r4, r5);
        }
    }

    static {
        a = new int[]{AdError.CACHE_ERROR_CODE, AdError.SERVER_ERROR_CODE, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    }

    private static int a(xg r2, int r3) {
        int r0 = 0;
    L3:
        int r1 = r0 + r2.a(r3);
        if (r2.f() == false) goto L5;
        r0 = (r1 + 1) << r3;
        goto L3
    L5:
        return r1;
    }

    public static int a(ByteBuffer r2) {
        byte[] r0 = new byte[16];
        int r1 = r2.position();
        r2.get(r0);
        r2.position(r1);
        return a(new xg(r0)).e;
    }

    public static int a(byte[] r4, int r5) {
        int r1 = 7;
        if (r4.length >= 7) goto L6;
        return -1;
    L6:
        int r0 = ((r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r0 != 65535) goto L9;
        r0 = (((r4[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r4[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r4[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L11:
        if (r5 != 44097) goto L14;
        r1 = r1 + 2;
    L14:
        return r0 + r1;
    L9:
        r1 = 4;
        goto L11
    }

    public static d9 a(yg r1, String r2, String r3, w6 r4) {
        r1.g(1);
        if (((r1.w() & 32) >> 5) != 1) goto L5;
        int r5 = 48000;
    L7:
        return new d9.b().c(r2).f("audio/ac4").c(2).n(r5).a(r4).e(r3).a();
    L5:
        r5 = 44100;
        goto L7
    }

    public static b a(xg r10) {
        int r1 = r10.a(16);
        int r0 = r10.a(16);
        if (r0 != 65535) goto L5;
        r0 = r10.a(24);
        int r3 = 7;
    L6:
        int r2 = r0 + r3;
        if (r1 != 44097) goto L9;
        r2 = r2 + 2;
    L9:
        int r7 = r2;
        int r4 = r10.a(2);
        if (r4 != 3) goto L12;
        r4 = r4 + a(r10, 2);
    L12:
        int r5 = r4;
        int r6 = r10.a(10);
        if (r10.f() == false) goto L18;
        if (r10.a(3) <= 0) goto L18;
        r10.d(2);
    L18:
        if (r10.f() == false) goto L20;
        int r9 = 48000;
    L21:
        int r11 = r10.a(4);
        if (r9 == 44100) goto L24;
    L26:
        if (r9 != 48000) goto L48;
        int[] r8 = a;
        if (r11 >= r8.length) goto L48;
        int r12 = r8[r11];
        int r13 = r6 % 5;
        if (r13 != 1) goto L32;
    L43:
        if (r11 == 3) goto L47;
        if (r11 == 8) goto L47;
    L46:
        int r14 = r12;
    L49:
        int r15 = r9;
        return new b(r5, 2, r15, r7, r14, null);
    L47:
        r12 = r12 + 1;
        goto L46
    L32:
        if (r13 == 2) goto L40;
        if (r13 == 3) goto L43;
        if (r13 != 4) goto L46;
        if (r11 == 3) goto L47;
        if (r11 == 8) goto L47;
        if (r11 != 11) goto L46;
    L40:
        if (r11 == 8) goto L47;
        if (r11 != 11) goto L46;
    L48:
        r14 = 0;
        goto L49
    L24:
        if (r11 != 13) goto L26;
        r14 = a[r11];
        goto L49
    L20:
        r9 = 44100;
        goto L21
    L5:
        r3 = 4;
        goto L6
    }

    public static void a(int r2, yg r3) {
        r3.d(7);
        byte[] r4 = r3.c();
        r4[0] = -84;
        r4[1] = 64;
        r4[2] = -1;
        r4[3] = -1;
        r4[4] = (byte) ((r2 >> 16) & 255);
        r4[5] = (byte) ((r2 >> 8) & 255);
        r4[6] = (byte) (r2 & 255);
    }
}
