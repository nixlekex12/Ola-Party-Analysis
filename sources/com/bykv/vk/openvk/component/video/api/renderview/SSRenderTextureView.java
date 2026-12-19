package com.bykv.vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class SSRenderTextureView extends TextureView implements TextureView.SurfaceTextureListener, icD {
    private icD.pvs icD;
    private pvs pvs;

    public SSRenderTextureView(Context r2) {
        this(r2, null);
    }

    public SSRenderTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.icD
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.icD
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: Throwable -> L4
        return;
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
        pvs r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3, r4);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.pvs(r2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r1) {
        super.onWindowVisibilityChanged(r1);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.icD
    public void pvs(int r2, int r3) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        r0.height = r3;
        r0.width = r2;
        setLayoutParams(r0);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.icD
    public void pvs(pvs r1) {
        this.pvs = r1;
        setSurfaceTextureListener(this);
    }

    public void setWindowVisibilityChangedListener(icD.pvs r1) {
        this.icD = r1;
    }
}
