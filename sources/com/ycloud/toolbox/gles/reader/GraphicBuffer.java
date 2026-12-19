package com.ycloud.toolbox.gles.reader;

/* JADX INFO: loaded from: classes5.dex */
public class GraphicBuffer {
    public GraphicBuffer() {
    }

    public static native long readPixelsToRGBA(long r0, int r2, int r3, int r4, int r5, byte[] r6);

    public static native long readPixelsToYUV(long r0, int r2, int r3, int r4, int r5, byte[] r6);

    public static native void releaseGraphicBufferInstance(long r0);

    public static native long writePixelsToTexture(long r0, int r2, int r3, int r4, int r5, byte[] r6);
}
