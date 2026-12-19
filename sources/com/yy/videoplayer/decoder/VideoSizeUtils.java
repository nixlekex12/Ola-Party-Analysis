package com.yy.videoplayer.decoder;

import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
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
            return "Size{width=" + this.width + ", height=" + this.height + ", x=" + this.x + ", y=" + this.y + '}';
        }
    }

    public VideoSizeUtils() {
    }

    public static Size CalcFitSize(int r11, int r12, int r13, int r14, VideoConstant.ScaleMode r15) {
        n.e(null, "[PlayView]", "CalcFitSize video frame size:" + r11 + "*" + r12 + ", view:" + r13 + "*" + r14 + " mode:" + r15);
        Size r0 = new Size(r11, r12);
        if (VideoConstant.ScaleMode.AspectFit != r15) goto L11;
        if ((r14 * r11) >= (r13 * r12)) goto L8;
    L6:
        int r16 = (int) ((((((double) r14) * 1.0d) / ((double) r12)) * ((double) r11)) + 0.5d);
        r0.width = r16;
        r0.height = r14;
        r0.x = (r13 - r16) / 2;
    L7:
        r0.y = 0;
    L26:
        n.e(null, "[PlayView]", "CalcFitSize after (" + r0.x + "," + r0.y + ", " + r0.width + "," + r0.height + " )");
        return r0;
    L8:
        r0.width = r13;
        int r17 = (int) ((((((double) r13) * 1.0d) / ((double) r11)) * ((double) r12)) + 0.5d);
        r0.height = r17;
        r0.x = 0;
        int r18 = r14 - r17;
    L9:
        r0.y = r18 / 2;
        goto L26
    L11:
        if (VideoConstant.ScaleMode.ClipToBounds != r15) goto L16;
        if ((r14 * r11) >= (r13 * r12)) goto L6;
    L16:
        if (VideoConstant.ScaleMode.Original != r15) goto L24;
        if (r11 > r13) goto L21;
        if (r12 > r14) goto L21;
        r0.width = r11;
        r0.height = r12;
        r0.x = (r13 - r11) / 2;
        r18 = r14 - r12;
    L21:
        if ((r14 * r11) >= (r13 * r12)) goto L8;
    L24:
        if (VideoConstant.ScaleMode.FillParent != r15) goto L26;
        r0.height = r14;
        r0.width = r13;
        r0.x = 0;
        goto L7
    }

    public static Size calcVideoSize(int r2, int r3, int r4, int r5) {
        Size r0 = new Size(0, 0);
        r0.x = r2;
        r0.y = r3;
        r0.width = r4;
        r0.height = r5;
        return r0;
    }
}
