package com.ycloud.toolbox.yuv;

/* JADX INFO: loaded from: classes5.dex */
public class YuvUtil {
    static {
        com.yy.hiyo.aab.aop.a.d("mfyuv");
    }

    public YuvUtil() {
    }

    public static native void yuvARGBMacToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvCompress(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, boolean r8);

    public static native void yuvCropI420(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6, int r7);

    public static native void yuvI420Copy(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToARGB(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToARGB1555(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToARGB4444(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToARGBMac(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToNV21(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvI420ToNv12(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvI420ToRGB24(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvI420ToRGB565(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvI420ToRGB565Android(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvI420ToRGBAIPhone(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToRGBAMac(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToUYVY(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToYUY2(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvI420ToYV12(byte[] r0, int r1, int r2, int r3, byte[] r4);

    @Deprecated
    public static native void yuvMirrorI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvMirrorI420LeftRight(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvMirrorI420UpDown(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvNV12ToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvNV12ToI420AndRotate(byte[] r0, int r1, int r2, byte[] r3, int r4);

    public static native void yuvNV12ToRGB565(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvNV21ToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvNV21ToI420AndRotate(byte[] r0, int r1, int r2, byte[] r3, int r4);

    public static native void yuvRGB24ToARGB(byte[] r0, int r1, int r2, int r3, byte[] r4);

    public static native void yuvRGB24ToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvRotateI420(byte[] r0, int r1, int r2, byte[] r3, int r4);

    public static native void yuvScaleI420(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6);

    public static native void yuvUYVYToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvYUY2ToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvYV12ToI420(byte[] r0, int r1, int r2, byte[] r3);
}
