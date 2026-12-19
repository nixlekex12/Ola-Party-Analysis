package com.bykv.vk.openvk.component.video.api.renderview;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class SSRenderSurfaceView extends SSSurfaceView implements SurfaceHolder.Callback, icD {
    private static final ArrayList<vG> vG = null;
    private icD.pvs Jd;
    private vG icD;
    private WeakReference<pvs> pvs;

    static {
        vG = new ArrayList();
    }

    public SSRenderSurfaceView(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        vG r0 = new vG(this);
        this.icD = r0;
        vG.add(r0);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.icD
    public View getView() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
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
    public void pvs(pvs r4) {
        this.pvs = new WeakReference(r4);
        SurfaceHolder r5 = getHolder();
        r5.setFormat(-3);
        Iterator<vG> r0 = vG.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        vG r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.pvs() != null) goto L4;
        r5.removeCallback(r1);
        r0.remove();
        goto L4
    L10:
        r5.addCallback(this.icD);
    }

    public void setWindowVisibilityChangedListener(icD.pvs r1) {
        this.Jd = r1;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r2, int r3, int r4, int r5) {
        WeakReference<pvs> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().pvs(r2, r3, r4, r5);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        WeakReference<pvs> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().pvs(r2);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        WeakReference<pvs> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().icD(r2);
        return;
    }
}
