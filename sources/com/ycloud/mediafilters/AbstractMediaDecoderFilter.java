package com.ycloud.mediafilters;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractMediaDecoderFilter extends AbstractYYMediaFilter {
    protected MediaFormat mMediaFormat;

    public AbstractMediaDecoderFilter() {
    }

    public void decodeFrame() {
    }

    public void initDecoder(MediaFormat r1) {
        this.mMediaFormat = r1;
    }

    public void releaseDecoder() {
    }
}
