package com.yy.mediaframework.gles;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public class EglSurfaceBase implements IEglSurfaceBase {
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

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    @TargetApi(17)
    public void createOffscreenSurface(int r3, int r4) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createOffscreenSurface(r3, r4);
        YMFLog.info(this, "[Procedur]", "createOffscreenSurface:" + this.mEGLSurface);
        this.mWidth = r3;
        this.mHeight = r4;
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    @TargetApi(17)
    public void createWindowSurface(Object r3) {
        if (this.mEGLSurface != EGL14.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createWindowSurface(r3);
        YMFLog.info(this, "[Procedur]", "createWindowSurface:" + this.mEGLSurface);
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public EGLSurface getEGLSurface() {
        return this.mEGLSurface;
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public int getHeight() {
        int r0 = this.mHeight;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12374);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public int getWidth() {
        int r0 = this.mWidth;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12375);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public boolean isCurrent() {
        return this.mEglCore._isCurrent(this.mEGLSurface);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void makeCurrent() {
        this.mEglCore._makeCurrent(this.mEGLSurface);
    }

    public void makeCurrentReadFrom(EglSurfaceBase r3) {
        this.mEglCore._makeCurrent(this.mEGLSurface, r3.mEGLSurface);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void makeCurrentReadFrom(Object r3) {
        if ((r3 instanceof EglSurfaceBaseKhronos) == false) goto L7;
        this.mEglCore._makeCurrent(this.mEGLSurface, ((EglSurfaceBase) r3).mEGLSurface);
        return;
    L7:
        throw new RuntimeException("makeCurrentReadFrom readSurface is not getInstance of  EglSurfaceBase");
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    @TargetApi(17)
    public void releaseEglSurface() {
        this.mEglCore.releaseSurface(this.mEGLSurface);
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        this.mHeight = -1;
        this.mWidth = -1;
    }

    public void saveFrame(File r13) throws IOException {
        if (this.mEglCore.isCurrent(this.mEGLSurface) == false) goto L30;
        String r14 = r13.toString();
        int r9 = getWidth();
        int r10 = getHeight();
        ByteBuffer r11 = ByteBuffer.allocateDirect((r9 * r10) * 4);
        r11.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r9, r10, 6408, 5121, r11);
        GlUtil.checkGlError("glReadPixels");
        r11.rewind();
        BufferedOutputStream r2 = null;
        BufferedOutputStream r3 = new BufferedOutputStream(new FileOutputStream(r14));     // Catch: Throwable -> L18
        Bitmap r4 = Bitmap.createBitmap(r9, r10, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L16
        r4.copyPixelsFromBuffer(r11);     // Catch: Throwable -> L16
        r4.compress(Bitmap.CompressFormat.PNG, 90, r3);     // Catch: Throwable -> L16
        r4.recycle();     // Catch: Throwable -> L16
        r3.close();     // Catch: Throwable -> L9 IOException -> L11
    L13:
        YMFLog.debug(this, "[Procedur]", "Saved " + r9 + "x" + r10 + " frame as '" + r14 + "'");
        return;
    L11:
        e = move-exception;
        YMFLog.error(this, "[Procedur]", "close BufferedOutputStream failed:" + e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L16:
        th = th;
        r2 = r3;
    L19:
        if (r2 != null) goto L31;
    L28:
        throw th;
    L31:
        r2.close();     // Catch: Throwable -> L22 IOException -> L24
    L24:
        e = move-exception;
        YMFLog.error(this, "[Procedur]", "close BufferedOutputStream failed:" + e);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L18:
        th = th;
        goto L19
    L30:
        throw new RuntimeException("Expected EGL context/surface is not current");
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void setPresentationTime(long r3) {
        this.mEglCore._setPresentationTime(this.mEGLSurface, r3);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public boolean swapBuffers() {
        boolean r0 = this.mEglCore.swapBuffers(this.mEGLSurface);
        if (r0 == true) goto L5;
        YMFLog.error(this, "[Procedur]", "WARNING: swapBuffers() failed");
    L5:
        return r0;
    }
}
