package com.yy.transvod.player.opengles;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.custom.ICustomGLRender;
import com.yy.transvod.player.log.TLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class OutputTextureView extends OpenGLRender implements TextureView.SurfaceTextureListener {
    private boolean mOwnSurfaceTexture;
    private int mSizeChangedCnt;
    private final String mTag;
    public TextureView mTextureView;

    public OutputTextureView(Context r1, int r2, int r3, QualityMonitor r4, ICustomGLRender r5) {
        super(r1, r2, r3, r4, r5);
        this.mTag = "OutputTextureView";
    }

    private void innerSurfaceDestroyed() {
        updateRenderAvailable(false);
        Object r0 = this.mLock;
        monitor-enter(r0);
        IYYThread r1 = this.mGLThread;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(2402);     // Catch: Throwable -> L9
        this.mGLThread.sendEmptyMessage(2402);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void innerSurfaceTextureAvailable(SurfaceTexture r5) {
        updateRenderAvailable(true);
        Object r0 = this.mLock;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mGLThread == null) goto L7;
        TLog.info(this, "do send surfaceCreated, playerUID:" + this.mPlayerUID);     // Catch: Throwable -> L9
        this.mGLThread.removeMessages(2401);     // Catch: Throwable -> L9
        this.mGLThread.sendMessage(Message.obtain(null, 2401, r5));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    private void innerSurfaceTextureSizeChanged(SurfaceTexture r4, int r5, int r6) {
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L6;
        r0.removeMessages(2404);
        this.mGLThread.sendMessage(Message.obtain(null, 2404, r5, r6, r4));
        TLog.info(this, "onSurfaceTextureSizeChanged() width:" + r5 + ", height:" + r6 + ", playerUID:" + this.mPlayerUID);
        return;
    }

    private void updateTextureAttribute() {
        TextureView r0 = this.mTextureView;
        if (r0 == null) goto L8;
        r0.setOpaque(false);
        if (Build.VERSION.SDK_INT >= 24) goto L9;
        this.mTextureView.setBackgroundColor(0);
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void destroyWindow() {
        Surface r0 = this.mSurface;
        if (r0 == null) goto L6;
        r0.release();
        this.mSurface = null;
        return;
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public View getView() {
        return this.mTextureView;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public Object getWindow() {
        return this.mSurface;
    }

    @Override // com.yy.transvod.player.opengles.OpenGLRender, com.yy.transvod.player.opengles.IVideoRender
    public void init(Object r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if ((r3 instanceof TextureView) == false) goto L13;
        TextureView r4 = (TextureView) r3;
        this.mTextureView = r4;
        r4.setSurfaceTextureListener(this);
        this.mTextureView.addOnLayoutChangeListener(new AnonymousClass1(this));
        updateTextureAttribute();
        if (Build.MODEL.equals("OPPO A33t") == false) goto L9;
        this.mTextureView.setLayerType(1, null);
    L9:
        if (this.mTextureView.isAvailable() == false) goto L14;
        this.mSurface = new Surface(this.mTextureView.getSurfaceTexture());
        innerSurfaceTextureAvailable(this.mTextureView.getSurfaceTexture());
        innerSurfaceTextureSizeChanged(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight());
        return;
    L14:
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        TLog.info(this, "onSurfaceTextureAvailable() width:" + r4 + ", height:" + r5 + ", playerUID:" + this.mPlayerUID);
        Object r0 = this.mSurfaceLock;
        monitor-enter(r0);
        this.mSurface = new Surface(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        innerSurfaceTextureAvailable(r3);
        innerSurfaceTextureSizeChanged(r3, r4, r5);
        IViewSurface r6 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r6 == null) goto L15;
        r6.onViewSurfaceCreate();
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        TLog.info(this, "onSurfaceTextureDestroyed playerUID:" + this.mPlayerUID);
        innerSurfaceDestroyed();
        TLog.info(this, "onSurfaceTextureDestroyed leave.");
        IViewSurface r3 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r3 == null) goto L6;
        r3.onViewSurfaceDestroy();
    L6:
        return this.mOwnSurfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r2, int r3, int r4) {
        if ((this.mSizeChangedCnt % 100) != 0) goto L5;
        TLog.info(this, "onSurfaceTextureSizeChanged() width:" + r3 + ", height:" + r4 + ", playerUID:" + this.mPlayerUID);
    L5:
        this.mSizeChangedCnt++;
        IViewSurface r5 = this.mOnViewSurfaceListenerWeakReference.get();
        if (r5 == null) goto L9;
        r5.onViewSurfaceChanged(r3, r4);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r3) {
        Object r4 = this.mLock;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mGLThread != null) goto L7;
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.mEglCore.available() == false) goto L9;
        this.mGLThread.removeMessages(2405);     // Catch: Throwable -> L11
        this.mGLThread.sendEmptyMessage(2405);     // Catch: Throwable -> L11
        goto L9
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOnViewSurfaceListener(IViewSurface r2) {
        this.mOnViewSurfaceListenerWeakReference = new WeakReference(r2);
    }
}
