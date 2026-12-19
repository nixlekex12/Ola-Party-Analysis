package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class PcmPlayer {
    private IPcmPlayerNotify mNotify;
    private long mPlayerCtx;

    public static final enum PcmPlayerMixerType extends Enum<PcmPlayerMixerType> {
        private static final /* synthetic */ PcmPlayerMixerType[] $VALUES = null;
        public static final PcmPlayerMixerType LocalPlay = null;
        public static final PcmPlayerMixerType MixWithMic = null;
        public static final PcmPlayerMixerType OverrideMic = null;

        static {
            PcmPlayerMixerType r0 = new PcmPlayerMixerType("LocalPlay", 0);
            LocalPlay = r0;
            PcmPlayerMixerType r1 = new PcmPlayerMixerType("OverrideMic", 1);
            OverrideMic = r1;
            PcmPlayerMixerType r3 = new PcmPlayerMixerType("MixWithMic", 2);
            MixWithMic = r3;
            $VALUES = new PcmPlayerMixerType[]{r0, r1, r3};
        }

        private PcmPlayerMixerType(String r1, int r2) {
            super(r1, r2);
        }

        public static PcmPlayerMixerType valueOf(String r1) {
            return (PcmPlayerMixerType) Enum.valueOf(PcmPlayerMixerType.class, r1);
        }

        public static PcmPlayerMixerType[] values() {
            return (PcmPlayerMixerType[]) $VALUES.clone();
        }
    }

    public PcmPlayer() {
        this.mPlayerCtx = nativeCreatePcmPlayer(this);
    }

    private native long nativeCreatePcmPlayer(Object r1);

    private native long nativeDestroy(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableDenoiser(long r1, boolean r3);

    private native void nativeEnableDrc(long r1, boolean r3);

    private native void nativeEnableEffect(long r1, boolean r3);

    private native void nativeEnableEqualizerEx(long r1, boolean r3);

    private native void nativeEnableEtb(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnableLoopPlay(long r1, boolean r3);

    private native void nativeEnableMute(long r1, boolean r3);

    private native void nativeEnableReverbEx(long r1, boolean r3);

    private native void nativeEnableReverbFv3(long r1, boolean r3);

    private native void nativeEnableVolumeNotify(long r1, boolean r3);

    private native void nativeFakePause(long r1);

    private native int nativeGetAudioTrackCount(long r1);

    private native long nativeGetCurrentPlayTimeMS(long r1);

    private native long nativeGetTotalPlayLengthMS(long r1);

    private native boolean nativeOpen(long r1, String r3, int r4, int r5);

    private native void nativePause(long r1);

    private native void nativePlay(long r1);

    private native void nativeResume(long r1);

    private native void nativeSeek(long r1, long r3);

    private native void nativeSeekSaver(long r1, long r3);

    private native boolean nativeSelectAudioTrack(long r1, int r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetDenoiseType(long r1, int r3);

    private native void nativeSetEqualizerParameter(long r1, float[] r3);

    private native void nativeSetFeedBackToMicMode(long r1, long r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetPlayerVolume(long r1, long r3);

    private native void nativeSetReverbParameter(long r1, float[] r3);

    private native void nativeSetToneSelValue(long r1, int r3);

    private native void nativeSetTrebleBassVal(long r1, int r3);

    private native boolean nativeStartSaver(long r1, String r3);

    private native void nativeStop(long r1);

    private native boolean nativeStopSaver(long r1);

    private void onPlayerVolumeEvent(int r2, int r3) {
        IPcmPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onPlayerVolume(r2, r3);
        return;
    }

    private IAudioPullPcmInfo onPullAudioPcmDataEvent(int r2) {
        IPcmPlayerNotify r0 = this.mNotify;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.onPullAudioPcmData(r2);
    }

    public void destroy() {
        this.mPlayerCtx = nativeDestroy(this.mPlayerCtx);
    }

    public void enableCompressor(boolean r3) {
        nativeEnableCompressor(this.mPlayerCtx, r3);
    }

    public void enableDenoiser(boolean r3) {
        nativeEnableDenoiser(this.mPlayerCtx, r3);
    }

    public void enableDrc(boolean r3) {
        nativeEnableDrc(this.mPlayerCtx, r3);
    }

    public void enableEffect(boolean r3) {
        nativeEnableEffect(this.mPlayerCtx, r3);
    }

    public void enableEqualizerEx(boolean r3) {
        nativeEnableEqualizerEx(this.mPlayerCtx, r3);
    }

    public void enableEtb(boolean r3) {
        nativeEnableEtb(this.mPlayerCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        nativeEnableLimiter(this.mPlayerCtx, r3);
    }

    public void enableLoopPlay(boolean r3) {
        nativeEnableLoopPlay(this.mPlayerCtx, r3);
    }

    public void enableMute(boolean r3) {
        nativeEnableMute(this.mPlayerCtx, r3);
    }

    public void enableReverbEx(boolean r3) {
        nativeEnableReverbEx(this.mPlayerCtx, r3);
    }

    public void enableReverbFv3(boolean r3) {
        nativeEnableReverbFv3(this.mPlayerCtx, r3);
    }

    public void enableVolumeNotify(boolean r3) {
        nativeEnableVolumeNotify(this.mPlayerCtx, r3);
    }

    public void fakePause() {
        nativeFakePause(this.mPlayerCtx);
    }

    public int getAudioTrackCount() {
        return nativeGetAudioTrackCount(this.mPlayerCtx);
    }

    public long getCurrentPlayTimeMS() {
        return nativeGetCurrentPlayTimeMS(this.mPlayerCtx);
    }

    public long getFileTimeMs() {
        return nativeGetTotalPlayLengthMS(this.mPlayerCtx);
    }

    public long getTotalPlayLengthMS() {
        return nativeGetTotalPlayLengthMS(this.mPlayerCtx);
    }

    public boolean open(String r7, int r8, int r9) {
        return nativeOpen(this.mPlayerCtx, r7, r8, r9);
    }

    public void pause() {
        nativePause(this.mPlayerCtx);
    }

    public void play() {
        nativePlay(this.mPlayerCtx);
    }

    public void registerNotify(IPcmPlayerNotify r1) {
        this.mNotify = r1;
    }

    public void resume() {
        nativeResume(this.mPlayerCtx);
    }

    public void seek(long r3) {
        nativeSeek(this.mPlayerCtx, r3);
    }

    public void seekSaver(long r3) {
        nativeSeekSaver(this.mPlayerCtx, r3);
    }

    public boolean selectAudioTrack(int r3) {
        return nativeSelectAudioTrack(this.mPlayerCtx, r3);
    }

    public void setCompressorParameter(int[] r3) {
        nativeSetCompressorParam(this.mPlayerCtx, r3);
    }

    public void setDenoiseType(Constant.DenoiseModuleType r3) {
        nativeSetDenoiseType(this.mPlayerCtx, r3.ordinal());
    }

    public void setEqualizerParameter(float[] r3) {
        nativeSetEqualizerParameter(this.mPlayerCtx, r3);
    }

    public void setFeedBackToMicMode(PcmPlayerMixerType r5) {
        nativeSetFeedBackToMicMode(this.mPlayerCtx, r5.ordinal());
    }

    public void setLimiterParam(float[] r3) {
        nativeSetLimiterParam(this.mPlayerCtx, r3);
    }

    public void setPlayerVolume(long r3) {
        nativeSetPlayerVolume(this.mPlayerCtx, r3);
    }

    public void setReverbParameter(float[] r3) {
        nativeSetReverbParameter(this.mPlayerCtx, r3);
    }

    public void setToneSelValue(int r3) {
        nativeSetToneSelValue(this.mPlayerCtx, r3);
    }

    public void setTrebleBassVal(int r3) {
        nativeSetTrebleBassVal(this.mPlayerCtx, r3);
    }

    public boolean startSaver(String r3) {
        return nativeStartSaver(this.mPlayerCtx, r3);
    }

    public void stop() {
        nativeStop(this.mPlayerCtx);
    }

    public boolean stopSaver() {
        return nativeStopSaver(this.mPlayerCtx);
    }
}
