package com.tencent.tcr.sdk.api;

/* JADX INFO: loaded from: classes4.dex */
public interface AudioSink {
    void onAudioData(byte[] r1, int r2, int r3);

    void onAudioFormat(int r1, int r2, int r3);
}
