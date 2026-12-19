package com.yy.mediaframework.gpuimage.util;

/* JADX INFO: loaded from: classes8.dex */
public class VideoSizeUtil {

    public static final enum ScaleMode extends Enum<ScaleMode> {
        private static final /* synthetic */ ScaleMode[] $VALUES = null;
        public static final ScaleMode ASPECTFIT = null;
        public static final ScaleMode CLIP_TO_BOUNDS = null;
        public static final ScaleMode FULL_FILL = null;

        static {
            ScaleMode r0 = new ScaleMode("CLIP_TO_BOUNDS", 0);
            CLIP_TO_BOUNDS = r0;
            ScaleMode r1 = new ScaleMode("ASPECTFIT", 1);
            ASPECTFIT = r1;
            ScaleMode r3 = new ScaleMode("FULL_FILL", 2);
            FULL_FILL = r3;
            $VALUES = new ScaleMode[]{r0, r1, r3};
        }

        private ScaleMode(String r1, int r2) {
            super(r1, r2);
        }

        public static ScaleMode valueOf(String r1) {
            return (ScaleMode) Enum.valueOf(ScaleMode.class, r1);
        }

        public static ScaleMode[] values() {
            return (ScaleMode[]) $VALUES.clone();
        }
    }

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
    }

    public VideoSizeUtil() {
    }

    public static Size CalcFitSize(int r9, int r10, int r11, int r12, ScaleMode r13) {
        Size r0 = new Size(r9, r10);
        if (ScaleMode.ASPECTFIT != r13) goto L10;
        if ((r12 * r9) >= (r11 * r10)) goto L8;
    L6:
        int r14 = (int) ((((((double) r12) * 1.0d) / ((double) r10)) * ((double) r9)) + 0.5d);
        r0.width = r14;
        r0.height = r12;
        r0.x = (r11 - r14) / 2;
    L7:
        r0.y = 0;
    L17:
        return r0;
    L8:
        r0.width = r11;
        int r15 = (int) ((((((double) r11) * 1.0d) / ((double) r9)) * ((double) r10)) + 0.5d);
        r0.height = r15;
        r0.x = 0;
        r0.y = (r12 - r15) / 2;
        goto L17
    L10:
        if (ScaleMode.CLIP_TO_BOUNDS != r13) goto L15;
        if ((r12 * r9) >= (r11 * r10)) goto L6;
    L15:
        if (ScaleMode.FULL_FILL != r13) goto L17;
        r0.height = r12;
        r0.width = r11;
        r0.x = 0;
        goto L7
    }
}
