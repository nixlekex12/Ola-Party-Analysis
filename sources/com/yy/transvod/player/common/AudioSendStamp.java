package com.yy.transvod.player.common;

/* JADX INFO: loaded from: classes10.dex */
public class AudioSendStamp {
    public long mCaptureStampMs;
    public long mSendStampMs;

    public AudioSendStamp(long r1, long r3) {
        this.mSendStampMs = r3;
        this.mCaptureStampMs = r1;
    }

    public static native void nativeClassInit();

    public String toString() {
        return " sendStampMs=" + this.mSendStampMs + " mCaptureStampMs=" + this.mCaptureStampMs;
    }
}
