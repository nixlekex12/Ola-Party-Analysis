package com.yy.audiodenoise;

import android.content.res.AssetManager;
import com.venus.Venus;

/* JADX INFO: loaded from: classes5.dex */
public class AudioDenoiseWrap {
    private static a mLogListener;

    public interface a {
        void logCallBackFunc(String r1);
    }

    static {
        com.yy.hiyo.aab.aop.a.d("audiodenoise");     // Catch: UnsatisfiedLinkError -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public AudioDenoiseWrap() {
    }

    public static int audioDenoiseSwitch(int r1) {
        monitor-enter(AudioDenoiseWrap.class);
        int r2 = audioDenoiseSwitchInternal(r1);     // Catch: Throwable -> L7
        monitor-exit(AudioDenoiseWrap.class);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    private static native int audioDenoiseSwitchInternal(int r0);

    private static native long getAddressofAudioDenoise(AssetManager r0, long r1);

    public static native void init(String r0);

    public static long initAudioDenoise(AssetManager r3) {
        monitor-enter(AudioDenoiseWrap.class);
        long r1 = getAddressofAudioDenoise(r3, Venus.getAddrOfApplyAudioDenoise());     // Catch: Throwable -> L7
        monitor-exit(AudioDenoiseWrap.class);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static void logCallbackFunc(String r1) {
        a r0 = mLogListener;
        if (r0 == null) goto L6;
        r0.logCallBackFunc(r1);
        return;
    }

    public static void registerLogListenerCallback(a r0) {
        mLogListener = r0;
    }

    public static native void runNet();

    public static native int setMaskValue(float r0);

    public static int uninitAudioDenoise() {
        monitor-enter(AudioDenoiseWrap.class);
        int r1 = uninitAudioDenoiseInternal();     // Catch: Throwable -> L7
        monitor-exit(AudioDenoiseWrap.class);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static native int uninitAudioDenoiseInternal();
}
