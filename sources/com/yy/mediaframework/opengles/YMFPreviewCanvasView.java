package com.yy.mediaframework.opengles;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes9.dex */
public class YMFPreviewCanvasView extends SurfaceView implements SurfaceHolder.Callback, IMediaFilter {
    public byte[] b;
    private long feedCurrentTime;
    private long feedFrameCounter;
    private boolean hasCatchException;
    private long lastRenderTime;
    private Bitmap mBitmap;
    private int mBitmapCanvasH;
    private int mBitmapCanvasW;
    private int mBitmapCanvasX;
    private int mBitmapCanvasY;
    private AtomicBoolean mDrawBlockFrame;
    private VideoLiveFilterContext mFilterContext;
    private boolean mFirstFrameRenderd;
    private int mLogNum;
    private int mOriginDataHeight;
    private int mOriginDataWidth;
    private YMFImageBuffer mRGBABuffer;
    private ReentrantLock mRenderLock;
    private Constant.ScaleMode mScaleMode;
    private AtomicBoolean mSurfaceCreated;
    private int mSurfaceHeight;
    private int mSurfaceWidth;

    public YMFPreviewCanvasView(Context r3) {
        super(r3);
        this.mScaleMode = Constant.ScaleMode.AspectFit;
        this.mSurfaceCreated = new AtomicBoolean(false);
        this.mRenderLock = new ReentrantLock(true);
        this.mFirstFrameRenderd = false;
        this.mDrawBlockFrame = new AtomicBoolean(false);
        this.mLogNum = 0;
    }

    private void calcFitSize() {
        int r0 = this.mSurfaceWidth;
        if (r0 == 0) goto L5;
    L7:
        Constant.ScaleMode r1 = this.mScaleMode;
        if (r1 != Constant.ScaleMode.AspectFill) goto L16;
        int r2 = this.mOriginDataHeight;
        int r3 = r0 * r2;
        int r8 = this.mSurfaceHeight;
        int r9 = this.mOriginDataWidth;
        if (r3 <= (r8 * r9)) goto L13;
        double r4 = (((double) r2) * 1.0d) / ((double) r9);
        this.mBitmapCanvasX = 0;
        this.mBitmapCanvasY = (r8 - ((int) ((((double) r0) * r4) + 0.5d))) / 2;
        this.mBitmapCanvasW = r0;
        int r5 = (int) ((r4 * ((double) r0)) + 0.5d);
    L12:
        this.mBitmapCanvasH = r5;
        return;
    L13:
        double r10 = (((double) r9) * 1.0d) / ((double) r2);
        this.mBitmapCanvasX = (r0 - ((int) ((((double) r8) * r10) + 0.5d))) / 2;
        this.mBitmapCanvasY = 0;
        int r6 = (int) ((r10 * ((double) r8)) + 0.5d);
    L14:
        this.mBitmapCanvasW = r6;
        this.mBitmapCanvasH = r8;
        return;
    L16:
        if (r1 != Constant.ScaleMode.AspectFit) goto L22;
        int r7 = this.mOriginDataHeight;
        int r11 = r0 * r7;
        r8 = this.mSurfaceHeight;
        int r12 = this.mOriginDataWidth;
        if (r11 >= (r8 * r12)) goto L20;
        double r13 = (((double) r0) * 1.0d) / ((double) r12);
        this.mBitmapCanvasX = 0;
        this.mBitmapCanvasY = (r8 - ((int) ((((double) r7) * r13) + 0.5d))) / 2;
        this.mBitmapCanvasW = r0;
        r5 = (int) ((r13 * ((double) r7)) + 0.5d);
        goto L12
    L20:
        double r14 = (((double) r8) * 1.0d) / ((double) r7);
        this.mBitmapCanvasX = (r0 - ((int) ((((double) r12) * r14) + 0.5d))) / 2;
        this.mBitmapCanvasY = 0;
        r6 = (int) ((r14 * ((double) r12)) + 0.5d);
        goto L14
    L22:
        if (r1 != Constant.ScaleMode.ScacleToFill) goto L26;
        this.mBitmapCanvasX = 0;
        this.mBitmapCanvasY = 0;
        this.mBitmapCanvasW = r0;
        r5 = this.mSurfaceHeight;
        goto L12
    L26:
        return;
    L5:
        if (this.mSurfaceHeight != 0) goto L7;
    }

    private void checkUpdata(YMFImageBuffer r6) {
        YMFImageBuffer r0 = this.mRGBABuffer;
        if (r0 != null) goto L5;
    L8:
        this.mRGBABuffer = new YMFImageBuffer(r6.mWidth, r6.mHeight, 36, true);
    L9:
        Bitmap r1 = this.mBitmap;
        if (r1 != null) goto L12;
    L15:
        Bitmap r2 = this.mBitmap;
        if (r2 == null) goto L18;
        r2.recycle();
        this.mBitmap = null;
    L18:
        this.mBitmap = Bitmap.createBitmap(r6.mWidth, r6.mHeight, Bitmap.Config.ARGB_8888);
        return;
    L12:
        if (r1.getWidth() != r6.mWidth) goto L15;
        if (this.mBitmap.getHeight() != r6.mHeight) goto L15;
        return;
    L5:
        if (r0.mWidth != r6.mWidth) goto L8;
        if (r0.mHeight == r6.mHeight) goto L9;
        goto L8
    }

    public void deInit() {
        Bitmap r0 = this.mBitmap;
        if (r0 == null) goto L5;
        r0.recycle();
        this.mBitmap = null;
    L5:
        this.mBitmapCanvasX = 0;
        this.mBitmapCanvasY = 0;
        this.mBitmapCanvasW = 0;
        this.mBitmapCanvasH = 0;
    }

    public void drawBlackScreen(boolean r5) {
        this.mDrawBlockFrame.set(r5);
        final SurfaceHolder r0 = getHolder();     // Catch: Exception -> L5
        YMFLog.info(this, "YMFPreviewCanvasView", " drawBlackScreen " + r5);     // Catch: Exception -> L5
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this, r0));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preproce]", "drawBlackScreen 2 " + e.toString());
    }

    public boolean prepareVideoDataI420(YYMediaSample r8) {
        checkUpdata(r8.mI420);
        r8.mI420.mData.rewind();
        this.mRGBABuffer.mData.rewind();
        byte[] r1 = r8.mI420.mData.array();
        YMFImageBuffer r9 = r8.mI420;
        int r10 = ImageUtil.I420ToABGR(r1, r9.mWidth, r9.mHeight, this.mRGBABuffer.mData.array(), YMFImageBuffer.offset(), false);
        if (r10 == 0) goto L6;
        YMFLog.error(this, "[Preproce]", "I420ToABGR failed, return " + r10);
        return false;
    L6:
        this.mRGBABuffer.mData.rewind();
        this.mBitmap.copyPixelsFromBuffer(this.mRGBABuffer.mData);
        return true;
    }

    public boolean prepareVideoDataRgba(YYMediaSample r2) {
        checkUpdata(r2.mRGBA);
        r2.mRGBA.mData.rewind();
        this.mBitmap.copyPixelsFromBuffer(r2.mRGBA.mData);
        return true;
    }

    @Override // com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r18, Object r19) {
        this.mFilterContext.mViewState = getVisibility();
        int r0 = r18.mImageFormat;
        if (r0 != 2) goto L8;
        YMFImageBuffer r7 = r18.mI420;
        if (r7 == null) goto L8;
        if (r7.mData == null) goto L8;
    L15:
        if (this.mSurfaceCreated.get() == true) goto L17;
        return false;
    L17:
        r18.addRef();
        int r1 = r18.mImageFormat;
        if (r1 != 2) goto L21;
        YMFImageBuffer r2 = r18.mI420;
    L20:
        this.mOriginDataWidth = r2.mWidth;
        this.mOriginDataHeight = r2.mHeight;
    L90:
        this.mRenderLock.lock();     // Catch: Throwable -> L72 Exception -> L74
        this.mFilterContext.getScreenShot().takeScreenShot(r18);     // Catch: Throwable -> L72 Exception -> L74
        calcFitSize();     // Catch: Throwable -> L72 Exception -> L74
        int r3 = r18.mImageFormat;     // Catch: Throwable -> L72 Exception -> L74
        if (r3 == 2) goto L27;
        if (r3 == 36) goto L32;
    L34:
        Canvas r4 = getHolder().lockCanvas();     // Catch: Throwable -> L72 Exception -> L74
        if (r4 != null) goto L39;
        int r5 = this.mLogNum;     // Catch: Throwable -> L72 Exception -> L74
        this.mLogNum = r5 + 1;     // Catch: Throwable -> L72 Exception -> L74
        if ((r5 % 100) != 0) goto L39;
        YMFLog.warn(this, "[Preview ]", "canvas == null");     // Catch: Throwable -> L72 Exception -> L74
    L28:
        this.mRenderLock.unlock();
        return false;
    L39:
        r4.drawColor(-16777216, PorterDuff.Mode.CLEAR);     // Catch: Throwable -> L72 Exception -> L74
        if (this.mDrawBlockFrame.get() == true) goto L67;
        Rect r6 = new Rect(0, 0, this.mBitmap.getWidth(), this.mBitmap.getHeight());     // Catch: Throwable -> L72 Exception -> L74
        int r9 = this.mBitmapCanvasX;     // Catch: Throwable -> L72 Exception -> L74
        int r10 = this.mBitmapCanvasY;     // Catch: Throwable -> L72 Exception -> L74
        Rect r8 = new Rect(r9, r10, this.mBitmapCanvasW + r9, this.mBitmapCanvasH + r10);     // Catch: Throwable -> L72 Exception -> L74
        if (r18.mIsPreviewMirrorEnable != r18.mDataMirror) goto L44;
    L46:
        r4.drawBitmap(this.mBitmap, r6, r8, null);     // Catch: Throwable -> L72 Exception -> L74
        if (r18.mIsPreviewMirrorEnable != r18.mDataMirror) goto L49;
    L51:
        WaterMark r11 = this.mFilterContext.getWatermark();     // Catch: Throwable -> L72 Exception -> L74
        if (r11 == null) goto L56;
        double r12 = (((double) this.mBitmapCanvasW) * 1.0d) / ((double) this.mFilterContext.getVideoEncoderConfig().mEncodeWidth);     // Catch: Throwable -> L72 Exception -> L74
        double r13 = (((double) this.mBitmapCanvasH) * 1.0d) / ((double) this.mFilterContext.getVideoEncoderConfig().mEncodeHeight);     // Catch: Throwable -> L72 Exception -> L74
        Rect r14 = new Rect(0, 0, r11.bitmap.getWidth(), r11.bitmap.getHeight());     // Catch: Throwable -> L72 Exception -> L74
        int r15 = this.mBitmapCanvasX;     // Catch: Throwable -> L72 Exception -> L74
        int r16 = r11.offsetX;     // Catch: Throwable -> L72 Exception -> L74
        String r17 = "[Preview ]";
        r4.drawBitmap(r11.bitmap, r14, new Rect(r15 + ((int) (((double) r16) * r12)), this.mBitmapCanvasY + ((int) (((double) r11.offsetY) * r13)), (((int) (((double) r16) * r12)) + r15) + ((int) ((((double) r11.bitmap.getWidth()) * r12) + 0.5d)), (this.mBitmapCanvasY + ((int) (((double) r11.offsetY) * r13))) + ((int) ((((double) r11.bitmap.getHeight()) * r13) + 0.5d))), null);     // Catch: Exception -> L70 Throwable -> L72
    L57:
        IYMFDeliverCallback r20 = this.mFilterContext.mDeliverCallback;     // Catch: Exception -> L70 Throwable -> L72
        if (r20 != null) goto L60;
    L68:
        getHolder().unlockCanvasAndPost(r4);     // Catch: Exception -> L70 Throwable -> L72
    L78:
        this.mRenderLock.unlock();
        if (this.hasCatchException == true) goto L83;
        this.feedFrameCounter++;
        long r21 = System.currentTimeMillis();
        this.feedCurrentTime = r21;
        if ((r21 - this.lastRenderTime) < 1000) goto L83;
        VideoDataStat.getInstance().setPreviewFrameRate(this.feedFrameCounter);
        this.lastRenderTime = this.feedCurrentTime;
        this.feedFrameCounter = 0;
    L83:
        r18.decRef();
        return true;
    L60:
        if (this.mFirstFrameRenderd == true) goto L68;
        r20.onRenderFirstFrame();     // Catch: Exception -> L70 Throwable -> L72
        boolean r22 = true;
        this.mFirstFrameRenderd = true;     // Catch: Exception -> L65 Throwable -> L72
    L65:
        e = e;
    L77:
        this.hasCatchException = r22;     // Catch: Throwable -> L72
        YMFLog.error(this, r17, "draw error:" + e.toString());     // Catch: Throwable -> L72
    L70:
        e = e;
    L76:
        r22 = true;
        goto L77
    L56:
        r17 = "[Preview ]";
        goto L57
    L49:
        if (r18.mCameraFacing != 1) goto L51;
        r4.scale(-1.0f, 1.0f, this.mSurfaceWidth / 2, 0.0f);     // Catch: Throwable -> L72 Exception -> L74
        goto L51
    L44:
        if (r18.mCameraFacing != 1) goto L46;
        r4.scale(-1.0f, 1.0f, this.mSurfaceWidth / 2, 0.0f);     // Catch: Throwable -> L72 Exception -> L74
        goto L46
    L67:
        r17 = "[Preview ]";
        goto L68
    L32:
        if (prepareVideoDataRgba(r18) == true) goto L34;
    L27:
        if (prepareVideoDataI420(r18) == true) goto L34;
    L72:
        th = move-exception;
        this.mRenderLock.unlock();
        throw th;
    L74:
        e = e;
        r17 = "[Preview ]";
        goto L76
    L21:
        if (r1 != 36) goto L90;
        r2 = r18.mRGBA;
    L8:
        if (r0 != 36) goto L87;
        YMFImageBuffer r23 = r18.mRGBA;
        if (r23 == null) goto L87;
        if (r23.mData != null) goto L15;
    L87:
        return false;
    }

    public void reSetPreviewState() {
        this.mFirstFrameRenderd = false;
    }

    public void setScaleMode(Constant.ScaleMode r3) {
        YMFLog.info(this, "[Preview ]", "setScaleMode mode:" + r3);
        this.mScaleMode = r3;
    }

    public void setVideoLiveFilterContext(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
        this.mRenderLock.lock();
        this.mSurfaceCreated.set(true);
        if (this.mSurfaceWidth == r3) goto L5;
    L6:
        this.mSurfaceWidth = r3;
        this.mSurfaceHeight = r4;
    L7:
        YMFLog.info(this, "[Preview ]", "onSurfaceChanged width:" + r3 + " height:" + r4);
        this.mRenderLock.unlock();
        return;
    L5:
        if (this.mSurfaceHeight == r4) goto L7;
        goto L6
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r1) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        this.mRenderLock.lock();
        this.mSurfaceCreated.set(false);
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed ");
        this.mRenderLock.unlock();
    }
}
