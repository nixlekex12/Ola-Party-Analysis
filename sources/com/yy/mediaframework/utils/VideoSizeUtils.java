package com.yy.mediaframework.utils;

import com.yy.mediaframework.Constant;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class VideoSizeUtils {

    public static class Size {
        public int height;
        public int width;
        public int x;
        public int y;

        public Size() {
        }

        public Size(int r1, int r2) {
            this.width = r1;
            this.height = r2;
        }

        public String toString() {
            return "(" + this.x + "," + this.y + "," + this.width + "," + this.height + ")";
        }
    }

    public VideoSizeUtils() {
    }

    public static Size CalcFitSize(int r7, int r8, int r9, int r10) {
        Size r0 = new Size();
        if (r8 <= 0) goto L16;
        if (r7 <= 0) goto L16;
        if (r10 <= 0) goto L16;
        if (r9 <= 0) goto L16;
        if (r9 > r7) goto L12;
        if (r10 > r8) goto L12;
        r0.width = r9;
        r0.height = r10;
    L12:
        if (((((double) r7) * 1.0d) / ((double) r8)) <= ((((double) r9) * 1.0d) / ((double) r10))) goto L14;
        r0.height = r8;
        r0.width = (r8 * r9) / r10;
    L15:
        r0.width &= -16;
        r0.height &= -16;
        goto L16
    L14:
        r0.width = r7;
        r0.height = (r7 * r10) / r9;
    L16:
        return r0;
    }

    public static Size CalcFitSize(int r10, int r11, int r12, int r13, Constant.ScaleMode r14) {
        YMFLog.info(null, "[Util    ]", String.format(Locale.getDefault(), "imageWidth:%d, imageHeight:%d, frameWidth:%d, frameHeight:%d", new Object[]{Integer.valueOf(r10), Integer.valueOf(r11), Integer.valueOf(r12), Integer.valueOf(r13)}) + " scaleMode:" + r14);
        Size r0 = new Size(r10, r11);
        if (Constant.ScaleMode.AspectFit != r14) goto L10;
        if ((r13 * r10) >= (r12 * r11)) goto L8;
    L6:
        int r15 = (int) ((((((double) r13) * 1.0d) / ((double) r11)) * ((double) r10)) + 0.5d);
        r0.width = r15;
        r0.height = r13;
        r0.x = (r12 - r15) / 2;
    L7:
        r0.y = 0;
    L17:
        return r0;
    L8:
        r0.width = r12;
        int r16 = (int) ((((((double) r12) * 1.0d) / ((double) r10)) * ((double) r11)) + 0.5d);
        r0.height = r16;
        r0.x = 0;
        r0.y = (r13 - r16) / 2;
        goto L17
    L10:
        if (Constant.ScaleMode.AspectFill != r14) goto L15;
        if ((r13 * r10) >= (r12 * r11)) goto L6;
    L15:
        if (Constant.ScaleMode.ScacleToFill != r14) goto L17;
        r0.height = r13;
        r0.width = r12;
        r0.x = 0;
        goto L7
    }
}
