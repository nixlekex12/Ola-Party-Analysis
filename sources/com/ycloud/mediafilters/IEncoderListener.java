package com.ycloud.mediafilters;

import com.ycloud.mediacodec.VideoEncoderType;

/* JADX INFO: loaded from: classes4.dex */
public interface IEncoderListener {
    void onEncodeEncParam(String r1);

    void onEncodeFirstFrame();

    void onEncodeFrameData(byte[] r1, int r2, long r3, long r5, int r7, VideoEncoderType r8);

    void onEncodeResolution(int r1, int r2);

    void onEncodeStat(int r1, int r2);
}
