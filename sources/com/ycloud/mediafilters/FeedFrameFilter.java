package com.ycloud.mediafilters;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.ycloud.toolbox.gles.reader.a;
import com.ycloud.toolbox.gles.reader.b;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class FeedFrameFilter extends AbstractYYMediaFilter {
    private ByteBuffer mDataBuffer;
    private MediaFilterContext mFilterContext;
    private boolean mFlipX;
    private FrameConsumer mFrameConsumer;
    private GLReshape mGLReshape;
    private b mGlImageReader;
    private int mHeight;
    private boolean mIsFirstFrame;
    private int mLastHeight;
    private int mLastSampleHeight;
    private int mLastSampleWidth;
    private int mLastWidth;
    private float[] mTransformMatrix;
    private int mWidth;

    public FeedFrameFilter(MediaFilterContext r3) {
        float[] r0 = new float[16];
        this.mTransformMatrix = r0;
        this.mIsFirstFrame = true;
        this.mFilterContext = r3;
        Matrix.setIdentityM(r0, 0);
    }

    private void checkAndCrop(YYMediaSample r6, int r7, int r8) {
        if (this.mLastWidth == r7) goto L5;
    L11:
        this.mLastWidth = r7;
        this.mLastHeight = r8;
        int r0 = r6.mWidth;
        this.mLastSampleWidth = r0;
        int r9 = r6.mHeight;
        this.mLastSampleHeight = r9;
        float r1 = r0 / r9;
        float r10 = r7 / r8;
        c.a("FeedFrameFilter", "checkAndCrop srcRatio:" + r1 + ", dstRatio:" + r10);
        Matrix.setIdentityM(this.mTransformMatrix, 0);
        if ((r1 - r10) <= 1.0E-4f) goto L15;
        float r11 = r10 / r1;
        Matrix.translateM(this.mTransformMatrix, 0, (1.0f - r11) * 0.5f, 0.0f, 0.0f);
        Matrix.scaleM(this.mTransformMatrix, 0, r11, 1.0f, 1.0f);
        return;
    L15:
        if ((r10 - r1) <= 1.0E-4f) goto L19;
        float r2 = r1 / r10;
        Matrix.translateM(this.mTransformMatrix, 0, 0.0f, (1.0f - r2) * 0.5f, 0.0f);
        Matrix.scaleM(this.mTransformMatrix, 0, 1.0f, r2, 1.0f);
        return;
    L19:
        return;
    L5:
        if (this.mLastHeight != r8) goto L11;
        if (r6.mWidth != this.mLastSampleWidth) goto L11;
        if (r6.mHeight != this.mLastSampleHeight) goto L11;
    }

    private void checkGLCreate() {
        if (this.mGlImageReader != null) goto L6;
        a.a(this.mFilterContext.getAndroidContext());
        this.mGlImageReader = new b(this.mWidth, this.mHeight);
    L6:
        if (this.mGLReshape != null) goto L9;
        this.mGLReshape = new GLReshape();
        return;
    }

    private void checkGLDestroy() {
        b r0 = this.mGlImageReader;
        if (r0 == null) goto L5;
        r0.b();
        this.mGlImageReader = null;
    L5:
        GLReshape r1 = this.mGLReshape;
        if (r1 == null) goto L9;
        r1.deInit();
        this.mGLReshape = null;
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        checkGLDestroy();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r12, Object r13) {
        if (this.mWidth == r12.mWidth) goto L5;
    L6:
        c.l("FeedFrameFilter", " sample.mTextureId log : FeedFrameFilter checkOutputChanged mWidth = " + this.mWidth + " mHeight = " + this.mHeight + " sample.mWidth = " + r12.mWidth + " sample.mHeight = " + r12.mHeight);
        this.mWidth = r12.mWidth;
        this.mHeight = r12.mHeight;
        b r14 = this.mGlImageReader;
        if (r14 == null) goto L10;
        r14.b();
        this.mGlImageReader = null;
    L10:
        if (this.mGlImageReader != null) goto L12;
        a.a(this.mFilterContext.getAndroidContext());
        this.mGlImageReader = new b(this.mWidth, this.mHeight);
    L12:
        checkGLCreate();
        GLES20.glFinish();
        Matrix.setIdentityM(this.mTransformMatrix, 0);
        float[] r15 = this.mTransformMatrix;
        float[] r3 = r12.mTransform;
        System.arraycopy(r15, 0, r3, 0, r3.length);
        boolean r10 = this.mFlipX;
        GLReshape r5 = this.mGLReshape;
        int r7 = this.mWidth;
        int r8 = this.mHeight;
        if (r10 == false) goto L15;
        int r16 = r5.reshape(r12, r7, r8, false, r10);
    L16:
        GLES20.glFinish();
        if (this.mIsFirstFrame == false) goto L19;
        this.mIsFirstFrame = false;
    L27:
        deliverToDownStream(r12);
        return false;
    L19:
        if (this.mFrameConsumer == null) goto L27;
        long r4 = 0;
        if (r12.mDebugLog == false) goto L23;
        r4 = System.currentTimeMillis();
    L23:
        long r9 = r4;
        this.mFrameConsumer.onFeeding(r16, r12.mThunderboltMillions, this.mWidth, this.mHeight);
        if (r12.mDebugLog == false) goto L27;
        c.l("FeedFrameFilter", "sample.mTextureId log : FeedFrameFilter onFeeding mTextureId = " + r12.mTextureId + " to = " + r16 + " mWidth = " + this.mWidth + " mHeight = " + this.mHeight + " onFeedingSpentTime = " + (System.currentTimeMillis() - r9));
        goto L27
    L15:
        r16 = r5.render(r12, r7, r8, false, r10);
        goto L16
    L5:
        if (this.mHeight == r12.mHeight) goto L10;
        goto L6
    }

    public void setFlipX(boolean r1) {
        this.mFlipX = r1;
    }

    public void setFrameConsumer(FrameConsumer r1) {
        this.mFrameConsumer = r1;
    }
}
