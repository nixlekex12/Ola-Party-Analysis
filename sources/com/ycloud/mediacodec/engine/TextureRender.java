package com.ycloud.mediacodec.engine;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class TextureRender {
    private float mAngle;
    private float[] mMVPMatrix;
    private int mProgram;
    private float[] mSTMatrix;
    private int mTextureID;
    private FloatBuffer mTriangleVertices;
    private final float[] mTriangleVerticesData;
    private int maPositionHandle;
    private int maTextureHandle;
    private int muMVPMatrixHandle;
    private int muSTMatrixHandle;

    public TextureRender() {
        float[] r0 = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.mTriangleVerticesData = r0;
        this.mMVPMatrix = new float[16];
        this.mSTMatrix = new float[16];
        this.mTextureID = -12345;
        FloatBuffer r1 = ByteBuffer.allocateDirect(r0.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices = r1;
        r1.put(r0).position(0);
        Matrix.setIdentityM(this.mSTMatrix, 0);
    }

    private int createProgram(String r5, String r6) {
        int r7 = loadShader(35633, r5);
        if (r7 != 0) goto L5;
        return 0;
    L5:
        int r8 = loadShader(35632, r6);
        if (r8 != 0) goto L8;
        return 0;
    L8:
        int r1 = GLES20.glCreateProgram();
        checkGlError("glCreateProgram");
        if (r1 != 0) goto L11;
        Log.e("TextureRender", "Could not create program");
    L11:
        GLES20.glAttachShader(r1, r7);
        checkGlError("glAttachShader");
        GLES20.glAttachShader(r1, r8);
        checkGlError("glAttachShader");
        GLES20.glLinkProgram(r1);
        int[] r9 = new int[1];
        GLES20.glGetProgramiv(r1, 35714, r9, 0);
        if (r9[0] == 1) goto L15;
        Log.e("TextureRender", "Could not link program: ");
        Log.e("TextureRender", GLES20.glGetProgramInfoLog(r1));
        GLES20.glDeleteProgram(r1);
        return 0;
    L15:
        return r1;
    }

    private int loadShader(int r4, String r5) {
        int r0 = GLES20.glCreateShader(r4);
        checkGlError("glCreateShader type=" + r4);
        GLES20.glShaderSource(r0, r5);
        GLES20.glCompileShader(r0);
        int[] r6 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r6, 0);
        if (r6[0] != 0) goto L6;
        Log.e("TextureRender", "Could not compile shader " + r4 + ":");
        StringBuilder r7 = new StringBuilder();
        r7.append(" ");
        r7.append(GLES20.glGetShaderInfoLog(r0));
        Log.e("TextureRender", r7.toString());
        GLES20.glDeleteShader(r0);
        return 0;
    L6:
        return r0;
    }

    public static void saveFrame(String r0, int r1, int r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    public void changeFragmentShader(String r2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public void checkGlError(String r5) {
        int r0 = GLES20.glGetError();
        if (r0 != 0) goto L5;
        return;
    L5:
        Log.e("TextureRender", r5 + ": glError " + r0);
        throw new RuntimeException(r5 + ": glError " + r0);
    }

    public void drawFrame(SurfaceTexture r9) {
        checkGlError("onDrawFrame start");
        r9.getTransformMatrix(this.mSTMatrix);
        GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.mProgram);
        checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.mTextureID);
        this.mTriangleVertices.position(0);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, 20, this.mTriangleVertices);
        checkGlError("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        checkGlError("glEnableVertexAttribArray maPositionHandle");
        this.mTriangleVertices.position(3);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, 20, this.mTriangleVertices);
        checkGlError("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        checkGlError("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.mMVPMatrix, 0);
        Matrix.rotateM(this.mMVPMatrix, 0, this.mAngle, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle, 1, false, this.mMVPMatrix, 0);
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        GLES20.glDrawArrays(5, 0, 4);
        checkGlError("glDrawArrays");
        GLES20.glFinish();
    }

    public int getTextureId() {
        return this.mTextureID;
    }

    public void setAngle(float r1) {
        this.mAngle = r1;
    }

    public void surfaceCreated() {
        int r0 = createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.mProgram = r0;
        if (r0 == 0) goto L23;
        this.maPositionHandle = GLES20.glGetAttribLocation(r0, "aPosition");
        checkGlError("glGetAttribLocation aPosition");
        if (this.maPositionHandle == (-1)) goto L21;
        this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        checkGlError("glGetAttribLocation aTextureCoord");
        if (this.maTextureHandle == (-1)) goto L19;
        this.muMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        checkGlError("glGetUniformLocation uMVPMatrix");
        if (this.muMVPMatrixHandle == (-1)) goto L17;
        this.muSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        checkGlError("glGetUniformLocation uSTMatrix");
        if (this.muSTMatrixHandle == (-1)) goto L15;
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        int r2 = r1[0];
        this.mTextureID = r2;
        GLES20.glBindTexture(36197, r2);
        checkGlError("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        checkGlError("glTexParameter");
        return;
    L15:
        throw new RuntimeException("Could not get attrib location for uSTMatrix");
    L17:
        throw new RuntimeException("Could not get attrib location for uMVPMatrix");
    L19:
        throw new RuntimeException("Could not get attrib location for aTextureCoord");
    L21:
        throw new RuntimeException("Could not get attrib location for aPosition");
    L23:
        throw new RuntimeException("failed creating program");
    }

    public void surfaceCreated2(int r4) {
        int r0 = createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.mProgram = r0;
        if (r0 == 0) goto L23;
        this.maPositionHandle = GLES20.glGetAttribLocation(r0, "aPosition");
        checkGlError("glGetAttribLocation aPosition");
        if (this.maPositionHandle == (-1)) goto L21;
        this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        checkGlError("glGetAttribLocation aTextureCoord");
        if (this.maTextureHandle == (-1)) goto L19;
        this.muMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        checkGlError("glGetUniformLocation uMVPMatrix");
        if (this.muMVPMatrixHandle == (-1)) goto L17;
        this.muSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        checkGlError("glGetUniformLocation uSTMatrix");
        if (this.muSTMatrixHandle == (-1)) goto L15;
        this.mTextureID = r4;
        checkGlError("glTexParameter");
        return;
    L15:
        throw new RuntimeException("Could not get attrib location for uSTMatrix");
    L17:
        throw new RuntimeException("Could not get attrib location for uMVPMatrix");
    L19:
        throw new RuntimeException("Could not get attrib location for aTextureCoord");
    L21:
        throw new RuntimeException("Could not get attrib location for aPosition");
    L23:
        throw new RuntimeException("failed creating program");
    }
}
