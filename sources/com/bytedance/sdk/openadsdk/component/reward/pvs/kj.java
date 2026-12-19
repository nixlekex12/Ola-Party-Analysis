package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.os.SystemClock;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class kj {
    private com.bytedance.adsdk.ugeno.component.icD IP;
    private final AtomicBoolean Jd;
    private com.bytedance.adsdk.ugeno.component.icD Ju;
    private String Mxy;
    private final AtomicBoolean NB;
    private final AtomicBoolean Wyp;
    private String bNS;
    private final pvs icD;
    private long kj;
    private boolean mnm;
    final cR pvs;
    private long qh;
    private volatile long sUS;
    private volatile long so;
    private boolean vA;
    private FrameLayout vG;
    private volatile long yiw;

    public kj(pvs r5) {
        this.Jd = new AtomicBoolean(false);
        this.NB = new AtomicBoolean(false);
        this.Wyp = new AtomicBoolean(false);
        this.qh = 0;
        this.kj = 0;
        this.bNS = null;
        this.mnm = false;
        this.icD = r5;
        this.pvs = r5.icD;
        this.Mxy = r5.NB;
    }

    private void IP() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r4 = r0.NZI();
        if (r4 != null) goto L8;
        return;
    L8:
        com.bytedance.sdk.openadsdk.core.ugen.icD.icD r1 = new com.bytedance.sdk.openadsdk.core.ugen.icD.icD(this.icD.od, this.pvs, r4, this.Mxy, new AnonymousClass3(this));
        r1.pvs(new AnonymousClass4(this));
        r1.pvs();
        r1.pvs(this.icD.gSd.Wyp());
    }

    static /* synthetic */ long Jd(kj r2) {
        return r2.sUS;
    }

    static /* synthetic */ pvs Mxy(kj r0) {
        return r0.icD;
    }

    static /* synthetic */ void NB(kj r0) {
        r0.IP();
    }

    static /* synthetic */ long icD(kj r0, long r1) {
        r0.yiw = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.component.icD icD(kj r0, com.bytedance.adsdk.ugeno.component.icD r1) {
        r0.IP = r1;
        return r1;
    }

    static /* synthetic */ String icD(kj r0) {
        return r0.Mxy;
    }

    static /* synthetic */ long pvs(kj r0, long r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.component.icD pvs(kj r0, com.bytedance.adsdk.ugeno.component.icD r1) {
        r0.Ju = r1;
        return r1;
    }

    static /* synthetic */ String pvs(kj r0, String r1) {
        r0.bNS = r1;
        return r1;
    }

    static /* synthetic */ AtomicBoolean pvs(kj r0) {
        return r0.Jd;
    }

    static /* synthetic */ boolean pvs(kj r0, boolean r1) {
        r0.mnm = r1;
        return r1;
    }

    static /* synthetic */ long sUS(kj r2) {
        return r2.yiw;
    }

    static /* synthetic */ long so(kj r2) {
        return r2.kj;
    }

    static /* synthetic */ long vG(kj r2) {
        return r2.qh;
    }

    static /* synthetic */ long vG(kj r0, long r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ AtomicBoolean yiw(kj r0) {
        return r0.NB;
    }

    public boolean Jd() {
        return this.mnm;
    }

    public boolean Ju() {
        return this.NB.get();
    }

    public void Mxy() {
        if (this.so > 0) goto L5;
        return;
    L5:
        if (this.yiw > 0) goto L7;
        return;
    L7:
        if (this.Wyp.getAndSet(true) == true) goto L12;
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.yiw - this.so, this.pvs, this.Mxy, this.bNS);
        return;
    }

    public void NB() {
        this.sUS = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.pvs, this.Mxy);
    }

    public void Wyp() {
        com.bytedance.sdk.openadsdk.icD.vG.vG(this.pvs, this.Mxy);
    }

    void icD() {
        this.vG = (FrameLayout) this.icD.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.bNS);
    }

    public boolean kj() {
        return this.Jd.get();
    }

    public void pvs() {
        if (this.vA == false) goto L5;
        return;
    L5:
        this.vA = true;
        icD();
    }

    public void pvs(int r2) {
        Pj.pvs(this.vG, r2);
    }

    public void qh() {
        com.bytedance.sdk.openadsdk.icD.vG.pvs(SystemClock.elapsedRealtime() - this.so, this.pvs, this.Mxy);
    }

    public void sUS() {
        this.so = SystemClock.elapsedRealtime();
    }

    public void so() {
        com.bytedance.adsdk.ugeno.component.icD r0 = this.IP;
        if (r0 == null) goto L6;
        this.vG.addView(r0.Mxy(), new FrameLayout.LayoutParams(this.IP.bNS(), this.IP.mnm()));
        return;
    }

    public void vG() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r4 = r0.TN();
        if (r4 != null) goto L8;
        return;
    L8:
        com.bytedance.sdk.openadsdk.core.ugen.icD.icD r1 = new com.bytedance.sdk.openadsdk.core.ugen.icD.icD(this.icD.od, this.pvs, r4, this.Mxy, new AnonymousClass1(this));
        if (this.pvs.NZI() == null) goto L11;
        r1.pvs(new AnonymousClass2(this));
    L11:
        r1.pvs();
        r1.pvs(this.icD.gSd.Wyp());
    }

    public void yiw() {
        Wyp();
        Mxy();
        com.bytedance.adsdk.ugeno.component.icD r0 = this.Ju;
        if (r0 == null) goto L6;
        this.vG.addView(r0.Mxy(), new FrameLayout.LayoutParams(this.Ju.bNS(), this.Ju.mnm()));
        return;
    }
}
