package com.bytedance.sdk.component.sUS.pvs;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private static so Ju;
    private static volatile com.bytedance.sdk.component.sUS.pvs.NB.pvs Wyp;
    private final AtomicBoolean IP;
    private volatile com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Jd;
    private volatile NB Mxy;
    private volatile com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs NB;
    private long bNS;
    private volatile com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs icD;
    private volatile Map<Integer, com.bytedance.sdk.component.sUS.pvs.icD.vG> kj;
    private volatile Context pvs;
    private volatile com.bytedance.sdk.component.sUS.pvs.icD.vG qh;
    private volatile com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs sUS;
    private volatile boolean so;
    private volatile com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs vG;
    private volatile com.bytedance.sdk.component.sUS.pvs.pvs.NB yiw;

    private so() {
        this.IP = new AtomicBoolean(false);
    }

    public static com.bytedance.sdk.component.sUS.pvs.NB.pvs NB() {
        if (Wyp != null) goto L15;
        monitor-enter(so.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (Wyp != null) goto L9;
        Wyp = new com.bytedance.sdk.component.sUS.pvs.NB.icD();     // Catch: Throwable -> L11
    L9:
        monitor-exit(so.class);     // Catch: Throwable -> L11
    L15:
        return Wyp;
    }

    public static synchronized so yiw() {
        monitor-enter(so.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (Ju != null) goto L7;
        Ju = new so();     // Catch: Throwable -> L10
    L7:
        so r1 = Ju;     // Catch: Throwable -> L10
        monitor-exit(so.class);
        return r1;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs IP() {
        return this.Jd;
    }

    public com.bytedance.sdk.component.sUS.pvs.pvs.NB Jd() {
        return this.yiw;
    }

    public void Jd(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        this.Jd = r1;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Ju() {
        return this.vG;
    }

    public void Mxy() {
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.icD();
    }

    public void NB(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        this.NB = r1;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Wyp() {
        return this.sUS;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs bNS() {
        return this.NB;
    }

    public void icD(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        this.icD = r1;
    }

    public void icD(boolean r1) {
        this.so = r1;
    }

    public boolean icD() {
        return this.so;
    }

    public com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs kj() {
        return this.icD;
    }

    public NB mnm() {
        return this.Mxy;
    }

    public void pvs(long r1) {
        this.bNS = r1;
    }

    public void pvs(Context r1) {
        this.pvs = r1;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        this.sUS = r1;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.pvs(System.currentTimeMillis());
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.pvs(r3, r3.Jd());
    }

    public void pvs(NB r1) {
        this.Mxy = r1;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.icD.vG r1) {
        this.qh = r1;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.pvs.NB r1) {
        this.yiw = r1;
    }

    public void pvs(String r8, List<String> r9, boolean r10, Map<String, String> r11, int r12, String r13) {
        com.bytedance.sdk.component.sUS.pvs.sUS.pvs.pvs().pvs(r8, r9, r10, r11, r12, r13);
    }

    public void pvs(String r2, boolean r3) {
        com.bytedance.sdk.component.sUS.pvs.sUS.pvs.pvs().pvs(r2, r3);
    }

    public void pvs(boolean r2) {
        this.IP.set(r2);
    }

    public boolean pvs() {
        return this.IP.get();
    }

    public void qh() {
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.vG();
    }

    public Context sUS() {
        return this.pvs;
    }

    public com.bytedance.sdk.component.sUS.pvs.icD.vG so() {
        return this.qh;
    }

    public long vA() {
        return (((this.bNS * 24) * 60) * 60) * 1000;
    }

    public Map<Integer, com.bytedance.sdk.component.sUS.pvs.icD.vG> vG() {
        return this.kj;
    }

    public void vG(com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1) {
        this.vG = r1;
    }
}
