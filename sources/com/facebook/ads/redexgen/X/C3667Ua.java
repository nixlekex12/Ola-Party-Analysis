package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import com.facebook.ads.internal.util.image.thirdparty.JavaBlurProcess;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3667Ua {
    public static String[] A00;
    public static final byte[] A01 = null;
    public static final short[] A02 = null;

    static {
        A00 = new String[]{"hdmHMjdsCvnnIiAm68nbzST5FT4P5mLb", "EH3LUmZxwOvThvXMHcswnn58jDASieiK", "ljU4lnctUqCxo644HWpRzVkau739AG18", "cf0wMMVzQ5eDMzw1G9WbfLTL5VaSUv", "l50byEuqIAJWTFcEqiPP3cq5SFvrKOhf", "BkuhnFfUhQO532vAuKLRONmm63PuLWNO", "lueSUxwI7577CW", "p49ZYnIXKwO4jtZLxoBrhqW2OVcn4ZYc"};
        A02 = new short[]{512, 512, 456, 512, 328, 456, 335, 512, 405, 328, 271, 456, 388, 335, 292, 512, 454, 405, 364, 328, 298, 271, 496, 456, 420, 388, 360, 335, 312, 292, 273, 512, 482, 454, 428, 405, 383, 364, 345, 328, 312, 298, 284, 271, 259, 496, 475, 456, 437, 420, 404, 388, 374, 360, 347, 335, 323, 312, 302, 292, 282, 273, 265, 512, 497, 482, 468, 454, 441, 428, 417, 405, 394, 383, 373, 364, 354, 345, 337, 328, 320, 312, 305, 298, 291, 284, 278, 271, 265, 259, 507, 496, 485, 475, 465, 456, 446, 437, 428, 420, 412, 404, 396, 388, 381, 374, 367, 360, 354, 347, 341, 335, 329, 323, 318, 312, 307, 302, 297, 292, 287, 282, 278, 273, 269, 265, 261, 512, 505, 497, 489, 482, 475, 468, 461, 454, 447, 441, 435, 428, 422, 417, 411, 405, 399, 394, 389, 383, 378, 373, 368, 364, 359, 354, 350, 345, 341, 337, 332, 328, 324, 320, 316, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, 271, 268, 265, 262, 259, 257, 507, 501, 496, 491, 485, 480, 475, 470, 465, 460, 456, 451, 446, 442, 437, 433, 428, 424, 420, 416, 412, 408, 404, 400, 396, 392, 388, 385, 381, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, 335, 332, 329, 326, 323, 320, 318, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, 273, 271, 269, 267, 265, 263, 261, 259};
        A01 = new byte[]{9, 11, 12, 13, 13, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};
    }

    public C3667Ua() {
    }

    public static void A00(int[] r42, int src_i, int y, int minX, int r46, int r47, int r48) {
        int maxY = src_i - 1;
        int i = y - 1;
        int stack_start = (minX * 2) + 1;
        short r30 = A02[minX];
        byte r27 = A01[minX];
        int[] r2 = new int[stack_start];
        long r11 = 0;
        if (r48 != 1) goto L36;
        int r38 = (r47 * y) / r46;
        int r37 = ((r47 + 1) * y) / r46;
    L6:
        if (r38 >= r37) goto L90;
        long sum_out_b = r11;
        long r19 = r11;
        long r17 = r11;
        long r15 = r11;
        long r13 = r11;
        long r9 = r11;
        long r7 = r11;
        long r5 = r11;
        int wm = src_i * r38;
        int r3 = 0;
    L9:
        if (r3 > minX) goto L11;
        r2[r3] = r42[wm];
        r5 = r5 + ((long) (((r42[wm] >>> 16) & 255) * (r3 + 1)));
        r7 = r7 + ((long) (((r42[wm] >>> 8) & 255) * (r3 + 1)));
        r9 = r9 + ((long) ((r42[wm] & 255) * (r3 + 1)));
        r19 = r19 + ((long) ((r42[wm] >>> 16) & 255));
        sum_out_b = sum_out_b + ((long) ((r42[wm] >>> 8) & 255));
        r11 = r11 + ((long) (r42[wm] & 255));
        r3 = r3 + 1;
        goto L9
    L11:
        int r4 = 1;
    L13:
        if (r4 > minX) goto L18;
        if (r4 > maxY) goto L17;
        wm = wm + 1;
    L17:
        r2[r4 + minX] = r42[wm];
        r5 = r5 + ((long) (((r42[wm] >>> 16) & 255) * ((minX + 1) - r4)));
        r7 = r7 + ((long) (((r42[wm] >>> 8) & 255) * ((minX + 1) - r4)));
        r9 = r9 + ((long) ((r42[wm] & 255) * ((minX + 1) - r4)));
        r13 = r13 + ((long) ((r42[wm] >>> 16) & 255));
        r15 = r15 + ((long) ((r42[wm] >>> 8) & 255));
        r17 = r17 + ((long) (r42[wm] & 255));
        r4 = r4 + 1;
        goto L13
    L18:
        int r23 = minX;
        int r36 = minX;
        if (r36 <= maxY) goto L21;
        r36 = maxY;
    L21:
        int r35 = (r38 * src_i) + r36;
        int r34 = r38 * src_i;
        int r33 = 0;
    L23:
        if (r33 >= src_i) goto L34;
        r42[r34] = (int) (((((long) (r42[r34] & (-16777216))) | ((((((long) r30) * r5) >>> r27) & 255) << 16)) | ((((((long) r30) * r7) >>> r27) & 255) << 8)) | (((((long) r30) * r9) >>> r27) & 255));
        r34 = r34 + 1;
        long r6 = r5 - r19;
        long r8 = r7 - sum_out_b;
        long r10 = r9 - r11;
        int r12 = (r23 + stack_start) - minX;
        if (r12 < stack_start) goto L27;
        r12 = r12 - stack_start;
    L27:
        long r110 = r19 - ((long) ((r2[r12] >>> 16) & 255));
        long sum_out_b2 = sum_out_b - ((long) ((r2[r12] >>> 8) & 255));
        long r14 = r11 - ((long) (r2[r12] & 255));
        int stack_i = r36;
        if (stack_i >= maxY) goto L30;
        r35 = r35 + 1;
        r36 = r36 + 1;
    L30:
        r2[r12] = r42[r35];
        long r16 = r13 + ((long) ((r42[r35] >>> 16) & 255));
        long r18 = r15 + ((long) ((r42[r35] >>> 8) & 255));
        long r111 = r17 + ((long) (r42[r35] & 255));
        r5 = r6 + r16;
        r7 = r8 + r18;
        r9 = r10 + r111;
        int r20 = r23 + 1;
        if (r20 < stack_start) goto L33;
        r20 = 0;
    L33:
        int stack_i2 = r2[r20];
        r23 = r20;
        r19 = r110 + ((long) ((stack_i2 >>> 16) & 255));
        int stack_i3 = r2[r20];
        sum_out_b = sum_out_b2 + ((long) ((stack_i3 >>> 8) & 255));
        int stack_i4 = r2[r20];
        r11 = r14 + ((long) (stack_i4 & 255));
        int stack_i5 = r2[r20];
        r13 = r16 - ((long) ((stack_i5 >>> 16) & 255));
        int stack_i6 = r2[r20];
        r15 = r18 - ((long) ((stack_i6 >>> 8) & 255));
        int stack_i7 = r2[r20];
        r17 = r111 - ((long) (stack_i7 & 255));
        r33 = r33 + 1;
        goto L23
    L34:
        r38 = r38 + 1;
        r11 = 0;
        goto L6
    L90:
        return;
    L36:
        if (r48 != 2) goto L72;
        int i2 = (r47 * src_i) / r46;
        int r39 = ((r47 + 1) * src_i) / r46;
    L38:
        int maxX = i2;
        if (maxX >= r39) goto L91;
        long r112 = 0;
        long r22 = 0;
        long r21 = 0;
        long r113 = 0;
        long r114 = 0;
        long r115 = 0;
        long r116 = 0;
        long r24 = 0;
        long r25 = 0;
        int wm2 = i2;
        int r26 = 0;
    L42:
        if (r26 > minX) goto L44;
        r2[r26] = r42[wm2];
        int maxX2 = r26 + 1;
        r25 = r25 + ((long) (((r42[wm2] >>> 16) & 255) * maxX2));
        r24 = r24 + ((long) (((r42[wm2] >>> 8) & 255) * (r26 + 1)));
        r116 = r116 + ((long) ((r42[wm2] & 255) * (r26 + 1)));
        r21 = r21 + ((long) ((r42[wm2] >>> 16) & 255));
        r22 = r22 + ((long) ((r42[wm2] >>> 8) & 255));
        r112 = r112 + ((long) (r42[wm2] & 255));
        r26 = r26 + 1;
        goto L42
    L44:
        int r28 = 1;
    L46:
        if (r28 > minX) goto L51;
        if (r28 > i) goto L50;
        wm2 = wm2 + src_i;
    L50:
        int stack_i8 = r28 + minX;
        r2[stack_i8] = r42[wm2];
        int stack_i9 = minX + 1;
        r25 = r25 + ((long) (((r42[wm2] >>> 16) & 255) * (stack_i9 - r28)));
        int stack_i10 = minX + 1;
        r24 = r24 + ((long) (((r42[wm2] >>> 8) & 255) * (stack_i10 - r28)));
        int stack_i11 = minX + 1;
        r116 = r116 + ((long) ((r42[wm2] & 255) * (stack_i11 - r28)));
        r115 = r115 + ((long) ((r42[wm2] >>> 16) & 255));
        r114 = r114 + ((long) ((r42[wm2] >>> 8) & 255));
        r113 = r113 + ((long) (r42[wm2] & 255));
        r28 = r28 + 1;
        goto L46
    L51:
        int hm = minX;
        int sp = minX;
        if (sp <= i) goto L54;
        sp = i;
    L54:
        int r310 = (sp * src_i) + i2;
        int r311 = i2;
        int sp2 = 0;
    L56:
        if (sp2 >= y) goto L67;
        r42[r311] = (int) (((((long) (r42[r311] & (-16777216))) | ((((((long) r30) * r25) >>> r27) & 255) << 16)) | ((((((long) r30) * r24) >>> r27) & 255) << 8)) | (((((long) r30) * r116) >>> r27) & 255));
        r311 = r311 + src_i;
        long r29 = r25 - r21;
        long r31 = r24 - r22;
        long r117 = r116 - r112;
        int stack_start2 = (hm + stack_start) - minX;
        if (stack_start2 < stack_start) goto L60;
        stack_start2 = stack_start2 - stack_start;
    L60:
        long r210 = r21 - ((long) ((r2[stack_start2] >>> 16) & 255));
        long r211 = r22 - ((long) ((r2[stack_start2] >>> 8) & 255));
        long r118 = r112 - ((long) (r2[stack_start2] & 255));
        if (sp >= i) goto L63;
        r310 = r310 + src_i;
        sp = sp + 1;
    L63:
        r2[stack_start2] = r42[r310];
        long r119 = r115 + ((long) ((r42[r310] >>> 16) & 255));
        long r120 = r114 + ((long) ((r42[r310] >>> 8) & 255));
        long r121 = r113 + ((long) (r42[r310] & 255));
        r25 = r29 + r119;
        r24 = r31 + r120;
        r116 = r117 + r121;
        hm = hm + 1;
        if (hm < stack_start) goto L66;
        hm = 0;
    L66:
        r21 = r210 + ((long) ((r2[hm] >>> 16) & 255));
        r22 = r211 + ((long) ((r2[hm] >>> 8) & 255));
        r112 = r118 + ((long) (r2[hm] & 255));
        r115 = r119 - ((long) ((r2[hm] >>> 16) & 255));
        r114 = r120 - ((long) ((r2[hm] >>> 8) & 255));
        r113 = r121 - ((long) (r2[hm] & 255));
        sp2 = sp2 + 1;
        goto L56
    L67:
        i2 = i2 + 1;
        String[] r32 = A00;
        if (r32[4].charAt(24) == r32[0].charAt(24)) goto L71;
        String[] r40 = A00;
        r40[4] = "dRrOf81uK3m7JlCVGnAp7HBN8Ud450kD";
        r40[0] = "ERfsWS88AUosonNdTmqfcWCTdCaDCKBU";
        goto L38
    L71:
        throw new RuntimeException();
    L91:
        return;
    }

    public static /* synthetic */ void A01(int[] r0, int r1, int r2, int r3, int r4, int r5, int r6) {
        A00(r0, r1, r2, r3, r4, r5, r6);
    }

    public final Bitmap A02(Bitmap r17, float r18) {
        int w = r17.getWidth();
        int h = r17.getHeight();
        int[] r5 = new int[w * h];     // Catch: OutOfMemoryError -> L17
        r17.getPixels(r5, 0, w, 0, 0, w, h);
        int r13 = AbstractC3458Lz.A00;
        ArrayList r3 = new ArrayList(r13);
        ArrayList<JavaBlurProcess.BlurTask> vertical = new ArrayList(r13);
        int r1 = 0;
    L5:
        if (r1 >= r13) goto L23;
        int h2 = h;
        int cores = r1;
        r3.add(new CallableC3457Ly(r5, w, h2, (int) r18, r13, cores, 1));
        h = h2;
        int cores2 = r1;
        vertical.add(new CallableC3457Ly(r5, w, h, (int) r18, r13, cores2, 2));
        r1 = r1 + 1;
        goto L5
    L23:
        AbstractC3458Lz.A01.invokeAll(r3);     // Catch: InterruptedException -> L15
        AbstractC3458Lz.A01.invokeAll(vertical);     // Catch: InterruptedException -> L13
        return Bitmap.createBitmap(r5, w, h, Bitmap.Config.ARGB_8888);
    L11:
        return null;
    L13:
        return null;
    L15:
        return null;
    L17:
        return null;
    }
}
