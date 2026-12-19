package com.ycloud.mediafilters;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractVideoDecoderFilter extends AbstractYYMediaFilter {
    protected MediaFormat mMediaFormat;

    public AbstractVideoDecoderFilter() {
    }

    public void initDecoder(MediaFormat r1) {
        this.mMediaFormat = r1;
    }

    public void releaseDecoder() {
    }
}
