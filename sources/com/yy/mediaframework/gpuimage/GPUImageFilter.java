package com.yy.mediaframework.gpuimage;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.opengl.GLES20;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.gpuimage.custom.OF_EffectInfo;
import com.yy.mediaframework.gpuimage.util.OpenGlUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.io.InputStream;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageFilter {
    private boolean m2DTextureEnable;
    private String mFragmentShader;
    protected int mGLAttribPosition;
    protected int mGLAttribTextureCoordinate;
    protected int mGLProgId;
    protected int mGLUniformTexture;
    protected int mImageHeight;
    protected int mImageWidth;
    protected boolean mIsInitialized;
    protected int mOutputHeight;
    protected int mOutputWidth;
    private final LinkedList<Runnable> mRunOnDraw;
    protected int mTextureTarget;
    private final String mVertexShader;
    private int muTexMatrixLoc;

    public GPUImageFilter() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    public GPUImageFilter(String r2, String r3) {
        this.mRunOnDraw = new LinkedList();
        this.mVertexShader = r2;
        this.mFragmentShader = r3;
    }

    public static String convertStreamToString(InputStream r1) {
        Scanner r2 = new Scanner(r1).useDelimiter("\\A");
        if (r2.hasNext() == true) goto L7;
        return "";
    L7:
        return r2.next();
    }

    public static String loadShader(String r2, Context r3) {
        InputStream r4 = r3.getAssets().open(r2);     // Catch: Exception -> L4
        String r5 = convertStreamToString(r4);     // Catch: Exception -> L4
        r4.close();     // Catch: Exception -> L4
        return r5;
    L4:
        e = move-exception;
        YMFLog.info(null, "[Util    ]", "loadShader exception:" + e.getMessage());
        return "";
    }

    public void checkTextureTypeUpdate(int r1) {
    }

    public final void destroy() {
        YMFLog.info(this, "[Util    ]", "destroy");
        this.mIsInitialized = false;
        GLES20.glDeleteProgram(this.mGLProgId);
        onDestroy();
    }

    public void enable2DTextureDraw(boolean r1) {
        this.m2DTextureEnable = r1;
    }

    public int getAttribPosition() {
        return this.mGLAttribPosition;
    }

    public int getAttribTextureCoordinate() {
        return this.mGLAttribTextureCoordinate;
    }

    public String getFragmentShader() {
        return this.mFragmentShader;
    }

    public int getLastTextureID() {
        return -1;
    }

    public OF_EffectInfo getOfEffectInfo() {
        return null;
    }

    public int getOutputHeight() {
        return this.mOutputHeight;
    }

    public int getOutputWidth() {
        return this.mOutputWidth;
    }

    public int getProgram() {
        return this.mGLProgId;
    }

    public float getStickerEffectParam() {
        return 0.0f;
    }

    public int getUniformTexture() {
        return this.mGLUniformTexture;
    }

    public final void init() {
        onInitExt(false);
        onInit();
        this.mIsInitialized = true;
        onInitialized();
    }

    public final void initForExternalTextureInput(boolean r3) {
        YMFLog.info(this, "[Util    ]", "initForExternalTextureInput:" + r3);
        onInitExt(r3);
        onInit();
        this.mIsInitialized = true;
        onInitialized();
    }

    public void isAnimationTagExist(String r1) {
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void onBeautyParamChanged() {
    }

    public void onDestroy() {
    }

    public void onDraw(int r7, FloatBuffer r8, FloatBuffer r9, int r10, float[] r11, boolean r12, byte[] r13) {
        OpenGlUtils.checkGlError("onDraw");
        GLES20.glUseProgram(this.mGLProgId);
        runPendingOnDrawTasks();
        if (this.mIsInitialized == true) goto L6;
        YMFLog.debug(this, "[Util    ]", "onDraw mIsInitialized false");
        return;
    L6:
        OpenGlUtils.checkGlError("glUseProgram");
        r8.position(0);
        GLES20.glVertexAttribPointer(this.mGLAttribPosition, 2, 5126, false, 0, r8);
        GLES20.glEnableVertexAttribArray(this.mGLAttribPosition);
        r9.position(0);
        GLES20.glVertexAttribPointer(this.mGLAttribTextureCoordinate, 2, 5126, false, 0, r9);
        GLES20.glEnableVertexAttribArray(this.mGLAttribTextureCoordinate);
        OpenGlUtils.checkGlError("glEnableVertexAttribArray");
        GLES20.glUniformMatrix4fv(this.muTexMatrixLoc, 1, false, r11, 0);
        OpenGlUtils.checkGlError("glUniformMatrix4fv");
        if (r7 == (-1)) goto L9;
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(r10, r7);
        OpenGlUtils.checkGlError("glBindTexture");
    L9:
        onDrawArraysPre(r7, r8, r9, r10, r11);
        OpenGlUtils.checkGlError("onDrawArraysPre");
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.mGLAttribPosition);
        GLES20.glDisableVertexAttribArray(this.mGLAttribTextureCoordinate);
        GLES20.glBindTexture(r10, 0);
        OpenGlUtils.checkGlError("glBindTexture");
    }

    protected void onDrawArraysPre(int r1, FloatBuffer r2, FloatBuffer r3, int r4, float[] r5) {
    }

    public void onImageSizeChanged(int r1, int r2) {
        this.mImageWidth = r1;
        this.mImageHeight = r2;
    }

    public void onInit() {
        YMFLog.info(this, "[Util    ]", "onInit");
    }

    @TargetApi(15)
    public void onInitExt(boolean r4) {
        YMFLog.info(this, "[Util    ]", "onInitExt:" + r4);
        String r0 = this.mFragmentShader;
        this.mTextureTarget = 3553;
        if (r4 == false) goto L5;
        this.mTextureTarget = 36197;
        r0 = "#extension GL_OES_EGL_image_external : require\n" + this.mFragmentShader.replace("uniform sampler2D inputImageTexture;", "uniform samplerExternalOES inputImageTexture;");
    L5:
        int r5 = OpenGlUtils.loadProgram(this.mVertexShader, r0);
        this.mGLProgId = r5;
        this.mGLAttribPosition = GLES20.glGetAttribLocation(r5, "position");
        this.mGLUniformTexture = GLES20.glGetUniformLocation(this.mGLProgId, "inputImageTexture");
        this.mGLAttribTextureCoordinate = GLES20.glGetAttribLocation(this.mGLProgId, "inputTextureCoordinate");
        this.muTexMatrixLoc = GLES20.glGetUniformLocation(this.mGLProgId, "uTexMatrix");
        this.mIsInitialized = true;
    }

    public void onInitialized() {
        YMFLog.info(this, "[Util    ]", "onInitialized");
    }

    public void onOutputSizeChanged(int r3, int r4) {
        YMFLog.info(this, "[Util    ]", "onOutputSizeChanged width:" + r3 + " ,height:" + r4);
        this.mOutputWidth = r3;
        this.mOutputHeight = r4;
    }

    public void removeJoyPkEffectWithTag(String r1) {
    }

    protected void runOnDraw(Runnable r3) {
        if (this.mIsInitialized == true) goto L5;
        return;
    L5:
        LinkedList<Runnable> r0 = this.mRunOnDraw;
        monitor-enter(r0);
        this.mRunOnDraw.addLast(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected void runPendingOnDrawTasks() {
    L3:
        if (this.mRunOnDraw.isEmpty() == true) goto L5;
        this.mRunOnDraw.removeFirst().run();
        goto L3
    }

    public void setBeauty5Effect(String r1) {
    }

    public void setBeautyParam(float r1) {
    }

    public void setEncodeSize(int r1, int r2) {
    }

    public void setFaceLiftValue(Map<Integer, Float> r1) {
    }

    public void setFaceLiftValueOpt(Map<Integer, Float> r1) {
    }

    protected void setFloat(final int r2, final float r3) {
        runOnDraw(new AnonymousClass2(this, r2, r3));
    }

    protected void setFloatArray(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass6(this, r2, r3));
    }

    protected void setFloatVec2(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass3(this, r2, r3));
    }

    protected void setFloatVec3(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass4(this, r2, r3));
    }

    protected void setFloatVec4(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass5(this, r2, r3));
    }

    public void setFragmentShader(String r1) {
        this.mFragmentShader = r1;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r1) {
    }

    public void setGiftEffect(String r1) {
    }

    protected void setInteger(final int r2, final int r3) {
        runOnDraw(new AnonymousClass1(this, r2, r3));
    }

    public void setJoyPkEffect(String r1, int r2, String r3) {
    }

    public void setLookupTablePath(String r1) {
    }

    public void setNewStickerEffect(String r1, String r2) {
    }

    protected void setPoint(final int r2, final PointF r3) {
        runOnDraw(new AnonymousClass7(this, r3, r2));
    }

    public void setStickerEffect(String r1) {
    }

    public void setStickerEffectParam(float r1) {
    }

    public void setThinFaceParam(float r1) {
    }

    protected void setUniformMatrix3f(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass8(this, r2, r3));
    }

    protected void setUniformMatrix4f(final int r2, final float[] r3) {
        runOnDraw(new AnonymousClass9(this, r2, r3));
    }

    public void setWitnessFilterPath(String r1) {
    }
}
