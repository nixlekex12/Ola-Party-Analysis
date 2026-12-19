package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class CustomTranscodingOptions {
    public int audioBitrate;
    public int audioChannel;
    public int audioCodecType;
    public int audioSample;
    public int videoBitrate;
    public int videoCodecType;
    public int videoFps;
    public int videoGop;
    public int videoHeight;
    public int videoWidth;

    public CustomTranscodingOptions() {
        this.audioSample = 41000;
        this.audioBitrate = 64;
        this.audioChannel = 2;
    }
}
