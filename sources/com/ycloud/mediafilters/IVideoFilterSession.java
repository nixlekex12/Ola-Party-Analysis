package com.ycloud.mediafilters;

import com.ycloud.mediacodec.VideoEncoderConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface IVideoFilterSession {
    void setEncoderConfig(VideoEncoderConfig r1);

    void setEncoderListener(IEncoderListener r1);

    void startEncoder();

    void stopAndRelease();

    void stopEncoder();
}
