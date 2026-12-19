package com.metabolt.view;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.widget.FrameLayout;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.UnityMessageUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class AvatarControlView extends FrameLayout implements SurfaceHolder.Callback, DisplayIndexAllocator.OnDisplayUpdatedNotify {
    private final int mDisplayIndex;
    private Surface mDisplaySurface;
    private boolean mDisplaySurfaceAvailable;
    private ResizeableSurfaceView mSurfaceView;

    public AvatarControlView(Context r1) {
        super(r1);
        this.mDisplayIndex = 7;
        init();
    }

    static /* synthetic */ ResizeableSurfaceView access$000(AvatarControlView r0) {
        return r0.mSurfaceView;
    }

    private void init() {
        MetaBoltLog.info("UnityPlayerMgr", "avatar view init, display index: 7");
        DisplayIndexAllocator.instance().addOnDisplayUpdatedNotify(this);
        if (this.mSurfaceView != null) goto L6;
        ResizeableSurfaceView r0 = new ResizeableSurfaceView(getContext());
        this.mSurfaceView = r0;
        r0.getHolder().setFormat(1);
        this.mSurfaceView.getHolder().addCallback(this);
        this.mSurfaceView.setZOrderMediaOverlay(true);
        this.mSurfaceView.setZOrderOnTop(true);
        return;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        DisplayIndexAllocator.instance().removeControlIndex();
        DisplayIndexAllocator.instance().removeOnDisplayUpdatedNotify(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MetaBoltLog.debug("UnityPlayerMgr", "DisplayIndex 7 onAttachedToWindow ");
        getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass1(this));
    }

    @Override // com.metabolt.view.DisplayIndexAllocator.OnDisplayUpdatedNotify
    public void onDisplayChangeUpdated(int r2, int r3) {
        if (r2 != 7) goto L5;
        return;
    L5:
        if (r3 != 7) goto L12;
        Surface r4 = this.mDisplaySurface;
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.isValid() == false) goto L14;
        UnityPlayerMgr.instance().displayChanged(7, this.mDisplaySurface);
        MetaBoltLog.warn("UnityPlayerMgr", "ForceUpgrade Unity.Display.displays by DisplayIndex:7");
        return;
    L14:
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.AvatarControlView.changed");
        this.mDisplaySurface = r1.getSurface();
        UnityPlayerMgr.instance().displayChanged(7, this.mDisplaySurface);
        this.mDisplaySurfaceAvailable = this.mDisplaySurface.isValid();
        MetaBoltLog.info("UnityPlayerMgr", "UpdateUnity.AvatarControl , Available: " + this.mDisplaySurfaceAvailable);
        DisplayIndexAllocator.instance().notifyDisplayUpdated(0);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r4) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.AvatarControlView.created");
        DisplayIndexAllocator.instance().addControlIndex();
        HashMap r5 = new HashMap();     // Catch: Exception -> L5
        r5.put("displayIndex", 7);     // Catch: Exception -> L5
        UnityMessageUtil.instance().syncCallUnity(7, r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r4) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.AvatarControlView.destroy");
        UnityPlayerMgr.instance().displayChanged(7, null);
        this.mDisplaySurface = null;
        this.mDisplaySurfaceAvailable = false;
        MetaBoltLog.info("UnityPlayerMgr", "UpdateUnity.AvatarControl , Available: " + this.mDisplaySurfaceAvailable);
    }
}
