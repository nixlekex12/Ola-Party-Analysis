package com.thunder.livesdk.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface IAudioFrameObserver {
    boolean onPlaybackAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5);

    boolean onPlaybackAudioFrameBeforeMixing(String r1, ByteBuffer r2, int r3, int r4, int r5, int r6);

    boolean onRecordAudioFrame(ByteBuffer r1, int r2, int r3, int r4, int r5);
}
