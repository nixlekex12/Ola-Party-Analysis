package com.yy.mediaframework.filters;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.YMFStreamSyncSourceManager;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gpuimage.util.GLShaderProgram;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.GLUtil;
import com.yy.mediaframework.utils.OESTO2DTool;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class OriginDataEntryFilter extends AbstractYYMediaFilter implements SurfaceTexture.OnFrameAvailableListener {
    private static final float[] FULL_RECTANGLE_COORDS = null;
    private static final float[] FULL_RECTANGLE_COORDS_180 = null;
    private static final float[] FULL_RECTANGLE_COORDS_270 = null;
    private static final float[] FULL_RECTANGLE_COORDS_90 = null;
    private static final FloatBuffer FULL_RECTANGLE_TEX_BUF = null;
    private static final float[] FULL_RECTANGLE_TEX_COORDS = null;
    private static FloatBuffer FULL_RECTANGLE_VERT_BUF;
    private long averageDealTime;
    private ByteBuffer buffer_rgba;
    private ByteBuffer buffer_u;
    private ByteBuffer buffer_uv;
    private ByteBuffer buffer_v;
    private ByteBuffer buffer_y;
    private long feedCurrentTime;
    private long feedFrameCounter;
    private long lastPrintTime;
    private List<Long> mCaptureAverageDealTimeList;
    private List<Long> mCaptureMaxDealTimeList;
    private List<Long> mCaptureRateList;
    private int mDstHeight;
    private int mDstWidth;
    private IntBuffer mFBO;
    private AtomicInteger mFormat;
    private GLShaderProgram mI420Shader;
    private byte[] mInputOriginData;
    public float[] mMainTransformer;
    private GLShaderProgram mNV21Shader;
    private OESTO2DTool mOESTO2DTool;
    private int mPositionLoc;
    private GLShaderProgram mRGBAShader;
    private boolean mReady;
    private int mRenderTextureId;
    private AtomicInteger mRotation;
    private int mScaleMode;
    private AtomicInteger mSrcHeight;
    private AtomicInteger mSrcWidth;
    private int mTexCoordLoc;
    private int mTextureHeight;
    private int mTextureId_rgba;
    private int mTextureId_u;
    private int mTextureId_uv;
    private int mTextureId_v;
    private int mTextureId_y;
    private int mTextureOesTo2dId;
    private int mTextureUniform_u;
    private int mTextureUniform_uv;
    private int mTextureUniform_v;
    private int mTextureUniform_y;
    private int mTextureWidth;
    private boolean mUseTexture;
    private FloatBuffer mVertexCoordinate;
    private VideoLiveFilterContext mVideoLiveFilterContext;
    private long maxDealTime;

    static {
        FULL_RECTANGLE_COORDS_180 = new float[]{1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, -1.0f};
        FULL_RECTANGLE_COORDS = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_COORDS_90 = new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f};
        FULL_RECTANGLE_COORDS_270 = new float[]{1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f};
        float[] r0 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_TEX_COORDS = r0;
        FULL_RECTANGLE_TEX_BUF = GlUtil.createFloatBuffer(r0);
    }

    public OriginDataEntryFilter(VideoLiveFilterContext r7) {
        this.mTextureId_y = -1;
        this.mTextureId_u = -1;
        this.mTextureId_v = -1;
        this.mTextureId_rgba = -1;
        this.mTextureId_uv = -1;
        this.mScaleMode = 1;
        this.mSrcWidth = new AtomicInteger(0);
        this.mSrcHeight = new AtomicInteger(0);
        this.mRotation = new AtomicInteger(-1);
        this.mFormat = new AtomicInteger(-1);
        this.mDstWidth = 0;
        this.mDstHeight = 0;
        this.mRGBAShader = null;
        this.mI420Shader = null;
        this.mNV21Shader = null;
        this.mVertexCoordinate = null;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastPrintTime = 0;
        this.mCaptureRateList = new ArrayList();
        this.maxDealTime = 0;
        this.averageDealTime = 0;
        this.mCaptureAverageDealTimeList = new ArrayList();
        this.mCaptureMaxDealTimeList = new ArrayList();
        this.mMainTransformer = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.mFBO = null;
        this.mRenderTextureId = -1;
        this.mPositionLoc = -1;
        this.mTexCoordLoc = -1;
        this.mTextureUniform_y = -1;
        this.mTextureUniform_u = -1;
        this.mTextureUniform_v = -1;
        this.mTextureUniform_uv = -1;
        this.mUseTexture = false;
        this.mTextureOesTo2dId = -1;
        this.mVideoLiveFilterContext = r7;
        this.mReady = false;
    }

    static /* synthetic */ VideoLiveFilterContext access$000(OriginDataEntryFilter r0) {
        return r0.mVideoLiveFilterContext;
    }

    static /* synthetic */ int access$100(OriginDataEntryFilter r0) {
        return r0.mTextureOesTo2dId;
    }

    static /* synthetic */ AtomicInteger access$1000(OriginDataEntryFilter r0) {
        return r0.mSrcWidth;
    }

    static /* synthetic */ AtomicInteger access$1100(OriginDataEntryFilter r0) {
        return r0.mSrcHeight;
    }

    static /* synthetic */ AtomicInteger access$1200(OriginDataEntryFilter r0) {
        return r0.mRotation;
    }

    static /* synthetic */ AtomicInteger access$1300(OriginDataEntryFilter r0) {
        return r0.mFormat;
    }

    static /* synthetic */ void access$1400(OriginDataEntryFilter r0, int r1, int r2, int r3) {
        r0.initTextureSurface(r1, r2, r3);
    }

    static /* synthetic */ void access$1500(OriginDataEntryFilter r0, byte[] r1, long r2, int r4) {
        r0.converterOriginFrameToTexture(r1, r2, r4);
    }

    static /* synthetic */ int access$200(OriginDataEntryFilter r0) {
        return r0.mScaleMode;
    }

    static /* synthetic */ FloatBuffer access$302(FloatBuffer r0) {
        FULL_RECTANGLE_VERT_BUF = r0;
        return r0;
    }

    static /* synthetic */ float[] access$400() {
        return FULL_RECTANGLE_COORDS_90;
    }

    static /* synthetic */ int access$500(OriginDataEntryFilter r0) {
        return r0.mDstHeight;
    }

    static /* synthetic */ int access$502(OriginDataEntryFilter r0, int r1) {
        r0.mDstHeight = r1;
        return r1;
    }

    static /* synthetic */ int access$600(OriginDataEntryFilter r0) {
        return r0.mDstWidth;
    }

    static /* synthetic */ int access$602(OriginDataEntryFilter r0, int r1) {
        r0.mDstWidth = r1;
        return r1;
    }

    static /* synthetic */ float[] access$700() {
        return FULL_RECTANGLE_COORDS_180;
    }

    static /* synthetic */ float[] access$800() {
        return FULL_RECTANGLE_COORDS_270;
    }

    static /* synthetic */ float[] access$900() {
        return FULL_RECTANGLE_COORDS;
    }

    private void calculateCameraCaptureFrameRate(long r6) {
        this.feedFrameCounter++;     // Catch: Exception -> L15
        long r0 = System.currentTimeMillis();     // Catch: Exception -> L15
        this.feedCurrentTime = r0;     // Catch: Exception -> L15
        long r2 = this.maxDealTime;     // Catch: Exception -> L15
        if (r2 >= r6) goto L5;
        r2 = r6;
    L5:
        this.maxDealTime = r2;     // Catch: Exception -> L15
        this.averageDealTime += r6;     // Catch: Exception -> L15
        if ((r0 - this.lastPrintTime) < 1000) goto L20;
        this.mCaptureRateList.add(Long.valueOf(this.feedFrameCounter));     // Catch: Exception -> L15
        this.mCaptureAverageDealTimeList.add(Long.valueOf(this.averageDealTime / this.feedFrameCounter));     // Catch: Exception -> L15
        this.mCaptureMaxDealTimeList.add(Long.valueOf(this.maxDealTime));     // Catch: Exception -> L15
        IYMFDeliverCallback r7 = this.mVideoLiveFilterContext.mDeliverCallback;     // Catch: Exception -> L15
        if (r7 == null) goto L10;
        r7.onVideoFrameProcessTime(this.maxDealTime, this.averageDealTime / this.feedFrameCounter);     // Catch: Exception -> L15
    L10:
        VideoDataStat.getInstance().setCameraCaptureFrameRate(this.feedFrameCounter);     // Catch: Exception -> L15
        if (this.mCaptureRateList.size() < 5) goto L13;
        printFrameRate("OriginCapture " + this.mUseTexture, this.mCaptureRateList, this.mCaptureAverageDealTimeList, this.mCaptureMaxDealTimeList);     // Catch: Exception -> L15
        this.mCaptureRateList.clear();     // Catch: Exception -> L15
        this.mCaptureMaxDealTimeList.clear();     // Catch: Exception -> L15
        this.mCaptureAverageDealTimeList.clear();     // Catch: Exception -> L15
    L13:
        this.feedFrameCounter = 0;     // Catch: Exception -> L15
        this.lastPrintTime = this.feedCurrentTime;     // Catch: Exception -> L15
        this.maxDealTime = 0;     // Catch: Exception -> L15
        this.averageDealTime = 0;     // Catch: Exception -> L15
        return;
    L20:
        return;
    L15:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "printCameraCaptureFrameRate exception:" + e.toString());
    }

    private boolean checkAndWaitGlThreadIdle() {
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mVideoLiveFilterContext.getGlManager().post(new AnonymousClass1(this, r0));
        r0.await();     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", " checkAndWaitGlThreadIdel, error" + e.toString());
        return false;
    }

    private void converterI420ToTexture(ByteBuffer r13, ByteBuffer r14, ByteBuffer r15) {
        GlUtil.checkGlError("converterI420ToTexture begin");
        GLES20.glBindTexture(3553, this.mTextureId_y);
        GLES20.glTexImage2D(3553, 0, 6409, this.mSrcWidth.get(), this.mSrcHeight.get(), 0, 6409, 5121, r13);
        GlUtil.checkGlError("converterI420ToTexture y");
        GLES20.glBindTexture(3553, this.mTextureId_u);
        GLES20.glTexImage2D(3553, 0, 6409, this.mSrcWidth.get() / 2, this.mSrcHeight.get() / 2, 0, 6409, 5121, r14);
        GlUtil.checkGlError("converterI420ToTexture u");
        GLES20.glBindTexture(3553, this.mTextureId_v);
        GLES20.glTexImage2D(3553, 0, 6409, this.mSrcWidth.get() / 2, this.mSrcHeight.get() / 2, 0, 6409, 5121, r15);
        GlUtil.checkGlError("converterI420ToTexture u");
        GLES20.glBindFramebuffer(36160, this.mFBO.get(0));
        GLES20.glBindTexture(3553, this.mRenderTextureId);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mRenderTextureId, 0);
        GLES20.glViewport(0, 0, this.mDstWidth, this.mDstHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GlUtil.checkGlError("converterI420ToTexture begin");
        this.mI420Shader.useProgram();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mTextureId_y);
        GLES20.glUniform1i(this.mTextureUniform_y, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.mTextureId_u);
        GLES20.glUniform1i(this.mTextureUniform_u, 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.mTextureId_v);
        GLES20.glUniform1i(this.mTextureUniform_v, 2);
        GlUtil.checkGlError("converterI420ToTexture 1");
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 8, FULL_RECTANGLE_VERT_BUF);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 8, FULL_RECTANGLE_TEX_BUF);
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.mPositionLoc);
        GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
        GLES20.glUseProgram(0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.checkGlError("draw");
    }

    private void converterNV21ToTexture(ByteBuffer r13, ByteBuffer r14) {
        GlUtil.checkGlError("converterI420ToTexture begin");
        GLES20.glBindTexture(3553, this.mTextureId_y);
        GLES20.glTexImage2D(3553, 0, 6409, this.mSrcWidth.get(), this.mSrcHeight.get(), 0, 6409, 5121, r13);
        GlUtil.checkGlError("converterI420ToTexture y");
        GLES20.glBindTexture(3553, this.mTextureId_uv);
        GLES20.glTexImage2D(3553, 0, 6410, this.mSrcWidth.get() / 2, this.mSrcHeight.get() / 2, 0, 6410, 5121, r14);
        GlUtil.checkGlError("converterI420ToTexture u");
        GLES20.glBindFramebuffer(36160, this.mFBO.get(0));
        GLES20.glBindTexture(3553, this.mRenderTextureId);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mRenderTextureId, 0);
        GLES20.glViewport(0, 0, this.mDstWidth, this.mDstHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GlUtil.checkGlError("converterI420ToTexture begin");
        this.mNV21Shader.useProgram();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mTextureId_y);
        GLES20.glUniform1i(this.mTextureUniform_y, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.mTextureId_uv);
        GLES20.glUniform1i(this.mTextureUniform_uv, 1);
        GlUtil.checkGlError("converterI420ToTexture 1");
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 8, FULL_RECTANGLE_VERT_BUF);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 8, FULL_RECTANGLE_TEX_BUF);
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.mPositionLoc);
        GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
        GLES20.glUseProgram(0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.checkGlError("draw");
    }

    private void converterOriginFrameToTexture(byte[] r9, long r10, int r12) {
        if (this.mReady == true) goto L6;
        YMFLog.error(this, "[CCapture]", "converterOriginFrameToTexture no ready or format " + this.mReady);
        return;
    L6:
        long r0 = System.currentTimeMillis();
        int r2 = 2;
        if (r12 == 0) goto L25;
        if (r12 == 1) goto L18;
        if (r12 != 2) goto L29;
        monitor-enter(this);
        System.arraycopy(this.mInputOriginData, 0, this.buffer_y.array(), this.buffer_y.arrayOffset(), this.mSrcWidth.get() * this.mSrcHeight.get());     // Catch: Throwable -> L15
        System.arraycopy(this.mInputOriginData, this.mSrcWidth.get() * this.mSrcHeight.get(), this.buffer_uv.array(), this.buffer_uv.arrayOffset(), (this.mSrcWidth.get() * this.mSrcHeight.get()) / 2);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        converterNV21ToTexture(this.buffer_y, this.buffer_uv);
    L15:
        th = move-exception;
        throw th;
    L29:
        YYMediaSample r11 = YYMediaSampleAlloc.instance().alloc();
        r11.mWidth = this.mDstWidth;
        r11.mHeight = this.mDstHeight;
        r11.mEncodeWidth = this.mVideoLiveFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r11.mEncodeHeight = this.mVideoLiveFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r11.mMasterTextureId = this.mRenderTextureId;
        r11.mMainTransformer = this.mMainTransformer;
        r11.mUsedExternPts = true;
        r11.mUseExternalVideoFrame = true;
        r11.mExternalFrameScaleMode = this.mScaleMode;
        this.mVideoLiveFilterContext.mPeripheralsPosition.fillMode = 1;
        r11.mYYPtsMillions = r10;
        r11.mTextureTarget = 3553;
        GlUtil.checkGlError("end");
        if (r11.mWidth >= r11.mHeight) goto L33;
        r2 = 1;
    L33:
        r11.mOrientation = r2;
        this.mVideoLiveFilterContext.mPeripheralsOrientation = r2;
        YMFLiveStatisticManager.getInstance().beginCalcPureCap2PreProcessLatency();
        YMFLiveStatisticManager.getInstance().setCameraCaptureFrameRate();
        YMFLiveStatisticManager.getInstance().beginCapture2Encode(r11.mYYPtsMillions);
        YMFLiveStatisticManager.getInstance().setVideoPtsMaxDiff(r11.mYYPtsMillions);
        if (YMFStreamSyncSourceManager.getInstance().getAndResetSyncSourceFlag(r11.mYYPtsMillions) == false) goto L36;
        YMFLog.info(this, "[SSRC]", " ssrc :" + r11.mYYPtsMillions + "," + YMFStreamSyncSourceManager.getInstance().mHighStreamFirstSsrc);
    L36:
        deliverToDownStream(r11);
        r11.decRef();
        calculateCameraCaptureFrameRate(System.currentTimeMillis() - r0);
        return;
    L18:
        monitor-enter(this);
        System.arraycopy(this.mInputOriginData, 0, this.buffer_y.array(), this.buffer_y.arrayOffset(), this.mSrcWidth.get() * this.mSrcHeight.get());     // Catch: Throwable -> L22
        System.arraycopy(this.mInputOriginData, this.mSrcWidth.get() * this.mSrcHeight.get(), this.buffer_u.array(), this.buffer_u.arrayOffset(), (this.mSrcWidth.get() * this.mSrcHeight.get()) / 4);     // Catch: Throwable -> L22
        System.arraycopy(this.mInputOriginData, (this.mSrcWidth.get() * this.mSrcHeight.get()) + ((this.mSrcWidth.get() * this.mSrcHeight.get()) / 4), this.buffer_v.array(), this.buffer_v.arrayOffset(), (this.mSrcWidth.get() * this.mSrcHeight.get()) / 4);     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        converterI420ToTexture(this.buffer_y, this.buffer_u, this.buffer_v);
    L22:
        th = move-exception;
        throw th;
    L25:
        monitor-enter(this);
        System.arraycopy(this.mInputOriginData, 0, this.buffer_rgba.array(), this.buffer_rgba.arrayOffset(), (this.mSrcWidth.get() * this.mSrcHeight.get()) * 4);     // Catch: Throwable -> L38
        monitor-exit(this);     // Catch: Throwable -> L38
        converterRGBAToTexture(this.buffer_rgba);
    L38:
        th = move-exception;
        throw th;
    }

    private void converterRGBAToTexture(ByteBuffer r12) {
        if (this.mRGBAShader != null) goto L6;
        YMFLog.error(this, "[CCapture]", "converterRGBAToTexture shader null ");
        return;
    L6:
        GlUtil.checkGlError("converterRGBAToTexture begin");
        GLES20.glBindTexture(3553, this.mTextureId_rgba);
        GLES20.glTexImage2D(3553, 0, 6408, this.mSrcWidth.get(), this.mSrcHeight.get(), 0, 6408, 5121, r12);
        GlUtil.checkGlError("converterRGBAToTexture rgba");
        GLES20.glBindFramebuffer(36160, this.mFBO.get(0));
        GLES20.glBindTexture(3553, this.mRenderTextureId);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mRenderTextureId, 0);
        GLES20.glViewport(0, 0, this.mDstWidth, this.mDstHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GlUtil.checkGlError("converterI420ToTexture begin");
        this.mRGBAShader.useProgram();
        this.mRGBAShader.setUniformTexture("uTexture0", 0, this.mTextureId_rgba, 3553);
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 8, FULL_RECTANGLE_VERT_BUF);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 8, FULL_RECTANGLE_TEX_BUF);
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.mPositionLoc);
        GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
        GLES20.glUseProgram(0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.checkGlError("draw");
    }

    private void deInitTextureSurface() {
        int r0 = this.mTextureId_y;
        if (r0 < 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mTextureId_y = -1;
    L5:
        int r1 = this.mTextureId_u;
        if (r1 < 0) goto L8;
        GLES20.glDeleteTextures(1, new int[]{r1}, 0);
        this.mTextureId_u = -1;
    L8:
        int r2 = this.mTextureId_v;
        if (r2 < 0) goto L11;
        GLES20.glDeleteTextures(1, new int[]{r2}, 0);
        this.mTextureId_v = -1;
    L11:
        int r3 = this.mTextureId_uv;
        if (r3 < 0) goto L14;
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
        this.mTextureId_uv = -1;
    L14:
        int r4 = this.mTextureId_rgba;
        if (r4 < 0) goto L17;
        GLES20.glDeleteTextures(1, new int[]{r4}, 0);
        this.mTextureId_rgba = -1;
    L17:
        int r5 = this.mTextureOesTo2dId;
        if (r5 < 0) goto L20;
        GLES20.glDeleteTextures(1, new int[]{r5}, 0);
        this.mTextureOesTo2dId = -1;
    L20:
        IntBuffer r6 = this.mFBO;
        if (r6 == null) goto L23;
        GLES20.glDeleteFramebuffers(1, r6);
        this.mFBO = null;
    L23:
        int r7 = this.mRenderTextureId;
        if (r7 < 0) goto L27;
        GLES20.glDeleteTextures(1, new int[]{r7}, 0);
        return;
    }

    private void initTextureSurface(int r16, int r17, int r18) {
        deInitTextureSurface();
        IntBuffer r2 = IntBuffer.allocate(1);
        this.mFBO = r2;
        GLES20.glGenFramebuffers(1, r2);
        monitor-enter(this);
        byte[] r3 = this.mInputOriginData;     // Catch: Throwable -> L55
        if (r3 == null) goto L9;
        if (r3 != null) goto L8;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L55
        if (this.mTextureId_y != (-1)) goto L28;
        if (r18 != 1) goto L28;
        this.mTextureId_y = createTexture();
        this.mTextureId_u = createTexture();
        this.mTextureId_v = createTexture();
        int r4 = r16 * r17;
        this.buffer_y = ByteBuffer.allocateDirect(r4);
        int r5 = r4 / 4;
        this.buffer_v = ByteBuffer.allocateDirect(r5);
        this.buffer_u = ByteBuffer.allocateDirect(r5);
        if (this.mI420Shader != null) goto L53;
        GLShaderProgram r6 = new GLShaderProgram();
        this.mI420Shader = r6;
        r6.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position =  aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision highp float;varying vec2 vTextureCoord;uniform sampler2D tex_y;uniform sampler2D tex_u;uniform sampler2D tex_v;void main() {    vec3 yuv;    yuv.x = texture2D(tex_y, vTextureCoord).r;    yuv.y = texture2D(tex_u, vTextureCoord).r - 0.5;    yuv.z = texture2D(tex_v, vTextureCoord).r - 0.5;    yuv.x = 1.1643 * yuv.x - 0.0728;    vec3 rgb = vec3(        yuv.x + 1.5958 * yuv.z,        yuv.x - 0.39173 * yuv.y - 0.8129 * yuv.z,        yuv.x + 2.017 * yuv.y    );    gl_FragColor = vec4(rgb, 1);}");
        this.mPositionLoc = GLES20.glGetAttribLocation(this.mI420Shader.programHandle(), "aPosition");
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mI420Shader.programHandle(), "aTextureCoord");
        this.mTextureUniform_y = GLES20.glGetUniformLocation(this.mI420Shader.programHandle(), "tex_y");
        this.mTextureUniform_u = GLES20.glGetUniformLocation(this.mI420Shader.programHandle(), "tex_u");
        int r7 = GLES20.glGetUniformLocation(this.mI420Shader.programHandle(), "tex_v");
        this.mTextureUniform_v = r7;
        if (this.mPositionLoc >= 0) goto L19;
    L25:
        YMFLog.error(this, "[CCapture]", " I420 glGetAttribLocation error!");
        return;
    L19:
        if (this.mTexCoordLoc < 0) goto L25;
        if (this.mTextureUniform_y < 0) goto L25;
        if (this.mTextureUniform_u < 0) goto L25;
        if (r7 < 0) goto L25;
    L53:
        int[] r8 = new int[1];
        GLES20.glGenTextures(1, r8, 0);
        int r9 = r8[0];
        this.mRenderTextureId = r9;
        GLES20.glBindTexture(3553, r9);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexImage2D(3553, 0, 6408, r16, r17, 0, 6408, 5121, null);
        this.mReady = true;
        YMFLog.info(this, "[CCapture]", "initTextureSurface:" + r16 + "x" + r17 + " format:" + r18);
        YMFLiveStatisticManager.getInstance().setCaptureRealResolutionWidth(0, r16);
        YMFLiveStatisticManager.getInstance().setCaptureRealResolutionHeight(0, r17);
        return;
    L28:
        if (this.mTextureId_rgba != (-1)) goto L38;
        if (r18 != 0) goto L38;
        this.mTextureId_rgba = createTexture();
        this.buffer_rgba = ByteBuffer.allocateDirect((r16 * r17) * 4);
        if (this.mRGBAShader != null) goto L53;
        GLShaderProgram r10 = new GLShaderProgram();
        this.mRGBAShader = r10;
        r10.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture0;\n\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}");
        this.mPositionLoc = GLES20.glGetAttribLocation(this.mRGBAShader.programHandle(), "aPosition");
        int r11 = GLES20.glGetAttribLocation(this.mRGBAShader.programHandle(), "aTextureCoord");
        this.mTexCoordLoc = r11;
        if (this.mPositionLoc < 0) goto L35;
        if (r11 >= 0) goto L53;
    L35:
        YMFLog.error(this, "[CCapture]", " RGBA glGetAttribLocation error!");
        return;
    L38:
        if (this.mTextureId_uv != (-1)) goto L53;
        if (r18 != 2) goto L53;
        this.mTextureId_y = createTexture();
        this.mTextureId_uv = createTexture();
        int r12 = r16 * r17;
        this.buffer_y = ByteBuffer.allocateDirect(r12);
        this.buffer_uv = ByteBuffer.allocateDirect(r12 / 2);
        if (this.mNV21Shader != null) goto L44;
        GLShaderProgram r13 = new GLShaderProgram();
        this.mNV21Shader = r13;
        r13.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", "precision mediump float;   \nprecision mediump int;     \nvarying vec2 vTexCoord;   \nuniform sampler2D u_texY;  \nuniform sampler2D u_texUV; \nconst mat3 op = mat3(1.164, 1.164, 1.164, 0.0, -0.391, 2.018, 1.596, -0.813, 0.0); \nvoid main(void)   \n{                 \n   vec3 rgb, yuv; \n   yuv.x = texture2D(u_texY, vTexCoord).r - 0.0625;            \n   yuv.yz = texture2D(u_texUV, vTexCoord).ar - vec2(0.5, 0.5); \n   rgb = op * yuv;                 \n   rgb.r = clamp(rgb.r, 0.0, 1.0); \n   rgb.g = clamp(rgb.g, 0.0, 1.0); \n   rgb.b = clamp(rgb.b, 0.0, 1.0); \n   gl_FragColor = vec4(rgb, 1.0);  \n}                                  \n");
    L44:
        this.mPositionLoc = GLES20.glGetAttribLocation(this.mNV21Shader.programHandle(), "aPosition");
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mNV21Shader.programHandle(), "aTextureCoord");
        this.mTextureUniform_y = GLES20.glGetUniformLocation(this.mNV21Shader.programHandle(), "u_texY");
        int r14 = GLES20.glGetUniformLocation(this.mNV21Shader.programHandle(), "u_texUV");
        this.mTextureUniform_uv = r14;
        if (this.mPositionLoc >= 0) goto L47;
    L51:
        YMFLog.error(this, "[CCapture]", " NV21 glGetAttribLocation error!");
        return;
    L47:
        if (this.mTexCoordLoc < 0) goto L51;
        if (r14 < 0) goto L51;
        if (this.mTextureUniform_y >= 0) goto L53;
    L8:
        if (r3.length == ((r16 * r17) * 4)) goto L10;
    L9:
        this.mInputOriginData = new byte[(r16 * r17) * 4];     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;
    }

    private void printFrameRate(String r5, List<Long> r6, List<Long> r7, List<Long> r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r1 = " ";
    L6:
        if (r0 >= r6.size()) goto L8;
        r1 = r1 + r6.get(r0) + ":" + r7.get(r0) + ":" + r8.get(r0) + ", ";
        r0 = r0 + 1;
        goto L6
    L8:
        YMFLog.info(this, "[CCapture]", "handleFrameAvailable feed data frame rate:[" + r1 + "] type:[" + r5 + "]");
    }

    public int createTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        return r1[0];
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mReady == false) goto L18;
        deInitTextureSurface();
        GLShaderProgram r0 = this.mI420Shader;
        if (r0 == null) goto L7;
        r0.destory();
        this.mI420Shader = null;
    L7:
        GLShaderProgram r1 = this.mRGBAShader;
        if (r1 == null) goto L10;
        r1.destory();
        this.mRGBAShader = null;
    L10:
        GLShaderProgram r2 = this.mNV21Shader;
        if (r2 == null) goto L13;
        r2.destory();
        this.mNV21Shader = null;
    L13:
        OESTO2DTool r3 = this.mOESTO2DTool;
        if (r3 == null) goto L16;
        r3.release();
        this.mOESTO2DTool = null;
    L16:
        this.mReady = false;
        this.mTextureWidth = 0;
        this.mTextureHeight = 0;
        return;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r1) {
    }

    public void setOriginFrameToEncode(final byte[] r15, final int r16, final int r17, final int r18, final int r19, final long r20, int r22) {
        this.mUseTexture = false;
        this.mScaleMode = r22;
        if (checkAndWaitGlThreadIdle() == true) goto L6;
        return;
    L6:
        if (this.mSrcWidth.get() != r17) goto L16;
        if (this.mSrcHeight.get() != r18) goto L16;
        if (this.mRotation.get() != r19) goto L16;
        if (this.mFormat.get() != r16) goto L16;
    L17:
        monitor-enter(this);
        byte[] r1 = this.mInputOriginData;     // Catch: Throwable -> L28
        if (r1 == null) goto L23;
        if (r1 != null) goto L22;
    L24:
        System.arraycopy(r15, 0, this.mInputOriginData, 0, r15.length);     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        this.mVideoLiveFilterContext.getGlManager().post(new AnonymousClass4(this, r15, r20, r16));
        return;
    L22:
        if (r1.length == ((r17 * r18) * 4)) goto L24;
    L23:
        this.mInputOriginData = new byte[(r17 * r18) * 4];     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L16:
        this.mVideoLiveFilterContext.getGlManager().post(new AnonymousClass3(this, r19, r17, r18, r16));
        goto L17
    }

    public void setOriginTextureToEncode(final int r19, final int r20, final float[] r21, final int r22, final int r23, final long r24, final int r26, int r27) {
        this.mUseTexture = true;
        this.mScaleMode = r27;
        long r15 = System.currentTimeMillis();
        if (checkAndWaitGlThreadIdle() == true) goto L6;
        return;
    L6:
        if (r20 == 3553) goto L21;
        if (this.mOESTO2DTool != null) goto L10;
        this.mOESTO2DTool = new OESTO2DTool();
    L10:
        int r3 = this.mTextureOesTo2dId;
        if (r3 != (-1)) goto L13;
    L16:
        if (r3 < 0) goto L18;
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
        this.mTextureOesTo2dId = -1;
    L18:
        this.mTextureOesTo2dId = GLUtil.genTexture(3553, r22, r23);
        this.mTextureWidth = r22;
        this.mTextureHeight = r23;
    L19:
        this.mTextureOesTo2dId = this.mOESTO2DTool.ConvertOES(r19, r22, r23, this.mTextureOesTo2dId);
        goto L21
    L13:
        if (this.mTextureWidth != r22) goto L16;
        if (this.mTextureHeight == r23) goto L19;
    L21:
        final CountDownLatch r11 = new CountDownLatch(1);
        this.mVideoLiveFilterContext.getGlManager().post(new AnonymousClass2(this, r22, r23, r20, r19, r21, r26, r24, r11));
        r11.await();     // Catch: Exception -> L25
        YMFLiveStatisticManager.getInstance().beginCalcPureCap2PreProcessLatency();
        YMFLiveStatisticManager.getInstance().setCameraCaptureFrameRate();
        YMFLiveStatisticManager.getInstance().beginCapture2Encode(r24);
        YMFLiveStatisticManager.getInstance().setVideoPtsMaxDiff(r24);
        calculateCameraCaptureFrameRate(System.currentTimeMillis() - r15);
        return;
    L25:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", " checkAndWaitGlThreadIdel, error" + e.toString());
    }
}
