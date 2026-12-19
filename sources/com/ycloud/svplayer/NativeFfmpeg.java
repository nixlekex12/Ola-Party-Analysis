package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.api.common.g;
import com.ycloud.toolbox.log.c;
import com.yy.hiyo.aab.aop.a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeFfmpeg {
    private static final String TAG = "NativeFfmpeg";
    private Callback mCallback;
    private long mCnt;
    private int mHeight;
    private long mNativeHandle;
    private int mWidth;

    public interface Callback {
        void onFormatChanged(MediaInfo r1);
    }

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        nativeClassInit();     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.e(TAG, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        g.e(true);
        return;
    }

    public NativeFfmpeg() {
    }

    public static native void nativeClassInit();

    private native int nativeCreate(int r1, MediaFormat r2);

    private native int nativeDecode(ByteBuffer r1, ByteBuffer r2, boolean r3);

    private native void nativeDestroy();

    private native int nativeFlush(ByteBuffer r1);

    private native void nativeRelease();

    private native void nativeSetup();

    private void onFormatChanged(MediaInfo r2) {
        this.mWidth = r2.planeWidth;
        this.mHeight = r2.planeHeight;
        Callback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onFormatChanged(r2);
        return;
    }

    @TargetApi(16)
    public int create(int r7, MediaFormat r8) {
        ByteBuffer r0 = r8.getByteBuffer("csd-0");
        ByteBuffer r1 = r8.getByteBuffer("csd-1");
        this.mWidth = r8.getInteger("width");
        this.mHeight = r8.getInteger("height");
        if (r0 == null) goto L5;
        int r3 = r0.capacity();
    L6:
        if (r1 == null) goto L8;
        int r4 = r1.capacity();
    L9:
        ByteBuffer r5 = ByteBuffer.allocateDirect(r3 + r4);
        r5.clear();
        if (r0 == null) goto L12;
        int r6 = r0.position();
        r5.put(r0);
        r0.position(r6);
    L12:
        if (r1 == null) goto L14;
        int r2 = r1.position();
        r5.put(r1);
        r1.position(r2);
    L14:
        r8.setByteBuffer("extra-data", r5);
        if (this.mNativeHandle == 0) goto L17;
        return 0;
    L17:
        return nativeCreate(r7, r8);
    L8:
        r4 = 0;
        goto L9
    L5:
        r3 = 0;
        goto L6
    }

    public int decode(ByteBuffer r6, ByteBuffer r7, boolean r8) {
        if (this.mNativeHandle == 0) goto L6;
        c.j(this, "native decode send packet!!, input.size= " + r6.remaining() + " input.postion=" + r6.position() + " mWidth = " + this.mWidth + " mHeigh=" + this.mHeight);
        return nativeDecode(r6, r7, r8);
    L6:
        return -1;
    }

    public void destroy() {
        if (this.mNativeHandle == 0) goto L5;
        nativeDestroy();
    L5:
        this.mNativeHandle = 0;
    }

    public int flush(ByteBuffer r6) {
        if (this.mNativeHandle != 0) goto L5;
        return -1;
    L5:
        return nativeFlush(r6);
    }

    public native void nativeUploadToTex(byte[] r1, int r2, int r3, Surface r4);

    public void setCallback(Callback r1) {
        this.mCallback = r1;
    }
}
