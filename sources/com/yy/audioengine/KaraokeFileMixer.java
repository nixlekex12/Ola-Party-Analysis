package com.yy.audioengine;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class KaraokeFileMixer {
    private static String TAG = "[KaraokeFileMixer]";
    private long mCtx;
    private IKaraokeFileMixerNotity mNotify;

    static {
    }

    public KaraokeFileMixer() {
    }

    static /* synthetic */ IKaraokeFileMixerNotity access$000(KaraokeFileMixer r0) {
        return r0.mNotify;
    }

    private native long nativeCreateKaraokeFileMixer(Object r1);

    private native void nativeDestroyKaraokeFileMixer(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableDenoise(long r1, boolean r3);

    private native void nativeEnableEqualizer(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnableReverbNew(long r1, boolean r3);

    private native boolean nativeOpen(long r1, String r3, String r4);

    private native void nativeSetAccompanyVolume(long r1, int r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetEqGains(long r1, float[] r3);

    private native void nativeSetEtbValue(long r1, int r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetReverbNewParam(long r1, float[] r3);

    private native void nativeSetTone(long r1, int r3);

    private native void nativeSetVoiceOffset(long r1, int r3);

    private native void nativeSetVoiceVolume(long r1, int r3);

    private native boolean nativeStart(long r1, String r3);

    private native void nativeStop(long r1);

    private void onFileMixerState(long r2, long r4) {
        IKaraokeFileMixerNotity r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onFileMixerState(r2, r4);
        return;
    }

    private void onFinishMixer() {
        YALog.info(TAG + "OnFinishMixer...");
        MainHandler.getInstance().post(new AnonymousClass1(this));
    }

    public void destroy() {
        YALog.info(TAG + "Destroy....");
        nativeDestroyKaraokeFileMixer(this.mCtx);
        this.mNotify = null;
    }

    public void enableCompressor(boolean r3) {
        YALog.info(TAG + "EnableCompressor, enable: " + r3);
        nativeEnableCompressor(this.mCtx, r3);
    }

    public void enableDenoise(boolean r3) {
        YALog.info(TAG + "EnableDenoise, enable: " + r3);
        nativeEnableDenoise(this.mCtx, r3);
    }

    public void enableEqualizer(boolean r3) {
        YALog.info(TAG + "EnableEqualizer, enable: " + r3);
        nativeEnableEqualizer(this.mCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        YALog.info(TAG + "EnableLimiter. enable: " + r3);
        nativeEnableLimiter(this.mCtx, r3);
    }

    public void enableReverbNew(boolean r3) {
        YALog.info(TAG + "EnableReverbNew, enable: " + r3);
        nativeEnableReverbNew(this.mCtx, r3);
    }

    public void init() {
        YALog.info(TAG + "Init....");
        this.mCtx = nativeCreateKaraokeFileMixer(this);
    }

    public boolean open(String r3, String r4) {
        YALog.info(TAG + "Open, voiceFile: " + r3 + " ,accompanyFile: " + r4);
        return nativeOpen(this.mCtx, r3, r4);
    }

    public void setAccompanyVolume(int r3) {
        YALog.info(TAG + "SetAccompanyVolume, volume: " + r3);
        nativeSetAccompanyVolume(this.mCtx, r3);
    }

    public void setCompressorParam(int[] r3) {
        YALog.info(TAG + "SetCompressorParam,array: " + Arrays.toString(r3));
        nativeSetCompressorParam(this.mCtx, r3);
    }

    public void setEqGains(float[] r3) {
        YALog.info(TAG + "SetEqGains,array: " + Arrays.toString(r3));
        nativeSetEqGains(this.mCtx, r3);
    }

    public void setEtbValue(int r3) {
        YALog.info(TAG + "SetEtbValue, value: " + r3);
        nativeSetEtbValue(this.mCtx, r3);
    }

    public void setKaraokeFileMixerNotify(IKaraokeFileMixerNotity r3) {
        YALog.info(TAG + "SetKaraokeFileMixerNotify, notify: " + r3);
        this.mNotify = r3;
    }

    public void setLimiterParam(float[] r3) {
        YALog.info(TAG + "SetLimiterParam,array: " + Arrays.toString(r3));
        nativeSetLimiterParam(this.mCtx, r3);
    }

    public void setReverbNewParam(float[] r3) {
        YALog.info(TAG + "SetReverbNewParam,array: " + Arrays.toString(r3));
        nativeSetReverbNewParam(this.mCtx, r3);
    }

    public void setTone(int r3) {
        YALog.info(TAG + "SetTone, value: " + r3);
        nativeSetTone(this.mCtx, r3);
    }

    public void setVoiceOffset(int r3) {
        YALog.info(TAG + "SetVoiceOffset, offsetTime: " + r3);
        nativeSetVoiceOffset(this.mCtx, r3);
    }

    public void setVoiceVolume(int r3) {
        YALog.info(TAG + "SetVoiceVolume, volume: " + r3);
        nativeSetVoiceVolume(this.mCtx, r3);
    }

    public boolean start(String r3) {
        YALog.info(TAG + "Start, fileName: " + r3);
        return nativeStart(this.mCtx, r3);
    }

    public void stop() {
        YALog.info(TAG + "Stop....");
        nativeStop(this.mCtx);
    }
}
