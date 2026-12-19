package com.yy.base.imageloader.webpanim;

import android.graphics.Bitmap;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class WebPFrame implements b {

    @Keep
    private long mNativeContext;

    @Keep
    WebPFrame(long r1) {
        this.mNativeContext = r1;
    }

    @Keep
    private native void nativeDispose();

    @Keep
    private native void nativeFinalize();

    @Keep
    private native int nativeGetDurationMs();

    @Keep
    private native int nativeGetHeight();

    @Keep
    private native int nativeGetWidth();

    @Keep
    private native int nativeGetXOffset();

    @Keep
    private native int nativeGetYOffset();

    @Keep
    private native boolean nativeIsBlendWithPreviousFrame();

    @Keep
    private native void nativeRenderFrame(int r1, int r2, Bitmap r3);

    @Keep
    private native boolean nativeShouldDisposeToBackgroundColor();

    public void dispose() {
        nativeDispose();
    }

    protected void finalize() {
        nativeFinalize();
    }

    public int getDurationMs() {
        return nativeGetDurationMs();
    }

    public int getHeight() {
        return nativeGetHeight();
    }

    public int getWidth() {
        return nativeGetWidth();
    }

    public int getXOffset() {
        return nativeGetXOffset();
    }

    public int getYOffset() {
        return nativeGetYOffset();
    }

    public boolean isBlendWithPreviousFrame() {
        return nativeIsBlendWithPreviousFrame();
    }

    public void renderFrame(int r1, int r2, Bitmap r3) {
        nativeRenderFrame(r1, r2, r3);
    }

    public boolean shouldDisposeToBackgroundColor() {
        return nativeShouldDisposeToBackgroundColor();
    }
}
