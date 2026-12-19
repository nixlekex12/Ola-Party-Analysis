package com.yy.videoplayer.render;

import android.opengl.GLES20;
import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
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
        n.c(this, "[Util    ]", "Compile shader error:" + r7);
        return -1;
    L9:
        return r5;
    L8:
        return r5;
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
