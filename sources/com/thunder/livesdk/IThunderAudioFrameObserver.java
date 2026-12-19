package com.thunder.livesdk;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IThunderAudioFrameObserver {
    public IThunderAudioFrameObserver() {
    }

    public boolean OnPlaybackAudioFrameBeforeMixingWithVadResult(String r1, ByteBuffer r2, int r3, int r4, int r5, int r6, boolean r7) {
        return true;
    }

    public boolean onMixedAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5, long r6) {
        return true;
    }

    public boolean onPlaybackAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5) {
        return true;
    }

    public boolean onPlaybackAudioFrameBeforeMixing(String r1, ByteBuffer r2, int r3, int r4, int r5, int r6) {
        return true;
    }

    public boolean onRecordAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5) {
        return true;
    }
}
