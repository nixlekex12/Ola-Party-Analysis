package com.yy.mediaframework.background;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class BackgroundTexture {
    public int mbackgroundHeight;
    public int mbackgroundTextureId;
    public int mbackgroundWidth;

    public BackgroundTexture(Background r10) {
        this.mbackgroundTextureId = -1;
        if (r10.bitmap == null) goto L5;
        YMFLog.info(this, "[Preview ]", "background texture bitmap not null.");
        Bitmap r3 = r10.bitmap;
    L6:
        createbackgroundTexture(r3, r10.width, r10.height, r10.offsetX, r10.offsetY, r10.align);
        this.mbackgroundWidth = r10.width;
        this.mbackgroundHeight = r10.height;
        return;
    L5:
        YMFLog.info(this, "[Preview ]", "background texture bitmap is null, use default background instead.");
        r3 = createColorBitmap(r10.width, r10.height);
        goto L6
    }

    private Bitmap createColorBitmap(int r4, int r5) {
        YMFLog.info(this, "[Preview ]", "createColorBitmap, width:%d, height:%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        Bitmap r6 = Bitmap.createBitmap(r4, r5, Bitmap.Config.ARGB_8888);
        new Canvas(r6).drawColor(-16777216);
        return r6;
    }

    private void createbackgroundTexture(Bitmap r1, int r2, int r3, int r4, int r5, Background.Align r6) {
        this.mbackgroundTextureId = genbackgroundTexture(r1);
    }

    private int genbackgroundTexture(int r13, int r14) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBlendFunc(770, 771);
        GLES20.glEnable(3042);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, r13, r14, 0, 6408, 5121, ByteBuffer.wrap(new byte[(r13 * r14) * 4]));
        return r1[0];
    }

    private int genbackgroundTexture(Bitmap r6) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, r6, 0);
        return r1[0];
    }

    public void destroy() {
        int r0 = this.mbackgroundTextureId;
        if (r0 <= 0) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mbackgroundTextureId = -1;
        this.mbackgroundWidth = 0;
        this.mbackgroundHeight = 0;
        return;
    }
}
