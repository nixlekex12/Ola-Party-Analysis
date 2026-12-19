package com.bykv.vk.openvk.component.video.pvs.icD;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
abstract class pvs implements qh {
    private static final AtomicLong Ju = null;
    private final AtomicInteger IP;
    protected final AtomicLong Jd;
    protected volatile Mxy Mxy;
    protected com.bykv.vk.openvk.component.video.pvs.icD.Jd.pvs NB;
    protected volatile kj Wyp;
    private int bNS;
    protected final com.bykv.vk.openvk.component.video.pvs.icD.icD.vG icD;
    public final long kj;
    protected volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs pvs;
    protected volatile boolean qh;
    protected volatile List<Mxy.icD> sUS;
    protected volatile String so;
    protected final AtomicInteger vG;
    protected volatile String yiw;

    static {
        Ju = new AtomicLong();
    }

    public pvs(com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r4, com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r5) {
        this.vG = new AtomicInteger();
        this.Jd = new AtomicLong();
        this.qh = false;
        this.kj = Ju.incrementAndGet();
        this.IP = new AtomicInteger(0);
        this.bNS = -1;
        this.pvs = r4;
        this.icD = r5;
    }

    static /* synthetic */ int pvs(pvs r0) {
        return r0.bNS;
    }

    public boolean Jd() {
        if (this.IP.get() != 2) goto L6;
        return true;
    L6:
        return false;
    }

    protected void NB() throws com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs {
        if (icD() == true) goto L6;
        return;
    L6:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs();
    }

    public boolean icD() {
        if (this.IP.get() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    protected com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs pvs(kj.pvs r8, int r9, int r10, String r11) throws IOException {
        com.bykv.vk.openvk.component.video.pvs.icD.NB.icD r0 = com.bykv.vk.openvk.component.video.pvs.icD.NB.vG.pvs().icD();
        com.bykv.vk.openvk.component.video.pvs.icD.NB.NB r1 = new com.bykv.vk.openvk.component.video.pvs.icD.NB.NB();
        HashMap r2 = new HashMap();
        r1.icD = r8.pvs;
        r1.pvs = 0;
        if ("HEAD".equalsIgnoreCase(r11) == false) goto L5;
        r1.pvs = 4;
    L5:
        List<Mxy.icD> r12 = this.sUS;
        if (r12 != null) goto L8;
    L21:
        String r13 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r9, r10);
        if (r13 == null) goto L25;
        r2.put("Range", r13);
    L25:
        if (NB.sUS == false) goto L27;
        r2.put("Cache-Control", "no-cache");
    L27:
        Jd r14 = Jd.vG();
        sUS r15 = sUS.pvs();
        if (this.Mxy != null) goto L30;
        boolean r16 = true;
    L31:
        if (r16 == false) goto L33;
        vG r3 = r14.pvs();
    L34:
        if (r16 == false) goto L36;
        vG r17 = r14.icD();
    L38:
        if (r3 != null) goto L40;
        if (r17 != null) goto L40;
    L42:
        r1.NB = r2;
        if (this.qh == false) goto L47;
        this.qh = false;
        return null;
    L47:
        return r0.pvs(r1);
    L40:
        if (r3 != null) goto L49;
        if (r17 == null) goto L42;
        throw null;
    L49:
        throw null;
    L36:
        r17 = r15.vG();
        goto L38
    L33:
        r3 = r15.icD();
        goto L34
    L30:
        r16 = false;
        goto L31
    L8:
        if (r12.isEmpty() == true) goto L21;
        Iterator<Mxy.icD> r18 = r12.iterator();
    L11:
        if (r18.hasNext() == false) goto L21;
        Mxy.icD r4 = r18.next();
        if ("Range".equalsIgnoreCase(r4.pvs) == true) goto L11;
        if ("Connection".equalsIgnoreCase(r4.pvs) == true) goto L11;
        if ("Proxy-Connection".equalsIgnoreCase(r4.pvs) == true) goto L11;
        if ("Host".equalsIgnoreCase(r4.pvs) == true) goto L11;
        r2.put(r4.pvs, r4.icD);
        goto L11
    }

    public void pvs() {
        this.IP.compareAndSet(0, 1);
    }

    protected void pvs(int r5, int r6) {
        if (r5 <= 0) goto L25;
        if (r6 < 0) goto L29;
        int r0 = NB.yiw;
        int r1 = sUS();
        if (r0 != 1) goto L8;
    L10:
        int r7 = (int) ((r6 / r5) * 100.0f);
        if (r7 <= 100) goto L13;
        r7 = 100;
    L13:
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L15:
        if (r7 > this.bNS) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L22
        return;
    L18:
        this.bNS = r7;     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(new AnonymousClass1(this));
        return;
    L8:
        if (r0 != 2) goto L27;
        if (r1 == 1) goto L10;
        return;
    L27:
        return;
    L29:
        return;
    }

    protected int sUS() {
        if (this.Mxy == null) goto L7;
        return this.Mxy.vG.pvs;
    L7:
        if ((this.pvs instanceof com.bykv.vk.openvk.component.video.pvs.icD.pvs.icD) == false) goto L10;
        return 1;
    L10:
        return 0;
    }

    protected void vG() {
        this.IP.compareAndSet(0, 2);
    }

    protected boolean yiw() {
        if (sUS() != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
