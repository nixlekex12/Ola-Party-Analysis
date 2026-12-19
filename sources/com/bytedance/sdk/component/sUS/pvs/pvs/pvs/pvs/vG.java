package com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class vG {
    private final Runnable Jd;
    protected final List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> icD;
    private final Context pvs;
    private boolean vG;

    public vG(Context r2) {
        this.icD = new ArrayList();
        this.vG = false;
        this.Jd = new AnonymousClass1(this);
        this.pvs = r2;
    }

    private void pvs() {
        if (this.vG == true) goto L6;
        com.bytedance.sdk.component.sUS.pvs.yiw.pvs.pvs().postDelayed(this.Jd, com.bytedance.sdk.component.sUS.pvs.yiw.pvs.icD());
        this.vG = true;
        return;
    }

    static /* synthetic */ boolean pvs(vG r0, boolean r1) {
        r0.vG = r1;
        return r1;
    }

    public void Jd(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r3) {
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.vG.pvs(NB(), icD(), r3);
    }

    public Context NB() {
        return this.pvs;
    }

    public abstract String icD();

    public synchronized void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (r2.yiw() != null) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (TextUtils.isEmpty(r2.vG()) == true) goto L8;
        this.icD.add(r2);     // Catch: Throwable -> L10
        pvs();     // Catch: Throwable -> L10
        goto L8
    }

    protected void vG(List<String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L33;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r0 = this.icD.iterator();     // Catch: Throwable -> L18
    L8:
        if (r0.hasNext() == false) goto L17;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r0.next();     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        String r2 = r1.vG();     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r4.contains(r2) == false) goto L8;
        r0.remove();     // Catch: Throwable -> L18
        goto L8
    L17:
        return;
    L18:
        th = move-exception;
        icD();
        th.getMessage();
        return;
    }
}
