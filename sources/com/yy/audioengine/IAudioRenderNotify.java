package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioRenderNotify {
    void onAudioVolumeData(int r1);

    IAudioRenderInfo onRenderAudioData(int r1, int r2, int r3);

    IAudioRenderFormatInfo onRenderAudioFormatChange(int r1, int r2);
}
