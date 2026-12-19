package com.ycloud.mediacodec.compat;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaCodecBufferCompatWrapper {
    final ByteBuffer[] mInputBuffers;
    final MediaCodec mMediaCodec;
    final ByteBuffer[] mOutputBuffers;

    public MediaCodecBufferCompatWrapper(MediaCodec r1) {
        this.mMediaCodec = r1;
        this.mOutputBuffers = null;
        this.mInputBuffers = null;
    }

    public ByteBuffer getInputBuffer(int r2) {
        return this.mMediaCodec.getInputBuffer(r2);
    }

    public ByteBuffer getOutputBuffer(int r2) {
        return this.mMediaCodec.getOutputBuffer(r2);
    }
}
