package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface ISpeechMsgRecorderNotify {
    void onAudioRecordError(Constant.AudioDeviceErrorType r1);

    void onAudioVolumeVisual(long r1, long r3);

    void onGetFirstRecordData();

    void onReachMaxDuration(long r1, long r3);

    void onStopRecordData(long r1, long r3);
}
