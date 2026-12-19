package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioPlayBackAndMixNotify {
    void fileMixerProgress(long r1, long r3);

    void finishMixer();

    void playBackEnd();

    void playBackProgress(int r1, long r2, long r4);
}
