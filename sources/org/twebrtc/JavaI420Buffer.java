package org.twebrtc;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class JavaI420Buffer implements VideoFrame.I420Buffer {
    public final ByteBuffer dataU;
    public final ByteBuffer dataV;
    public final ByteBuffer dataY;
    public final int height;
    public final RefCountDelegate refCountDelegate;
    public final int strideU;
    public final int strideV;
    public final int strideY;
    public final int width;

    public JavaI420Buffer(int r1, int r2, ByteBuffer r3, int r4, ByteBuffer r5, int r6, ByteBuffer r7, int r8, @Nullable Runnable r9) {
        this.width = r1;
        this.height = r2;
        this.dataY = r3;
        this.dataU = r5;
        this.dataV = r7;
        this.strideY = r4;
        this.strideU = r6;
        this.strideV = r8;
        this.refCountDelegate = new RefCountDelegate(r9);
    }

    public static /* synthetic */ void a(ByteBuffer r0) {
        JniCommon.nativeFreeByteBuffer(r0);
    }

    public static JavaI420Buffer allocate(int r12, int r13) {
        int r0 = (r13 + 1) / 2;
        int r10 = (r12 + 1) / 2;
        int r1 = r12 * r13;
        int r2 = r1 + 0;
        int r3 = r10 * r0;
        int r4 = r2 + r3;
        final ByteBuffer r5 = JniCommon.nativeAllocateByteBuffer(((r10 * 2) * r0) + r1);
        r5.position(0);
        r5.limit(r2);
        ByteBuffer r6 = r5.slice();
        r5.position(r2);
        r5.limit(r4);
        ByteBuffer r7 = r5.slice();
        r5.position(r4);
        r5.limit(r4 + r3);
        return new JavaI420Buffer(r12, r13, r6, r12, r7, r10, r5.slice(), r10, new h(r5));
    }

    public static void checkCapacity(ByteBuffer r1, int r2, int r3, int r4) {
        int r5 = ((r3 - 1) * r4) + r2;
        if (r1.capacity() < r5) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Buffer must be at least " + r5 + " bytes, but was " + r1.capacity());
    }

    public static VideoFrame.Buffer cropAndScaleI420(final VideoFrame.I420Buffer r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        if (r22 != r24) goto L10;
        if (r23 != r25) goto L10;
        ByteBuffer r0 = r19.getDataY();
        ByteBuffer r1 = r19.getDataU();
        ByteBuffer r2 = r19.getDataV();
        r0.position((r19.getStrideY() * r21) + r20);
        int r3 = r20 / 2;
        int r4 = r21 / 2;
        r1.position((r19.getStrideU() * r4) + r3);
        r2.position((r19.getStrideV() * r4) + r3);
        r19.retain();
        return wrap(r24, r25, r0.slice(), r19.getStrideY(), r1.slice(), r19.getStrideU(), r2.slice(), r19.getStrideV(), new i(r19));
    L10:
        JavaI420Buffer r18 = allocate(r24, r25);
        nativeCropAndScaleI420(r19.getDataY(), r19.getStrideY(), r19.getDataU(), r19.getStrideU(), r19.getDataV(), r19.getStrideV(), r20, r21, r22, r23, r18.getDataY(), r18.getStrideY(), r18.getDataU(), r18.getStrideU(), r18.getDataV(), r18.getStrideV(), r24, r25);
        return r18;
    }

    public static native void nativeCropAndScaleI420(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, int r6, int r7, int r8, int r9, ByteBuffer r10, int r11, ByteBuffer r12, int r13, ByteBuffer r14, int r15, int r16, int r17);

    public static JavaI420Buffer wrap(int r11, int r12, ByteBuffer r13, int r14, ByteBuffer r15, int r16, ByteBuffer r17, int r18, @Nullable Runnable r19) {
        if (r13 == null) goto L17;
        if (r15 == null) goto L17;
        if (r17 == null) goto L17;
        if (r13.isDirect() == false) goto L15;
        if (r15.isDirect() == false) goto L15;
        if (r17.isDirect() == false) goto L15;
        ByteBuffer r3 = r13.slice();
        ByteBuffer r5 = r15.slice();
        ByteBuffer r7 = r17.slice();
        int r0 = (r11 + 1) / 2;
        int r4 = (r12 + 1) / 2;
        checkCapacity(r3, r11, r12, r14);
        checkCapacity(r5, r0, r4, r16);
        checkCapacity(r7, r0, r4, r18);
        return new JavaI420Buffer(r11, r12, r3, r14, r5, r16, r7, r18, r19);
    L15:
        throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
    L17:
        throw new IllegalArgumentException("Data buffers cannot be null.");
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int r1, int r2, int r3, int r4, int r5, int r6) {
        return cropAndScaleI420(this, r1, r2, r3, r4, r5, r6);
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
        this.refCountDelegate.release();
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        retain();
        return this;
    }
}
