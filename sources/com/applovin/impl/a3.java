package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class a3 {
    private static int a(yg r3) {
        int r0 = 0;
    L4:
        if (r3.a() == 0) goto L5;
        int r1 = r3.w();
        r0 = r0 + r1;
        if (r1 == 255) goto L4;
        return r0;
    L5:
        return -1;
    }

    public static void a(long r10, yg r12, ro[] r13) {
    L2:
        boolean r1 = true;
        if (r12.a() <= 1) goto L38;
        int r0 = a(r12);
        int r2 = a(r12);
        int r3 = r12.d() + r2;
        if (r2 != (-1)) goto L7;
    L36:
        kc.d("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
        r3 = r12.e();
    L37:
        r12.f(r3);
        goto L2
    L7:
        if (r2 > r12.a()) goto L36;
        if (r0 != 4) goto L37;
        if (r2 < 8) goto L37;
        int r4 = r12.w();
        int r5 = r12.C();
        if (r5 != 49) goto L16;
        int r6 = r12.j();
    L17:
        int r7 = r12.w();
        if (r5 != 47) goto L21;
        r12.g(1);
    L21:
        if (r4 != 181) goto L27;
        if (r5 == 49) goto L25;
        if (r5 != 47) goto L27;
    L25:
        if (r7 != 3) goto L27;
        boolean r8 = true;
    L28:
        if (r5 == 49) goto L30;
    L34:
        if (r8 == false) goto L37;
        b(r10, r12, r13);
        goto L37
    L30:
        if (r6 == 1195456820) goto L33;
        r1 = false;
    L33:
        r8 = r8 & r1;
    L27:
        r8 = false;
        goto L28
    L16:
        r6 = 0;
        goto L17
    }

    public static void b(long r11, yg r13, ro[] r14) {
        int r0 = r13.w();
        if ((r0 & 64) == 0) goto L10;
        r13.g(1);
        int r1 = (r0 & 31) * 3;
        int r2 = r13.d();
        int r9 = r14.length;
        int r10 = 0;
    L5:
        if (r10 >= r9) goto L14;
        ro r3 = r14[r10];
        r13.f(r2);
        r3.a(r13, r1);
        if (r11 == (-9223372036854775807L)) goto L9;
        r3.a(r11, 1, r1, 0, null);
    L9:
        r10 = r10 + 1;
        goto L5
    L14:
        return;
    }
}
