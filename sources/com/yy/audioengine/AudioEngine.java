package com.yy.audioengine;

import android.media.projection.MediaProjection;

/* JADX INFO: loaded from: classes5.dex */
public class AudioEngine implements IAudioEngine {
    private long engineCtx;
    private IAudioEngineNotify mAudioEngineNotify;
    private IAudioCaptureNotify mCaptureNotify;
    private IKaraokeNewNotify mKaraokeNewNotify;
    private IKaraokeScoreNotify mKaraokeScoreNotify;
    private IAudioPullFrameNotify mPullFrameNotify;
    private IAudioRenderNotify mRenderNotify;
    private SpeechMsgPlayer mSpeechMsgPlayer;
    private SpeechMsgRecorder mSpeechMsgRecorder;

    public AudioEngine() {
        this.engineCtx = nativeCreateAudioEngine(this);
    }

    private void OnKaraokePlayAndRecordVolume(long r8, long r10, long r12) {
        IKaraokeNewNotify r0 = this.mKaraokeNewNotify;
        if (r0 == null) goto L6;
        r0.OnKaraokePlayAndRecordVolume(r8, r10, r12);
        return;
    }

    private void OnKaraokePlayStatus(long r2, long r4) {
        IKaraokeNewNotify r0 = this.mKaraokeNewNotify;
        if (r0 == null) goto L6;
        r0.OnKaraokePlayStatus(r2, r4);
        return;
    }

    private void OnKaraokeRecordPitch(int r2, long r3) {
        IKaraokeNewNotify r0 = this.mKaraokeNewNotify;
        if (r0 == null) goto L6;
        r0.OnKaraokeRecordPitch(r2, r3);
        return;
    }

    private void OnKaraokeScoreOfLastLine(int r7, int r8, int r9, long r10) {
        IKaraokeNewNotify r0 = this.mKaraokeNewNotify;
        if (r0 == null) goto L6;
        r0.OnKaraokeScoreOfLastLine(r7, r8, r9, r10);
        return;
    }

    private native long nativeCreateAudioEngine(Object r1);

    private native void nativeDestroyAudioEngine(long r1);

    private native void nativeEnableAecQualityFirst(long r1, boolean r3);

    private native void nativeEnableBlueToothHQAudio(long r1, boolean r3);

    private native void nativeEnableCaptureVolumeNotify(long r1, boolean r3);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableDebugLoopDelay(long r1, boolean r3);

    private native void nativeEnableEqualizer(long r1, boolean r3);

    private native boolean nativeEnableKaraokeMixFilePlay(long r1, boolean r3);

    private native void nativeEnableKaraokeScore(long r1, boolean r3);

    private native void nativeEnableKaraokeVolumeNotify(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnablePackerVad(long r1, boolean r3);

    private native void nativeEnableRenderVolumeNotify(long r1, boolean r3);

    private native void nativeEnableReverbEx(long r1, boolean r3);

    private native void nativeEnableSingingAutoTune(long r1, boolean r3);

    private native void nativeEnableSoundPositionIndication(long r1, boolean r3);

    private native void nativeEnableVoiceBeautify(long r1, boolean r3);

    private native long nativeGetkaraokeCurrentTime(long r1);

    private native long nativeGetkaraokeTotalTime(long r1);

    private native boolean nativeKaraokePause(long r1);

    private native boolean nativeKaraokeResume(long r1);

    private native void nativeKaraokeSeek(long r1, long r3);

    private native boolean nativeKaraokeStart(long r1);

    private native boolean nativeKaraokeStop(long r1);

    private native boolean nativeOneKeySingingAutoTuneProcess(long r1, int r3, String r4, String r5);

    private native boolean nativeOpenScoreRefFile(long r1, String r3);

    private native boolean nativeOpenkaraokeAccompanyFiles(long r1, String r3, String r4);

    private native void nativePauseKaraokeScore(long r1, boolean r3);

    private native void nativeResetKaraokeScore(long r1, long r3);

    private native void nativeSetAudioSourceType(long r1, int r3);

    private native void nativeSetCompressorParameter(long r1, int[] r3);

    private native void nativeSetCurrentPlayingPosition(long r1, long r3);

    private native void nativeSetEqualizerParameter(long r1, float[] r3);

    private native boolean nativeSetKaraokeFilePlayVolume(long r1, long r3);

    private native boolean nativeSetKaraokeLineInfoFile(long r1, String r3);

    private native boolean nativeSetKaraokeScoreTimeRangeFile(long r1, String r3);

    private native void nativeSetLimiterParameter(long r1, float[] r3);

    private native void nativeSetLocalVoicePitch(long r1, float r3);

    private native void nativeSetLoudspeakerStatus(long r1, boolean r3);

    private native boolean nativeSetPlaybackModeOn(long r1, boolean r3);

    private native boolean nativeSetRecordBackgroundSoundVolume(long r1, int r3);

    private native boolean nativeSetRemoteStreamVolume(long r1, long r3, int r5);

    private native boolean nativeSetRemoteVoicePosition(long r1, long r3, int r5, int r6, float r7);

    private native void nativeSetReverbParamEx(long r1, float[] r3);

    private native void nativeSetReverbmode(long r1, int r3);

    private native byte[] nativeSetScoreTimeRange(long r1, TimeRange[] r3, long r4);

    private native boolean nativeSetSingRefLyricFile(long r1, String r3);

    private native boolean nativeSetSingRefLyricTimeRange(long r1, TimeRange[] r3, long r4);

    private native boolean nativeSetSingRefMfccFile(long r1, String r3);

    private native boolean nativeSetSingRefPitchFile(long r1, String r3);

    private native void nativeSetVirtualMicVolume(long r1, int r3);

    private native void nativeSetVirtualSpeakerVolume(long r1, int r3);

    private native void nativeSetVoiceBeautifyMode(long r1, int r3, float r4, float r5);

    private native void nativeSetVoiceChangeParameter(long r1, Object r3);

    private native void nativeSetVoiceChangerMode(long r1, int r3);

    private native void nativeSetkaraokePitchTolerate(long r1, float r3, float r4);

    private native void nativeStartAudioEngine(long r1, int r3);

    private native void nativeStartAudioPreview(long r1);

    private native boolean nativeStartAudioSaver(long r1, String r3, int r4, int r5);

    private native void nativeStartCapture(long r1, int r3);

    private native boolean nativeStartInputDeviceTest(long r1);

    private native void nativeStartKaraokeScore(long r1);

    private native boolean nativeStartOutputDeviceTest(long r1, String r3);

    private native void nativeStartPlay(long r1, long r3);

    private native void nativeStartRecordBackgroundSound(long r1, Object r3);

    private native void nativeStartWavDebugLogger(long r1, String r3);

    private native void nativeStopAudioEngine(long r1);

    private native void nativeStopAudioPreview(long r1);

    private native boolean nativeStopAudioSaver(long r1);

    private native void nativeStopCapture(long r1);

    private native boolean nativeStopInputDeviceTest(long r1);

    private native void nativeStopKaraokeScore(long r1);

    private native boolean nativeStopOutputDeviceTest(long r1);

    private native void nativeStopPlay(long r1, long r3);

    private native void nativeStopRecordBackgroundSound(long r1);

    private native void nativeStopWavDebugLogger(long r1);

    private void onAudioCaptureErrorEvent(int r2) {
        if (this.mAudioEngineNotify == null) goto L6;
        Constant.AudioDeviceErrorType r3 = Constant.AudioDeviceErrorType.values()[r2];
        this.mAudioEngineNotify.onAudioCaptureError(r3);
        return;
    }

    private void onAudioModeChangeEvent() {
        IAudioEngineNotify r0 = this.mAudioEngineNotify;
        if (r0 == null) goto L6;
        r0.onAudioModeChange();
        return;
    }

    private void onAudioRenderErrorEvent(int r2) {
        if (this.mAudioEngineNotify == null) goto L6;
        Constant.AudioDeviceErrorType r3 = Constant.AudioDeviceErrorType.values()[r2];
        this.mAudioEngineNotify.onAudioRenderError(r3);
        return;
    }

    private void onCalcKaraokeScore(byte r2, long r3) {
        IKaraokeScoreNotify r0 = this.mKaraokeScoreNotify;
        if (r0 == null) goto L6;
        r0.onCalcKaraokeScore(r2, r3);
        return;
    }

    private void onCaptureAudioVolumeEvent(int r2) {
        IAudioCaptureNotify r0 = this.mCaptureNotify;
        if (r0 == null) goto L6;
        r0.onCaptureAudioVolume(r2);
        return;
    }

    private void onEncodedAudioDataEvent(byte[] r7, long r8, int r10, int r11) {
        IAudioCaptureNotify r0 = this.mCaptureNotify;
        if (r0 == null) goto L6;
        r0.onEncodedAudioData(r7, r8, r10, r11);
        return;
    }

    private void onHeadsetPlugEvent(boolean r2) {
        IAudioEngineNotify r0 = this.mAudioEngineNotify;
        if (r0 == null) goto L6;
        r0.onHeadsetPlug(r2);
        return;
    }

    private IAudioPullFrameInfo onPullAudioFrameEvent(long r15, boolean r17, boolean r18, boolean r19, boolean r20, double r21, double r23, double r25) {
        IAudioPullFrameNotify r1 = this.mPullFrameNotify;
        if (r1 != null) goto L5;
        return null;
    L5:
        return r1.onPullAudioFrame(r15, r17, r18, r19, r20, r21, r23, r25);
    }

    private void onReceivePhoneCallEvent(boolean r2) {
        IAudioEngineNotify r0 = this.mAudioEngineNotify;
        if (r0 == null) goto L6;
        r0.onReceivePhoneCall(r2);
        return;
    }

    private IAudioRenderInfo onRenderAudioDataEvent(int r2, int r3, int r4) {
        IAudioRenderNotify r0 = this.mRenderNotify;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.onRenderAudioData(r2, r3, r4);
    }

    private void onSingerPitchVisual(byte r9, long r10, long r12, long r14) {
        IKaraokeScoreNotify r0 = this.mKaraokeScoreNotify;
        if (r0 == null) goto L6;
        r0.onSingerPitchVisual(r9, r10, r12, r14);
        return;
    }

    public void destroy() {
        nativeDestroyAudioEngine(this.engineCtx);
        this.engineCtx = 0;
    }

    public void enableAecQualityFirst(boolean r3) {
        nativeEnableAecQualityFirst(this.engineCtx, r3);
    }

    public void enableBlueToothHQAudio(boolean r3) {
        nativeEnableBlueToothHQAudio(this.engineCtx, r3);
    }

    public void enableCaptureVolumeNotify(boolean r3) {
        nativeEnableCaptureVolumeNotify(this.engineCtx, r3);
    }

    public void enableCompressor(boolean r3) {
        nativeEnableCompressor(this.engineCtx, r3);
    }

    public void enableDebugLoopDelay(boolean r3) {
        nativeEnableDebugLoopDelay(this.engineCtx, r3);
    }

    public void enableEqualizer(boolean r3) {
        nativeEnableEqualizer(this.engineCtx, r3);
    }

    public void enableKaraokeMixFilePlay(boolean r3) {
        nativeEnableKaraokeMixFilePlay(this.engineCtx, r3);
    }

    public void enableKaraokeScore(boolean r3) {
        nativeEnableKaraokeScore(this.engineCtx, r3);
    }

    public void enableKaraokeVolumeNotify(boolean r3) {
        nativeEnableKaraokeVolumeNotify(this.engineCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        nativeEnableLimiter(this.engineCtx, r3);
    }

    public void enablePackerVad(boolean r3) {
        nativeEnablePackerVad(this.engineCtx, r3);
    }

    public void enableRenderVolumeNotify(boolean r3) {
        nativeEnableRenderVolumeNotify(this.engineCtx, r3);
    }

    public void enableReverbEx(boolean r3) {
        nativeEnableReverbEx(this.engineCtx, r3);
    }

    public void enableSingingAutoTune(boolean r3) {
        nativeEnableSingingAutoTune(this.engineCtx, r3);
    }

    public void enableSoundPositionIndication(boolean r3) {
        nativeEnableSoundPositionIndication(this.engineCtx, r3);
    }

    public void enableVoiceBeautify(boolean r3) {
        nativeEnableVoiceBeautify(this.engineCtx, r3);
    }

    public long getkaraokeCurrentTime() {
        return nativeGetkaraokeCurrentTime(this.engineCtx);
    }

    public long getkaraokeTotalTime() {
        return nativeGetkaraokeTotalTime(this.engineCtx);
    }

    public boolean isHeadsetMode() {
        return true;
    }

    public void karaokePause() {
        nativeKaraokePause(this.engineCtx);
    }

    public void karaokeResume() {
        nativeKaraokeResume(this.engineCtx);
    }

    public void karaokeSeek(long r3) {
        nativeKaraokeSeek(this.engineCtx, r3);
    }

    public void karaokeStart() {
        nativeKaraokeStart(this.engineCtx);
    }

    public void karaokeStop() {
        nativeKaraokeStop(this.engineCtx);
    }

    public boolean oneKeySingingAutoTuneProcess(int r7, String r8, String r9) {
        return nativeOneKeySingingAutoTuneProcess(this.engineCtx, r7, r8, r9);
    }

    public boolean openScoreRefFile(String r3) {
        return nativeOpenScoreRefFile(this.engineCtx, r3);
    }

    public void openkaraokeAccompanyFiles(String r3, String r4) {
        nativeOpenkaraokeAccompanyFiles(this.engineCtx, r3, r4);
    }

    public void pauseKaraokeScore(boolean r3) {
        nativePauseKaraokeScore(this.engineCtx, r3);
    }

    public void resetKaraokeScore(long r3) {
        nativeResetKaraokeScore(this.engineCtx, r3);
    }

    public void setAudioEngineNotify(IAudioEngineNotify r1) {
        this.mAudioEngineNotify = r1;
    }

    public void setAudioSourceType(Constant.AudioSourceType r3) {
        nativeSetAudioSourceType(this.engineCtx, r3.ordinal());
    }

    public void setCompressor(int[] r3) {
        nativeSetCompressorParameter(this.engineCtx, r3);
    }

    public void setCurrentPlayingPosition(long r3) {
        nativeSetCurrentPlayingPosition(this.engineCtx, r3);
    }

    public void setEqualizerParameter(float[] r3) {
        nativeSetEqualizerParameter(this.engineCtx, r3);
    }

    public void setKaraokeFilePlayVolume(long r3) {
        nativeSetKaraokeFilePlayVolume(this.engineCtx, r3);
    }

    public void setKaraokeLineInfoFile(String r3) {
        nativeSetKaraokeLineInfoFile(this.engineCtx, r3);
    }

    public void setKaraokeListener(IKaraokeNewNotify r3) {
        YALog.info("AudioEngineSetKaraokeListener, notify: " + r3);
        this.mKaraokeNewNotify = r3;
    }

    public void setKaraokeScoreTimeRangeFile(String r3) {
        nativeSetKaraokeScoreTimeRangeFile(this.engineCtx, r3);
    }

    public void setLimiterParameter(float[] r3) {
        nativeSetLimiterParameter(this.engineCtx, r3);
    }

    public void setLocalVoicePitch(float r3) {
        nativeSetLocalVoicePitch(this.engineCtx, r3);
    }

    public void setLoudspeakerStatus(boolean r3) {
        nativeSetLoudspeakerStatus(this.engineCtx, r3);
    }

    public boolean setPlaybackModeOn(boolean r3) {
        return nativeSetPlaybackModeOn(this.engineCtx, r3);
    }

    public void setRecordBackgroundSoundVolume(int r3) {
        nativeSetRecordBackgroundSoundVolume(this.engineCtx, r3);
    }

    public boolean setRemoteStreamVolume(long r7, int r9) {
        return nativeSetRemoteStreamVolume(this.engineCtx, r7, r9);
    }

    public boolean setRemoteVoicePosition(long r9, int r11, int r12, float r13) {
        return nativeSetRemoteVoicePosition(this.engineCtx, r9, r11, r12, r13);
    }

    public void setReverbMode(Constant.ReverbMode r3) {
        int r4 = r3.ordinal();
        nativeSetReverbmode(this.engineCtx, r4);
    }

    public void setReverbParameter(float[] r3) {
        nativeSetReverbParamEx(this.engineCtx, r3);
    }

    public byte[] setScoreTimeRange(TimeRange[] r7, int r8) {
        return nativeSetScoreTimeRange(this.engineCtx, r7, r8);
    }

    public boolean setSingRefLyricFile(String r3) {
        return nativeSetSingRefLyricFile(this.engineCtx, r3);
    }

    public boolean setSingRefLyricTimeRange(TimeRange[] r7, int r8) {
        return nativeSetSingRefLyricTimeRange(this.engineCtx, r7, r8);
    }

    public boolean setSingRefMfccFile(String r3) {
        return nativeSetSingRefMfccFile(this.engineCtx, r3);
    }

    public boolean setSingRefPitchFile(String r3) {
        return nativeSetSingRefPitchFile(this.engineCtx, r3);
    }

    public void setVirtualMicVolume(int r3) {
        nativeSetVirtualMicVolume(this.engineCtx, r3);
    }

    public void setVirtualSpeakerVolume(int r3) {
        nativeSetVirtualSpeakerVolume(this.engineCtx, r3);
    }

    public void setVoiceBeautifyMode(Constant.VoiceBeautifyMode r7) {
        int r3 = r7.ordinal();
        nativeSetVoiceBeautifyMode(this.engineCtx, r3, 0.0f, 0.0f);
    }

    public void setVoiceChangeParameter(VoiceChangeParm r3) {
        nativeSetVoiceChangeParameter(this.engineCtx, r3);
    }

    public void setVoiceChangerMode(Constant.VoiceChangerMode r3) {
        int r4 = r3.ordinal();
        nativeSetVoiceChangerMode(this.engineCtx, r4);
    }

    public void setkaraokePitchTolerate(float r3, float r4) {
        nativeSetkaraokePitchTolerate(this.engineCtx, r3, r4);
    }

    @Override // com.yy.audioengine.IAudioEngine
    public void startAudioEngine(Constant.AudioEngineMode r3) {
        nativeStartAudioEngine(this.engineCtx, r3.ordinal());
    }

    public void startAudioPreview() {
        nativeStartAudioPreview(this.engineCtx);
    }

    public boolean startAudioSaver(String r7, Constant.AudioSaverMode r8, Constant.AudioSaverWriteFileMode r9) {
        int r4 = r8.ordinal();
        int r5 = r9.ordinal();
        return nativeStartAudioSaver(this.engineCtx, r7, r4, r5);
    }

    public void startCapture(IAudioCaptureNotify r3, Constant.EncoderType r4) {
        this.mCaptureNotify = r3;
        nativeStartCapture(this.engineCtx, r4.ordinal());
    }

    public boolean startInputDeviceTest() {
        return nativeStartInputDeviceTest(this.engineCtx);
    }

    public void startKaraokeScore(IKaraokeScoreNotify r3) {
        this.mKaraokeScoreNotify = r3;
        nativeStartKaraokeScore(this.engineCtx);
    }

    public boolean startOutputDeviceTest(String r3) {
        return nativeStartOutputDeviceTest(this.engineCtx, r3);
    }

    public void startPlayout(long r3, IAudioPullFrameNotify r5) {
        this.mPullFrameNotify = r5;
        nativeStartPlay(this.engineCtx, r3);
    }

    public void startPlayout2(long r3, IAudioRenderNotify r5) {
        this.mRenderNotify = r5;
        nativeStartPlay(this.engineCtx, r3);
    }

    public void startRecordBackgroundSound(MediaProjection r3) {
        nativeStartRecordBackgroundSound(this.engineCtx, r3);
    }

    public void startSpeechMsgPlayer(String r2, ISpeechMsgPlayerNotify r3) {
        SpeechMsgPlayer r0 = new SpeechMsgPlayer(r2);
        this.mSpeechMsgPlayer = r0;
        r0.init();
        this.mSpeechMsgPlayer.start(r3);
    }

    public void startSpeechMsgRecorder(String r8, SpeechMsgRecorder.SpeechMsgCodecType r9, int r10, ISpeechMsgRecorderNotify r11) {
        SpeechMsgRecorder r6 = new SpeechMsgRecorder(r8, 1, r9, r10);
        this.mSpeechMsgRecorder = r6;
        r6.init();
        this.mSpeechMsgRecorder.start(r11);
    }

    public void startWavDebugLogger(String r3) {
        nativeStartWavDebugLogger(this.engineCtx, r3);
    }

    @Override // com.yy.audioengine.IAudioEngine
    public void stopAudioEngine() {
        nativeStopAudioEngine(this.engineCtx);
    }

    public void stopAudioPreview() {
        nativeStopAudioPreview(this.engineCtx);
    }

    public boolean stopAudioSaver() {
        return nativeStopAudioSaver(this.engineCtx);
    }

    public void stopCapture() {
        nativeStopCapture(this.engineCtx);
    }

    public boolean stopInputDeviceTest() {
        return nativeStopInputDeviceTest(this.engineCtx);
    }

    public void stopKaraokeScore() {
        nativeStopKaraokeScore(this.engineCtx);
    }

    public boolean stopOutputDeviceTest() {
        return nativeStopOutputDeviceTest(this.engineCtx);
    }

    public void stopPlayout(long r3) {
        nativeStopPlay(this.engineCtx, r3);
    }

    public void stopRecordBackgroundSound() {
        nativeStopRecordBackgroundSound(this.engineCtx);
    }

    public void stopSpeechMsgPlayer() {
        this.mSpeechMsgPlayer.stop();
        this.mSpeechMsgPlayer.destroy();
    }

    public void stopSpeechMsgRecorder() {
        this.mSpeechMsgRecorder.stop();
        this.mSpeechMsgRecorder.destroy();
        this.mSpeechMsgRecorder = null;
    }

    public void stopWavDebugLogger() {
        nativeStopWavDebugLogger(this.engineCtx);
    }
}
