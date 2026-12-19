package com.yy.mediaframework.api;

import com.yy.mediaframework.base.VideoEncoderType;

/* JADX INFO: loaded from: classes8.dex */
public final class YMFVideoEncodeFrame {
    public byte[] data;
    public long dts;
    public VideoEncoderType encodeType;
    public byte[] extraData;
    public int extraDataLen;
    public int frameType;
    public int height;
    public int len;
    public long pts;
    public int streamId;
    public int svcSid;
    public int svcTid;
    public int width;
    public byte[] yySeiData;

    public YMFVideoEncodeFrame() {
    }
}
