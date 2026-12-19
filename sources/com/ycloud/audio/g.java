package com.ycloud.audio;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    public static short a(byte[] r1, int r2) {
        int r0 = r1[r2 + 1] << 8;
        return (short) ((r1[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0);
    }

    public static void b(byte[] r5, float r6, byte[] r7, float r8, int r9) {
        if (Float.compare(r6, 0.0f) == 0) goto L5;
    L7:
        int r0 = 0;
    L9:
        if (r0 >= (r9 / 2)) goto L16;
        int r1 = r0 * 2;
        int r2 = ((int) (a(r5, r1) * r6)) + ((int) (a(r7, r1) * r8));
        if (r2 <= 32767) goto L13;
        r2 = 32767;
    L15:
        r7[r1 + 1] = (byte) ((65280 & r2) >> 8);
        r7[r1] = (byte) (r2 & 255);
        r0 = r0 + 1;
        goto L9
    L13:
        if (r2 >= (-32768)) goto L15;
        r2 = -32768;
        goto L15
    L16:
        return;
    L5:
        if (Float.compare(r8, 1.0f) != 0) goto L7;
    }

    public static void c(byte[] r5, byte[] r6, int r7) {
        int r8 = r7 / 2;
        int r0 = 0;
    L3:
        if (r0 >= r8) goto L5;
        short r1 = a(r5, r0 * 2);
        int r2 = r0 * 4;
        r6[r2] = (byte) (r1 & 255);
        int r3 = r2 + 1;
        r6[r3] = (byte) ((r1 & 65280) >> 8);
        r6[r2 + 2] = r6[r2];
        r6[r2 + 3] = r6[r3];
        r0 = r0 + 1;
        goto L3
    }

    public static void d(byte[] r3, int r4, int r5, float r6) {
        if (Float.compare(r6, 1.0f) == 0) goto L11;
    L4:
        if (r4 >= r5) goto L16;
        int r0 = (int) (a(r3, r4) * r6);
        if (r0 <= 32767) goto L8;
        r0 = 32767;
    L10:
        r3[r4 + 1] = (byte) ((65280 & r0) >> 8);
        r3[r4] = (byte) (r0 & 255);
        r4 = r4 + 2;
        goto L4
    L8:
        if (r0 >= (-32768)) goto L10;
        r0 = -32768;
        goto L10
    L16:
        return;
    }
}
