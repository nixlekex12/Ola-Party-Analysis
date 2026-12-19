package com.yy.mediaframework.model;

import com.yy.mediaframework.base.VideoEncoderType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class JVideoEncodedData {
    public ByteBuffer mByteBuffer;
    public long mDataLen;
    public long mDts;
    public VideoEncoderType mEncodeType;
    public int mFrameType;
    public long mPts;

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

    public YYMediaSample toYYMediaSample() {
        YYMediaSample r0 = YYMediaSampleAlloc.instance().alloc();
        r0.mDataByteBuffer = this.mByteBuffer;
        r0.mBufferSize = (int) this.mDataLen;
        r0.mYYPtsMillions = this.mPts;
        r0.mDtsMillions = this.mDts;
        r0.mFrameType = this.mFrameType;
        r0.mEncoderType = this.mEncodeType;
        return r0;
    }
}
