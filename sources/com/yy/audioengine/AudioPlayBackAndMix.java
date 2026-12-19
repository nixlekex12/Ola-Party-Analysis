package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioPlayBackAndMix implements IFilePlayerNotify, IFileMixerNotify {
    private static String TAG = "[AudioPlayBackAndMix]";
    private String mAacOutPath;
    private FilePlayer mAccompanyFilePlayer;
    private AudioFileMixerPoint mAccompanyPoint;
    private AudioFileMixer mAudioFileMixer;
    private IAudioPlayBackAndMixNotify mNotify;
    private FilePlayer mVoicePlayer;
    private AudioFileMixerPoint mVoicePoint;

    static {
    }

    public AudioPlayBackAndMix() {
    }

    static /* synthetic */ IAudioPlayBackAndMixNotify access$000(AudioPlayBackAndMix r0) {
        return r0.mNotify;
    }

    public void destroy() {
        YALog.info(TAG + "destroy....");
        FilePlayer r0 = this.mAccompanyFilePlayer;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mAccompanyFilePlayer = null;
    L5:
        FilePlayer r1 = this.mVoicePlayer;
        if (r1 == null) goto L8;
        r1.destroy();
        this.mVoicePlayer = null;
    L8:
        AudioFileMixerPoint r2 = this.mVoicePoint;
        if (r2 == null) goto L11;
        r2.close();
        this.mVoicePoint = null;
    L11:
        AudioFileMixerPoint r3 = this.mAccompanyPoint;
        if (r3 == null) goto L14;
        r3.close();
        this.mVoicePoint = null;
    L14:
        AudioFileMixer r4 = this.mAudioFileMixer;
        if (r4 == null) goto L17;
        r4.destroy();
        this.mAudioFileMixer = null;
    L17:
        this.mNotify = null;
    }

    public void initWithOutputAACPath(String r3) {
        YALog.info(TAG + "initWithOutputAACPath: " + r3);
        this.mAacOutPath = r3;
        this.mVoicePlayer = new FilePlayer();
        this.mAccompanyFilePlayer = new FilePlayer();
        this.mVoicePlayer.enableVolumeNotify(true);
        this.mAccompanyFilePlayer.enableVolumeNotify(true);
        AudioFileMixer r4 = new AudioFileMixer();
        this.mAudioFileMixer = r4;
        r4.registerNotify(this);
    }

    @Override // com.yy.audioengine.IFileMixerNotify
    public void onFileMixerState(long r2, long r4) {
        IAudioPlayBackAndMixNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.fileMixerProgress(r2, r4);
        return;
    }

    @Override // com.yy.audioengine.IFileMixerNotify
    public void onFinishMixer() {
        YALog.info(TAG + "OnFinishMixer....");
        MainHandler.getInstance().post(new AnonymousClass1(this));
    }

    @Override // com.yy.audioengine.IFilePlayerNotify
    public void onPlayerEnd() {
        YALog.info(TAG + "OnPlayerEnd....");
        MainHandler.getInstance().post(new AnonymousClass2(this));
    }

    @Override // com.yy.audioengine.IFilePlayerNotify
    public void onPlayerVolume(int r7, long r8, long r10) {
        IAudioPlayBackAndMixNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.playBackProgress(r7, r8, r10);
        return;
    }

    public void pausePlay() {
        YALog.info(TAG + "pausePlay....");
        FilePlayer r0 = this.mVoicePlayer;
        if (r0 == null) goto L5;
        r0.pause();
    L5:
        FilePlayer r1 = this.mAccompanyFilePlayer;
        if (r1 == null) goto L9;
        r1.pause();
        return;
    }

    public void resumePlay() {
        YALog.info(TAG + "resumePlay....");
        FilePlayer r0 = this.mVoicePlayer;
        if (r0 == null) goto L5;
        r0.resume();
    L5:
        FilePlayer r1 = this.mAccompanyFilePlayer;
        if (r1 == null) goto L9;
        r1.resume();
        return;
    }

    public void setAccompanyFilePath(String r3) {
        YALog.info(TAG + "setAccompanyFilePath....: " + r3);
        this.mAccompanyFilePlayer.open(r3);
        AudioFileMixerPoint r0 = this.mAccompanyPoint;
        if (r0 == null) goto L5;
        r0.close();
        this.mAccompanyPoint = null;
    L5:
        AudioFileMixerPoint r1 = this.mAudioFileMixer.createMixerPoint();
        if (r1.open(r3) == false) goto L8;
        this.mAccompanyPoint = r1;
        return;
    L8:
        r1.close();
    }

    public void setAudioPlayBackAndMixNotify(IAudioPlayBackAndMixNotify r1) {
        this.mNotify = r1;
    }

    public void setVoiceFilePath(String r3) {
        YALog.info(TAG + "setVoiceFilePath....: " + r3);
        this.mVoicePlayer.open(r3);
        this.mVoicePlayer.registerNotify(this);
        AudioFileMixerPoint r0 = this.mVoicePoint;
        if (r0 == null) goto L5;
        r0.close();
        this.mVoicePoint = null;
    L5:
        AudioFileMixerPoint r1 = this.mAudioFileMixer.createMixerPoint();
        if (r1.open(r3) == false) goto L8;
        this.mVoicePoint = r1;
        return;
    L8:
        r1.close();
    }

    public void startMixVoice() {
        YALog.info(TAG + "startMixVoice....");
        AudioFileMixer r0 = this.mAudioFileMixer;
        if (r0 == null) goto L6;
        r0.start(this.mAacOutPath);
        return;
    }

    public void startPlay() {
        YALog.info(TAG + "startPlay....");
        FilePlayer r0 = this.mVoicePlayer;
        if (r0 == null) goto L5;
        r0.play();
    L5:
        FilePlayer r1 = this.mAccompanyFilePlayer;
        if (r1 == null) goto L9;
        r1.play();
        return;
    }

    public void stopMixVoice() {
        YALog.info(TAG + "stopMixVoice....");
        AudioFileMixer r0 = this.mAudioFileMixer;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    public void stopPlay() {
        YALog.info(TAG + "stopPlay....");
        FilePlayer r0 = this.mVoicePlayer;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        FilePlayer r1 = this.mAccompanyFilePlayer;
        if (r1 == null) goto L9;
        r1.stop();
        return;
    }
}
