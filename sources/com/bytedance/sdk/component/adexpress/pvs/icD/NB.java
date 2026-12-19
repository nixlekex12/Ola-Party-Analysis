package com.bytedance.sdk.component.adexpress.pvs.icD;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class NB extends vG {
    private static volatile NB icD;
    private static File pvs;
    private AtomicBoolean Jd;
    private boolean NB;
    private AtomicBoolean sUS;
    private AtomicLong so;
    private AtomicBoolean vG;
    private AtomicInteger yiw;

    private NB() {
        this.vG = new AtomicBoolean(true);
        this.Jd = new AtomicBoolean(false);
        this.NB = false;
        this.sUS = new AtomicBoolean(false);
        this.yiw = new AtomicInteger(0);
        this.so = new AtomicLong();
        Wyp();
    }

    private void Wyp() {
        final String r1 = "init";
        com.bytedance.sdk.component.adexpress.Jd.vG.icD(new AnonymousClass1(this, r1), 10);
    }

    public static NB icD() {
        if (icD != null) goto L15;
        monitor-enter(NB.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new NB();     // Catch: Throwable -> L11
    L9:
        monitor-exit(NB.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    static /* synthetic */ AtomicBoolean pvs(NB r0) {
        return r0.vG;
    }

    private void qh() {
        if (this.yiw.getAndSet(0) > 0) goto L5;
        return;
    L5:
        if ((System.currentTimeMillis() - this.so.get()) <= 600000) goto L9;
        yiw();
        return;
    }

    public static File so() {
        if (pvs != null) goto L9;
        File r0 = new File(new File(Jd.pvs(), "tt_tmpl_pkg"), "template");     // Catch: Throwable -> L6
        r0.mkdirs();     // Catch: Throwable -> L6
        pvs = r0;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Ju.pvs("TemplateManager", "getTemplateDir error", th);
    L9:
        return pvs;
    }

    public void Jd() {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = so.icD();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.yiw() == false) goto L13;
        boolean r1 = pvs(r0);
        if (r1 == true) goto L10;
        so.Jd();
    L10:
        this.NB = r1;
        return;
    }

    public void Mxy() {
        this.sUS.set(true);
        this.NB = false;
        this.Jd.set(false);
    }

    public boolean NB() {
        return this.NB;
    }

    public void icD(boolean r2) {
        this.sUS.set(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.pvs.icD.vG
    public File pvs() {
        return so();
    }

    public void pvs(boolean r7) {
        if (this.vG.get() == false) goto L56;
        return;
    L56:
        if (this.Jd.get() == false) goto L10;
        if (r7 == false) goto L57;
        this.yiw.getAndIncrement();     // Catch: Throwable -> L55
        return;
    L57:
        return;
    L10:
        boolean r0 = true;
        this.Jd.set(true);     // Catch: Throwable -> L55
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r8 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().NB();     // Catch: Throwable -> L55
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r1 = so.icD();     // Catch: Throwable -> L55
        if (r8 != null) goto L13;
    L53:
        this.Jd.set(false);     // Catch: Throwable -> L55
        pvs(109);     // Catch: Throwable -> L55
        return;
    L13:
        if (r8.yiw() == false) goto L53;
        if (so.icD(r8) == true) goto L20;
        this.Jd.set(false);     // Catch: Throwable -> L55
        this.so.set(System.currentTimeMillis());     // Catch: Throwable -> L55
        return;
    L20:
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() == null) goto L22;
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().vG().post(new AnonymousClass2(this));     // Catch: Throwable -> L55
    L22:
        so.pvs(r8);     // Catch: Throwable -> L55
        if (r8.NB() != null) goto L25;
    L27:
        boolean r3 = false;
    L28:
        List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r4 = null;
        if (r8.pvs().size() == 0) goto L34;
        r4 = pvs(r8, r1);     // Catch: Throwable -> L55
        if (r4 == null) goto L33;
        boolean r5 = true;
    L35:
        if (r3 == true) goto L47;
        List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r2 = icD(r8, r1);     // Catch: Throwable -> L55
        if (r4 == null) goto L40;
        if (r2 == null) goto L40;
        r4.addAll(r2);     // Catch: Throwable -> L55
    L41:
        if (r2 != null) goto L44;
        r0 = false;
    L44:
        if (r2 != null) goto L46;
        this.Jd.set(false);     // Catch: Throwable -> L55
    L46:
        r5 = r0;
    L40:
        r4 = r2;
    L47:
        if (r5 == true) goto L49;
    L51:
        Jd();     // Catch: Throwable -> L55
        this.Jd.set(false);     // Catch: Throwable -> L55
        this.so.set(System.currentTimeMillis());     // Catch: Throwable -> L55
        qh();     // Catch: Throwable -> L55
        return;
    L49:
        if (pvs(r8) == false) goto L51;
        so.pvs(r8);     // Catch: Throwable -> L55
        so.vG();     // Catch: Throwable -> L55
        icD(r4);     // Catch: Throwable -> L55
        goto L51
    L33:
        r5 = false;
        goto L35
    L34:
        r5 = r3;
        goto L35
    L25:
        if (TextUtils.isEmpty(r8.NB().pvs()) == true) goto L27;
        r3 = pvs(r8.NB().pvs());     // Catch: Throwable -> L55
        goto L28
    }

    public boolean pvs(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (pvs(r3.pvs()) == false) goto L8;
        return true;
    L8:
        if (pvs(r3.NB()) == false) goto L10;
        return true;
    L10:
        if (pvs(r3.sUS()) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public com.bytedance.sdk.component.adexpress.pvs.vG.pvs sUS() {
        return so.icD();
    }

    public void vG() {
        Wyp();
    }

    public void yiw() {
        pvs(false);
    }
}
