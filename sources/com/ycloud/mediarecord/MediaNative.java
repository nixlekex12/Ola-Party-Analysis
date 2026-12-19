package com.ycloud.mediarecord;

import android.os.Bundle;
import com.ycloud.api.common.g;
import com.ycloud.player.annotations.CalledByNative;
import com.ycloud.toolbox.log.c;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes4.dex */
public class MediaNative {
    private static final String TAG = "MediaNative";
    private static IFfmpegCallback mFfmpegCallback;
    private VideoGpuFilter mVideoGpuFilter;

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.d("MediaNative", "load so fail");
        e.printStackTrace();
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

    public MediaNative() {
    }

    public static native String ffprobeProcessNative(String r0);

    public static native boolean mediaIsFFmpegProcessCancelledNative();

    public static native boolean mediaIsFFmpegRunningNative();

    public static native void mediaSetProgressIntervalNative(long r0);

    @CalledByNative
    public static void nativeLogCallback(int r2, byte[] r3) {
        String r0 = new String(r3, "UTF-8");     // Catch: Exception -> L14
        if (r2 != 4) goto L7;
        String r4 = TAG;     // Catch: Exception -> L14
    L5:
        c.l(r4, r0);     // Catch: Exception -> L14
        return;
    L7:
        if (r2 != 5) goto L10;
        c.v(TAG, r0);     // Catch: Exception -> L14
        return;
    L10:
        if (r2 != 6) goto L12;
        c.e(TAG, r0);     // Catch: Exception -> L14
        return;
    L12:
        r4 = TAG;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        c.e(TAG, e.getMessage());
    }

    @CalledByNative
    static void onEventCallback(Bundle r1) {
        IFfmpegCallback r0 = mFfmpegCallback;
        if (r0 == null) goto L6;
        r0.onCallback(r1);
        return;
    }

    public static void setFfmpegCallback(IFfmpegCallback r0) {
        mFfmpegCallback = r0;
    }

    public native void cancelMediaProcessNative();

    public native String mediaProcessNative(int r1, String r2);

    public void release() {
        setFfmpegCallback(null);
        VideoGpuFilter r1 = this.mVideoGpuFilter;
        if (r1 == null) goto L6;
        r1.release();
        this.mVideoGpuFilter = null;
        return;
    }

    public native void resetMediaProcessNative();

    public void setVideoGpuFilter(VideoGpuFilter r1) {
        this.mVideoGpuFilter = r1;
    }
}
