package com.thunder.livesdk.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.UploadStreamStateParams;
import com.yy.mediaframework.opengles.YMFPreviewCanvasView;
import com.yy.mediaframework.opengles.YMFPreviewView;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderPreviewView extends FrameLayout {
    private SurfaceView mSurfaceView;

    public ThunderPreviewView(Context r1) {
        super(r1);
        initData();
    }

    public ThunderPreviewView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initData();
    }

    public ThunderPreviewView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initData();
    }

    private void initData() {
        if (this.mSurfaceView == null) goto L5;
        return;
    L5:
        if (UploadStreamStateParams.mPreviewMode != Constant.PreviewMode.GlSurfaceMode) goto L9;
        SurfaceView r0 = new YMFPreviewView(getContext().getApplicationContext());
    L7:
        this.mSurfaceView = r0;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        this.mSurfaceView.setLayoutParams(r1);
        addView(this.mSurfaceView);
        return;
    L9:
        if (UploadStreamStateParams.mPreviewMode != Constant.PreviewMode.CanvasMode) goto L11;
        r0 = new YMFPreviewCanvasView(getContext().getApplicationContext());
        goto L7
    L11:
        r0 = new SurfaceView(getContext().getApplicationContext());
        goto L7
    }

    public void addViews(SurfaceView r3) {
        r3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(r3);
    }

    public void changeViewType() {
        removeAllViews();
        this.mSurfaceView = null;
        initData();
    }

    public boolean checkViewType(Constant.PreviewMode r2) {
        if (r2 != Constant.PreviewMode.GlSurfaceMode) goto L7;
        if ((this.mSurfaceView instanceof YMFPreviewView) == true) goto L7;
        return true;
    L7:
        if (r2 != Constant.PreviewMode.CanvasMode) goto L11;
        if ((this.mSurfaceView instanceof YMFPreviewCanvasView) == true) goto L11;
        return true;
    L11:
        if (r2 != Constant.PreviewMode.TextureMode) goto L18;
        SurfaceView r3 = this.mSurfaceView;
        if ((r3 instanceof YMFPreviewView) == false) goto L15;
        return true;
    L15:
        if ((r3 instanceof YMFPreviewCanvasView) == false) goto L23;
        return true;
    L23:
        return false;
    L18:
        return false;
    }

    public void clearViews() {
        removeAllViews();
    }

    public SurfaceView getSurfaceView() {
        return this.mSurfaceView;
    }
}
