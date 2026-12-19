package com.yy.audioengine;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class IAudioLibJniInit {
    private static Context mContext;

    static {
    }

    public IAudioLibJniInit() {
    }

    public static void enableAndroidOpenSlEs(boolean r1) {
        nativeUseAndroidOpenSlEs(mContext, r1);
    }

    public static void enableLog(boolean r0, String r1) {
    }

    public static void enableOpenSlEsInputJavaOutput(boolean r1) {
        nativeEnableOpenSlEsInputJavaOutput(mContext, r1);
    }

    public static void enableOpenSlEsOutputNewLogic(boolean r1) {
        nativeEnableOpenSlEsOutputNewLogic(mContext, r1);
    }

    public static void initLib(Context r0) {
        mContext = r0;
        nativeInitLib(r0);
    }

    private static native void nativeEnableOpenSlEsInputJavaOutput(Context r0, boolean r1);

    private static native void nativeEnableOpenSlEsOutputNewLogic(Context r0, boolean r1);

    private static native void nativeInitLib(Context r0);

    private static native void nativeSetAndroidAudioLayer(Context r0, int r1);

    private static native void nativeSetAndroidOpenSlEsParam(Context r0, int r1, int r2, int r3, int r4, int r5);

    private static native void nativeSetAudioAdaptationConfig(Context r0, int[] r1);

    private static native void nativeSetAudioKaraokeCompValue(Context r0, int r1);

    private static native void nativeUseAndroidOpenSlEs(Context r0, boolean r1);

    public static void setAndroidAudioLayer(int r1) {
        nativeSetAndroidAudioLayer(mContext, r1);
    }

    public static void setAndroidOpenSlEsParam(int r6, int r7, int r8, int r9, int r10) {
        nativeSetAndroidOpenSlEsParam(mContext, r6, r7, r8, r9, r10);
    }

    public static void setAudioAdaptationConfig(int[] r1) {
        if (r1 == null) goto L5;
        nativeSetAudioAdaptationConfig(mContext, r1);
        return;
    }

    public static void setAudioKaraokeCompValue(int r1) {
        nativeSetAudioKaraokeCompValue(mContext, r1);
    }
}
