package com.yy.transvod.player.opengles;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;

/* JADX INFO: loaded from: classes10.dex */
public class DummyRender implements IVideoRender, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    private DummySurface dummySurface;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private IYYThread mThread;
    private Object surfaceObject;

    public DummyRender(Context r1, int r2, QualityMonitor r3) {
    }

    private DummySurface getDummySurface() {
        if (this.dummySurface != null) goto L6;
        this.dummySurface = DummySurface.newInstanceV17(null, false);
    L6:
        return this.dummySurface;
    }

    private void innerSurfaceChange(int r4, int r5) {
        IYYThread r0 = this.mThread;
        if (r0 == null) goto L6;
        r0.removeMessages(2404);
        this.mThread.sendMessage(Message.obtain(null, 2404, r4, r5));
        return;
    }

    private void innerSurfaceCreate() {
        IYYThread r0 = this.mThread;
        if (r0 == null) goto L13;
        r0.removeMessages(2401);
        DummyRenderPayload r1 = new DummyRenderPayload();
        if (this.mThread.sendMessage(Message.obtain(null, 2401, r1)) == false) goto L14;
        r1.blockUntilDelivered();     // Catch: InterruptedException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        return;
    }

    private void innerSurfaceDestroyed() {
        IYYThread r0 = this.mThread;
        if (r0 == null) goto L13;
        r0.removeMessages(2402);
        DummyRenderPayload r1 = new DummyRenderPayload();
        if (this.mThread.sendMessage(Message.obtain(null, 2402, r1)) == false) goto L14;
        r1.blockUntilDelivered();     // Catch: InterruptedException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        return;
    }

    private void internalRelease() {
        DummySurface r0 = this.dummySurface;
        if (r0 == null) goto L6;
        r0.release();
        this.dummySurface = null;
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public boolean available() {
        if (this.mSurface == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void destroyWindow() {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void disableGlSurface(boolean r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void draw(MediaSample r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public int getDisplayMode() {
        return 0;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public Surface getInputSurface() {
        Surface r0 = this.mSurface;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return getDummySurface();
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public View getView() {
        return null;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public Object getWindow() {
        return null;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void init(Object r4) {
        this.surfaceObject = r4;
        if ((r4 instanceof SurfaceView) == false) goto L6;
        ((SurfaceView) r4).getHolder().addCallback(this);
        return;
    L6:
        if ((r4 instanceof TextureView) == false) goto L18;
        TextureView r5 = (TextureView) r4;
        r5.setSurfaceTextureListener(this);
        r5.setOpaque(false);
        if (Build.VERSION.SDK_INT >= 24) goto L11;
        r5.setBackgroundColor(0);
    L11:
        if (Build.MODEL.equals("OPPO A33t") == false) goto L14;
        r5.setLayerType(1, null);
    L14:
        if (r5.isAvailable() == false) goto L19;
        this.mSurface = new Surface(r5.getSurfaceTexture());
        return;
    L19:
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
        this.mSurfaceTexture = r2;
        this.mSurface = new Surface(r2);
        TLog.info(this, "onSurfaceTextureAvailable");
        innerSurfaceCreate();
        innerSurfaceChange(r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r1) {
        Surface r2 = this.mSurface;
        if (r2 == null) goto L5;
        r2.release();
    L5:
        this.mSurface = null;
        this.mSurfaceTexture = null;
        TLog.info(this, "onSurfaceTextureDestroyed");
        innerSurfaceDestroyed();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setClearColor(float r1, float r2, float r3, float r4) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setDisplayMode(int r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setIsSpecialMp4WithAlpha(boolean r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setMode(int r1, int r2, int r3) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOnOpenGLRenderMessageListener(OpenGLRender.OnOpenGLRenderMessageListener r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOnViewSurfaceListener(IViewSurface r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOrientateMode(int r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setRotateMode(int r1) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setVideoRTypeAndDARatio(int r1, float r2) {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setYYThread(IYYThread r1) {
        this.mThread = r1;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setup() {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void stop() {
        internalRelease();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        TLog.info(this, "surfaceChanged : size = " + r5 + "*" + r6 + " format = " + r4 + " holder = " + r3 + " mThread = " + this.mThread);
        innerSurfaceChange(r5, r6);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r4) {
        if (r4 == null) goto L13;
        boolean r0 = true;
        r4.setKeepScreenOn(true);
        if (this.mSurface == null) goto L6;
    L9:
        this.mSurface = r4.getSurface();
        if (r0 == false) goto L14;
        TLog.info(this, "surfaceCreated : mThread = " + this.mThread);
        innerSurfaceCreate();
        return;
    L14:
        return;
    L6:
        if (this.dummySurface != null) goto L9;
        r0 = false;
        goto L9
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        this.mSurface = null;
        r2.setKeepScreenOn(false);
        TLog.info(this, "surfaceDestroyed: mThread = " + this.mThread);
        innerSurfaceDestroyed();
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void updateInfo(MediaInfo r1) {
    }
}
