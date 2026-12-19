package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class Karaoke {
    private static String TAG = "[Karaoke]";
    private long mCtx;
    private IKaraokeNotify mNotify;

    static {
    }

    public Karaoke() {
    }

    static /* synthetic */ IKaraokeNotify access$000(Karaoke r0) {
        return r0.mNotify;
    }

    private native long nativeCreateKaraoke(Object r1);

    private native void nativeDestroyKaraoke(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableEqualizer(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native boolean nativeEnablePlayBack(long r1, boolean r3);

    private native void nativeEnableReverbNew(long r1, boolean r3);

    private native long nativeGetCurrentPlayerTime(long r1);

    private native long nativeGetPlayerTime(long r1);

    private native boolean nativeIsRecordPlayBackEnable(long r1);

    private native boolean nativeOpenAccompanyFile(long r1, String r3);

    private native boolean nativeOpenInputFile(long r1, String r3, String r4);

    private native boolean nativeOpenMixFile(long r1, String r3);

    private native boolean nativeOpenOutputFile(long r1, String r3, String r4);

    private native void nativePause(long r1);

    private native void nativeResume(long r1);

    private native boolean nativeSeek(long r1, long r3);

    private native boolean nativeSeekToEnd(long r1, long r3);

    private native void nativeSetAccompanyVolume(long r1, int r3);

    private native boolean nativeSetChooseMixFilePlay(long r1, boolean r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetDisplayTolerate(long r1, float r3, float r4);

    private native void nativeSetEqGains(long r1, float[] r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetLineInfo(long r1, LineInfo[] r3, long r4);

    private native boolean nativeSetLyricPauseTime(long r1, long r3);

    private native void nativeSetReverbNewParam(long r1, float[] r3);

    private native byte[] nativeSetScoreTimeRange(long r1, TimeRange[] r3, long r4);

    private native void nativeSetTone(long r1, int r3);

    private native void nativeSetVoiceVolume(long r1, int r3);

    private native void nativeStart(long r1);

    private native void nativeStop(long r1);

    private void onAudioRecordError() {
        YALog.error(TAG + "onAudioRecordError...");
        IKaraokeNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onKaraokeInitError();
        return;
    }

    private void onAudioVolumeVisual(final long r9, final long r11) {
        MainHandler.getInstance().post(new AnonymousClass2(this, r9, r11));
    }

    private void onCalcKaraokeScore(byte r2, long r3) {
        IKaraokeNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onKaraokeScore(r2, r3);
        return;
    }

    private void onFirstPlayData() {
        YALog.info(TAG + "onFirstPlayData...");
        IKaraokeNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onKaraokeFirstPlayData();
        return;
    }

    private void onPlayerEnd() {
        IKaraokeNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onKaraokePlayEnd();
        return;
    }

    private void onPlayerVolume(final long r11, final long r13, final long r15) {
        MainHandler.getInstance().post(new AnonymousClass1(this, r11, r13, r15));
    }

    private void onSingerPitchVisual(byte r9, long r10, long r12, long r14) {
        IKaraokeNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onKaraokePitch(r9, r10, r12, r14);
        return;
    }

    public void destroy() {
        YALog.info(TAG + "Destroy....");
        nativeDestroyKaraoke(this.mCtx);
        this.mCtx = 0;
        if (AudioConfig.isEnableLowLatencyPlayBack() == false) goto L5;
        IAudioLibJniInit.enableAndroidOpenSlEs(false);
    L5:
        this.mNotify = null;
    }

    public void enableCompressor(boolean r3) {
        nativeEnableCompressor(this.mCtx, r3);
    }

    public void enableEqualizer(boolean r3) {
        nativeEnableEqualizer(this.mCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        nativeEnableLimiter(this.mCtx, r3);
    }

    public boolean enablePlayBack(boolean r3) {
        YALog.info(TAG + "EnablePlayBack: " + r3);
        return nativeEnablePlayBack(this.mCtx, r3);
    }

    public void enableReverbNew(boolean r3) {
        nativeEnableReverbNew(this.mCtx, r3);
    }

    public long getCurrentPlayerTime() {
        return nativeGetCurrentPlayerTime(this.mCtx);
    }

    public long getPlayerTime() {
        return nativeGetPlayerTime(this.mCtx);
    }

    public void init() {
        YALog.info(TAG + "Init...isEnableLowLatencyPlayBack: " + AudioConfig.isEnableLowLatencyPlayBack());
        if (AudioConfig.isEnableLowLatencyPlayBack() == false) goto L5;
        IAudioLibJniInit.enableAndroidOpenSlEs(true);
    L5:
        this.mCtx = nativeCreateKaraoke(this);
    }

    public boolean isRecordPlayBackEnable() {
        return nativeIsRecordPlayBackEnable(this.mCtx);
    }

    public boolean openAccompanyFile(String r3) {
        YALog.info(TAG + "OpenAccompanyFile, accompanyFile: " + r3);
        return nativeOpenAccompanyFile(this.mCtx, r3);
    }

    public boolean openInputFile(String r3, String r4) {
        YALog.info(TAG + "OpenInputFile, mixerFile: " + r3 + " ,accompanyFile: " + r4);
        return nativeOpenInputFile(this.mCtx, r3, r4);
    }

    public boolean openMixFile(String r3) {
        YALog.info(TAG + "OpenMixFile, mixFile: " + r3);
        return nativeOpenMixFile(this.mCtx, r3);
    }

    public boolean openOutputFile(String r3, String r4) {
        YALog.info(TAG + "OpenOutputFile, voiceRecordFile: " + r3 + " ,accompanyRecordFile: " + r4);
        return nativeOpenOutputFile(this.mCtx, r3, r4);
    }

    public void pause() {
        YALog.info(TAG + "Pause....");
        nativePause(this.mCtx);
    }

    public void resume() {
        YALog.info(TAG + "Resume....");
        nativeResume(this.mCtx);
    }

    public boolean seek(long r3) {
        YALog.info(TAG + "Seek, seekTime: " + r3);
        return nativeSeek(this.mCtx, r3);
    }

    public boolean seekToEnd(long r3) {
        YALog.info(TAG + "SeekToEnd, seekTime: " + r3);
        return nativeSeekToEnd(this.mCtx, r3);
    }

    public void setAccompanyVolume(int r3) {
        YALog.info(TAG + "SetAccompanyVolume: " + r3);
        nativeSetAccompanyVolume(this.mCtx, r3);
    }

    public boolean setChooseMixFilePlay(boolean r3) {
        YALog.info(TAG + "SetChooseMixFilePlay: " + r3);
        return nativeSetChooseMixFilePlay(this.mCtx, r3);
    }

    public void setCompressorParam(int[] r3) {
        nativeSetCompressorParam(this.mCtx, r3);
    }

    public void setDisplayTolerate(float r3, float r4) {
        YALog.info(TAG + "SetDisplayTolerate, lowValue" + r3 + " ,highValue: " + r4);
        nativeSetDisplayTolerate(this.mCtx, r3, r4);
    }

    public void setEqGains(float[] r3) {
        nativeSetEqGains(this.mCtx, r3);
    }

    public void setKaraokeListener(IKaraokeNotify r3) {
        YALog.info(TAG + "SetKaraokeListener, notify: " + r3);
        this.mNotify = r3;
    }

    public void setLimiterParam(float[] r3) {
        nativeSetLimiterParam(this.mCtx, r3);
    }

    public void setLineInfo(LineInfo[] r7, int r8) {
        nativeSetLineInfo(this.mCtx, r7, r8);
    }

    public boolean setLyricPauseTime(long r3) {
        YALog.info(TAG + "SetPause, pauseTime: " + r3);
        return nativeSetLyricPauseTime(this.mCtx, r3);
    }

    public void setReverbNewParam(float[] r3) {
        nativeSetReverbNewParam(this.mCtx, r3);
    }

    public byte[] setScoreTimeRange(TimeRange[] r7, int r8) {
        return nativeSetScoreTimeRange(this.mCtx, r7, r8);
    }

    public void setTone(int r3) {
        YALog.info(TAG + "SetTone: " + r3);
        nativeSetTone(this.mCtx, r3);
    }

    public void setVoiceVolume(int r3) {
        YALog.info(TAG + "SetVoiceVolume: " + r3);
        nativeSetVoiceVolume(this.mCtx, r3);
    }

    public void start() {
        YALog.info(TAG + "Start....");
        nativeStart(this.mCtx);
    }

    public void stop() {
        YALog.info(TAG + "Stop....");
        nativeStop(this.mCtx);
    }
}
