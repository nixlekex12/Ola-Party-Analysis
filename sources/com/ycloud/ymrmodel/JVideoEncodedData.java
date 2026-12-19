package com.ycloud.ymrmodel;

import com.ycloud.api.common.SampleType;
import com.ycloud.mediacodec.VideoEncoderType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class JVideoEncodedData {
    public ByteBuffer mByteBuffer;
    public long mDataLen;
    public long mDts;
    public VideoEncoderType mEncodeType;
    public int mFrameType;
    public int mHeight;
    public long mPts;
    public int mWidth;

    static {
        nativeClassInit();
    }

    public JVideoEncodedData() {
        this.mFrameType = 255;
        this.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
    }

    public static native void nativeClassInit();

    private native void nativeRelaseVideoByteBuffer();

    public void releaseVideoByteBuffer() {
        if (this.mByteBuffer == null) goto L6;
        nativeRelaseVideoByteBuffer();
        this.mByteBuffer = null;
        return;
    }

    public YYMediaSample toYYMediaSample(YYMediaSampleAlloc r5) {
        YYMediaSample r6 = r5.alloc();
        r6.mDataByteBuffer = this.mByteBuffer;
        r6.mBufferSize = (int) this.mDataLen;
        r6.mBufferOffset = 0;
        long r0 = this.mPts;
        r6.mYYPtsMillions = r0;
        r6.mAndoridPtsNanos = (r0 * 1000) * 1000;
        r6.mDtsMillions = this.mDts;
        r6.mFrameType = this.mFrameType;
        r6.mEncoderType = this.mEncodeType;
        r6.mSampleType = SampleType.VIDEO;
        r6.mWidth = this.mWidth;
        r6.mHeight = this.mHeight;
        return r6;
    }
}
