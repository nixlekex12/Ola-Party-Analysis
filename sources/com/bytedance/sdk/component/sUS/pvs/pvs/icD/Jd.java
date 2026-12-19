package com.bytedance.sdk.component.sUS.pvs.pvs.icD;

import com.bytedance.sdk.component.sUS.pvs.Jd.pvs;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jd<T extends com.bytedance.sdk.component.sUS.pvs.Jd.pvs> {
    private String Jd;
    private Queue<T> icD;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs pvs;
    private Queue<String> vG;

    public Jd(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2, Queue<String> r3, String r4) {
        this.icD = new ConcurrentLinkedQueue();
        this.pvs = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public synchronized boolean icD(int r5, int r6) {
        monitor-enter(this);
        int r7 = this.icD.size();     // Catch: Throwable -> L21
        int r0 = this.pvs.pvs();     // Catch: Throwable -> L21
        if (r5 == 2) goto L12;
        if (r5 == 1) goto L12;
        monitor-exit(this);
        if (r7 < r0) goto L11;
        return true;
    L11:
        return false;
    L12:
        boolean r8 = com.bytedance.sdk.component.sUS.pvs.vG.pvs.vG();     // Catch: Throwable -> L21
        monitor-exit(this);
        if (r8 == false) goto L18;
        if (r7 <= 0) goto L17;
        return true;
    L17:
        return false;
    L18:
        if (r7 < r0) goto L20;
        return true;
    L20:
        return false;
    L21:
        th = move-exception;
        throw th;
    }

    public synchronized List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r2, int r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (icD(r2, r3) == false) goto L13;
        ArrayList r4 = new ArrayList(this.pvs.pvs());     // Catch: Throwable -> L15
    L6:
        T r5 = this.icD.poll();     // Catch: Throwable -> L15
        if (r5 == null) goto L10;
        r4.add(r5);     // Catch: Throwable -> L15
        if (r4.size() != this.pvs.icD()) goto L6;
    L10:
        monitor-exit(this);
        return r4;
    L13:
        monitor-exit(this);
        return null;
    }

    public synchronized void pvs(int r2, List<T> r3) {
        monitor-enter(this);
        if (r2 != (-1)) goto L6;
    L15:
        this.icD.size();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L6:
        if (r2 == 200) goto L15;
        if (r2 == 509) goto L15;
        this.icD.addAll(r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void pvs(T r2) {
        Queue<T> r0 = this.icD;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.offer(r2);
        return;
    L8:
        return;
    }
}
