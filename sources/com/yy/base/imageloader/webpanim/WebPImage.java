package com.yy.base.imageloader.webpanim;

import androidx.annotation.Keep;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class WebPImage implements a {

    @Keep
    private long mNativeContext;

    static {
        com.yy.hiyo.aab.aop.a.d("c++_shared");
        com.yy.hiyo.aab.aop.a.d("glide-webp");
    }

    @Keep
    public WebPImage() {
    }

    @Keep
    WebPImage(long r1) {
        this.mNativeContext = r1;
    }

    public static WebPImage create(long r0, int r2) {
        return nativeCreateFromNativeMemory(r0, r2);
    }

    public static WebPImage create(ByteBuffer r0) {
        r0.rewind();
        return nativeCreateFromDirectByteBuffer(r0);
    }

    public static WebPImage create(byte[] r1) {
        ByteBuffer r0 = ByteBuffer.allocateDirect(r1.length);
        r0.put(r1);
        r0.rewind();
        return nativeCreateFromDirectByteBuffer(r0);
    }

    @Keep
    private static native WebPImage nativeCreateFromDirectByteBuffer(ByteBuffer r0);

    @Keep
    private static native WebPImage nativeCreateFromNativeMemory(long r0, int r2);

    @Keep
    private native void nativeDispose();

    @Keep
    private native void nativeFinalize();

    @Keep
    private native int nativeGetDuration();

    @Keep
    private native WebPFrame nativeGetFrame(int r1);

    @Keep
    private native int nativeGetFrameCount();

    @Keep
    private native int[] nativeGetFrameDurations();

    @Keep
    private native int nativeGetHeight();

    @Keep
    private native int nativeGetLoopCount();

    @Keep
    private native int nativeGetSizeInBytes();

    @Keep
    private native int nativeGetWidth();

    public a decode(long r1, int r3) {
        return create(r1, r3);
    }

    public a decode(ByteBuffer r1) {
        return create(r1);
    }

    public void dispose() {
        nativeDispose();
    }

    public boolean doesRenderSupportScaling() {
        return true;
    }

    protected void finalize() {
        nativeFinalize();
    }

    public int getDuration() {
        return nativeGetDuration();
    }

    public WebPFrame getFrame(int r1) {
        return nativeGetFrame(r1);
    }

    /* JADX INFO: renamed from: getFrame, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ b m707getFrame(int r1) {
        return getFrame(r1);
    }

    public int getFrameCount() {
        return nativeGetFrameCount();
    }

    public int[] getFrameDurations() {
        return nativeGetFrameDurations();
    }

    public AnimatedDrawableFrameInfo getFrameInfo(int r11) {
        WebPFrame r0 = getFrame(r11);
        int r3 = r0.getXOffset();     // Catch: Throwable -> L14
        int r4 = r0.getYOffset();     // Catch: Throwable -> L14
        int r5 = r0.getWidth();     // Catch: Throwable -> L14
        int r6 = r0.getHeight();     // Catch: Throwable -> L14
        if (r0.isBlendWithPreviousFrame() == false) goto L6;
        AnimatedDrawableFrameInfo.BlendOperation r1 = AnimatedDrawableFrameInfo.BlendOperation.BLEND_WITH_PREVIOUS;     // Catch: Throwable -> L14
    L7:
        AnimatedDrawableFrameInfo.BlendOperation r7 = r1;
        if (r0.shouldDisposeToBackgroundColor() == false) goto L10;
        AnimatedDrawableFrameInfo.DisposalMethod r2 = AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND;     // Catch: Throwable -> L14
    L11:
        AnimatedDrawableFrameInfo r9 = new AnimatedDrawableFrameInfo(r11, r3, r4, r5, r6, r7, r2);     // Catch: Throwable -> L14
        r0.dispose();
        return r9;
    L10:
        r2 = AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_DO_NOT;     // Catch: Throwable -> L14
        goto L11
    L6:
        r1 = AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        r0.dispose();
        throw th;
    }

    public int getHeight() {
        return nativeGetHeight();
    }

    public int getLoopCount() {
        return nativeGetLoopCount();
    }

    public int getSizeInBytes() {
        return nativeGetSizeInBytes();
    }

    public int getWidth() {
        return nativeGetWidth();
    }
}
