package com.yy.mediaframework.watermark;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class WaterMarkTexture {
    public int mWaterMarkTextureId;
    public int mWatermarkHeight;
    public int mWatermarkWidth;

    public WaterMarkTexture(WaterMark r9) {
        this.mWaterMarkTextureId = -1;
        createWaterMarkTexture(r9.bitmap, r9.width, r9.height, r9.offsetX, r9.offsetY, r9.align);
        this.mWatermarkWidth = r9.width;
        this.mWatermarkHeight = r9.height;
    }

    private void createWaterMarkTexture(Bitmap r19, int r20, int r21, int r22, int r23, WaterMark.Align r24) {
        this.mWaterMarkTextureId = genWaterMarkTexture(r20, r21);
        int r6 = r19.getWidth();
        int r7 = r19.getHeight();
        if (r24 != WaterMark.Align.LeftTop) goto L6;
        int r13 = r22;
        int r14 = r23;
    L15:
        YMFLog.info(this, "[Beauty  ]", "createWaterMarkTexture txtId:" + this.mWaterMarkTextureId + ", width:" + r20 + ", height:" + r21 + ", bmpWidth:" + r6 + ", bmpHeight:" + r7 + ", offsetX:" + r22 + ", offsetY:" + r23 + ", align:" + r24 + ", srcX:" + r13 + ", srcY:" + r14);
        GLUtils.texSubImage2D(3553, 0, r13, r14, r19, 6408, 5121);
        GLES20.glBindTexture(3553, 0);
        return;
    L6:
        if (r24 != WaterMark.Align.RightTop) goto L9;
        r14 = r23;
        r13 = (r20 - r6) - r22;
        goto L15
    L9:
        if (r24 != WaterMark.Align.LeftBottom) goto L12;
        r13 = r22;
        r14 = (r21 - r7) - r23;
        goto L15
    L12:
        if (r24 != WaterMark.Align.RightBottom) goto L14;
        r13 = (r20 - r6) - r22;
        r14 = (r21 - r7) - r23;
        goto L15
    L14:
        r13 = 0;
        r14 = 0;
        goto L15
    }

    private int genWaterMarkTexture(int r13, int r14) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, r13, r14, 0, 6408, 5121, ByteBuffer.wrap(new byte[(r13 * r14) * 4]));
        return r1[0];
    }

    public void destroy() {
        int r0 = this.mWaterMarkTextureId;
        if (r0 <= 0) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mWaterMarkTextureId = -1;
        this.mWatermarkWidth = 0;
        this.mWatermarkHeight = 0;
        return;
    }
}
