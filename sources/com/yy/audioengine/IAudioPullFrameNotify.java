package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioPullFrameNotify {
    IAudioPullFrameInfo onPullAudioFrame(long r1, boolean r3, boolean r4, boolean r5, boolean r6, double r7, double r9, double r11);

    boolean onPullAudioVolume(int r1, int r2);
}
