package org.twebrtc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class WrappedNativeI420Buffer implements VideoFrame.I420Buffer {
    public final ByteBuffer dataU;
    public final ByteBuffer dataV;
    public final ByteBuffer dataY;
    public final int height;
    public final long nativeBuffer;
    public final int strideU;
    public final int strideV;
    public final int strideY;
    public final int width;

    @CalledByNative
    public WrappedNativeI420Buffer(int r1, int r2, ByteBuffer r3, int r4, ByteBuffer r5, int r6, ByteBuffer r7, int r8, long r9) {
        this.width = r1;
        this.height = r2;
        this.dataY = r3;
        this.strideY = r4;
        this.dataU = r5;
        this.strideU = r6;
        this.dataV = r7;
        this.strideV = r8;
        this.nativeBuffer = r9;
        retain();
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int r1, int r2, int r3, int r4, int r5, int r6) {
        return JavaI420Buffer.cropAndScaleI420(this, r1, r2, r3, r4, r5, r6);
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer, org.twebrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return h0.a(this);
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataU() {
        return this.dataU.slice();
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataV() {
        return this.dataV.slice();
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public ByteBuffer getDataY() {
        return this.dataY.slice();
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public int getStrideU() {
        return this.strideU;
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public int getStrideV() {
        return this.strideV;
    }

    @Override // org.twebrtc.VideoFrame.I420Buffer
    public int getStrideY() {
        return this.strideY;
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void release() {
        JniCommon.nativeReleaseRef(this.nativeBuffer);
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void retain() {
        JniCommon.nativeAddRef(this.nativeBuffer);
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        retain();
        return this;
    }
}
