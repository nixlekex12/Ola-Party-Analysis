package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IKaraokeNotify {
    void onKaraokeCurrentPlayVolume(long r1, long r3, long r5);

    void onKaraokeCurrentRecordVolume(long r1, long r3);

    void onKaraokeFirstPlayData();

    void onKaraokeInitError();

    void onKaraokePitch(byte r1, long r2, long r4, long r6);

    void onKaraokePlayEnd();

    void onKaraokeScore(byte r1, long r2);
}
