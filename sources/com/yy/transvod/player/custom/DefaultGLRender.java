package com.yy.transvod.player.custom;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.opengles.OpenGLUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultGLRender implements ICustomGLRender {
    public static final float[] MATRIX4FV_VERTEX = null;
    private volatile boolean bScreen;
    private Object callback;
    private Executor executor;
    private final AtomicBoolean mAvailable;
    public float[] mClearColor;
    private final float[] mCubeAndTextureArray;
    protected CustomVideoSample mCurVideoSample;
    private int mDisplayMode;
    protected float[] mFrameModelViewVertexArray;
    protected boolean mIsSpecialMp4WithAlpha;
    protected int mModelViewUniform;
    private boolean mNeedUpdateParams;
    private int mOrientateMode;
    protected int mPositionLoc;
    private int mProgramId;
    protected int mProjectionUniform;
    protected int mSamplerFilter;
    protected int mSurfaceHeight;
    protected int mSurfaceWidth;
    protected int mTexCoordLoc;
    private float[] mTextureTransform;
    protected int mTextureTransformUniform;
    private int mUserRotateMode;
    protected int[] mVertexBufferIds;
    private final FloatBuffer[] mVertexBuffers;

    static {
        MATRIX4FV_VERTEX = new float[]{-1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
    }

    DefaultGLRender() {
        this.mProgramId = -1;
        this.mPositionLoc = -1;
        this.mTexCoordLoc = -1;
        this.mModelViewUniform = -1;
        this.mProjectionUniform = -1;
        this.mTextureTransformUniform = -1;
        this.mClearColor = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.mAvailable = new AtomicBoolean(false);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mDisplayMode = -1;
        this.mOrientateMode = -1;
        this.mSamplerFilter = 1;
        this.mUserRotateMode = -1;
        float[] r0 = MATRIX4FV_VERTEX;
        this.mCubeAndTextureArray = new float[r0.length];
        this.mVertexBuffers = new FloatBuffer[]{r4};
        this.mVertexBufferIds = new int[1];
        this.mFrameModelViewVertexArray = new float[r0.length];
        this.mTextureTransform = new float[r0.length];
        this.bScreen = false;
        FloatBuffer r4 = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        r4.put(r0).rewind();
        this.mNeedUpdateParams = true;
        TLog.info(this, "DefaultGLRender");
    }

    static /* synthetic */ Object access$000(DefaultGLRender r0) {
        return r0.callback;
    }

    private boolean drawTexture(CustomVideoSample r4, boolean r5) {
        if (onIsTexturePrepare() == true) goto L5;
        return false;
    L5:
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        onSetupGLClearColor();
        GLES20.glClear(16384);
        if (this.mNeedUpdateParams == true) goto L8;
        if (r5 == true) goto L8;
    L9:
        GLES20.glUseProgram(this.mProgramId);
        onGLDraw();
        GLES20.glUseProgram(0);
        return true;
    L8:
        onCalcVAO();
        onCalcModelViewProjectionMatrix(r4.videoRotateMode);
        this.mNeedUpdateParams = false;
        onGLParamsChange();
        TLog.info(this, "drawTexture : mNeedUpdateParams = " + this.mNeedUpdateParams + " videoSampleInfoChanged = " + r5 + " videoSample = " + r4);
        goto L9
    }

    private int getGLSamplerFilter(int r3) {
        if (r3 != 0) goto L5;
    L7:
        return 9729;
    L5:
        if (r3 == 1) goto L7;
        return 9728;
    }

    private static float getThreePositionFloat(float r1) {
        return ((int) (r1 * 1000.0f)) / 1000.0f;
    }

    private void glCalcUV(float[] r22) {
        CustomVideoSample r1 = this.mCurVideoSample;
        int r2 = r1.width;
        int r3 = r1.height;
        int r4 = r1.videoBufferPlaneWidth;
        int r5 = r1.videoBufferPlaneHeight;
        if (r1.videoBuffer != null) goto L6;
        r4 = r2;
        r5 = r3;
    L6:
        if (this.mIsSpecialMp4WithAlpha == false) goto L8;
        r2 = r2 / 2;
        r4 = r4 / 2;
    L8:
        int r6 = r1.videoRotateMode;
        float r7 = r1.videoDisplayAspectRatio;
        int r8 = this.mOrientateMode;
        int r9 = this.mDisplayMode;
        int r10 = this.mSurfaceWidth;
        int r11 = this.mSurfaceHeight;
        if (r8 != 1) goto L11;
        r11 = r10;
        r10 = r11;
    L11:
        float r12 = r2 / r4;
        float r13 = r3 / r5;
        if (r6 == 1) goto L14;
        if (r6 == 3) goto L14;
    L15:
        float r14 = getThreePositionFloat(r12);
        float r15 = getThreePositionFloat(r13);
        r22[2] = 0.0f;
        r22[3] = 0.0f;
        r22[6] = r14;
        r22[7] = 0.0f;
        r22[10] = 0.0f;
        r22[11] = r15;
        r22[14] = r14;
        r22[15] = r15;
        if (r9 == 2) goto L18;
        return;
    L18:
        if (r7 <= 0.0f) goto L20;
        float r16 = 1.0f / r7;
    L21:
        int r17 = OpenGLUtils.float2int(r10 * r16);
        if (r17 <= r11) goto L29;
        float r18 = ((r17 - r11) >> 1) / r17;
        if (r6 == 1) goto L28;
        if (r6 == 3) goto L28;
        r22[3] = r22[3] + r18;
        r22[7] = r22[7] + r18;
        r22[11] = r22[11] - r18;
        r22[15] = r22[15] - r18;
        return;
    L28:
        r22[2] = r22[2] + r18;
        r22[6] = r22[6] - r18;
        r22[10] = r22[10] + r18;
        r22[14] = r22[14] - r18;
        return;
    L29:
        int r19 = OpenGLUtils.float2int(r11 / r16);
        float r20 = ((r19 - r10) >> 1) / r19;
        if (r6 == 1) goto L34;
        if (r6 == 3) goto L34;
        r22[2] = r22[2] + r20;
        r22[6] = r22[6] - r20;
        r22[10] = r22[10] + r20;
        r22[14] = r22[14] - r20;
        return;
    L34:
        r22[3] = r22[3] + r20;
        r22[7] = r22[7] + r20;
        r22[11] = r22[11] - r20;
        r22[15] = r22[15] - r20;
        return;
    L20:
        r16 = r3 / r2;
    L14:
        r3 = r2;
        r2 = r3;
        r12 = r13;
        r13 = r12;
        goto L15
    }

    private void glCalcXY(float[] r18) {
        r18[0] = -1.0f;
        float r4 = 1.0f;
        r18[1] = 1.0f;
        r18[4] = 1.0f;
        r18[5] = 1.0f;
        r18[8] = -1.0f;
        r18[9] = -1.0f;
        r18[12] = 1.0f;
        r18[13] = -1.0f;
        int r2 = this.mSurfaceWidth;
        int r11 = this.mSurfaceHeight;
        if (this.mOrientateMode != 1) goto L5;
        r11 = r2;
        r2 = r11;
    L5:
        int r12 = this.mDisplayMode;
        CustomVideoSample r13 = this.mCurVideoSample;
        int r14 = r13.width;
        if (this.mIsSpecialMp4WithAlpha == false) goto L8;
        r14 = r14 / 2;
    L8:
        int r15 = r13.height;
        float r9 = r13.videoDisplayAspectRatio;
        int r16 = r13.videoRotateMode;
        if (r16 == 1) goto L13;
        if (r16 == 3) goto L13;
        r15 = r14;
        r14 = r15;
    L13:
        if (r12 == 1) goto L15;
        return;
    L15:
        if (r9 > 0.0f) goto L18;
        r4 = r14;
        r9 = r15;
    L18:
        float r5 = r4 / r9;
        float r10 = r2;
        int r17 = OpenGLUtils.float2int(r10 * r5);
        if (r17 > r11) goto L26;
        float r3 = (r11 - r17) / r11;
        if (r16 == 1) goto L25;
        if (r16 == 3) goto L25;
        r18[1] = r18[1] - r3;
        r18[5] = r18[5] - r3;
        r18[9] = r18[9] + r3;
        r18[13] = r18[13] + r3;
        return;
    L25:
        r18[0] = r18[0] + r3;
        r18[4] = r18[4] - r3;
        r18[8] = r18[8] + r3;
        r18[12] = r18[12] - r3;
        return;
    L26:
        float r6 = (r2 - OpenGLUtils.float2int(r11 / r5)) / r10;
        if (r16 == 1) goto L31;
        if (r16 == 3) goto L31;
        r18[0] = r18[0] + r6;
        r18[4] = r18[4] - r6;
        r18[8] = r18[8] + r6;
        r18[12] = r18[12] - r6;
        return;
    L31:
        r18[1] = r18[1] - r6;
        r18[5] = r18[5] - r6;
        r18[9] = r18[9] + r6;
        r18[13] = r18[13] + r6;
    }

    private boolean isVideoSampleInfoChange(CustomVideoSample r6) {
        CustomVideoSample r0 = this.mCurVideoSample;
        if (r0 != null) goto L8;
        String r7 = "isVideoSampleInfoChange : " + r6.toString();
    L5:
        TLog.info(this, r7);
        return true;
    L8:
        if (r6.width == r0.width) goto L10;
    L22:
        TLog.info(this, "isVideoSampleInfoChange : " + r6.toString());
        r7 = "mCurVideoSample : " + this.mCurVideoSample.toString();
        goto L5
    L10:
        if (r6.height != r0.height) goto L22;
        if (r6.videoBufferPlaneWidth != r0.videoBufferPlaneWidth) goto L22;
        if (r6.videoBufferPlaneHeight != r0.videoBufferPlaneHeight) goto L22;
        if (r6.videoRotateMode != r0.videoRotateMode) goto L22;
        if (r6.videoDisplayAspectRatio != r0.videoDisplayAspectRatio) goto L22;
        return false;
    }

    private void readPixels() {
        if (this.bScreen == true) goto L5;
        return;
    L5:
        final int r0 = this.mSurfaceWidth;
        final int r8 = this.mSurfaceHeight;
        final ByteBuffer r9 = ByteBuffer.allocateDirect((r0 * r8) * 4);
        r9.order(ByteOrder.nativeOrder());
        r9.position(0);
        GLES20.glReadPixels(0, 0, r0, r8, 6408, 5121, r9);
        this.bScreen = false;
        this.executor.execute(new AnonymousClass1(this, r0, r8, r9));
    }

    public float[] getCubeAndTextureArray() {
        return this.mCubeAndTextureArray;
    }

    public int getDisplayMode() {
        return this.mDisplayMode;
    }

    public int getProgramId() {
        return this.mProgramId;
    }

    public float[] getTextureTransform() {
        return this.mTextureTransform;
    }

    public int getVideoHeight() {
        return this.mCurVideoSample.height;
    }

    public int getVideoRotate() {
        return this.mCurVideoSample.videoRotateMode;
    }

    public int getVideoWidth() {
        return this.mCurVideoSample.width;
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public boolean glAvailable() {
        return this.mAvailable.get();
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public int glCreateOesTexture(int r5) {
        int r0 = OpenGLUtils.createTexture();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r0);
        float r2 = getGLSamplerFilter(r5);
        GLES20.glTexParameterf(36197, 10240, r2);
        GLES20.glTexParameterf(36197, 10241, r2);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glBindTexture(36197, 0);
        TLog.info(this, "glCreateOesTexture : sampleFilter = " + r5 + " oESTextureId = " + r0);
        return r0;
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glDrawClear() {
        if (glAvailable() == true) goto L7;
        String r0 = "glDrawClear: not glAvailable.";
    L5:
        TLog.info(this, r0);
        return;
    L7:
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        onSetupGLClearColor();
        GLES20.glClear(16384);
        r0 = "glDrawClear : ";
        goto L5
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glInit(GLRenderInitConfig r7) {
        if (this.mAvailable.get() == false) goto L6;
        TLog.warn(this, "already glInit.");
        return;
    L6:
        this.mSamplerFilter = r7.samplerFilter;
        this.mIsSpecialMp4WithAlpha = r7.isWithAlpha;
        int r0 = OpenGLUtils.createProgram(onGetVertexShaderCode(), onGetFragmentShaderCode());
        this.mProgramId = r0;
        if (r0 <= 0) goto L15;
        GLES20.glUseProgram(r0);
        this.mPositionLoc = GLES20.glGetAttribLocation(this.mProgramId, "a_position");
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mProgramId, "a_texCoord");
        this.mModelViewUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_modelView");
        this.mProjectionUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_projection");
        this.mTextureTransformUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_textureTransform");
        Matrix.setIdentityM(this.mTextureTransform, 0);
        Matrix.setIdentityM(this.mFrameModelViewVertexArray, 0);
        int[] r1 = this.mVertexBufferIds;
        GLES20.glGenBuffers(r1.length, r1, 0);
        int r2 = 0;
    L9:
        int[] r3 = this.mVertexBufferIds;
        if (r2 >= r3.length) goto L12;
        GLES20.glBindBuffer(34962, r3[r2]);
        GLES20.glBufferData(34962, 64, this.mVertexBuffers[r2], 35044);
        OpenGLUtils.checkGlError("glBufferData()");
        r2 = r2 + 1;
        goto L9
    L12:
        GLES20.glBindBuffer(34962, 0);
        onGlInit();
        GLES20.glUseProgram(0);
        this.mAvailable.set(true);
        TLog.info(this, "glInit : samplerFilter = " + r7.samplerFilter + " isWithAlpha = " + r7.isWithAlpha);
        return;
    L15:
        throw new RuntimeException("OpenGLUtils.createProgram() failed.");
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public boolean glReDraw() {
        if (glAvailable() == true) goto L6;
        TLog.info(this, "glReDraw: not glAvailable.");
        return false;
    L6:
        boolean r0 = drawTexture(this.mCurVideoSample, false);
        TLog.info(this, "glReDraw : " + r0);
        return r0;
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glReadPixels(Executor r2, Object r3) {
        if (glAvailable() == true) goto L6;
        TLog.info(this, "glReadPixels: not glAvailable.");
        return;
    L6:
        this.bScreen = true;
        this.executor = r2;
        this.callback = r3;
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glRelease() {
        if (glAvailable() == true) goto L7;
        String r0 = "glRelease: no need to release.";
    L5:
        TLog.info(this, r0);
        return;
    L7:
        TLog.info(this, "glRelease : OpenGL.release enter.");
        int r1 = 0;
    L8:
        int[] r2 = this.mVertexBufferIds;
        if (r1 >= r2.length) goto L11;
        r2[r1] = OpenGLUtils.safeDeleteBuffer(r2[r1]);
        r1 = r1 + 1;
        goto L8
    L11:
        Matrix.setIdentityM(this.mTextureTransform, 0);
        Matrix.setIdentityM(this.mFrameModelViewVertexArray, 0);
        this.mProgramId = OpenGLUtils.safeDeleteProgram(this.mProgramId);
        onGLRelease();
        this.mAvailable.set(false);
        r0 = "glRelease : OpenGL.release leave.";
        goto L5
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glRenderVideoSample(CustomVideoSample r3) {
        if (glAvailable() == true) goto L6;
        TLog.info(this, "glRenderVideoSample: not glAvailable.");
        return;
    L6:
        boolean r0 = isVideoSampleInfoChange(r3);
        this.mCurVideoSample = r3;
        if (onPrepareTexture(r3) == false) goto L10;
        drawTexture(r3, r0);
        readPixels();
        return;
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glUpdateClearColor(float r7, float r8, float r9, float r10) {
        this.mClearColor = new float[]{r7, r8, r9, r10};
        TLog.info(this, String.format(Locale.ENGLISH, "glUpdateClearColor : %f %f %f %f", new Object[]{Float.valueOf(r7), Float.valueOf(r8), Float.valueOf(r9), Float.valueOf(r10)}));
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glUpdateDeviceOrientateMode(int r4) {
        this.mOrientateMode = r4;
        this.mNeedUpdateParams = true;
        TLog.info(this, String.format(Locale.ENGLISH, "glUpdateDeviceOrientateMode : %d", new Object[]{Integer.valueOf(r4)}));
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glUpdateDisplayMode(int r4) {
        this.mDisplayMode = r4;
        this.mNeedUpdateParams = true;
        TLog.info(this, String.format(Locale.ENGLISH, "glUpdateDisplayMode : %d", new Object[]{Integer.valueOf(r4)}));
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glUpdateSurfaceSize(int r5, int r6) {
        this.mSurfaceWidth = r5;
        this.mSurfaceHeight = r6;
        this.mNeedUpdateParams = true;
        TLog.info(this, String.format(Locale.ENGLISH, "glUpdateSurfaceSize : %dx%d", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)}));
    }

    @Override // com.yy.transvod.player.custom.ICustomGLRender
    public void glUpdateUserRotateMode(int r4) {
        this.mUserRotateMode = r4;
        this.mNeedUpdateParams = true;
        TLog.info(this, String.format(Locale.ENGLISH, "glUpdateUserRotateMode : %d", new Object[]{Integer.valueOf(r4)}));
    }

    protected void markGlParamsChange() {
        this.mNeedUpdateParams = true;
    }

    protected void onCalcModelViewProjectionMatrix(int r19) {
        Matrix.setIdentityM(this.mFrameModelViewVertexArray, 0);
        int r2 = this.mUserRotateMode;
        if (r2 != 1) goto L5;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 90.0f, 0.0f, 0.0f, 1.0f);
    L9:
        if (r19 != 1) goto L11;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 90.0f, 0.0f, 0.0f, 1.0f);
        return;
    L11:
        if (r19 != 2) goto L13;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 180.0f, 0.0f, 0.0f, 1.0f);
        return;
    L13:
        if (r19 != 3) goto L18;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 270.0f, 0.0f, 0.0f, 1.0f);
        return;
    L18:
        return;
    L5:
        if (r2 != 2) goto L7;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 180.0f, 0.0f, 0.0f, 1.0f);
        goto L9
    L7:
        if (r2 != 3) goto L9;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 270.0f, 0.0f, 0.0f, 1.0f);
        goto L9
    }

    protected void onCalcVAO() {
        glCalcXY(this.mCubeAndTextureArray);
        glCalcUV(this.mCubeAndTextureArray);
        this.mVertexBuffers[0].put(this.mCubeAndTextureArray).rewind();
        GLES20.glBindBuffer(34962, this.mVertexBufferIds[0]);
        GLES20.glBufferData(34962, 64, this.mVertexBuffers[0], 35044);
        OpenGLUtils.checkGlError("glBufferData()");
        GLES20.glBindBuffer(34962, 0);
    }

    protected void onGLDraw() {
    }

    protected void onGLDrawArrays() {
        GLES20.glDrawArrays(5, 0, 4);
        OpenGLUtils.checkGlError("glDrawArrays()");
    }

    protected void onGLParamsChange() {
    }

    protected void onGLRelease() {
    }

    protected String onGetFragmentShaderCode() {
        return null;
    }

    protected String onGetVertexShaderCode() {
        return "precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n";
    }

    protected void onGlInit() {
    }

    protected boolean onIsTexturePrepare() {
        return false;
    }

    protected void onLoadGLParams() {
        GLES20.glBindBuffer(34962, this.mVertexBufferIds[0]);
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 16, 0);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 16, 8);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
        GLES20.glUniformMatrix4fv(this.mModelViewUniform, 1, false, this.mFrameModelViewVertexArray, 0);
        OpenGLUtils.checkGlError("mModelViewUniform");
        GLES20.glUniformMatrix4fv(this.mTextureTransformUniform, 1, false, this.mTextureTransform, 0);
        OpenGLUtils.checkGlError("mTextureTransformUniform");
    }

    protected boolean onPrepareTexture(CustomVideoSample r1) {
        return false;
    }

    protected void onSetupGLClearColor() {
        if (this.mIsSpecialMp4WithAlpha == false) goto L5;
        float r0 = 0.0f;
    L6:
        float[] r1 = this.mClearColor;
        GLES20.glClearColor(r1[0], r1[1], r1[2], r0);
        return;
    L5:
        r0 = this.mClearColor[3];
        goto L6
    }

    protected void onUnloadGLParams() {
        GLES20.glDisableVertexAttribArray(this.mPositionLoc);
        GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
        GLES20.glBindBuffer(34962, 0);
    }
}
