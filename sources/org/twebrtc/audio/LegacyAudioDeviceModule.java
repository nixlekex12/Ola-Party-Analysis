package org.twebrtc.audio;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public class LegacyAudioDeviceModule implements AudioDeviceModule {
    public LegacyAudioDeviceModule() {
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        return 0;
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void release() {
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean r1) {
        org.twebrtc.voiceengine.WebRtcAudioRecord.setMicrophoneMute(r1);
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void setSpeakerMute(boolean r1) {
        org.twebrtc.voiceengine.WebRtcAudioTrack.setSpeakerMute(r1);
    }
}
