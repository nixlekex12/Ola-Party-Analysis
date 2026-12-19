package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IPcmPlayerNotify {
    void onPlayerVolume(int r1, int r2);

    IAudioPullPcmInfo onPullAudioPcmData(int r1);
}
