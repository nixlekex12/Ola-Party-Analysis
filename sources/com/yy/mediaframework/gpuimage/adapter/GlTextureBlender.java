package com.yy.mediaframework.gpuimage.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.WindowManager;
import com.yy.mediaframework.PictureInPictureDisplayInfo;
import com.yy.mediaframework.VideoRenderPosition;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.Drawable2d;
import com.yy.mediaframework.gles.FullFrameRect;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gles.Texture2dProgram;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.GLUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class GlTextureBlender {
    final float[] SLAVE_VEX_RIGHT_BOTTOM;
    public int fakeTextureId;
    private int mClipHeight;
    private int mClipWidth;
    Drawable2d.Prefab mDrawable2d;
    private int mEncodeHeight;
    private int mEncodeWidth;
    VideoLiveFilterContext mFilterContext;
    private boolean mFlipHorizontal;
    private boolean mFlipVertical;
    private int mHeight;
    private int mInputHeight;
    private int mInputWidth;
    private RectF mLastScreenCropArea;
    private FullFrameRect mOffScreen;
    private int mOffScreenFrameBuffer;
    private int mOffScreenTextureId;
    private int mScreenHeight;
    private int mScreenWidth;
    private FloatBuffer mSlaveVertexBuffer;
    private int mWidth;

    public GlTextureBlender(VideoLiveFilterContext r3) {
        this.mOffScreenFrameBuffer = -1;
        this.mOffScreenTextureId = -1;
        float[] r1 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 1.0f, -1.0f};
        this.SLAVE_VEX_RIGHT_BOTTOM = r1;
        this.fakeTextureId = -1;
        this.mLastScreenCropArea = new RectF();
        this.mFilterContext = r3;
        init(r3.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());
        FloatBuffer r4 = ByteBuffer.allocateDirect(r1.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer = r4;
        r4.put(r1).position(0);
        Context r5 = this.mFilterContext.getAndroidContext();
        this.mFilterContext.getAndroidContext();
        WindowManager r6 = (WindowManager) r5.getSystemService("window");
        Point r0 = new Point();
        r6.getDefaultDisplay().getRealSize(r0);
        this.mScreenWidth = r0.x;
        this.mScreenHeight = r0.y;
    }

    public GlTextureBlender(VideoLiveFilterContext r3, int r4, int r5) {
        this.mOffScreenFrameBuffer = -1;
        this.mOffScreenTextureId = -1;
        float[] r1 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 1.0f, -1.0f};
        this.SLAVE_VEX_RIGHT_BOTTOM = r1;
        this.fakeTextureId = -1;
        this.mLastScreenCropArea = new RectF();
        this.mFilterContext = r3;
        init(r4, r5);
        FloatBuffer r6 = ByteBuffer.allocateDirect(r1.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer = r6;
        r6.put(r1).position(0);
        Context r7 = this.mFilterContext.getAndroidContext();
        this.mFilterContext.getAndroidContext();
        WindowManager r8 = (WindowManager) r7.getSystemService("window");
        Point r9 = new Point();
        r8.getDefaultDisplay().getRealSize(r9);
        this.mScreenWidth = r9.x;
        this.mScreenHeight = r9.y;
    }

    private boolean checkClipRatioChanged(int r3, int r4, int r5, int r6) {
        if (this.mInputWidth == r3) goto L5;
    L12:
        YMFLog.info(this, "[Encoder ]", "inputWidth:" + r3 + " inputHeight:" + r4 + " clipWidth:" + r5 + " clipHeight:" + r6);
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

    private void checkImageSize(int r2, int r3) {
        if (this.mWidth == r2) goto L5;
    L7:
        destroy();
        init(r2, r3);
        return;
    L5:
        if (this.mHeight != r3) goto L7;
    }

    private Bitmap createColorBitmap(int r3, int r4) {
        YMFLog.info(this, "[Beauty  ]", "createColorBitmap");
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        new Canvas(r5).drawColor(0);
        return r5;
    }

    private int createTextureFromBitmap(Bitmap r6) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, r6, 0);
        return r1[0];
    }

    private void drawPeripherals(YYMediaSample r20) {
        FloatBuffer r2 = this.mFilterContext.mPeripheralsPosition.getPositionBuffer(false);
        FloatBuffer r3 = GlUtil.setFlipY(this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer());
        VideoRenderPosition r4 = this.mFilterContext.mPeripheralsPosition;
        if (r4.fillMode != 1) goto L5;
        r2 = r4.convertPositionBuffer(r20.mEncodeWidth, r20.mEncodeHeight, r4.srcWidth, r4.srcHeight);
        r3 = this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer();
    L5:
        FloatBuffer r15 = r3;
        this.mOffScreen.drawFrame(this.mFilterContext.getBackgroundTextureId(), r20.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), r20.mSlaveTextureId, r20.mSlaveTransformer, GlUtil.setFlipY(r2), r15);
        if (this.mFilterContext.mPeripheralsOrientation != 1) goto L8;
    L10:
        FloatBuffer r5 = this.mFilterContext.mCameraPostion.getDefaultTextureBuffer();
        VideoRenderPosition r6 = this.mFilterContext.mCameraPostion;
        if (r6.fillMode != 2) goto L20;
        int r7 = r6.dstWidth;
        if (r7 == 0) goto L17;
        int r8 = r6.dstHeight;
        if (r8 == 0) goto L17;
    L18:
        r5 = GlUtil.setFlipY(r6.convertTextureBuffer(r7, r8, r6.srcWidth, r6.srcHeight));
    L17:
        r7 = 1;
        r8 = 1;
    L20:
        if (r20.mCameraFacing == 1) goto L22;
    L24:
        FloatBuffer r10 = r5;
        this.mOffScreen.drawFrame(r20.mMasterTextureId, this.mFilterContext.mCameraPostion.getPositionBuffer(true), r10, r20.mMainTransformer, -1, -1, -1, null, null, null, false);
        return;
    L22:
        if (r20.mIsMirrorEnable == true) goto L24;
        r5 = GlUtil.setFlipX(r5);
        goto L24
    L8:
        if (this.fakeTextureId <= (-1)) goto L10;
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.mOffScreen.drawFrame(this.fakeTextureId, this.mFilterContext.mPeripheralsPosition.getDefaultVertexBuffer(), this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer(), r20.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), -1, null, null, null, false);
        GLES20.glDisable(3042);
        goto L10
    }

    private void fakeWatermarkBackground(int r1, int r2) {
        this.fakeTextureId = createTextureFromBitmap(createColorBitmap(r1, r2));
    }

    private void init(int r6, int r7) {
        this.mWidth = r6;
        this.mHeight = r7;
        this.mOffScreenTextureId = GLUtil.genTexture(3553, r6, r7);
        int[] r2 = new int[1];
        GLES20.glGenFramebuffers(1, r2, 0);
        int r1 = r2[0];
        this.mOffScreenFrameBuffer = r1;
        GLES20.glBindFramebuffer(36160, r1);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffScreenTextureId, 0);
        Texture2dProgram r3 = new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_2D_WITH_EXTRA_TXT_2);
        Drawable2d.Prefab r4 = Drawable2d.Prefab.FULL_RECTANGLE;
        float[] r5 = Drawable2d.FULL_RECTANGLE_TEX_COORDS;
        this.mOffScreen = new FullFrameRect(r3, r4, GlUtil.createFloatBuffer(r5), GlUtil.createFloatBuffer(r5));
        setEncoderFlipY();
        fakeWatermarkBackground(r6, r7);
    }

    private void setEncoderFlipY() {
        if (this.mOffScreen == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "encoder setEncoderFlipY");
        this.mOffScreen.setTextureFlipY(3);
        return;
    }

    private String transform2String(FloatBuffer r5) {
        StringBuilder r0 = new StringBuilder("vertex buffer::");
        int r1 = 0;
    L4:
        if (r1 >= r5.capacity()) goto L7;
        r0.append(r5.get(r1) + " ");
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.toString();
    }

    public int blend(int r15, float[] r16, int r17, int r18, int r19, int r20) {
        checkImageSize(r19, r20);
        GLES20.glViewport(0, 0, this.mWidth, this.mHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glBindFramebuffer(36160, this.mOffScreenFrameBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffScreenTextureId, 0);
        this.mOffScreen.drawFrame(r15, r16, r17, r18, -1, null, null);
        GLES20.glBindFramebuffer(36160, 0);
        return this.mOffScreenTextureId;
    }

    public int blend(YYMediaSample r21, int r22, int r23, boolean r24) {
        checkImageSize(r21.mEncodeWidth, r21.mEncodeHeight);
        if (this.mFilterContext == null) goto L37;
        GLES20.glBindFramebuffer(36160, this.mOffScreenFrameBuffer);     // Catch: Throwable -> L34
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffScreenTextureId, 0);     // Catch: Throwable -> L34
        GLES20.glViewport(0, 0, r21.mEncodeWidth, r21.mEncodeHeight);     // Catch: Throwable -> L34
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L34
        GLES20.glClear(16640);     // Catch: Throwable -> L34
        RectF r5 = r21.mScreenCropArea;     // Catch: Throwable -> L34
        if (r5 == null) goto L16;
        if (r5.equals(this.mLastScreenCropArea) == true) goto L16;
        YMFLog.info(this, "[Beauty  ]", "soft-ScreenLiveSession sample.mScreenCropArea:" + r21.mScreenCropArea);     // Catch: Throwable -> L34
        this.mLastScreenCropArea.set(r21.mScreenCropArea);     // Catch: Throwable -> L34
        if (this.mEncodeWidth != r21.mEncodeWidth) goto L12;
    L14:
        YMFLog.warn(this, "[Beauty  ]", "soft-screen clip ratio and encode ratio not change at the same time...");     // Catch: Throwable -> L34
    L23:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L26;
        flip(r21);     // Catch: Throwable -> L34
        updateVertexBuffer(this.mSlaveVertexBuffer, r21.mPictureInPictureDisplayInfo);     // Catch: Throwable -> L34
        this.mOffScreen.drawFrame(r21.mMasterTextureId, r21.mMainTransformer, r22, r23, r21.mSlaveTextureId, r21.mSlaveTransformer, this.mSlaveVertexBuffer, GlUtil.adjustDualCameraSlaveTexture(r21, this.mFilterContext.mCameraPreviewConfig.getWidth(), this.mFilterContext.mCameraPreviewConfig.getHeight()));     // Catch: Throwable -> L34
    L32:
        GLES20.glBindFramebuffer(36160, 0);     // Catch: Throwable -> L34
        goto L37
    L26:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L28;
        drawPeripherals(r21);     // Catch: Throwable -> L34
        goto L32
    L28:
        flip(r21);     // Catch: Throwable -> L34
        if (r21.mUseExternalVideoFrame == false) goto L31;
        this.mOffScreen.adjustVertex(r21.mWidth, r21.mHeight, r21.mClipWidth, r21.mClipHeight, r21.mExternalFrameScaleMode);     // Catch: Throwable -> L34
    L31:
        this.mOffScreen.drawFrame(r21.mMasterTextureId, r21.mMainTransformer, r22, r23, -1, null, null);     // Catch: Throwable -> L34
        goto L32
    L12:
        if (this.mEncodeHeight == r21.mEncodeHeight) goto L14;
        YMFLog.info(this, "[Beauty  ]", "soft-ScreenLiveSession adjustTextureArea...");     // Catch: Throwable -> L34
        this.mOffScreen.adjustTextureArea(r21.mScreenCropArea, this.mScreenWidth, this.mScreenHeight, true);     // Catch: Throwable -> L34
    L16:
        if (r21.mScreenCropArea != null) goto L23;
        if (r21.mUseExternalVideoFrame == true) goto L23;
        if (checkClipRatioChanged(r21.mWidth, r21.mHeight, r21.mClipWidth, r21.mClipHeight) == false) goto L23;
        YMFLog.info(this, "[Beauty  ]", "soft-VideoLiveSession adjustTexture..");     // Catch: Throwable -> L34
        this.mOffScreen.adjustTexture(r21.mWidth, r21.mHeight, r21.mClipWidth, r21.mClipHeight);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        YMFLog.error(this, "[Beauty  ]", "blend exception:" + th.getMessage());
        GLES20.glBindFramebuffer(36160, 0);
    L37:
        return this.mOffScreenTextureId;
    }

    public void destroy() {
        int r0 = this.mOffScreenTextureId;
        if (r0 <= 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mOffScreenTextureId = -1;
    L5:
        int r1 = this.mOffScreenFrameBuffer;
        if (r1 <= 0) goto L8;
        GLES20.glDeleteFramebuffers(1, new int[]{r1}, 0);
        this.mOffScreenFrameBuffer = -1;
    L8:
        FullFrameRect r2 = this.mOffScreen;
        if (r2 == null) goto L11;
        r2.release(true);
        this.mOffScreen = null;
    L11:
        int r3 = this.fakeTextureId;
        if (r3 <= 0) goto L15;
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
        this.fakeTextureId = -1;
        return;
    }

    public void flip(YYMediaSample r4) {
        this.mOffScreen.resetFlip();
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L37;
        int r0 = r4.mCameraFacing;
        if (r0 != 1) goto L21;
        if (r4.mOrientation != 2) goto L14;
        int r1 = r4.mOrginalCameraFacing;
        boolean r5 = r4.mIsMirrorEnable;
        if (r1 != r0) goto L12;
        if (r5 == true) goto L42;
    L40:
        this.mOffScreen.flipXMasterPicture();
        return;
    L42:
        return;
    L12:
        if (r5 == false) goto L35;
    L28:
        this.mOffScreen.flipXScreen();
        return;
    L35:
        this.mOffScreen.flipXSlavePicture();
        return;
    L14:
        int r2 = r4.mOrginalCameraFacing;
        boolean r6 = r4.mIsMirrorEnable;
        if (r2 == r0) goto L18;
        if (r6 == true) goto L33;
        this.mOffScreen.flipYScreenXMaster();
        return;
    L33:
        this.mOffScreen.flipYScreen();
        return;
    L18:
        if (r6 == false) goto L40;
        return;
    L21:
        if (r4.mOrientation != 2) goto L29;
        int r3 = r4.mOrginalCameraFacing;
        boolean r7 = r4.mIsMirrorEnable;
        if (r3 != r0) goto L26;
        if (r7 == false) goto L35;
        return;
    L26:
        if (r7 == true) goto L28;
    L29:
        int r8 = r4.mOrginalCameraFacing;
        boolean r9 = r4.mIsMirrorEnable;
        if (r8 == r0) goto L34;
        if (r9 == true) goto L33;
        this.mOffScreen.flipYScreenXSlave();
        return;
    L34:
        if (r9 == false) goto L35;
        return;
    L37:
        if (r4.mCameraFacing == 1) goto L39;
        return;
    L39:
        if (r4.mIsMirrorEnable == false) goto L40;
    }

    public void updateVertexBuffer(FloatBuffer r5, PictureInPictureDisplayInfo r6) {
        if (r6 != null) goto L5;
        YMFLog.error(this, "[Util    ]", "updateVertexBuffer, invalid PictureInPictureDisplayInfo");
        return;
    L5:
        r5.put(0, 1.0f - r6.scaleRatio);
        r5.put(1, r6.bottomOffset + r6.scaleRatio);
        r5.put(2, 1.0f);
        r5.put(3, r6.bottomOffset + r6.scaleRatio);
        r5.put(4, 1.0f - r6.scaleRatio);
        r5.put(5, r6.bottomOffset);
        r5.put(6, 1.0f);
        r5.put(7, r6.bottomOffset);
    }
}
