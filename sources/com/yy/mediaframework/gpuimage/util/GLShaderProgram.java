package com.yy.mediaframework.gpuimage.util;

import android.content.Context;
import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.util.HashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class GLShaderProgram {
    private String fragmentSource;
    private int mProgram;
    private int mShaderFragment;
    private final HashMap<String, Integer> mShaderHandleMap;
    private int mShaderVertex;
    private String vertexSource;

    public GLShaderProgram() {
        this.mProgram = -1;
        this.mShaderVertex = -1;
        this.mShaderFragment = -1;
        this.mShaderHandleMap = new HashMap();
    }

    private String loadRawString(int r4, Context r5) {
        InputStream r6 = r5.getResources().openRawResource(r4);
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L8
    L4:
        int r1 = r6.read(r0);     // Catch: IOException -> L8
        if (r1 == (-1)) goto L11;
        r7.write(r0, 0, r1);     // Catch: IOException -> L8
    L11:
        return r7.toString();
    L8:
        e = move-exception;
        YMFLog.info(this, "[Util    ]", "loadRawString exception:" + e.getMessage());
        goto L11
    }

    private int loadShader(int r3, String r4) {
        int r5 = GLES20.glCreateShader(r3);
        if (r5 == 0) goto L8;
        GLES20.glShaderSource(r5, r4);
        GLES20.glCompileShader(r5);
        int[] r6 = new int[1];
        GLES20.glGetShaderiv(r5, 35713, r6, 0);
        if (r6[0] != 0) goto L9;
        String r7 = GLES20.glGetShaderInfoLog(r5);
        GLES20.glDeleteShader(r5);
        YMFLog.error(this, "[Util    ]", "Compile shader error:" + r7);
        return -1;
    L9:
        return r5;
    L8:
        return r5;
    }

    public void destory() {
        if (this.mProgram == (-1)) goto L6;
        GLES20.glDeleteShader(this.mShaderVertex);
        GLES20.glDeleteShader(this.mShaderFragment);
        GLES20.glDeleteProgram(this.mProgram);
        this.mShaderFragment = -1;
        this.mShaderVertex = -1;
        this.mProgram = -1;
        return;
    }

    public void disableVertexAttribPointer(String r1) {
        GLES20.glDisableVertexAttribArray(getHandle(r1));
    }

    public int getHandle(String r4) {
        if (this.mShaderHandleMap.containsKey(r4) == true) goto L5;
        int r0 = GLES20.glGetAttribLocation(this.mProgram, r4);
        if (r0 != (-1)) goto L9;
        r0 = GLES20.glGetUniformLocation(this.mProgram, r4);
    L9:
        if (r0 != (-1)) goto L11;
        YMFLog.error(this, "[Util    ]", "GLSL shader, Could not get attrib location for " + r4);
    L12:
        return r0;
    L11:
        this.mShaderHandleMap.put(r4, Integer.valueOf(r0));
        goto L12
    L5:
        return this.mShaderHandleMap.get(r4).intValue();
    }

    public int[] getHandles(String... r4) {
        int[] r0 = new int[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = getHandle(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public int programHandle() {
        return this.mProgram;
    }

    public void setProgram(int r1, int r2, Context r3) {
        this.vertexSource = loadRawString(r1, r3);
        String r4 = loadRawString(r2, r3);
        this.fragmentSource = r4;
        setProgram(this.vertexSource, r4);
    }

    public void setProgram(String r4, String r5) {
        this.mShaderVertex = loadShader(35633, r4);
        this.mShaderFragment = loadShader(35632, r5);
        int r6 = GLES20.glCreateProgram();
        if (r6 == 0) goto L8;
        GLES20.glAttachShader(r6, this.mShaderVertex);
        GLES20.glAttachShader(r6, this.mShaderFragment);
        GLES20.glLinkProgram(r6);
        int[] r0 = new int[1];
        GLES20.glGetProgramiv(r6, 35714, r0, 0);
        if (r0[0] == 1) goto L8;
        String r7 = GLES20.glGetProgramInfoLog(r6);
        destory();
        YMFLog.error(this, "[Util    ]", "Link shader error:" + r7);
        return;
    L8:
        this.mProgram = r6;
        this.mShaderHandleMap.clear();
    }

    public void setUniform1f(String r1, float r2) {
        GLES20.glUniform1f(getHandle(r1), r2);
    }

    public void setUniform1i(String r1, int r2) {
        GLES20.glUniform1i(getHandle(r1), r2);
    }

    public void setUniform2f(String r1, float r2, float r3) {
        GLES20.glUniform2f(getHandle(r1), r2, r3);
    }

    public void setUniform2i(String r1, int r2, int r3) {
        GLES20.glUniform2i(getHandle(r1), r2, r3);
    }

    public void setUniformMatrix4fv(String r1, int r2, boolean r3, float[] r4, int r5) {
        GLES20.glUniformMatrix4fv(getHandle(r1), r2, r3, r4, r5);
    }

    public void setUniformTexture(String r1, int r2, int r3, int r4) {
        GLES20.glUniform1i(getHandle(r1), r2);
        GLES20.glActiveTexture(r2 + 33984);
        GLES20.glBindTexture(r4, r3);
    }

    public void setVertexAttribPointer(String r7, int r8, int r9, boolean r10, int r11, Buffer r12) {
        int r0 = getHandle(r7);
        GLES20.glEnableVertexAttribArray(r0);
        GLES20.glVertexAttribPointer(r0, r8, r9, r10, r11, r12);
    }

    public void useProgram() {
        GLES20.glUseProgram(this.mProgram);
    }
}
