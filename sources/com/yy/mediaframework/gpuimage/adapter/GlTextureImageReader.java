package com.yy.mediaframework.gpuimage.adapter;

import android.content.Context;
import android.opengl.GLES20;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
public class GlTextureImageReader {
    private GlPboReader mGlPboReader;
    public boolean mGlPboSupported;
    private int mHeight;
    private ByteBuffer mPixBuffer;
    private byte[] mPixBytes;
    private int mReaderFrameBuffer;
    private int mWidth;

    public GlTextureImageReader(Context r2, int r3, int r4) {
        this.mReaderFrameBuffer = -1;
        this.mGlPboSupported = GlPboReader.isPboSupport(r2);
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L5;
        this.mGlPboSupported = false;
        YMFLog.warn(this, "[Util    ]", "isEmulator Not used pbo");
    L5:
        init(r3, r4);
    }

    private void init(int r4, int r5) {
        int[] r1 = new int[1];
        GLES20.glGenFramebuffers(1, r1, 0);
        this.mReaderFrameBuffer = r1[0];
        int r0 = (r4 * r5) * 4;
        ByteBuffer r2 = ByteBuffer.allocateDirect(r0);
        this.mPixBuffer = r2;
        if (this.mGlPboSupported == false) goto L5;
        this.mGlPboReader = new GlPboReader(r4, r5);
        this.mPixBytes = new byte[r0];
    L6:
        this.mWidth = r4;
        this.mHeight = r5;
        return;
    L5:
        r2.order(ByteOrder.nativeOrder());
        goto L6
    }

    public void checkImageSize(int r2, int r3) {
        if (this.mWidth == r2) goto L5;
    L7:
        destroy();
        init(r2, r3);
        return;
    L5:
        if (this.mHeight != r3) goto L7;
    }

    public void destroy() {
        int r0 = this.mReaderFrameBuffer;
        if (r0 <= 0) goto L6;
        GLES20.glDeleteFramebuffers(1, new int[]{r0}, 0);
        this.mReaderFrameBuffer = -1;
    L6:
        if (this.mGlPboSupported == false) goto L11;
        GlPboReader r1 = this.mGlPboReader;
        if (r1 == null) goto L12;
        r1.deinitPBO();
        this.mGlPboReader = null;
        return;
    L12:
        return;
    }

    public byte[] read(int r13, int r14, int r15) {
        if (this.mReaderFrameBuffer > 0) goto L5;
        return null;
    L5:
        checkImageSize(r14, r15);
        GLES20.glBindFramebuffer(36160, this.mReaderFrameBuffer);
        GLES20.glBindTexture(3553, r13);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r13, 0);
        if (this.mGlPboSupported == false) goto L17;
        GlPboReader r16 = this.mGlPboReader;
        if (r16 == null) goto L17;
        ByteBuffer r17 = r16.downloadGpuBufferWithPbo();
        this.mPixBuffer = r17;
        if (r17 != null) goto L14;
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return null;
    L14:
        if (r17.hasArray() == true) goto L18;
        this.mPixBuffer.position(0);
        this.mPixBuffer.get(this.mPixBytes);
        byte[] r18 = this.mPixBytes;
    L19:
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return r18;
    L18:
        r18 = this.mPixBuffer.array();
    L17:
        this.mPixBuffer.clear();
        GLES20.glReadPixels(0, 0, r14, r15, 6408, 5121, this.mPixBuffer);
        goto L18
    }
}
