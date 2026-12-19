package com.bytedance.adsdk.lottie.sUS;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static float icD(float r4) {
        if (r4 > 0.04045f) goto L7;
        return r4 / 12.92f;
    L7:
        return (float) Math.pow((r4 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float pvs(float r4) {
        if (r4 > 0.0031308f) goto L7;
        return r4 * 12.92f;
    L7:
        return (float) ((Math.pow(r4, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int pvs(float r7, int r8, int r9) {
        if (r8 != r9) goto L4;
        return r8;
    L4:
        float r0 = ((r8 >> 24) & 255) / 255.0f;
        float r2 = icD(((r8 >> 16) & 255) / 255.0f);
        float r3 = icD(((r8 >> 8) & 255) / 255.0f);
        float r10 = icD((r8 & 255) / 255.0f);
        float r5 = icD(((r9 >> 16) & 255) / 255.0f);
        float r1 = r0 + (((((r9 >> 24) & 255) / 255.0f) - r0) * r7);
        float r4 = r3 + ((icD(((r9 >> 8) & 255) / 255.0f) - r3) * r7);
        float r11 = r10 + (r7 * (icD((r9 & 255) / 255.0f) - r10));
        float r12 = pvs(r2 + ((r5 - r2) * r7)) * 255.0f;
        float r13 = pvs(r4) * 255.0f;
        float r14 = pvs(r11) * 255.0f;
        return (((Math.round(r12) << 16) | (Math.round(r1 * 255.0f) << 24)) | (Math.round(r13) << 8)) | Math.round(r14);
    }
}
