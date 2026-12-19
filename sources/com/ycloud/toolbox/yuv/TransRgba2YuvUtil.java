package com.ycloud.toolbox.yuv;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class TransRgba2YuvUtil {
    public TransRgba2YuvUtil() {
    }

    public static native void rbga2Yuv(byte[] r0, int r1, int r2, byte[] r3);

    public static native void rbgaBuffer2Yuv(ByteBuffer r0, int r1, int r2, int r3, byte[] r4);
}
