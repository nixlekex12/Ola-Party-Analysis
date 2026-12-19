package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class AudioSource extends MediaSource {
    public AudioSource(long r1) {
        super(r1);
    }

    public long getNativeAudioSource() {
        return getNativeMediaSource();
    }
}
