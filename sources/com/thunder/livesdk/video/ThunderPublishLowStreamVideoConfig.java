package com.thunder.livesdk.video;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderPublishLowStreamVideoConfig {
    public int encodeBitrate;
    public int encodeFrameRate;
    public int encodeResolutionHeight;
    public int encodeResolutionWidth;
    public int type;

    public ThunderPublishLowStreamVideoConfig() {
        this.type = 1;
    }

    public String toString() {
        return "lowStream{encW=" + this.encodeResolutionWidth + " encH=" + this.encodeResolutionHeight + " fps=" + this.encodeFrameRate + " bitrate=" + this.encodeBitrate + " type=" + this.type + "}";
    }
}
