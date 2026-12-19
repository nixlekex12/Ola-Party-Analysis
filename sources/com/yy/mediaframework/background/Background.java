package com.yy.mediaframework.background;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes8.dex */
public class Background {
    public Align align;
    public Bitmap bitmap;
    public int height;
    public int offsetX;
    public int offsetY;
    public int width;

    public static final enum Align extends Enum<Align> {
        private static final /* synthetic */ Align[] $VALUES = null;
        public static final Align FullScreen = null;
        public static final Align LeftBottom = null;
        public static final Align LeftTop = null;
        public static final Align RightBottom = null;
        public static final Align RightTop = null;

        static {
            Align r0 = new Align("LeftTop", 0);
            LeftTop = r0;
            Align r1 = new Align("RightTop", 1);
            RightTop = r1;
            Align r3 = new Align("LeftBottom", 2);
            LeftBottom = r3;
            Align r5 = new Align("RightBottom", 3);
            RightBottom = r5;
            Align r7 = new Align("FullScreen", 4);
            FullScreen = r7;
            $VALUES = new Align[]{r0, r1, r3, r5, r7};
        }

        private Align(String r1, int r2) {
            super(r1, r2);
        }

        public static Align valueOf(String r1) {
            return (Align) Enum.valueOf(Align.class, r1);
        }

        public static Align[] values() {
            return (Align[]) $VALUES.clone();
        }
    }

    public Background(Bitmap r1, int r2, int r3, int r4, int r5, Align r6) {
        this.bitmap = r1;
        this.width = r2;
        this.height = r3;
        this.offsetX = r4;
        this.offsetY = r5;
        this.align = r6;
    }
}
