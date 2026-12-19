package com.yy.mediaframework.model;

/* JADX INFO: loaded from: classes9.dex */
public class ExternalDecodeInfo {
    public final long m_dts;
    public final int m_frameType;
    public final int m_heigth;
    public final long m_pts;
    public final long m_streamId;
    public final byte[] m_video;
    public final int m_width;
    public final byte[] pps;
    public final byte[] sps;

    public ExternalDecodeInfo(int r1, int r2, int r3, long r4, long r6, long r8, byte[] r10, byte[] r11, byte[] r12) {
        this.m_frameType = r1;
        this.m_width = r2;
        this.m_heigth = r3;
        this.m_dts = r4;
        this.m_pts = r6;
        this.m_streamId = r8;
        this.m_video = r12;
        this.pps = r11;
        this.sps = r10;
    }

    public DecodeVideoConfig convertToConfig() {
        DecodeVideoConfig r0 = new DecodeVideoConfig();
        r0.height = this.m_heigth;
        r0.width = this.m_width;
        r0.pps = this.pps;
        r0.sps = this.sps;
        r0.streamId = this.m_streamId;
        return r0;
    }

    public DecodeVideoSample convertToStreamInfo() {
        DecodeVideoSample r0 = new DecodeVideoSample();
        byte[] r1 = this.m_video;
        r0.data = r1;
        r0.dts = this.m_dts;
        r0.pts = this.m_pts;
        r0.height = this.m_heigth;
        r0.width = this.m_width;
        r0.frameType = this.m_frameType;
        r0.streamId = this.m_streamId;
        if (r1 == null) goto L5;
        r0.dataLenght = r1.length;
    L5:
        return r0;
    }
}
