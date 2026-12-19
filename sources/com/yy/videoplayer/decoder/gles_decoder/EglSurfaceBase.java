package com.yy.videoplayer.decoder.gles_decoder;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.yy.videoplayer.utils.n;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class EglSurfaceBase {
    private EGLSurface mEGLSurface;
    protected EglCore mEglCore;
    private int mHeight;
    private int mWidth;

    protected EglSurfaceBase(EglCore r2) {
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mEglCore = r2;
    }

    public boolean checkCurrentEgl() {
        return this.mEglCore.checkCurrentEgl(this.mEGLSurface);
    }

    public void createOffscreenSurface(int r3, int r4) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createOffscreenSurface(r3, r4);
        this.mWidth = r3;
        this.mHeight = r4;
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public void createWindowSurface(Object r3) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createWindowSurface(r3);
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public int getHeight() {
        int r0 = this.mHeight;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12374);
    }

    public int getWidth() {
        int r0 = this.mWidth;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12375);
    }

    public void makeCurrent() {
        this.mEglCore.makeCurrent(this.mEGLSurface);
    }

    public void makeCurrentReadFrom(EglSurfaceBase r3) {
        this.mEglCore.makeCurrent(this.mEGLSurface, r3.mEGLSurface);
    }

    public void releaseEglSurface() {
        if (this.mEGLSurface == EGL14.EGL_NO_SURFACE) goto L5;
        GlUtil.checkGlError("before releaseSurface");
        n.e(this, "[Util    ]", "releaseEglSurface:" + this.mEGLSurface.toString());
        this.mEglCore.releaseSurface(this.mEGLSurface);
        GlUtil.checkGlError("after releaseSurface");
    L5:
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        this.mHeight = -1;
        this.mWidth = -1;
    }

    public void saveFrame(File r11) throws IOException {
        if (this.mEglCore.isCurrent(this.mEGLSurface) == false) goto L16;
        String r12 = r11.toString();
        int r7 = getWidth();
        int r8 = getHeight();
        ByteBuffer r9 = ByteBuffer.allocateDirect((r7 * r8) * 4);
        r9.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r7, r8, 6408, 5121, r9);
        GlUtil.checkGlError("glReadPixels");
        r9.rewind();
        BufferedOutputStream r0 = null;
        BufferedOutputStream r1 = new BufferedOutputStream(new FileOutputStream(r12));     // Catch: Throwable -> L11
        Bitmap r2 = Bitmap.createBitmap(r7, r8, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L9
        r2.copyPixelsFromBuffer(r9);     // Catch: Throwable -> L9
        r2.compress(Bitmap.CompressFormat.PNG, 90, r1);     // Catch: Throwable -> L9
        r2.recycle();     // Catch: Throwable -> L9
        r1.close();
        n.e(this, "[Util    ]", "Saved " + r7 + "x" + r8 + " frame as '" + r12 + "'");
        return;
    L9:
        th = th;
        r0 = r1;
    L12:
        if (r0 == null) goto L14;
        r0.close();
    L14:
        throw th;
    L11:
        th = th;
        goto L12
    L16:
        throw new RuntimeException("Expected EGL context/surface is not current");
    }

    public void setPresentationTime(long r3) {
        this.mEglCore.setPresentationTime(this.mEGLSurface, r3);
    }

    public boolean swapBuffers() {
        boolean r0 = this.mEglCore.swapBuffers(this.mEGLSurface);
        if (r0 == true) goto L5;
        n.e(this, "[Util    ]", "WARNING: swapBuffers() failed");
    L5:
        return r0;
    }
}
