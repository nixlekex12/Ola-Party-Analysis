package com.applovin.impl;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class d7 {
    private static final int[] a = null;
    private static final int[] b = null;
    private static final int[] c = null;

    static {
        a = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        b = new int[]{-1, JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        c = new int[]{64, 112, TJ.FLAG_FORCESSE3, 192, 224, 256, 384, 448, 512, 640, 768, 896, Segment.SHARE_MINIMUM, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int a(ByteBuffer r3) {
        int r0 = r3.position();
        byte r1 = r3.get(r0);
        if (r1 != (-2)) goto L5;
        int r2 = (r3.get(r0 + 5) & 1) << 6;
        int r4 = r0 + 4;
    L13:
        int r5 = r3.get(r4) & 252;
    L15:
        return (((r5 >> 2) | r2) + 1) * 32;
    L5:
        if (r1 != (-1)) goto L7;
        r2 = (r3.get(r0 + 4) & 7) << 4;
        int r6 = r0 + 7;
    L11:
        r5 = r3.get(r6) & 60;
        goto L15
    L7:
        if (r1 == 31) goto L9;
        r2 = (r3.get(r0 + 4) & 1) << 6;
        r4 = r0 + 5;
        goto L13
    L9:
        r2 = (r3.get(r0 + 5) & 7) << 4;
        r6 = r0 + 6;
        goto L11
    }

    public static int a(byte[] r7) {
        boolean r0 = false;
        byte r1 = r7[0];
        if (r1 != (-2)) goto L5;
        int r2 = ((r7[4] & 3) << 12) | ((r7[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
        byte r8 = r7[6];
    L13:
        int r9 = (((r8 & 240) >> 4) | r2) + 1;
    L14:
        if (r0 == true) goto L16;
        return r9;
    L16:
        return (r9 * 16) / 14;
    L5:
        if (r1 != (-1)) goto L7;
        int r3 = ((r7[7] & 3) << 12) | ((r7[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
        byte r10 = r7[9];
    L11:
        r9 = (((r10 & 60) >> 2) | r3) + 1;
        r0 = true;
        goto L14
    L7:
        if (r1 == 31) goto L9;
        r2 = ((r7[5] & 3) << 12) | ((r7[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
        r8 = r7[7];
        goto L13
    L9:
        r3 = ((r7[6] & 3) << 12) | ((r7[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4);
        r10 = r7[8];
        goto L11
    }

    public static d9 a(byte[] r6, String r7, String r8, w6 r9) {
        xg r10 = b(r6);
        r10.d(60);
        int r0 = r10.a(6);
        int r1 = a[r0];
        int r2 = r10.a(4);
        int r3 = b[r2];
        int r4 = r10.a(5);
        int[] r5 = c;
        if (r4 < r5.length) goto L5;
        int r11 = -1;
    L6:
        r10.d(10);
        if (r10.a(2) <= 0) goto L9;
        int r12 = 1;
    L10:
        int r13 = r1 + r12;
        return new d9.b().c(r7).f("audio/vnd.dts").b(r11).c(r13).n(r3).a(r9).e(r8).a();
    L9:
        r12 = 0;
        goto L10
    L5:
        r11 = (r5[r4] * 1000) / 2;
        goto L6
    }

    public static boolean a(int r1) {
        if (r1 != 2147385345) goto L5;
    L12:
        return true;
    L5:
        if (r1 == (-25230976)) goto L12;
        if (r1 == 536864768) goto L12;
        if (r1 == (-14745368)) goto L12;
        return false;
    }

    private static xg b(byte[] r5) {
        if (r5[0] == 127) goto L5;
        byte[] r6 = Arrays.copyOf(r5, r5.length);
        if (c(r6) == false) goto L12;
        int r1 = 0;
    L10:
        if (r1 >= (r6.length - 1)) goto L12;
        byte r2 = r6[r1];
        int r3 = r1 + 1;
        r6[r1] = r6[r3];
        r6[r3] = r2;
        r1 = r1 + 2;
    L12:
        xg r4 = new xg(r6);
        if (r6[0] != 31) goto L18;
        xg r0 = new xg(r6);
    L16:
        if (r0.b() < 16) goto L18;
        r0.d(2);
        r4.a(r0.a(14), 14);
    L18:
        r4.a(r6);
        return r4;
    L5:
        return new xg(r5);
    }

    private static boolean c(byte[] r2) {
        byte r3 = r2[0];
        if (r3 != (-2)) goto L5;
    L6:
        return true;
    L5:
        if (r3 == (-1)) goto L6;
        return false;
    }

    public static int d(byte[] r6) {
        byte r0 = r6[0];
        if (r0 != (-2)) goto L5;
        int r1 = (r6[5] & 1) << 6;
        byte r7 = r6[4];
    L13:
        int r8 = r7 & 252;
    L15:
        return (((r8 >> 2) | r1) + 1) * 32;
    L5:
        if (r0 != (-1)) goto L7;
        r1 = (r6[4] & 7) << 4;
        byte r9 = r6[7];
    L11:
        r8 = r9 & 60;
        goto L15
    L7:
        if (r0 == 31) goto L9;
        r1 = (r6[4] & 1) << 6;
        r7 = r6[5];
        goto L13
    L9:
        r1 = (r6[5] & 7) << 4;
        r9 = r6[6];
        goto L11
    }
}
