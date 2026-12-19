package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioFileMixer {
    private long mAudioFileMixerCtx;
    private IFileMixerNotify mNotify;

    public AudioFileMixer() {
        this.mAudioFileMixerCtx = nativeCreateAudioFileMixer(this);
    }

    private native long nativeCreateAudioFileMixer(Object r1);

    private native long nativeCreateMixerPoint(long r1);

    private native long nativeDestroy(long r1);

    private native void nativeSetMusicPoint(long r1, long r3);

    private native void nativeSetVoicePoint(long r1, long r3);

    private native boolean nativeStart(long r1, String r3);

    private native void nativeStop(long r1);

    public AudioFileMixerPoint createMixerPoint() {
        return new AudioFileMixerPoint(nativeCreateMixerPoint(this.mAudioFileMixerCtx));
    }

    public void destroy() {
        this.mAudioFileMixerCtx = nativeDestroy(this.mAudioFileMixerCtx);
    }

    public void onFileMixerStateEvent(long r2, long r4) {
        IFileMixerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onFileMixerState(r2, r4);
        return;
    }

    public void onFinishMixerEvent() {
        IFileMixerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onFinishMixer();
        return;
    }

    public void registerNotify(IFileMixerNotify r1) {
        this.mNotify = r1;
    }

    public void setMusicPoint(long r3) {
        nativeSetMusicPoint(this.mAudioFileMixerCtx, r3);
    }

    public void setVoicePoint(long r3) {
        nativeSetVoicePoint(this.mAudioFileMixerCtx, r3);
    }

    public boolean start(String r3) {
        return nativeStart(this.mAudioFileMixerCtx, r3);
    }

    public void stop() {
        nativeStop(this.mAudioFileMixerCtx);
    }
}
