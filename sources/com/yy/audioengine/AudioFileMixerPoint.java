package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioFileMixerPoint {
    public long mAudioFileMixerPointCtx;

    public AudioFileMixerPoint(long r1) {
        this.mAudioFileMixerPointCtx = r1;
    }

    private native void nativeClose(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableDenoiser(long r1, boolean r3);

    private native void nativeEnableDrc(long r1, boolean r3);

    private native void nativeEnableEqualizerEx(long r1, boolean r3);

    private native void nativeEnableEtb(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnableReverbFv3(long r1, boolean r3);

    private native boolean nativeOpen(long r1, String r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetDenoiseType(long r1, int r3);

    private native void nativeSetEqualizerParameter(long r1, float[] r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetOffsetTime(long r1, int r3);

    private native void nativeSetReverbFv3Param(long r1, float[] r3);

    private native void nativeSetSemitone(long r1, int r3);

    private native void nativeSetTrebleBassVal(long r1, int r3);

    private native void nativeSetVolume(long r1, int r3);

    public void close() {
        nativeClose(this.mAudioFileMixerPointCtx);
        this.mAudioFileMixerPointCtx = 0;
    }

    public void enableCompressor(boolean r3) {
        nativeEnableCompressor(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableDenoiser(boolean r3) {
        nativeEnableDenoiser(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableDrc(boolean r3) {
        nativeEnableDrc(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableEqualizerEx(boolean r3) {
        nativeEnableEqualizerEx(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableEtb(boolean r3) {
        nativeEnableEtb(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        nativeEnableLimiter(this.mAudioFileMixerPointCtx, r3);
    }

    public void enableReverbFv3(boolean r3) {
        nativeEnableReverbFv3(this.mAudioFileMixerPointCtx, r3);
    }

    public boolean open(String r3) {
        return nativeOpen(this.mAudioFileMixerPointCtx, r3);
    }

    public void setCompressorParameter(int[] r3) {
        nativeSetCompressorParam(this.mAudioFileMixerPointCtx, r3);
    }

    public void setDenoiseType(Constant.DenoiseModuleType r3) {
        nativeSetDenoiseType(this.mAudioFileMixerPointCtx, r3.ordinal());
    }

    public void setEqualizerParameter(float[] r3) {
        nativeSetEqualizerParameter(this.mAudioFileMixerPointCtx, r3);
    }

    public void setLimiterParam(float[] r3) {
        nativeSetLimiterParam(this.mAudioFileMixerPointCtx, r3);
    }

    public void setOffsetTime(int r3) {
        nativeSetOffsetTime(this.mAudioFileMixerPointCtx, r3);
    }

    public void setReverbFv3Param(float[] r3) {
        nativeSetReverbFv3Param(this.mAudioFileMixerPointCtx, r3);
    }

    public void setSemitone(int r3) {
        nativeSetSemitone(this.mAudioFileMixerPointCtx, r3);
    }

    public void setTrebleBassVal(int r3) {
        nativeSetTrebleBassVal(this.mAudioFileMixerPointCtx, r3);
    }

    public void setVolume(int r3) {
        nativeSetVolume(this.mAudioFileMixerPointCtx, r3);
    }
}
