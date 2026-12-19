package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioCaptureNotify {
    void onCaptureAudioVolume(int r1);

    void onEncodedAudioData(byte[] r1, long r2, int r4, int r5);
}
