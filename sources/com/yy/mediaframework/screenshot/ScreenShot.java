package com.yy.mediaframework.screenshot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.opengl.GLES20;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gpuimage.adapter.GlTextureImageReader;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes9.dex */
public class ScreenShot {
    private Context mContext;
    private int mHeight;
    private GlTextureImageReader mImageReader;
    private boolean mInit;
    private ScreenShotCallback mScreenShotCallback;
    private int mState;
    private boolean mSupportCaptureWaterMark;
    private Object mSyncObject;
    private VideoLiveFilterContext mVideoLiveFilterContext;
    private int mWidth;

    public ScreenShot(Context r2, VideoLiveFilterContext r3) {
        this.mSyncObject = new Object();
        this.mSupportCaptureWaterMark = false;
        this.mInit = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mContext = r2.getApplicationContext();
        this.mVideoLiveFilterContext = r3;
    }

    private YMFImageBuffer convertToRgba(YMFImageBuffer r8, int r9) {
        YMFImageBuffer r0 = new YMFImageBuffer(r8.mWidth, r8.mHeight, 36, true);
        if (r9 == 0) goto L12;
        if (r9 == 1) goto L12;
        if (r9 == 2) goto L9;
        if (r9 != 36) goto L14;
        return r8;
    L14:
        return r0;
    L9:
        ImageUtil.I420ToABGR(r8.mData.array(), r8.mWidth, r8.mHeight, r0.mData.array(), YMFImageBuffer.offset(), false);
    L12:
        return null;
    }

    private void takeWithBuffer(YMFImageBuffer r10, int r11, boolean r12) {
        this.mState = 1;     // Catch: Exception -> L18
        YMFLog.info(this, "[Preview ]", "takeWithBuffer begin format " + r11 + "," + r12);     // Catch: Exception -> L18
        YMFImageBuffer r13 = convertToRgba(r10, r11);     // Catch: Exception -> L18
        if (r13 == null) goto L17;
        Bitmap r14 = Bitmap.createBitmap(r10.mWidth, r10.mHeight, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L18
        Canvas r2 = new Canvas(r14);     // Catch: Exception -> L18
        Paint r3 = new Paint();     // Catch: Exception -> L18
        WaterMark r4 = this.mVideoLiveFilterContext.getWatermark();     // Catch: Exception -> L18
        if (r12 == false) goto L8;
        r2.scale(-1.0f, 1.0f, r13.mWidth / 2, 0.0f);     // Catch: Exception -> L18
    L9:
        r13.mData.rewind();     // Catch: Exception -> L18
        r14.copyPixelsFromBuffer(r13.mData);     // Catch: Exception -> L18
        r2.drawBitmap(r14, 0.0f, 0.0f, r3);     // Catch: Exception -> L18
        r14.setHasAlpha(true);     // Catch: Exception -> L18
        if (r4 == null) goto L15;
        if (r12 == false) goto L13;
        r2.scale(-1.0f, 1.0f, r13.mWidth / 2, 0.0f);     // Catch: Exception -> L18
    L14:
        r2.drawBitmap(r4.bitmap, r4.offsetX, r4.offsetY, r3);     // Catch: Exception -> L18
        goto L15
    L13:
        r2.scale(1.0f, 1.0f, r13.mWidth / 2, 0.0f);     // Catch: Exception -> L18
    L15:
        this.mState = 0;     // Catch: Exception -> L18
        notifyBitmap(r14);     // Catch: Exception -> L18
        return;
    L8:
        r2.scale(1.0f, 1.0f, r13.mWidth / 2, 0.0f);     // Catch: Exception -> L18
        goto L9
    L17:
        throw new RuntimeException("imageFormat error");     // Catch: Exception -> L18
    L18:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "takeWithBuffer error " + e.toString());
        notifyError(e);
    }

    private void takeWithPbo(YYMediaSample r5) {
        if (this.mState != 2) goto L17;
        this.mState = 1;
    L12:
        th = move-exception;
        YMFLog.error(this, "[SCapture]", "takeWithPbo exception: " + th.toString());
        notifyError(th);
        return;
    L6:
        if (this.mImageReader != null) goto L8;
        this.mImageReader = new GlTextureImageReader(this.mContext, r5.mWidth, r5.mHeight);     // Catch: Throwable -> L12
    L8:
        this.mImageReader.checkImageSize(r5.mWidth, r5.mHeight);     // Catch: Throwable -> L12
        byte[] r0 = this.mImageReader.read(r5.mMasterTextureId, r5.mWidth, r5.mHeight);     // Catch: Throwable -> L12
        if (r0 == null) goto L18;
        ByteBuffer r1 = ByteBuffer.wrap(r0);     // Catch: Throwable -> L12
        Bitmap r6 = Bitmap.createBitmap(r5.mWidth, r5.mHeight, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L12
        r6.copyPixelsFromBuffer(r1);     // Catch: Throwable -> L12
        this.mState = 0;     // Catch: Throwable -> L12
        notifyBitmap(r6);     // Catch: Throwable -> L12
        return;
    L18:
        return;
    }

    public void deInit() {
        GlTextureImageReader r0 = this.mImageReader;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mImageReader = null;
        this.mScreenShotCallback = null;
        return;
    }

    public boolean getScreenState() {
        if (this.mScreenShotCallback == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void notifyBitmap(Bitmap r2) {
        ScreenShotCallback r0 = this.mScreenShotCallback;
        if (r0 == null) goto L5;
        r0.onTaked(r2);
        return;
    L5:
        YMFLog.error(this, "[SCapture]", "ScreenShotCallback  == null");
    }

    public void notifyError(Throwable r3) {
        ScreenShotCallback r0 = this.mScreenShotCallback;
        if (r0 == null) goto L6;
        r0.onError(r3);
        YMFLog.info(this, "[SCapture]", "screenshot exception:" + r3.toString());
        return;
    }

    public boolean processMediaSample(YYMediaSample r3) {
        if (this.mState != 2) goto L6;
        YMFLog.info(this, "[SCapture]", "processMediaSample take snapshot, width:" + r3.mWidth + " height:" + r3.mHeight);
    L6:
        if (this.mScreenShotCallback == null) goto L10;
        take2(r3.mWidth, r3.mHeight);
        return false;
    L10:
        return false;
    }

    public void setCallback(ScreenShotCallback r2) {
        Object r0 = this.mSyncObject;
        monitor-enter(r0);
        if (r2 != null) goto L7;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        this.mScreenShotCallback = r2;     // Catch: Throwable -> L12
        if (this.mState != 0) goto L10;
        this.mState = 2;     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void take(int r12, int r13) {
        if (this.mState != 2) goto L20;
        this.mState = 1;
        int r1 = r12 * r13;
        int[] r2 = new int[r1];     // Catch: Throwable -> L13
        int[] r3 = new int[r1];     // Catch: Throwable -> L13
        IntBuffer r9 = IntBuffer.wrap(r2);     // Catch: Throwable -> L13
        r9.position(0);     // Catch: Throwable -> L13
        GLES20.glReadPixels(0, 0, r12, r13, 6408, 5121, r9);     // Catch: Throwable -> L13
        int r4 = 0;
    L6:
        if (r4 >= r13) goto L11;
        int r5 = 0;
    L8:
        if (r5 >= r12) goto L10;
        int r6 = r2[(r4 * r12) + r5];     // Catch: Throwable -> L13
        int r7 = (r6 >> 16) & 255;     // Catch: Throwable -> L13
        int r8 = (r6 << 16) & 16711680;     // Catch: Throwable -> L13
        int r10 = ((r6 & (-16711936)) | r8) | r7;     // Catch: Throwable -> L13
        r3[(((r13 - r4) - 1) * r12) + r5] = r10;     // Catch: Throwable -> L13
        r5 = r5 + 1;     // Catch: Throwable -> L13
        goto L8
    L10:
        r4 = r4 + 1;     // Catch: Throwable -> L13
        goto L6
    L11:
        new Matrix().postScale(1.0f, -1.0f);     // Catch: Throwable -> L13
        Bitmap r14 = Bitmap.createBitmap(r3, r12, r13, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L13
        this.mState = 0;     // Catch: Throwable -> L13
        notifyBitmap(r14);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        notifyError(th);
        return;
    }

    public void take(GL10 r13, int r14, int r15) {
        if (this.mState != 2) goto L20;
        this.mState = 1;
        int r1 = r14 * r15;
        int[] r2 = new int[r1];     // Catch: Throwable -> L13
        int[] r3 = new int[r1];     // Catch: Throwable -> L13
        IntBuffer r10 = IntBuffer.wrap(r2);     // Catch: Throwable -> L13
        r10.position(0);     // Catch: Throwable -> L13
        r13.glReadPixels(0, 0, r14, r15, 6408, 5121, r10);     // Catch: Throwable -> L13
        int r16 = 0;
    L6:
        if (r16 >= r15) goto L11;
        int r4 = 0;
    L8:
        if (r4 >= r14) goto L10;
        int r5 = r2[(r16 * r14) + r4];     // Catch: Throwable -> L13
        int r6 = (r5 >> 16) & 255;     // Catch: Throwable -> L13
        int r7 = (r5 << 16) & 16711680;     // Catch: Throwable -> L13
        int r8 = ((r5 & (-16711936)) | r7) | r6;     // Catch: Throwable -> L13
        r3[(((r15 - r16) - 1) * r14) + r4] = r8;     // Catch: Throwable -> L13
        r4 = r4 + 1;     // Catch: Throwable -> L13
        goto L8
    L10:
        r16 = r16 + 1;     // Catch: Throwable -> L13
        goto L6
    L11:
        Bitmap r17 = Bitmap.createBitmap(r3, r14, r15, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L13
        this.mState = 0;     // Catch: Throwable -> L13
        notifyBitmap(r17);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        notifyError(th);
        return;
    }

    public void take2(int r9, int r10) {
        if (this.mState != 2) goto L16;
        this.mState = 1;
        ByteBuffer r0 = ByteBuffer.allocateDirect((r9 * r10) * 4);     // Catch: Throwable -> L10
        r0.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L10
        GLES20.glReadPixels(0, 0, r9, r10, 6408, 5121, r0);     // Catch: Throwable -> L10
        if (this.mScreenShotCallback == null) goto L8;
        Bitmap r11 = Bitmap.createBitmap(r9, r10, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L10
        r11.copyPixelsFromBuffer(r0);     // Catch: Throwable -> L10
        notifyBitmap(r11);     // Catch: Throwable -> L10
    L8:
        this.mState = 0;     // Catch: Throwable -> L10
    L12:
        this.mScreenShotCallback = null;
        return;
    L10:
        th = move-exception;
        notifyError(th);
        goto L12
    }

    public void take2RGBA(int r11, int r12) {
        if (this.mState != 2) goto L12;
        this.mState = 1;
        YMFLog.info(this, "[SCapture]", "faceShot start...");     // Catch: Throwable -> L7
        int r0 = (r11 * r12) * 4;     // Catch: Throwable -> L7
        ByteBuffer r9 = ByteBuffer.wrap(new byte[r0], 0, r0);     // Catch: Throwable -> L7
        r9.position(0);     // Catch: Throwable -> L7
        r9.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L7
        GLES20.glReadPixels(0, 0, r11, r12, 6408, 5121, r9);     // Catch: Throwable -> L7
        this.mState = 0;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        notifyError(th);
        return;
    }

    public boolean takeScreenShot(YYMediaSample r6) {
        if (this.mState != 2) goto L29;
        YMFLog.info(this, "[SCapture]", "processMediaSample take snapshot, width:" + r6.mWidth + " height:" + r6.mHeight);
        if (this.mScreenShotCallback == null) goto L29;
        if (r6.mIsPreviewMirrorEnable != r6.mDataMirror) goto L9;
    L11:
        boolean r0 = false;
    L12:
        int r3 = r6.mImageFormat;
        if (r3 == 0) goto L27;
        if (r3 == 1) goto L26;
        if (r3 != 2) goto L17;
        YMFImageBuffer r7 = r6.mI420;
    L28:
        takeWithBuffer(r7, r3, r0);
        goto L29
    L17:
        if (r3 != 36) goto L19;
        r7 = r6.mRGBA;
        goto L28
    L19:
        if (r3 != 69) goto L21;
    L23:
        take2(r6.mClipWidth, r6.mClipHeight);
        goto L29
    L21:
        if (r3 == 70) goto L23;
    L26:
        r7 = r6.mNV12;
        goto L28
    L27:
        r7 = r6.mNV21;
        goto L28
    L9:
        if (r6.mCameraFacing != 1) goto L11;
        r0 = true;
    L29:
        return false;
    }
}
