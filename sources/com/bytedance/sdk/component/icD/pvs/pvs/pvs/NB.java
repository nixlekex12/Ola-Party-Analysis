package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import com.yy.base.taskexecutor.hook.g;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class NB extends com.bytedance.sdk.component.icD.pvs.Jd {
    private AtomicInteger Jd;
    private List<com.bytedance.sdk.component.icD.pvs.icD> icD;
    private ExecutorService pvs;
    private List<com.bytedance.sdk.component.icD.pvs.icD> vG;

    public NB() {
        this.icD = new CopyOnWriteArrayList();
        this.vG = new CopyOnWriteArrayList();
        this.Jd = new AtomicInteger(64);
        if (this.pvs != null) goto L6;
        this.pvs = new g(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), new AnonymousClass1(this), "\u200bcom.bytedance.sdk.component.icD.pvs.pvs.pvs.NB", "com.bytedance.sdk.component.icD.pvs.pvs.pvs.NB#<init>");
        return;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public List<com.bytedance.sdk.component.icD.pvs.icD> Jd() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public ExecutorService icD() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public int pvs() {
        return this.Jd.get();
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public void pvs(int r2) {
        this.Jd.set(r2);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public List<com.bytedance.sdk.component.icD.pvs.icD> vG() {
        return this.icD;
    }
}
