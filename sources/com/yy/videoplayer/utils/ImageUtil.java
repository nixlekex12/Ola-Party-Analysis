package com.yy.videoplayer.utils;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class ImageUtil {
    public ImageUtil() {
    }

    public static native int I420CopyTo(ByteBuffer r0, byte[] r1, int r2, int r3);

    public static native int I420ToARGB(byte[] r0, int r1, int r2, byte[] r3, boolean r4);

    public static native int NV12ToARGB(byte[] r0, int r1, int r2, byte[] r3, boolean r4);

    public static native void NV12ToYUV420(byte[] r0, byte[] r1, int r2, int r3);

    public static native void NV12ToYUV420WithStride(byte[] r0, byte[] r1, int r2, int r3, int r4, int r5);

    public static native int NV21ToARGB(byte[] r0, int r1, int r2, byte[] r3, boolean r4);

    public static native void NV21ToYUV420(byte[] r0, byte[] r1, int r2, int r3);

    public static native void YUV420ToYUV420WithStride(byte[] r0, byte[] r1, int r2, int r3, int r4, int r5);

    public static native int YV12ToARGB(byte[] r0, int r1, int r2, byte[] r3, boolean r4);
}
