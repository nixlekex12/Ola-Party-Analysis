package com.ycloud.mediacodec.format;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaFormatStrategy {
    MediaFormat createAudioOutputFormat(MediaFormat r1);

    MediaFormat createVideoOutputFormat(MediaFormat r1);

    void setBitrate(int r1);

    void setDemension(int r1, int r2);

    void setFrameRate(int r1);

    void setGopSize(int r1);
}
