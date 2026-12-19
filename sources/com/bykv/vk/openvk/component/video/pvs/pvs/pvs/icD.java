package com.bykv.vk.openvk.component.video.pvs.pvs.pvs;

import android.content.Context;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class icD implements vG {
    private File Jd;
    private RandomAccessFile Mxy;
    private long NB;
    private final com.bykv.vk.openvk.component.video.api.vG.vG Wyp;
    private final Object icD;
    private volatile long pvs;
    private volatile long sUS;
    private volatile boolean so;
    private File vG;
    private volatile boolean yiw;

    public icD(Context r3, com.bykv.vk.openvk.component.video.api.vG.vG r4) {
        this.pvs = -2147483648L;
        this.icD = new Object();
        this.NB = 0;
        this.sUS = -1;
        this.yiw = false;
        this.so = false;
        this.Mxy = null;
        this.Wyp = r4;
        this.vG = com.bykv.vk.openvk.component.video.pvs.NB.icD.icD(r4.icD(), r4.IP());     // Catch: Throwable -> L12
        this.Jd = com.bykv.vk.openvk.component.video.pvs.NB.icD.vG(r4.icD(), r4.IP());     // Catch: Throwable -> L12
        if (Jd() == false) goto L7;
        RandomAccessFile r5 = new RandomAccessFile(this.Jd, "r");     // Catch: Throwable -> L12
    L6:
        this.Mxy = r5;     // Catch: Throwable -> L12
        if (Jd() == true) goto L16;
        this.NB = this.vG.length();     // Catch: Throwable -> L12
        pvs();     // Catch: Throwable -> L12
        return;
    L16:
        return;
    L7:
        r5 = new RandomAccessFile(this.vG, "rw");     // Catch: Throwable -> L12
    L12:
        r4.Ju();
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.vG.vG Jd(icD r0) {
        return r0.Wyp;
    }

    private boolean Jd() {
        return this.Jd.exists();
    }

    static /* synthetic */ void Mxy(icD r0) throws IOException {
        r0.sUS();
    }

    private long NB() {
        if (Jd() == false) goto L7;
        File r0 = this.Jd;
    L6:
        return r0.length();
    L7:
        r0 = this.vG;
        goto L6
    }

    static /* synthetic */ Object NB(icD r0) {
        return r0.icD;
    }

    static /* synthetic */ long icD(icD r2) {
        return r2.NB;
    }

    static /* synthetic */ long pvs(icD r0, long r1) {
        r0.pvs = r1;
        return r1;
    }

    static /* synthetic */ boolean pvs(icD r0) {
        return r0.so;
    }

    static /* synthetic */ boolean pvs(icD r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ RandomAccessFile sUS(icD r0) {
        return r0.Mxy;
    }

    private void sUS() throws IOException {
        Object r0 = this.icD;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (Jd() == false) goto L26;
        this.Wyp.Ju();     // Catch: Throwable -> L23
        this.Wyp.IP();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L26:
    L17:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L21
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L10:
        if (this.vG.renameTo(this.Jd) == false) goto L16;
        RandomAccessFile r1 = this.Mxy;     // Catch: Throwable -> L17
        if (r1 == null) goto L14;
        r1.close();     // Catch: Throwable -> L17
    L14:
        this.Mxy = new RandomAccessFile(this.Jd, "rw");     // Catch: Throwable -> L17
        this.Wyp.IP();     // Catch: Throwable -> L17
        this.Wyp.Ju();     // Catch: Throwable -> L17
        goto L19
    L16:
        throw new IOException("Error renaming file " + this.vG + " to " + this.Jd + " for completion!");     // Catch: Throwable -> L17
    }

    static /* synthetic */ File so(icD r0) {
        return r0.vG;
    }

    static /* synthetic */ long vG(icD r2) {
        return r2.pvs;
    }

    static /* synthetic */ long yiw(icD r2) {
        return r2.sUS;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.pvs.pvs.vG
    public void icD() {
        if (this.yiw == true) goto L5;
        this.Mxy.close();     // Catch: Throwable -> L13
    L5:
        File r0 = this.vG;     // Catch: Throwable -> L13
        if (r0 == null) goto L8;
        r0.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L13
    L8:
        File r1 = this.Jd;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L13
    L11:
        this.yiw = true;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.pvs.pvs.vG
    public int pvs(long r8, byte[] r10, int r11, int r12) throws IOException {
    L26:
        th = move-exception;
    L33:
        th = move-exception;
        throw th;
    L28:
        if ((th instanceof IOException) == false) goto L32;
        throw th;     // Catch: Throwable -> L33
    L32:
        throw new IOException();     // Catch: Throwable -> L33
    L3:
        if (r8 != this.pvs) goto L5;
        return -1;
    L5:
        int r0 = 0;
        int r1 = 0;
    L7:
        if (this.yiw == true) goto L25;
        Object r3 = this.icD;     // Catch: Throwable -> L26
        monitor-enter(r3);     // Catch: Throwable -> L26
        if (r8 >= NB()) goto L13;
        this.Mxy.seek(r8);     // Catch: Throwable -> L22
        r1 = this.Mxy.read(r10, r11, r12);     // Catch: Throwable -> L22
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L22
        if (r1 > 0) goto L16;
        if (r0 < 20000) goto L7;
        throw new SocketTimeoutException();     // Catch: Throwable -> L26
    L16:
        return r1;
    L13:
        r0 = r0 + 33;     // Catch: Throwable -> L22
        this.icD.wait(33);     // Catch: Throwable -> L22
        goto L14
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L25:
        return -1;
    }

    public void pvs() {
        if (com.bykv.vk.openvk.component.video.api.vG.Jd() == null) goto L5;
        qh.pvs r0 = com.bykv.vk.openvk.component.video.api.vG.Jd().icD();
    L6:
        long r1 = this.Wyp.mnm();
        TimeUnit r3 = TimeUnit.MILLISECONDS;
        r0.pvs(r1, r3).icD(this.Wyp.vA(), r3).vG(this.Wyp.cR(), r3);
        qh r2 = r0.pvs();
        this.Wyp.IP();
        r2.pvs(new Ju.pvs().pvs("RANGE", "bytes=" + this.NB + "-").icD(this.Wyp.Ju()).pvs().pvs("videoLoadWhenPlaying").pvs(9).icD()).pvs(new AnonymousClass1(this));
        return;
    L5:
        r0 = new qh.pvs("v_cache");
        goto L6
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.pvs.pvs.vG
    public long vG() throws IOException {
        if (Jd() == false) goto L5;
        this.pvs = this.Jd.length();
    L22:
        return this.pvs;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        int r1 = 0;
    L28:
    L23:
        th = move-exception;
        throw th;
    L10:
        if (this.pvs != (-2147483648L)) goto L20;
        r1 = r1 + 15;
        this.icD.wait(5);     // Catch: InterruptedException -> L18 Throwable -> L23
        goto L19
    L14:
        if (r1 <= 20000) goto L28;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return -1;
    L19:
        throw new IOException("total length InterruptException");     // Catch: Throwable -> L23
    L20:
        monitor-exit(r0);
        goto L22
    }
}
