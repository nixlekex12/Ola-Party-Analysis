package com.ycloud.svplayer;

import android.annotation.TargetApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class CodecBufferCompatWrapper {
    final ICodec mCodec;
    final ByteBuffer[] mInputBuffers;
    final ByteBuffer[] mOutputBuffers;

    public CodecBufferCompatWrapper(ICodec r2) {
        this.mCodec = r2;
        if ((r2 instanceof MediaCodecWrapper) == false) goto L5;
    L7:
        this.mOutputBuffers = null;
        this.mInputBuffers = null;
        return;
    L5:
        if ((r2 instanceof MediaCodecWrapperCompositor) == false) goto L7;
        ((MediaCodecWrapperCompositor) r2).isMediaCodecWrapper();
        goto L7
    }

    public ByteBuffer getInputBuffer(int r3) {
        ICodec r0 = this.mCodec;
        if ((r0 instanceof MediaCodecWrapper) == true) goto L8;
        if ((r0 instanceof MediaCodecWrapperCompositor) == false) goto L8;
        ((MediaCodecWrapperCompositor) r0).isMediaCodecWrapper();
    L8:
        return this.mCodec.getInputBuffer(r3);
    }

    public ByteBuffer getOutputBuffer(int r3) {
        ICodec r0 = this.mCodec;
        if ((r0 instanceof MediaCodecWrapper) == true) goto L8;
        if ((r0 instanceof MediaCodecWrapperCompositor) == false) goto L8;
        ((MediaCodecWrapperCompositor) r0).isMediaCodecWrapper();
    L8:
        return this.mCodec.getOutputBuffer(r3);
    }
}
