package com.yy.transvod.player.mediacodec;

import android.media.MediaFormat;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
public final class NativeIttiam {
    private static final String TAG = "NativeIttiam";
    private WeakReference<Callback> mCallback;
    private long mNativeHandle;

    public interface Callback {
        void onFormatChanged(MediaInfo r1);
    }

    static {
    }

    public NativeIttiam() {
    }

    public static native void nativeClassInit();

    private native int native_create(int r1, MediaFormat r2);

    private native int native_decode(ByteBuffer r1, boolean r2, ByteBuffer r3, long r4, ByteBuffer r6, TreeMap<String, Object> r7);

    private native void native_destroy();

    private native void native_release();

    private native void native_reset_media_info();

    private native void native_setup();

    private void onFormatChanged(MediaInfo r2) {
        WeakReference<Callback> r0 = this.mCallback;
        if (r0 == null) goto L5;
        Callback r1 = r0.get();
    L6:
        if (r1 == null) goto L9;
        r1.onFormatChanged(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public int create(int r6, MediaFormat r7) {
        if (this.mNativeHandle == 0) goto L5;
        return 0;
    L5:
        return native_create(r6, r7);
    }

    public int decode(ByteBuffer r6, boolean r7, ByteBuffer r8, long r9, ByteBuffer r11, TreeMap<String, Object> r12) {
        if (this.mNativeHandle != 0) goto L5;
        return -1;
    L5:
        return native_decode(r6, r7, r8, r9, r11, r12);
    }

    public void destroy() {
        if (this.mNativeHandle == 0) goto L5;
        native_destroy();
    L5:
        this.mNativeHandle = 0;
    }

    public void resetMediaInfo() {
        if (this.mNativeHandle == 0) goto L6;
        native_reset_media_info();
        return;
    }

    public void setCallback(Callback r2) {
        this.mCallback = new WeakReference(r2);
    }
}
