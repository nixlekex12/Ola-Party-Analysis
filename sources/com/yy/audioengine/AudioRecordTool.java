package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioRecordTool implements IFilePlayerNotify, ISpeechMsgRecorderNotify {
    private static String TAG = "[AudioRecordTool]";
    private FilePlayer mAccompanyFilePlayer;
    private IAudioRecordToolNotify mNotify;
    private SpeechMsgRecorder mRecorder;

    static {
    }

    public AudioRecordTool() {
    }

    static /* synthetic */ IAudioRecordToolNotify access$000(AudioRecordTool r0) {
        return r0.mNotify;
    }

    public void destroy() {
        YALog.info(TAG + "destroy...");
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mRecorder = null;
    L5:
        FilePlayer r1 = this.mAccompanyFilePlayer;
        if (r1 == null) goto L8;
        r1.destroy();
        this.mAccompanyFilePlayer = null;
    L8:
        this.mNotify = null;
    }

    public void initWithAccompanyPath(String r3) {
        YALog.info(TAG + "initWithAccompanyPath: " + r3);
        FilePlayer r0 = new FilePlayer();
        this.mAccompanyFilePlayer = r0;
        r0.enableVolumeNotify(true);
        this.mAccompanyFilePlayer.open(r3);
    }

    @Override // com.yy.audioengine.ISpeechMsgRecorderNotify
    public void onAudioRecordError(final Constant.AudioDeviceErrorType r3) {
        MainHandler.getInstance().post(new AnonymousClass2(this, r3));
    }

    @Override // com.yy.audioengine.ISpeechMsgRecorderNotify
    public void onAudioVolumeVisual(long r2, long r4) {
        IAudioRecordToolNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.voiceRecordVolume(r4, r2);
        return;
    }

    @Override // com.yy.audioengine.ISpeechMsgRecorderNotify
    public void onGetFirstRecordData() {
        IAudioRecordToolNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onGetFirstRecordData();
        return;
    }

    @Override // com.yy.audioengine.IFilePlayerNotify
    public void onPlayerEnd() {
        YALog.info(TAG + "OnPlayerEnd...");
        MainHandler.getInstance().post(new AnonymousClass1(this));
    }

    @Override // com.yy.audioengine.IFilePlayerNotify
    public void onPlayerVolume(int r8, long r9, long r11) {
        IAudioRecordToolNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.accompanyPlayVolume(r8, r9, r11);
        return;
    }

    @Override // com.yy.audioengine.ISpeechMsgRecorderNotify
    public void onReachMaxDuration(long r3, long r5) {
        YALog.info(TAG + "OnReachMaxDuration, recordTime: " + r3 + " ,maxDuration: " + r5);
        MainHandler.getInstance().post(new AnonymousClass3(this));
    }

    @Override // com.yy.audioengine.ISpeechMsgRecorderNotify
    public void onStopRecordData(long r2, long r4) {
        IAudioRecordToolNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onStopRecordData(r2, r4);
        return;
    }

    public void pauseAccompany() {
        YALog.info(TAG + "pauseAccompany...");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.fakePause();
        return;
    }

    public void pauseRecord() {
        YALog.info(TAG + "pauseRecord...");
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    public void resumeAccompany() {
        YALog.info(TAG + "resumeAccompany...");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    public void resumeRecord() {
        YALog.info(TAG + "resumeRecord...");
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    public void seekAccompany(long r3) {
        YALog.info(TAG + "seekAccompany...");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.seek(r3);
        return;
    }

    public void setAccompanyVolume(int r4) {
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.setPlayerVolume(r4);
        return;
    }

    public void setAcmpyWavFilePath(String r3) {
        YALog.info(TAG + "setAcmpyWavFilePath: " + r3);
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.startSaver(r3);
        return;
    }

    public void setAudioRecordToolNotify(IAudioRecordToolNotify r3) {
        YALog.info(TAG + "setAudioRecordToolNotify...");
        this.mNotify = r3;
    }

    public void setVoiceFilePath(String r8) {
        YALog.info(TAG + "setVoiceFilePath: " + r8);
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mRecorder = null;
    L5:
        SpeechMsgRecorder r1 = new SpeechMsgRecorder(r8, 0, SpeechMsgRecorder.SpeechMsgCodecType.SpeechMsgCodecWav, 600000);
        this.mRecorder = r1;
        r1.init();
    }

    public void setVoiceVolume(int r4) {
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L6;
        r0.setVolume(r4);
        return;
    }

    public void startPlayAccompany() {
        YALog.info(TAG + "startPlayAccompany...");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.registerNotify(this);
        this.mAccompanyFilePlayer.play();
        this.mAccompanyFilePlayer.enableLoopPlay(true);
        return;
    }

    public void startRecord() {
        YALog.info(TAG + "startRecord...");
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L6;
        r0.start(this);
        return;
    }

    public void stopAccompany() {
        YALog.info(TAG + "stopAccompany...");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L6;
        r0.stop();
        this.mAccompanyFilePlayer.stopSaver();
        return;
    }

    public void stopRecord() {
        YALog.info(TAG + "stopRecord...");
        SpeechMsgRecorder r0 = this.mRecorder;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
