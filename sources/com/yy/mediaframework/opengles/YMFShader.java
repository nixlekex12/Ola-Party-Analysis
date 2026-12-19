package com.yy.mediaframework.opengles;

import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class YMFShader {
    private int mFragmentHandle;
    private boolean mReady;
    private int mVertexHandle;

    public YMFShader(String r2, String r3) {
        this.mVertexHandle = loadShader(35633, r2);
        int r4 = loadShader(35632, r3);
        this.mFragmentHandle = r4;
        if (this.mVertexHandle <= 0) goto L7;
        if (r4 <= 0) goto L8;
        this.mReady = true;
        return;
    L8:
        return;
    }

    private int loadShader(int r5, String r6) {
        int r7 = GLES20.glCreateShader(r5);
        if (r7 == 0) goto L10;
        GLES20.glShaderSource(r7, r6);
        GLES20.glCompileShader(r7);
        int[] r8 = new int[1];
        GLES20.glGetShaderiv(r7, 35713, r8, 0);
        if (r8[0] != 0) goto L9;
        String r9 = GLES20.glGetShaderInfoLog(r7);
        GLES20.glDeleteShader(r7);
        String r10 = "Compile shader error:" + r9;
    L7:
        YMFLog.error(this, "[Util    ]", r10);
        return -1;
    L9:
        return r7;
    L10:
        r10 = "glCreateShader shader error.";
        goto L7
    }

    public int getFragmentHandle() {
        return this.mFragmentHandle;
    }

    public int getVertexHandle() {
        return this.mVertexHandle;
    }

    public boolean ready() {
        return this.mReady;
    }

    public void release() {
        int r0 = this.mVertexHandle;
        if (r0 == (-1)) goto L5;
        GLES20.glDeleteShader(r0);
        this.mVertexHandle = -1;
    L5:
        int r1 = this.mFragmentHandle;
        if (r1 == (-1)) goto L9;
        GLES20.glDeleteShader(r1);
        this.mFragmentHandle = -1;
        return;
    }
}
