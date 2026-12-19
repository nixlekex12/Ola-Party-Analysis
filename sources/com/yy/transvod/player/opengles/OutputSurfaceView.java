package com.yy.transvod.player.opengles;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.custom.ICustomGLRender;
import com.yy.transvod.player.log.TLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class OutputSurfaceView extends OpenGLRender implements SurfaceHolder.Callback {
    private SurfaceView mSurfaceView;
    private final String tag;

    public OutputSurfaceView(Context r1, int r2, int r3, QualityMonitor r4, ICustomGLRender r5) {
        super(r1, r2, r3, r4, r5);
        this.tag = OutputSurfaceView.class.getSimpleName();
        this.mSurfaceView = null;
    }

    private void innerSurfaceCreated() {
        updateRenderAvailable(true);
        Object r1 = this.mLock;
        monitor-enter(r1);
        SurfaceView r2 = this.mSurfaceView;     // Catch: Throwable -> L14
        if (r2 == null) goto L10;
        if (r2.getHolder() == null) goto L10;
        this.mSurfaceView.getHolder().setKeepScreenOn(true);     // Catch: Throwable -> L14
    L10:
        if (this.mGLThread == null) goto L12;
        TLog.info(this, "openGL surface surfaceView create " + this.mSurface);     // Catch: Throwable -> L14
        this.mGLThread.removeMessages(2401);     // Catch: Throwable -> L14
        this.mGLThread.sendEmptyMessage(2401);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void innerSurfaceDestroyed() {
        updateRenderAvailable(false);
        SurfaceView r1 = this.mSurfaceView;
        if (r1 != null) goto L5;
    L7:
        Object r0 = this.mLock;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L10:
        if (this.mGLThread == null) goto L12;
        TLog.info(this, "openGL surface surfaceView destroy " + this.mSurface);     // Catch: Throwable -> L14
        this.mGLThread.removeMessages(2402);     // Catch: Throwable -> L14
        this.mGLThread.sendEmptyMessage(2402);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L5:
        if (r1.getHolder() == null) goto L7;
        this.mSurfaceView.getHolder().setKeepScreenOn(false);
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void destroyWindow() {
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public View getView() {
        return this.mSurfaceView;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public Object getWindow() {
        Object r0 = this.mSurfaceLock;
        monitor-enter(r0);
        Surface r1 = this.mSurface;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.opengles.OpenGLRender, com.yy.transvod.player.opengles.IVideoRender
    public void init(Object r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if ((r3 instanceof SurfaceView) == false) goto L10;
        SurfaceView r4 = (SurfaceView) r3;
        this.mSurfaceView = r4;
        r4.getHolder().addCallback(this);
        if (Build.MODEL.equals("OPPO A33t") == false) goto L11;
        this.mSurfaceView.setLayerType(1, null);
        return;
    L11:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOnViewSurfaceListener(IViewSurface r2) {
        this.mOnViewSurfaceListenerWeakReference = new WeakReference(r2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r2, int r3, int r4, int r5) {
        if (this.mGLThread == null) goto L5;
        TLog.info(this, "openGL surface surfaceView Changed" + r3 + " " + r4 + "x" + r5);
        this.mGLThread.removeMessages(2404);
        this.mGLThread.sendMessage(Message.obtain(null, 2404, r4, r5));
    L5:
        IViewSurface r6 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r6 == null) goto L9;
        r6.onViewSurfaceChanged(r4, r5);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        Object r0 = this.mSurfaceLock;
        monitor-enter(r0);
        this.mSurface = r2.getSurface();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        innerSurfaceCreated();
        IViewSurface r3 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r3 == null) goto L15;
        r3.onViewSurfaceCreate();
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        TLog.info(this, "surfaceDestroyed() enter.");
        Object r3 = this.mSurfaceLock;
        monitor-enter(r3);
        this.mSurface = null;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        innerSurfaceDestroyed();
        TLog.info(this, "surfaceDestroyed() leave.");
        IViewSurface r4 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r4 == null) goto L16;
        r4.onViewSurfaceDestroy();
        return;
    L16:
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
