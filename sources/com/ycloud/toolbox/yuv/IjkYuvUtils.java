package com.ycloud.toolbox.yuv;

import com.ycloud.toolbox.log.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class IjkYuvUtils {
    static String a = "IjkYuvUtils";
    private static String b;
    private static int c;

    static {
        b = com.ycloud.toolbox.file.a.m() + "/Movies/yctest.yuv";
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
    L7:
        c = 0;
        return;
    L5:
        e = move-exception;
        c.e(a, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        goto L7
    }

    public IjkYuvUtils() {
    }

    public static native void argbScale(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6);

    public static native int convertVideoFrame(ByteBuffer r0, ByteBuffer r1, int r2, int r3, int r4, int r5, int r6);

    public static native void rgbaToI420(byte[] r0, int r1, int r2, byte[] r3);

    public static native void ycRgbaToNv12(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5);

    public static native void yuvMirror(byte[] r0, int r1, int r2, byte[] r3);

    public static native void yuvToArbg(byte[] r0, int r1, int r2, int[] r3);

    public static native void yuvToRbga(byte[] r0, int r1, int r2, int[] r3);

    public static native void yuvToRbgaWithRgb(byte[] r0, int r1, int r2, int[] r3, int[] r4, int[] r5);

    public static native void yuvToRgbaWithByteBuffer(ByteBuffer r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int[] r8);
}
