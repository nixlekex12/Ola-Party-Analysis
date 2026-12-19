package com.bykv.vk.openvk.component.video.api.renderview;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class vG implements SurfaceHolder.Callback {
    private final WeakReference<SurfaceHolder.Callback> pvs;

    public vG(SurfaceHolder.Callback r2) {
        this.pvs = new WeakReference(r2);
    }

    public SurfaceHolder.Callback pvs() {
        return this.pvs.get();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r2, int r3, int r4, int r5) {
        SurfaceHolder.Callback r0 = this.pvs.get();
        if (r0 == null) goto L6;
        r0.surfaceChanged(r2, r3, r4, r5);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        SurfaceHolder.Callback r0 = this.pvs.get();
        if (r0 == null) goto L6;
        r0.surfaceCreated(r2);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        SurfaceHolder.Callback r0 = this.pvs.get();
        if (r0 == null) goto L6;
        r0.surfaceDestroyed(r2);
        return;
    }
}
