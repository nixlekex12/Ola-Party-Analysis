package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public interface IKaraokeNewNotify {
    void OnKaraokePlayAndRecordVolume(long r1, long r3, long r5);

    void OnKaraokePlayStatus(long r1, long r3);

    void OnKaraokeRecordPitch(int r1, long r2);

    void OnKaraokeScoreOfLastLine(int r1, int r2, int r3, long r4);
}
