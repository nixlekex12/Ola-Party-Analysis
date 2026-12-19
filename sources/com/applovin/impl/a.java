package com.applovin.impl;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final int[] a = null;
    private static final int[] b = null;

    /* JADX INFO: renamed from: com.applovin.impl.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0115a {
    }

    public static final class b {
        public final int a;
        public final int b;
        public final String c;

        private b(int r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* synthetic */ b(int r1, int r2, String r3, C0115a r4) {
            this(r1, r2, r3);
        }
    }

    static {
        a = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};
        b = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    private static int a(xg r2) {
        int r0 = r2.a(5);
        if (r0 == 31) goto L5;
        return r0;
    L5:
        return r2.a(6) + 32;
    }

    public static b a(xg r7, boolean r8) {
        int r0 = a(r7);
        int r1 = b(r7);
        int r3 = r7.a(4);
        String r4 = "mp4a.40." + r0;
        if (r0 != 5) goto L5;
    L6:
        r1 = b(r7);
        r0 = a(r7);
        if (r0 != 22) goto L9;
        r3 = r7.a(4);
    L9:
        if (r8 == true) goto L11;
    L33:
        int r9 = b[r3];
        C0115a r2 = null;
        if (r9 == (-1)) goto L38;
        return new b(r1, r9, r4, r2);
    L38:
        throw ah.a(null, null);
    L11:
        if (r0 != 6) goto L13;
    L24:
        a(r7, r0, r3);
        switch(r0) {
            case 17: goto L27;
            case 18: goto L33;
            case 19: goto L27;
            case 20: goto L27;
            case 21: goto L27;
            case 22: goto L27;
            case 23: goto L27;
            default: goto L33;
        };
    L27:
        int r10 = r7.a(2);
        if (r10 == 2) goto L32;
        if (r10 != 3) goto L33;
    L32:
        throw ah.a("Unsupported epConfig: " + r10);
    L13:
        if (r0 == 7) goto L24;
        if (r0 == 17) goto L24;
        if (r0 == 1) goto L24;
        if (r0 == 2) goto L24;
        if (r0 == 3) goto L24;
        if (r0 == 4) goto L24;
        switch(r0) {
            case 19: goto L24;
            case 20: goto L24;
            case 21: goto L24;
            case 22: goto L24;
            case 23: goto L24;
            default: goto L23;
        };
    L23:
        throw ah.a("Unsupported audio object type: " + r0);
    L5:
        if (r0 != 29) goto L9;
        goto L6
    }

    public static b a(byte[] r1) {
        return a(new xg(r1), false);
    }

    private static void a(xg r3, int r4, int r5) {
        if (r3.f() == false) goto L6;
        kc.d("AacUtil", "Unexpected frameLengthFlag = 1");
    L6:
        if (r3.f() == false) goto L8;
        r3.d(14);
    L8:
        boolean r0 = r3.f();
        if (r5 == 0) goto L29;
        if (r4 == 6) goto L13;
        if (r4 == 20) goto L13;
    L14:
        if (r0 == true) goto L16;
        return;
    L16:
        if (r4 != 22) goto L19;
        r3.d(16);
    L19:
        if (r4 != 17) goto L21;
    L25:
        r3.d(3);
    L26:
        r3.d(1);
        return;
    L21:
        if (r4 == 19) goto L25;
        if (r4 == 20) goto L25;
        if (r4 != 23) goto L26;
    L13:
        r3.d(3);
        goto L14
    L29:
        throw new UnsupportedOperationException();
    }

    public static byte[] a(int r1, int r2, int r3) {
        return new byte[]{(byte) (((r1 << 3) & 248) | ((r2 >> 1) & 7)), (byte) (((r2 << 7) & TJ.FLAG_FORCESSE3) | ((r3 << 3) & 120))};
    }

    private static int b(xg r2) {
        int r0 = r2.a(4);
        if (r0 != 15) goto L6;
        return r2.a(24);
    L6:
        if (r0 >= 13) goto L10;
        return a[r0];
    L10:
        throw ah.a(null, null);
    }
}
