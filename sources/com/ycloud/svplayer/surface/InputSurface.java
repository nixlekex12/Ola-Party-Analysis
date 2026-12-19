package com.ycloud.svplayer.surface;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ycloud.toolbox.gles.utils.h;

/* JADX INFO: loaded from: classes5.dex */
public class InputSurface implements SurfaceTexture.OnFrameAvailableListener {
    public static final String TAG = null;
    private boolean mFrameAvailable;
    private Object mFrameSyncObject;
    private float mRotateAngle;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private h mTexture;

    static {
        TAG = InputSurface.class.getSimpleName();
    }

    public InputSurface() {
        this.mFrameSyncObject = new Object();
        this.mFrameAvailable = false;
        this.mRotateAngle = 0.0f;
    }

    private h getTexture() {
        return this.mTexture;
    }

    public void awaitNewImage() {
        Object r0 = this.mFrameSyncObject;
        monitor-enter(r0);
    L20:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mFrameAvailable == true) goto L12;
        this.mFrameSyncObject.wait(200);     // Catch: InterruptedException -> L11 Throwable -> L15
        if (this.mFrameAvailable == true) goto L20;
        this.mFrameAvailable = true;     // Catch: InterruptedException -> L11 Throwable -> L15
    L11:
        this.mFrameAvailable = true;     // Catch: Throwable -> L15
        goto L20
    L12:
        this.mFrameAvailable = false;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public float getRotateAngle() {
        return this.mRotateAngle;
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    public int getTextureId() {
        return this.mTexture.f();
    }

    public int getTextureTarget() {
        return 36197;
    }

    public void getTransformMatrix(float[] r2) {
        this.mSurfaceTexture.getTransformMatrix(r2);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r2) {
        Object r3 = this.mFrameSyncObject;
        monitor-enter(r3);
        this.mFrameAvailable = true;     // Catch: Throwable -> L8
        this.mFrameSyncObject.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void release() {
        h r0 = this.mTexture;
        if (r0 == null) goto L5;
        r0.d();
        this.mTexture = null;
    L5:
        this.mSurface.release();
        this.mSurfaceTexture.setOnFrameAvailableListener(null);
        this.mSurfaceTexture.release();
        this.mSurface = null;
        this.mSurfaceTexture = null;
    }

    public void reset(InputSurface r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mTexture = r2.getTexture();
        this.mSurface = r2.getSurface();
        this.mSurfaceTexture = r2.getSurfaceTexture();
    }

    public void setRotateAngle(float r1) {
        this.mRotateAngle = r1;
    }

    public void setup() {
        this.mTexture = new h(true);
        SurfaceTexture r0 = new SurfaceTexture(this.mTexture.f());
        this.mSurfaceTexture = r0;
        r0.setOnFrameAvailableListener(this);
        Surface r1 = this.mSurface;
        if (r1 == null) goto L5;
        r1.release();
    L5:
        this.mSurface = new Surface(this.mSurfaceTexture);
    }

    public void updateTexImage() {
        this.mSurfaceTexture.updateTexImage();
    }
}
