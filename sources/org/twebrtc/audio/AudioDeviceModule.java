package org.twebrtc.audio;

/* JADX INFO: loaded from: classes12.dex */
public interface AudioDeviceModule {
    long getNativeAudioDeviceModulePointer();

    void release();

    void setMicrophoneMute(boolean r1);

    void setSpeakerMute(boolean r1);
}
