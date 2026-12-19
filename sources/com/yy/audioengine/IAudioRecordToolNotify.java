package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioRecordToolNotify {
    void accompanyPlayEnd();

    void accompanyPlayVolume(long r1, long r3, long r5);

    void onAudioRecordError(Constant.AudioDeviceErrorType r1);

    void onGetFirstRecordData();

    void onReachMaxDuration();

    void onStopRecordData(long r1, long r3);

    void voiceRecordVolume(long r1, long r3);
}
