package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ycloud.toolbox.gles.render.e;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.VideoModeUtils;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class OutputSurface implements SurfaceTexture.OnFrameAvailableListener {
    private boolean mFrameAvailable;
    private Object mFrameSyncObject;
    private e mMvpTextureRender;
    private float[] mSTMatrix;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private h mTexture;

    public OutputSurface() {
        this.mSTMatrix = new float[16];
        this.mFrameSyncObject = new Object();
        setup();
    }

    private void setup() {
        e r0 = new e();
        this.mMvpTextureRender = r0;
        r0.d(36197);
        this.mTexture = new h(true);
        c.l("OutputSurface", "textureID=" + this.mTexture.f());
        SurfaceTexture r1 = new SurfaceTexture(this.mTexture.f());
        this.mSurfaceTexture = r1;
        r1.setOnFrameAvailableListener(this);
        this.mSurface = new Surface(this.mSurfaceTexture);
    }

    public void awaitNewImage() {
        Object r0 = this.mFrameSyncObject;
        monitor-enter(r0);
    L22:
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.mFrameAvailable == true) goto L13;
        this.mFrameSyncObject.wait(30);     // Catch: InterruptedException -> L11 Throwable -> L17
        if (this.mFrameAvailable == true) goto L22;
        c.l("OutputSurface", "Surface frame wait timed out");     // Catch: InterruptedException -> L11 Throwable -> L17
        this.mFrameAvailable = true;     // Catch: InterruptedException -> L11 Throwable -> L17
    L11:
        e = move-exception;
        c.e("OutputSurface", "Surface frame wait exception:" + e.getMessage());     // Catch: Throwable -> L17
        this.mFrameAvailable = true;     // Catch: Throwable -> L17
        goto L22
    L13:
        this.mFrameAvailable = false;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        d.a("before updateTexImage");
        this.mSurfaceTexture.updateTexImage();
    }

    public void drawImage(int r10, int r11, int r12, int r13) {
        this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
        this.mMvpTextureRender.o(this.mTexture.f(), this.mSTMatrix, r10, r11, r12, r13);
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r3) {
        Object r4 = this.mFrameSyncObject;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mFrameAvailable == false) goto L7;
        c.l("OutputSurface", "mFrameAvailable already set, frame could be dropped");     // Catch: Throwable -> L10
    L7:
        this.mFrameAvailable = true;     // Catch: Throwable -> L10
        this.mFrameSyncObject.notifyAll();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
    }

    public void release() {
        h r0 = this.mTexture;
        if (r0 == null) goto L5;
        r0.d();
        this.mTexture = null;
    L5:
        e r1 = this.mMvpTextureRender;
        if (r1 == null) goto L8;
        r1.a();
        this.mMvpTextureRender = null;
    L8:
        this.mSurface.release();
        this.mSurface = null;
        this.mSurfaceTexture = null;
    }

    public void setAngle(float r2) {
        e r0 = this.mMvpTextureRender;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    public void setCropField(int r8, int r9, int r10, int r11, int r12, int r13) {
        this.mMvpTextureRender.q(r8, r9, r10, r11, r12, r13);
    }

    public void setFlipY(boolean r2) {
        this.mMvpTextureRender.j(r2);
    }

    public void setVideoMode(VideoModeUtils.VideoMode r2) {
        this.mMvpTextureRender.m(r2);
    }
}
