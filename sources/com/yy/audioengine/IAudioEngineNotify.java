package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioEngineNotify {
    void onAudioCaptureError(Constant.AudioDeviceErrorType r1);

    void onAudioModeChange();

    void onAudioRenderError(Constant.AudioDeviceErrorType r1);

    void onHeadsetPlug(boolean r1);

    void onReceivePhoneCall(boolean r1);
}
