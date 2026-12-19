package com.yy.mediaframework.gpuimage.adapter;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(18)
public class GlPboReader {
    private final byte[] bpoBufferArray;
    private int mHeight;
    private AtomicBoolean mIsInit;
    private int mPboBufferSize;
    private int mPboDownloadCount;
    int[] mPboIds;
    int mPboIndex;
    int mPboNumember;
    private int mWidth;

    public GlPboReader(int r3, int r4) {
        this.mPboNumember = 2;
        this.mIsInit = new AtomicBoolean(false);
        init(r3, r4);
        this.bpoBufferArray = new byte[this.mPboBufferSize];
    }

    private void init(int r1, int r2) {
        this.mWidth = r1;
        this.mHeight = r2;
        this.mPboBufferSize = (r1 * r2) * 4;
        initPBO();
    }

    private void initPBO() {
        YMFLog.info(this, "[Beauty  ]", "initPBO");
        int[] r1 = new int[2];
        this.mPboIds = r1;
        GLES20.glGenBuffers(2, r1, 0);
        int r2 = 0;
    L4:
        if (r2 >= 2) goto L6;
        GLES20.glBindBuffer(35051, this.mPboIds[r2]);
        GLES20.glBufferData(35051, this.mPboBufferSize, null, 35040);
        r2 = r2 + 1;
        goto L4
    L6:
        GLES20.glBindBuffer(35051, 0);
        this.mIsInit.set(true);
    }

    public static boolean isPboSupport(Context r1) {
        if (((ActivityManager) r1.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion < 196608) goto L5;
        return true;
    L5:
        return false;
    }

    public void deinitPBO() {
        GLES20.glDeleteBuffers(2, this.mPboIds, 0);
    }

    public ByteBuffer downloadGpuBufferWithPbo() {
        int r0 = this.mPboIndex + 1;
        int r2 = this.mPboNumember;
        int r1 = r0 % r2;
        this.mPboIndex = r1;
        int r3 = (r1 + 1) % r2;
        if (this.mPboDownloadCount >= 1) goto L5;
        GLES20.glBindBuffer(35051, this.mPboIds[r1]);
        GLESNativeTool.glReadPixelWithJni(0, 0, this.mWidth, this.mHeight, 6408, 5121, 0);
        ByteBuffer r4 = null;
    L6:
        int r5 = this.mPboDownloadCount + 1;
        this.mPboDownloadCount = r5;
        if (r5 != Integer.MAX_VALUE) goto L9;
        this.mPboDownloadCount = 1;
    L9:
        GLES20.glBindBuffer(35051, 0);
        return r4;
    L5:
        GLES20.glBindBuffer(35051, this.mPboIds[r1]);
        GLESNativeTool.glReadPixelWithJni(0, 0, this.mWidth, this.mHeight, 6408, 5121, 0);
        GLES20.glBindBuffer(35051, this.mPboIds[r3]);
        ByteBuffer.wrap(this.bpoBufferArray);
        r4 = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, this.mPboBufferSize, 1);
        GLES30.glUnmapBuffer(35051);
        GLES20.glBindBuffer(35051, 0);
        goto L6
    }

    public void onImageSizeUpdate(int r2, int r3) {
        if (this.mWidth == r2) goto L5;
    L7:
        deinitPBO();
        init(r2, r3);
        return;
    L5:
        if (this.mHeight != r3) goto L7;
    }
}
