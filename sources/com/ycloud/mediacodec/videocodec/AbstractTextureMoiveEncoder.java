package com.ycloud.mediacodec.videocodec;

import android.annotation.TargetApi;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediafilters.GlManager;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.gles.core.f;
import com.ycloud.toolbox.gles.render.e;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.EncodeMediaSample;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractTextureMoiveEncoder {
    protected static AtomicLong sEncodeIds;
    protected int mClipHeight;
    protected int mClipWidth;
    protected f mEglCore;
    private int mEncodeFrameCnt;
    GlManager mGlManager;
    protected HardEncodeListner mHardEncoderListener;
    protected int mInputHeight;
    protected int mInputWidth;
    protected b mInputWindowSurface;
    private RecordConfig mRecordConfig;
    protected e mTextureRenderer;
    VideoEncoderConfig mVideoEncoderConfig;
    protected HardSurfaceEncoder mVideoEncoderImpl;

    static {
        sEncodeIds = new AtomicLong(1);
    }

    public AbstractTextureMoiveEncoder(GlManager r1, HardEncodeListner r2) {
        this.mGlManager = r1;
        this.mEglCore = r1.getEglCore();
        this.mHardEncoderListener = r2;
    }

    private boolean checkClipRatioChanged(int r3, int r4, int r5, int r6) {
        if (this.mInputWidth == r3) goto L5;
    L12:
        c.j(this, "[Encoder]inputWidth:" + r3 + " inputHeight:" + r4 + " clipWidth:" + r5 + " clipHeight:" + r6);
        this.mInputWidth = r3;
        this.mInputHeight = r4;
        this.mClipWidth = r5;
        this.mClipHeight = r6;
        return true;
    L5:
        if (this.mInputHeight != r4) goto L12;
        if (this.mClipWidth != r5) goto L12;
        if (this.mClipHeight != r6) goto L12;
        return false;
    }

    private boolean needDropFrame(int r4) {
        if (r4 != 1) goto L5;
        return false;
    L5:
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L16;
        if (r4 == 4) goto L13;
        if ((this.mEncodeFrameCnt % r4) == 0) goto L23;
        return true;
    L23:
        return false;
    L13:
        if ((this.mEncodeFrameCnt % 3) == 0) goto L24;
        return true;
    L24:
        return false;
    L16:
        if ((this.mEncodeFrameCnt % 2) == 0) goto L25;
        return true;
    L25:
        return false;
    L19:
        if (((this.mEncodeFrameCnt + 1) % 3) != 0) goto L26;
        return true;
    L26:
        return false;
    }

    public void adjustBitRate(int r2) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.adjustBitRate(r2);
        return;
    }

    @TargetApi(8)
    public void encodeFrame(EncodeMediaSample r9, int r10, int r11, int r12) {
        this.mEncodeFrameCnt++;
        float r13 = this.mRecordConfig.getRecordSpeed();
        if (r13 > 1.0f) goto L5;
    L8:
        long r14 = r9.mAndoridPtsNanos;
        c.b(this, "[Encoder][pts]video pts before encode:" + (r14 / 1000000));
        this.mInputWindowSurface.makeCurrent();
        this.mTextureRenderer.o(r10, r9.mTransform, r9.mWidth, r9.mHeight, this.mVideoEncoderConfig.getPlaneEncodeWidth(), this.mVideoEncoderConfig.getPlaneEncodeHeight());
        this.mInputWindowSurface.setPresentationTime(r14);
        int r15 = this.mVideoEncoderConfig.mGopSize;
        if (r15 == 0) goto L13;
        if (r15 != 0) goto L12;
    L14:
        this.mInputWindowSurface.swapBuffers();
        onEncodedFrameFinished(r9);
        return;
    L12:
        if ((this.mEncodeFrameCnt % r15) != 0) goto L14;
    L13:
        requestSyncFrame();
        goto L14
    L5:
        if (needDropFrame((int) r13) == false) goto L8;
        c.j(this, "drop video frame cnt" + this.mEncodeFrameCnt);
    }

    public String getMediaFormat() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getFormat();
    }

    public void onEncodedFrameFinished(EncodeMediaSample r3) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.drainEncoder(r3, false);
        return;
    }

    public void releaseEncoder() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L5;
        r0.drainEncoder(null, true);
        this.mVideoEncoderImpl.deInit();
        this.mVideoEncoderImpl = null;
    L5:
        e r1 = this.mTextureRenderer;
        if (r1 == null) goto L9;
        r1.a();
        this.mTextureRenderer = null;
    L9:
        if (this.mInputWindowSurface == null) goto L11;
        this.mGlManager.resetContext();
        this.mInputWindowSurface.b(true);
        this.mInputWindowSurface = null;
    L11:
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
    }

    public void requestSyncFrame() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.requestSyncFrame();
        return;
    }

    public void setEncoderFlipX() {
        if (this.mTextureRenderer == null) goto L6;
        c.j(this, "[Encoder]encoder setEncoderFlipX");
        this.mTextureRenderer.i(true);
        return;
    }

    public void setEncoderFlipY() {
        if (this.mTextureRenderer == null) goto L6;
        c.j(this, "[Encoder]encoder setEncoderFlipY");
        this.mTextureRenderer.j(true);
        return;
    }

    public long startEncode(VideoEncoderConfig r7, RecordConfig r8) {
        long r1 = sEncodeIds.incrementAndGet();
        this.mVideoEncoderConfig = r7;
        this.mRecordConfig = r8;
    L17:
        th = move-exception;
        releaseEncoder();
        d.a("AbstractTextureMoiveEncoder.startEncode end");
        c.e(this, "[Encoder]start video encoder fail: " + th.toString());
        return -1;
    L4:
        if (r7.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L7;
        HardSurfaceEncoder r9 = new H264SurfaceEncoder(r1);     // Catch: Throwable -> L17
    L6:
        this.mVideoEncoderImpl = r9;     // Catch: Throwable -> L17
        if (this.mVideoEncoderImpl.init(r7, this.mHardEncoderListener) == false) goto L15;
        this.mTextureRenderer = new e();     // Catch: Throwable -> L17
        setEncoderFlipY();     // Catch: Throwable -> L17
        b r10 = this.mInputWindowSurface;     // Catch: Throwable -> L17
        if (r10 == null) goto L13;
        r10.b(false);     // Catch: Throwable -> L17
        this.mInputWindowSurface = null;     // Catch: Throwable -> L17
    L13:
        this.mInputWindowSurface = new com.ycloud.toolbox.gles.d(this.mVideoEncoderImpl.getInputSurface(), this.mEglCore);     // Catch: Throwable -> L17
        d.a("AbstractTextureMoiveEncoder.startEncode end");     // Catch: Throwable -> L17
        c.j(this, "[Encoder]start video encoder success, eid=" + r1);     // Catch: Throwable -> L17
        return r1;
    L15:
        c.e(this, "[Encoder]videocodec init fail");     // Catch: Throwable -> L17
        releaseEncoder();     // Catch: Throwable -> L17
        d.a("AbstractTextureMoiveEncoder.startEncode end");     // Catch: Throwable -> L17
        return -1;
    L7:
        r9 = new H265SurfaceEncoder(r1);     // Catch: Throwable -> L17
        goto L6
    }

    public void stopEncoder() {
    }

    public void switchEncoder() {
    }
}
