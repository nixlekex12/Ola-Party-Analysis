package org.twebrtc;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class NV12Buffer implements VideoFrame.Buffer {
    public final ByteBuffer buffer;
    public final int height;
    public final RefCountDelegate refCountDelegate;
    public final int sliceHeight;
    public final int stride;
    public final int width;

    public NV12Buffer(int r1, int r2, int r3, int r4, ByteBuffer r5, @Nullable Runnable r6) {
        this.width = r1;
        this.height = r2;
        this.stride = r3;
        this.sliceHeight = r4;
        this.buffer = r5;
        this.refCountDelegate = new RefCountDelegate(r6);
    }

    public static native void nativeCropAndScale(int r0, int r1, int r2, int r3, int r4, int r5, ByteBuffer r6, int r7, int r8, int r9, int r10, ByteBuffer r11, int r12, ByteBuffer r13, int r14, ByteBuffer r15, int r16);

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int r20, int r21, int r22, int r23, int r24, int r25) {
        JavaI420Buffer r18 = JavaI420Buffer.allocate(r24, r25);
        nativeCropAndScale(r20, r21, r22, r23, r24, r25, this.buffer, this.width, this.height, this.stride, this.sliceHeight, r18.getDataY(), r18.getStrideY(), r18.getDataU(), r18.getStrideU(), r18.getDataV(), r18.getStrideV());
        return r18;
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return g0.a(this);
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void release() {
        this.refCountDelegate.release();
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        int r5 = this.width;
        int r6 = this.height;
        return (VideoFrame.I420Buffer) cropAndScale(0, 0, r5, r6, r5, r6);
    }
}
