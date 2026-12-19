package org.cocos2dx.lib.common.sep;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class SepSurfaceHolder implements SurfaceHolder {
    private Surface mSurface;

    public SepSurfaceHolder() {
    }

    @Override // android.view.SurfaceHolder
    public void addCallback(SurfaceHolder.Callback r1) {
    }

    @Override // android.view.SurfaceHolder
    public Surface getSurface() {
        StringBuilder r0 = new StringBuilder();
        r0.append("getSurface :");
        if (this.mSurface != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        Log.i("SepSurfaceHolder", r0.toString());
        return this.mSurface;
    L5:
        r1 = false;
        goto L6
    }

    @Override // android.view.SurfaceHolder
    public Rect getSurfaceFrame() {
        return null;
    }

    @Override // android.view.SurfaceHolder
    public boolean isCreating() {
        return false;
    }

    @Override // android.view.SurfaceHolder
    public Canvas lockCanvas() {
        return null;
    }

    @Override // android.view.SurfaceHolder
    public Canvas lockCanvas(Rect r1) {
        return null;
    }

    @Override // android.view.SurfaceHolder
    public void removeCallback(SurfaceHolder.Callback r1) {
    }

    @Override // android.view.SurfaceHolder
    public void setFixedSize(int r1, int r2) {
    }

    @Override // android.view.SurfaceHolder
    public void setFormat(int r1) {
    }

    @Override // android.view.SurfaceHolder
    public void setKeepScreenOn(boolean r1) {
    }

    @Override // android.view.SurfaceHolder
    public void setSizeFromLayout() {
    }

    public void setSurface(Surface r1) {
        this.mSurface = r1;
    }

    @Override // android.view.SurfaceHolder
    public void setType(int r1) {
    }

    @Override // android.view.SurfaceHolder
    public void unlockCanvasAndPost(Canvas r1) {
    }
}
