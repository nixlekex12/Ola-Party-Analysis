package com.ycloud.toolbox.gles.reader;

/* JADX INFO: loaded from: classes5.dex */
public class HardwareBuffer {
    public HardwareBuffer() {
    }

    public static native long readPixelsToRGBA(long r0, long r2, int r4, int r5, int r6, byte[] r7);

    public static native long readPixelsToYUV(long r0, long r2, int r4, int r5, int r6, byte[] r7);

    public static native void releaseHardwareBufferInstance(long r0);
}
