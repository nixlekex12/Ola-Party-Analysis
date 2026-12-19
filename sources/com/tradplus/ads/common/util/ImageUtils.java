package com.tradplus.ads.common.util;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class ImageUtils {
    public ImageUtils() {
    }

    public static Bitmap applyFastGaussianBlurToBitmap(Bitmap r19, int r20) {
        int r8 = r19.getWidth();
        int r9 = r19.getHeight();
        int[] r10 = new int[r8 * r9];
        r19.getPixels(r10, 0, r8, 0, 0, r8, r9);
        int r0 = r20;
    L4:
        if (r0 < 1) goto L14;
        int r1 = r0;
    L7:
        if (r1 >= (r9 - r0)) goto L13;
        int r2 = r0;
    L10:
        if (r2 >= (r8 - r0)) goto L12;
        int r3 = ((r1 - r0) * r8) + r2;
        int r4 = r10[r3 - r0];
        int r5 = r10[r3 + r0];
        int r6 = r10[r3];
        int r7 = ((r1 + r0) * r8) + r2;
        int r11 = r10[r7 - r0];
        int r12 = r10[r7 + r0];
        int r13 = r10[r7];
        int r14 = (r1 * r8) + r2;
        int r15 = r10[r14 - r0];
        int r16 = r10[r14 + r0];
        int r17 = r9;
        int r18 = (((((((((((r4 & 255) + (r5 & 255)) + (r6 & 255)) + (r11 & 255)) + (r12 & 255)) + (r13 & 255)) + (r15 & 255)) + (r16 & 255)) >> 3) & 255) | (-16777216)) | ((((((((((r4 & 65280) + (r5 & 65280)) + (r6 & 65280)) + (r11 & 65280)) + (r12 & 65280)) + (r13 & 65280)) + (r15 & 65280)) + (r16 & 65280)) >> 3) & 65280);
        r10[r14] = ((((((((((r4 & 16711680) + (r5 & 16711680)) + (r6 & 16711680)) + (r11 & 16711680)) + (r12 & 16711680)) + (r13 & 16711680)) + (r15 & 16711680)) + (r16 & 16711680)) >> 3) & 16711680) | r18;
        r2 = r2 + 1;
        r9 = r17;
        goto L10
    L12:
        r1 = r1 + 1;
        goto L7
    L13:
        r0 = r0 / 2;
        goto L4
    L14:
        r19.setPixels(r10, 0, r8, 0, 0, r8, r9);
        return r19;
    }

    public static void setImageViewAlpha(ImageView r2, int r3) {
        if (PrivacyDataInfo.getInstance().getOSVersion() < 16) goto L5;
        r2.setImageAlpha(r3);
        return;
    L5:
        r2.setAlpha(r3);
    }
}
