package com.thunder.livesdk.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class AudioFrameObserver implements IAudioFrameObserver {
    public AudioFrameObserver() {
    }

    public boolean onMixedAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5, long r6) {
        return false;
    }

    @Override // com.thunder.livesdk.audio.IAudioFrameObserver
    public boolean onPlaybackAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5) {
        return false;
    }

    @Override // com.thunder.livesdk.audio.IAudioFrameObserver
    public boolean onPlaybackAudioFrameBeforeMixing(String r1, ByteBuffer r2, int r3, int r4, int r5, int r6) {
        return false;
    }

    @Override // com.thunder.livesdk.audio.IAudioFrameObserver
    public boolean onRecordAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5) {
        return false;
    }
}
