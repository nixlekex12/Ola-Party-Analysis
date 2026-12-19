package com.yy.audioengine;

import android.os.Build;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class KaraokePlayBack {
    private static String TAG = "[KaraokePlayBack]";
    private long mCtx;
    private IKaraokePlaybackNotify mNotify;

    static {
    }

    public KaraokePlayBack() {
    }

    static /* synthetic */ IKaraokePlaybackNotify access$000(KaraokePlayBack r0) {
        return r0.mNotify;
    }

    private native boolean nativeChooseAutoToneFilePlayer(long r1, boolean r3);

    private native long nativeCreateKaraokePlayBack(Object r1);

    private native void nativeDestroyKaraokePlayBack(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableDenoise(long r1, boolean r3);

    private native void nativeEnableDrc(long r1, boolean r3);

    private native void nativeEnableEqualizer(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnableReverbNew(long r1, boolean r3);

    private native long nativeGetCurrentPlayerTime(long r1);

    private native long nativeGetTotalPlayBackTime(long r1);

    private native boolean nativeIsAutoToneFilePlaying(long r1);

    private native boolean nativeOpen(long r1, String r3, String r4);

    private native boolean nativeOpenAutoToneFilePlayer(long r1, String r3);

    private native void nativePause(long r1);

    private native void nativePlay(long r1);

    private native void nativeResume(long r1);

    private native boolean nativeSeek(long r1, long r3);

    private native void nativeSetAccompanyVolume(long r1, int r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetEqGains(long r1, float[] r3);

    private native void nativeSetEtbValue(long r1, int r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetReverbNewParam(long r1, float[] r3);

    private native void nativeSetTone(long r1, int r3);

    private native void nativeSetVoiceOffset(long r1, int r3);

    private native void nativeSetVoiceVolume(long r1, int r3);

    private native void nativeStop(long r1);

    private native boolean nativeStopAutoToneFilePlayer(long r1);

    private void onPlayerEnd() {
        YALog.info(TAG + "OnPlayerEnd...");
        MainHandler.getInstance().post(new AnonymousClass1(this));
    }

    private void onPlayerVolume(long r7, final long r9, final long r11) {
        MainHandler.getInstance().post(new AnonymousClass2(this, r9, r11));
    }

    public void chooseAutoToneFilePlayer(boolean r3) {
        YALog.info(TAG + "ChooseAutoToneFilePlayer, isAutoTonePlay: " + r3);
        nativeChooseAutoToneFilePlayer(this.mCtx, r3);
    }

    public void destroy() {
        YALog.info(TAG + "Destroy.....");
        nativeDestroyKaraokePlayBack(this.mCtx);
        this.mCtx = 0;
        this.mNotify = null;
        if (AudioConfig.isEnableLowLatencyPlayBack() == false) goto L6;
        IAudioLibJniInit.enableAndroidOpenSlEs(false);
    L6:
        if (Build.MODEL.equalsIgnoreCase("A1601") == false) goto L9;
        YALog.info(TAG + "Destroy, oppo A1601 disable openslesout....");
        IAudioLibJniInit.enableAndroidOpenSlEs(false);
        return;
    }

    public void enableCompressor(boolean r3) {
        YALog.info(TAG + "EnableCompressor. enable: " + r3);
        nativeEnableCompressor(this.mCtx, r3);
    }

    public void enableDenoise(boolean r3) {
        YALog.info(TAG + "EnableDenoise: " + r3);
        nativeEnableDenoise(this.mCtx, r3);
    }

    public void enableDrc(boolean r3) {
        YALog.info(TAG + "EnableDrc: " + r3);
        nativeEnableDrc(this.mCtx, r3);
    }

    public void enableEqualizer(boolean r3) {
        YALog.info(TAG + "EnableEqualizer. enable: " + r3);
        nativeEnableEqualizer(this.mCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        YALog.info(TAG + "EnableLimiter. enable: " + r3);
        nativeEnableLimiter(this.mCtx, r3);
    }

    public void enableLoopPlay(boolean r1) {
    }

    public void enableReverbNew(boolean r3) {
        YALog.info(TAG + "EnableReverbNew. enable: " + r3);
        nativeEnableReverbNew(this.mCtx, r3);
    }

    public long getCurrentPlayBackTimeMs() {
        return nativeGetCurrentPlayerTime(this.mCtx);
    }

    public long getTotalPlayBackTimeMs() {
        return nativeGetTotalPlayBackTime(this.mCtx);
    }

    public void init() {
        YALog.info(TAG + "Init...IsEnableLowLatencyPlayBack: " + AudioConfig.isEnableLowLatencyPlayBack());
        if (AudioConfig.isEnableLowLatencyPlayBack() == false) goto L6;
        IAudioLibJniInit.enableAndroidOpenSlEs(true);
    L6:
        if (Build.MODEL.equalsIgnoreCase("A1601") == false) goto L8;
        YALog.info(TAG + "Init, oppo A1601 enable openslesout....");
        IAudioLibJniInit.enableAndroidOpenSlEs(true);
    L8:
        this.mCtx = nativeCreateKaraokePlayBack(this);
    }

    public boolean isAutoToneFilePlaying() {
        return nativeIsAutoToneFilePlaying(this.mCtx);
    }

    public boolean open(String r3, String r4) {
        YALog.info(TAG + "Open, voiceFile: " + r3 + " ,accompanyFile: " + r4);
        return nativeOpen(this.mCtx, r3, r4);
    }

    public boolean openAutoToneFilePlayer(String r4) {
        boolean r0 = nativeOpenAutoToneFilePlayer(this.mCtx, r4);
        YALog.info(TAG + "OpenAutoToneFilePlayer: " + r4 + " ,res: " + r0);
        return r0;
    }

    public void pause() {
        YALog.info(TAG + "Pause.....");
        nativePause(this.mCtx);
    }

    public void play() {
        YALog.info(TAG + "Play.....");
        nativePlay(this.mCtx);
    }

    public void resume() {
        YALog.info(TAG + "Resume.....");
        nativeResume(this.mCtx);
    }

    public void seek(long r3) {
        YALog.info(TAG + "Seek, seekTime: " + r3);
        nativeSeek(this.mCtx, r3);
    }

    public void setAccompanyVolume(int r3) {
        YALog.info(TAG + "SetAccompanyVolume: " + r3);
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
        YALog.info(TAG + "SetEtbValue: " + r3);
        nativeSetEtbValue(this.mCtx, r3);
    }

    public void setKaraokePlaybackNotify(IKaraokePlaybackNotify r3) {
        YALog.info(TAG + "setKaraokePlaybackNotify: " + r3);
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
        YALog.info(TAG + "SetTone: " + r3);
        nativeSetTone(this.mCtx, r3);
    }

    public void setVoiceOffset(int r3) {
        YALog.info(TAG + "SetVoiceOffset: " + r3);
        nativeSetVoiceOffset(this.mCtx, r3);
    }

    public void setVoiceVolume(int r3) {
        YALog.info(TAG + "SetVoiceVolume: " + r3);
        nativeSetVoiceVolume(this.mCtx, r3);
    }

    public void stop() {
        YALog.info(TAG + "Stop.....");
        nativeStop(this.mCtx);
    }

    public boolean stopAutoToneFilePlayer() {
        YALog.info(TAG + "StopAutoToneFilePlayer...");
        return nativeStopAutoToneFilePlayer(this.mCtx);
    }
}
