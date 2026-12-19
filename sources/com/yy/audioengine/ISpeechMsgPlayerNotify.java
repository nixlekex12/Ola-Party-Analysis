package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface ISpeechMsgPlayerNotify {
    void onAudioPlayError();

    void onAudioPlayStatus(long r1, long r3, long r5);

    void onFirstStartPlayData();

    void onReachMaxPlayTime(long r1, long r3);

    void onStopPlayData(long r1, long r3);
}
