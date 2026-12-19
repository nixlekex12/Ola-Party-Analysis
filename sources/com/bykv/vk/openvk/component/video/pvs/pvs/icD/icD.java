package com.bykv.vk.openvk.component.video.pvs.pvs.icD;

import android.content.Context;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private File Jd;
    private File NB;
    private com.bykv.vk.openvk.component.video.api.vG.vG icD;
    private Context pvs;
    private final List<com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs> sUS;
    private volatile boolean vG;
    private volatile boolean yiw;

    public icD(Context r2, com.bykv.vk.openvk.component.video.api.vG.vG r3) {
        this.sUS = new ArrayList();
        this.yiw = false;
        this.pvs = r2;
        this.icD = r3;
        this.Jd = com.bykv.vk.openvk.component.video.pvs.NB.icD.icD(r3.icD(), r3.IP());
        this.NB = com.bykv.vk.openvk.component.video.pvs.NB.icD.vG(r3.icD(), r3.IP());
    }

    private void Jd() {
        this.NB.delete();     // Catch: Throwable -> L4
        this.Jd.delete();     // Catch: Throwable -> L4
        return;
    }

    static /* synthetic */ void Jd(icD r0) {
        r0.NB();
    }

    private void NB() {
    L7:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L3:
        if (this.Jd.renameTo(this.NB) == false) goto L6;
        return;
    L6:
        throw new IOException("Error renaming file " + this.Jd + " to " + this.NB + " for completion!");     // Catch: Throwable -> L7
    }

    static /* synthetic */ void NB(icD r0) {
        r0.Jd();
    }

    static /* synthetic */ File icD(icD r0) {
        return r0.Jd;
    }

    private void icD(com.bykv.vk.openvk.component.video.api.vG.vG r4, int r5) {
        monitor-enter(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);
        Iterator<com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs> r1 = this.sUS.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r2 = r1.next();     // Catch: Throwable -> L12
        if (r2 == null) goto L6;
        r2.icD(r4, r5);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void icD(icD r0, com.bykv.vk.openvk.component.video.api.vG.vG r1, int r2) {
        r0.pvs(r1, r2);
    }

    private boolean icD() {
        if (this.NB.exists() == false) goto L6;
        return true;
    L6:
        if (this.icD.Wyp() == false) goto L8;
    L15:
        return false;
    L8:
        if (this.Jd.length() < this.icD.vG()) goto L11;
        return true;
    L11:
        if (this.icD.pvs() <= 0) goto L15;
        if (this.Jd.length() < this.icD.pvs()) goto L15;
        return true;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.vG.vG pvs(icD r0) {
        return r0.icD;
    }

    private void pvs(com.bykv.vk.openvk.component.video.api.vG.vG r4, int r5) {
        monitor-enter(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);
        Iterator<com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs> r1 = this.sUS.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r2 = r1.next();     // Catch: Throwable -> L12
        if (r2 == null) goto L6;
        r2.pvs(r4, r5);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void pvs(com.bykv.vk.openvk.component.video.api.vG.vG r4, int r5, String r6) {
        monitor-enter(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);
        Iterator<com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs> r1 = this.sUS.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r2 = r1.next();     // Catch: Throwable -> L12
        if (r2 == null) goto L6;
        r2.pvs(r4, r5, r6);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void pvs(icD r0, com.bykv.vk.openvk.component.video.api.vG.vG r1, int r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(icD r0, com.bykv.vk.openvk.component.video.api.vG.vG r1, int r2, String r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ void pvs(icD r0, Closeable r1) {
        r0.pvs(r1);
    }

    private void pvs(Closeable r1) {
        if (r1 == null) goto L8;
        r1.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    private void vG() {
        if (com.bykv.vk.openvk.component.video.api.vG.Jd() == null) goto L5;
        qh.pvs r0 = com.bykv.vk.openvk.component.video.api.vG.Jd().icD();
    L6:
        long r1 = this.icD.mnm();
        TimeUnit r3 = TimeUnit.MILLISECONDS;
        r0.pvs(r1, r3).icD(this.icD.vA(), r3).vG(this.icD.cR(), r3);
        qh r2 = r0.pvs();
        Ju.pvs r4 = new Ju.pvs();
        final long r5 = this.Jd.length();
        int r6 = this.icD.vG();
        boolean r7 = this.icD.Wyp();
        int r8 = this.icD.pvs();
        if (r8 > 0) goto L9;
    L12:
        r4.pvs("videoPreload").pvs(6);
        if (r7 == false) goto L15;
        String r9 = "bytes=" + r5 + "-";
    L16:
        r4.pvs("RANGE", r9).icD(this.icD.Ju()).pvs().icD();
        r2.pvs(r4.icD()).pvs(new AnonymousClass1(this, r5));
        return;
    L15:
        r9 = "bytes=" + r5 + "-" + r6;
        goto L16
    L9:
        if (r8 < this.icD.Mxy()) goto L11;
        r7 = true;
        goto L12
    L11:
        r6 = r8;
        goto L12
    L5:
        r0 = new qh.pvs("v_preload");
        goto L6
    }

    static /* synthetic */ boolean vG(icD r0) {
        return r0.vG;
    }

    public com.bykv.vk.openvk.component.video.api.vG.vG pvs() {
        return this.icD;
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r3) {
        if (this.yiw == true) goto L5;
        this.sUS.add(r3);
        if (icD() == false) goto L16;
        this.icD.yiw(1);
        pvs(this.icD, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        vG.pvs(this.icD);
        return;
    L16:
        this.yiw = true;
        this.icD.yiw(0);
        vG();
        return;
    L5:
        monitor-enter(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);
        this.sUS.add(r3);     // Catch: Throwable -> L9
        monitor-exit(com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }
}
