package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioConfig {
    private static boolean mIsEnableLowLatencyPlayBack;

    public AudioConfig() {
    }

    public static void enableLowLatencyPlayBack(boolean r0) {
        mIsEnableLowLatencyPlayBack = r0;
    }

    public static boolean isEnableLowLatencyPlayBack() {
        return mIsEnableLowLatencyPlayBack;
    }
}
