package com.yy.mediaframework.utils;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Environment;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gpuimage.util.GLShaderProgram;
import com.yy.mediaframework.gpuimage.util.TextureRotationUtil;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class OESTO2DTool {
    public static String fragmentShader = "#extension GL_OES_EGL_image_external : require                     \nprecision mediump float;                                           \nvarying vec2 vTexCoord;                                            \nuniform samplerExternalOES uTexture0;                              \nvoid main()                                                        \n{                                                                  \n    vec4 color = texture2D(uTexture0, vTexCoord);                  \n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);  \n}";
    private final float[] CUBE;
    private String mFileNamePrefix;
    private int mFrameBuffer;
    private FloatBuffer mGLTextureBuffer;
    private FloatBuffer mMasterVertexBuffer;
    private int mQuality;
    private GLShaderProgram mShaderProgram;
    private int mSnapIndex;
    private String mSnapShotPath;
    private int mTexture2d;
    private ByteBuffer snapByteBuffer;

    static {
    }

    public OESTO2DTool() {
        this.mFrameBuffer = -1;
        this.mTexture2d = -1;
        this.mSnapShotPath = Environment.getExternalStorageDirectory().getPath() + "/YYImage";
        this.mFileNamePrefix = "snap";
        this.mQuality = 50;
        float[] r0 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        this.CUBE = r0;
        int[] r2 = new int[1];
        GLES20.glGenFramebuffers(1, r2, 0);
        this.mFrameBuffer = r2[0];
        GLShaderProgram r1 = new GLShaderProgram();
        this.mShaderProgram = r1;
        r1.setProgram("attribute vec4 aPosition;          \nattribute vec4 aTextureCoord;      \nvarying vec2 vTexCoord;            \nvoid main()                        \n{                                  \n    gl_Position = aPosition;       \n    vTexCoord = aTextureCoord.xy;  \n}", fragmentShader);
        FloatBuffer r3 = ByteBuffer.allocateDirect(r0.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mMasterVertexBuffer = r3;
        r3.put(r0).position(0);
        FloatBuffer r4 = ByteBuffer.allocateDirect(TextureRotationUtil.FULL_RECTANGLE_TEX_COORDS.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        r4.put(TextureRotationUtil.TEXTURE_ROTATED_90).position(0);
        this.mGLTextureBuffer = GlUtil.setFlipY(r4);
        if (this.mSnapShotPath == null) goto L12;
        File r5 = new File(this.mSnapShotPath);
        if (r5.exists() == false) goto L9;
        if (r5.isDirectory() == false) goto L9;
        return;
    L9:
        if (r5.mkdirs() == true) goto L14;
        YMFLog.error(this, "[Util    ]", "mkdirs " + this.mSnapShotPath + " failed !");
        return;
    L14:
        return;
    }

    static /* synthetic */ int access$000(OESTO2DTool r0) {
        return r0.mSnapIndex;
    }

    static /* synthetic */ int access$008(OESTO2DTool r2) {
        int r0 = r2.mSnapIndex;
        r2.mSnapIndex = r0 + 1;
        return r0;
    }

    static /* synthetic */ String access$100(OESTO2DTool r0) {
        return r0.mSnapShotPath;
    }

    static /* synthetic */ String access$200(OESTO2DTool r0) {
        return r0.mFileNamePrefix;
    }

    static /* synthetic */ int access$300(OESTO2DTool r0) {
        return r0.mQuality;
    }

    private void saveToFile(final Bitmap r4) {
        f.h(new f(new AnonymousClass1(this, r4), "\u200bcom.yy.mediaframework.utils.OESTO2DTool", "com.yy.mediaframework.utils.OESTO2DTool#saveToFile"), "\u200bcom.yy.mediaframework.utils.OESTO2DTool").start();
    }

    public int ConvertOES(int r21, int r22, int r23) {
        GLES20.glViewport(0, 0, r22, r23);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        int r1 = GLUtil.genTexture(3553, r22, r23);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r1, 0);
        this.mShaderProgram.useProgram();
        this.mShaderProgram.setUniformTexture("uTexture0", 0, r21, 36197);
        this.mMasterVertexBuffer.position(0);
        this.mGLTextureBuffer.position(0);
        this.mShaderProgram.setVertexAttribPointer("aPosition", 2, 5126, false, 0, this.mMasterVertexBuffer);
        this.mShaderProgram.setVertexAttribPointer("aTextureCoord", 2, 5126, false, 0, this.mGLTextureBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFlush();
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return r1;
    }

    public int ConvertOES(int r21, int r22, int r23, int r24) {
        GLES20.glViewport(0, 0, r22, r23);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r24, 0);
        this.mShaderProgram.useProgram();
        this.mShaderProgram.setUniformTexture("uTexture0", 0, r21, 36197);
        this.mMasterVertexBuffer.position(0);
        this.mGLTextureBuffer.position(0);
        this.mShaderProgram.setVertexAttribPointer("aPosition", 2, 5126, false, 0, this.mMasterVertexBuffer);
        this.mShaderProgram.setVertexAttribPointer("aTextureCoord", 2, 5126, false, 0, this.mGLTextureBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFlush();
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return r24;
    }

    public void release() {
        int r0 = this.mFrameBuffer;
        if (r0 == (-1)) goto L5;
        GLES20.glDeleteFramebuffers(1, new int[]{r0}, 0);
        this.mFrameBuffer = -1;
    L5:
        GLShaderProgram r1 = this.mShaderProgram;
        if (r1 == null) goto L8;
        r1.destory();
        this.mShaderProgram = null;
    L8:
        FloatBuffer r2 = this.mMasterVertexBuffer;
        if (r2 == null) goto L11;
        r2.clear();
        this.mMasterVertexBuffer = null;
    L11:
        FloatBuffer r3 = this.mGLTextureBuffer;
        if (r3 == null) goto L14;
        r3.clear();
        this.mGLTextureBuffer = null;
    L14:
        int r4 = this.mTexture2d;
        if (r4 == (-1)) goto L17;
        GLES20.glDeleteTextures(1, new int[]{r4}, 0);
        this.mTexture2d = -1;
    L17:
        ByteBuffer r5 = this.snapByteBuffer;
        if (r5 == null) goto L21;
        r5.clear();
        this.snapByteBuffer = null;
        return;
    }

    public void saveOESTextureToJPEG(int r27, int r28, int r29) {
        GLES20.glViewport(0, 0, r28, r29);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.mTexture2d != (-1)) goto L6;
        this.mTexture2d = GLUtil.genTexture(3553, r28, r29);
    L6:
        if (this.snapByteBuffer != null) goto L8;
        ByteBuffer r1 = ByteBuffer.allocate((r28 * r29) * 4);
        this.snapByteBuffer = r1;
        r1.order(ByteOrder.nativeOrder());
    L8:
        GLES20.glBindFramebuffer(36160, this.mFrameBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mTexture2d, 0);
        this.mShaderProgram.useProgram();
        this.mShaderProgram.setUniformTexture("uTexture0", 0, r27, 36197);
        this.mMasterVertexBuffer.position(0);
        this.mGLTextureBuffer.position(0);
        this.mShaderProgram.setVertexAttribPointer("aPosition", 2, 5126, false, 0, this.mMasterVertexBuffer);
        this.mShaderProgram.setVertexAttribPointer("aTextureCoord", 2, 5126, false, 0, this.mGLTextureBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        ByteBuffer r2 = this.snapByteBuffer;
        if (r2 == null) goto L11;
        r2.clear();
        this.snapByteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r28, r29, 6408, 5121, this.snapByteBuffer);
        Bitmap r3 = Bitmap.createBitmap(r28, r29, Bitmap.Config.ARGB_8888);
        r3.copyPixelsFromBuffer(this.snapByteBuffer);
        saveToFile(r3);
    L11:
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }
}
