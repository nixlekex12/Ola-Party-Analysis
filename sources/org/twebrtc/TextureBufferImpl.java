package org.twebrtc;

import android.graphics.Matrix;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class TextureBufferImpl implements VideoFrame.TextureBuffer {
    public final int height;
    public final int id;
    public final RefCountDelegate refCountDelegate;
    public final RefCountMonitor refCountMonitor;
    public final Handler toI420Handler;
    public final Matrix transformMatrix;
    public final VideoFrame.TextureBuffer.Type type;
    public final int unscaledHeight;
    public final int unscaledWidth;
    public final int width;
    public final YuvConverter yuvConverter;

    public interface RefCountMonitor {
        void onDestroy(TextureBufferImpl r1);

        void onRelease(TextureBufferImpl r1);

        void onRetain(TextureBufferImpl r1);
    }

    public TextureBufferImpl(int r1, int r2, int r3, int r4, VideoFrame.TextureBuffer.Type r5, int r6, Matrix r7, Handler r8, YuvConverter r9, final RefCountMonitor r10) {
        this.unscaledWidth = r1;
        this.unscaledHeight = r2;
        this.width = r3;
        this.height = r4;
        this.type = r5;
        this.id = r6;
        this.transformMatrix = r7;
        this.toI420Handler = r8;
        this.yuvConverter = r9;
        this.refCountDelegate = new RefCountDelegate(new t(this, r10));
        this.refCountMonitor = r10;
    }

    public TextureBufferImpl(int r12, int r13, VideoFrame.TextureBuffer.Type r14, int r15, Matrix r16, Handler r17, YuvConverter r18, @Nullable final Runnable r19) {
        this(r12, r13, r12, r13, r14, r15, r16, r17, r18, new AnonymousClass1(r19));
    }

    public TextureBufferImpl(int r12, int r13, VideoFrame.TextureBuffer.Type r14, int r15, Matrix r16, Handler r17, YuvConverter r18, RefCountMonitor r19) {
        this(r12, r13, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    private /* synthetic */ VideoFrame.I420Buffer a() throws Exception {
        return this.yuvConverter.convert(this);
    }

    public static /* synthetic */ VideoFrame.I420Buffer a(TextureBufferImpl r0) {
        return r0.a();
    }

    private /* synthetic */ void a(RefCountMonitor r1) {
        r1.onDestroy(this);
    }

    public static /* synthetic */ RefCountMonitor access$000(TextureBufferImpl r0) {
        return r0.refCountMonitor;
    }

    private TextureBufferImpl applyTransformMatrix(Matrix r14, int r15, int r16, int r17, int r18) {
        Matrix r8 = new Matrix(this.transformMatrix);
        r8.preConcat(r14);
        retain();
        return new TextureBufferImpl(r15, r16, r17, r18, this.type, this.id, r8, this.toI420Handler, this.yuvConverter, new AnonymousClass2(this));
    }

    public static /* synthetic */ void b(TextureBufferImpl r0, RefCountMonitor r1) {
        r0.a(r1);
    }

    @Override // org.twebrtc.VideoFrame.TextureBuffer
    public TextureBufferImpl applyTransformMatrix(Matrix r7, int r8, int r9) {
        return applyTransformMatrix(r7, r8, r9, r8, r9);
    }

    @Override // org.twebrtc.VideoFrame.TextureBuffer
    public /* bridge */ /* synthetic */ VideoFrame.TextureBuffer applyTransformMatrix(Matrix r1, int r2, int r3) {
        return applyTransformMatrix(r1, r2, r3);
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int r7, int r8, int r9, int r10, int r11, int r12) {
        Matrix r1 = new Matrix();
        int r0 = this.height;
        r1.preTranslate(r7 / this.width, (r0 - (r8 + r10)) / r0);
        r1.preScale(r9 / this.width, r10 / this.height);
        return applyTransformMatrix(r1, Math.round((this.unscaledWidth * r9) / this.width), Math.round((this.unscaledHeight * r10) / this.height), r11, r12);
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public /* synthetic */ int getBufferType() {
        return g0.a(this);
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // org.twebrtc.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.id;
    }

    public Handler getToI420Handler() {
        return this.toI420Handler;
    }

    @Override // org.twebrtc.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // org.twebrtc.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    public int getUnscaledHeight() {
        return this.unscaledHeight;
    }

    public int getUnscaledWidth() {
        return this.unscaledWidth;
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    public YuvConverter getYuvConverter() {
        return this.yuvConverter;
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void release() {
        this.refCountMonitor.onRelease(this);
        this.refCountDelegate.release();
    }

    @Override // org.twebrtc.VideoFrame.Buffer, org.twebrtc.RefCounted
    public void retain() {
        this.refCountMonitor.onRetain(this);
        this.refCountDelegate.retain();
    }

    @Override // org.twebrtc.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        return (VideoFrame.I420Buffer) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new u(this));
    }
}
