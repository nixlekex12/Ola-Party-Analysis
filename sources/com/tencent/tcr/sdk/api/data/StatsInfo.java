package com.tencent.tcr.sdk.api.data;

/* JADX INFO: loaded from: classes4.dex */
public class StatsInfo {
    public long audioRecvBitrate;
    public long audioSentBitrate;
    public long bitrate;
    public String codecName;
    public String cpu;
    public long fps;
    public long framesDecoded;
    public long framesDropped;
    public long framesReceived;
    public String gpu;
    public int lastDecodeMs;
    public long nackCount;
    public int packetLost;
    public long packetReceived;
    public long rtt;
    public long videoFreezeCount;
    public double videoFreezeDuration;
    public long videoRecvBitrate;
    public long videoSentBitrate;

    public StatsInfo(String r4, String r5, long r6, long r8, long r10, long r12, long r14, long r16, long r18, int r20, long r21, double r23, int r25, long r26, long r28, long r30, long r32, long r34, String r36) {
        this.cpu = r4;
        this.gpu = r5;
        this.fps = r6;
        this.rtt = r8;
        this.bitrate = r10;
        this.audioRecvBitrate = r12;
        this.videoRecvBitrate = r14;
        this.audioSentBitrate = r16;
        this.videoSentBitrate = r18;
        this.packetLost = r20;
        this.videoFreezeCount = r21;
        this.videoFreezeDuration = r23;
        this.lastDecodeMs = r25;
        this.packetReceived = r26;
        this.framesDecoded = r28;
        this.framesDropped = r30;
        this.framesReceived = r32;
        this.nackCount = r34;
        this.codecName = r36;
    }
}
