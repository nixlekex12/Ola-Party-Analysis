package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class AudioTrack extends MediaStreamTrack {
    public AudioTrack(long r1) {
        super(r1);
    }

    public static native void nativeSetVolume(long r0, double r2);

    public long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }

    public void setVolume(double r3) {
        nativeSetVolume(getNativeAudioTrack(), r3);
    }
}
