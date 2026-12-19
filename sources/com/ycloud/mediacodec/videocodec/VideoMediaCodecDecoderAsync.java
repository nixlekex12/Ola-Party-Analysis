package com.ycloud.mediacodec.videocodec;

import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.mediacodec.AbstractMediaCodecDecoderAsync;

/* JADX INFO: loaded from: classes4.dex */
public class VideoMediaCodecDecoderAsync extends AbstractMediaCodecDecoderAsync {
    public VideoMediaCodecDecoderAsync(MediaFormat r1, Surface r2, AbstractMediaCodecDecoderAsync.ISampleBufferQueue r3) {
        super(r3);
        startDecode(r1, r2);
    }
}
