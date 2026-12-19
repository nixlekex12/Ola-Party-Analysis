package com.bytedance.sdk.openadsdk.core.ugen.component;

import android.content.Context;
import com.bytedance.adsdk.ugeno.core.bNS;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.adexpress.icD.Wyp;
import com.bytedance.sdk.component.adexpress.icD.so;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class Jd implements Wyp {
    private ScheduledFuture<?> Jd;
    private AtomicBoolean NB;
    private com.bytedance.sdk.openadsdk.core.ugen.vG.vG icD;
    private Context pvs;
    private Ju vG;

    private class pvs implements Runnable {
        final /* synthetic */ Jd icD;
        Wyp.pvs pvs;
        private int vG;

        pvs(Jd r1, int r2, Wyp.pvs r3) {
            this.icD = r1;
            this.vG = r2;
            this.pvs = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.vG != 1) goto L6;
            Jd.vG(this.icD).pvs(true);
            Jd.pvs(this.icD, this.pvs, 137, "real time out" + Jd.icD(this.icD).sUS());
            return;
        }
    }

    public Jd(Context r1, com.bytedance.sdk.openadsdk.core.ugen.vG.vG r2, so r3, Ju r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r4;
        this.NB = new AtomicBoolean(false);
        this.icD.pvs(r3);
    }

    static /* synthetic */ Ju icD(Jd r0) {
        return r0.vG;
    }

    private void icD() {
        ScheduledFuture<?> r1 = this.Jd;     // Catch: Throwable -> L9
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.isCancelled() == true) goto L15;
        this.Jd.cancel(false);     // Catch: Throwable -> L9
        this.Jd = null;     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("RenderInterceptor", new Object[]{"remove ugen time out task fail", th.getMessage()});
    }

    private void pvs(Wyp.pvs r2, int r3, String r4) {
        if (r2.vG() == false) goto L6;
        return;
    L6:
        if (this.NB.get() == false) goto L8;
        return;
    L8:
        icD();
        bNS r0 = new bNS();
        r0.pvs(r3);
        r0.pvs(r4);
        ((com.bytedance.sdk.openadsdk.core.ugen.vG.pvs) this.vG).ae().pvs(r0);
        if (r2.icD(this) == false) goto L12;
        r2.pvs(this);
    L18:
        this.NB.getAndSet(true);
        return;
    L12:
        if (r2.vG() == false) goto L14;
        return;
    L14:
        com.bytedance.sdk.component.adexpress.icD.bNS r5 = r2.icD();
        if (r5 != null) goto L17;
        return;
    L17:
        r2.pvs(true);
        r5.a_(r3);
        goto L18
    }

    static /* synthetic */ void pvs(Jd r0) {
        r0.icD();
    }

    static /* synthetic */ void pvs(Jd r0, Wyp.pvs r1, int r2, String r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.ugen.vG.vG vG(Jd r0) {
        return r0.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public void pvs() {
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public boolean pvs(final Wyp.pvs r7) {
        int r0 = this.vG.sUS();
        if (r0 >= 0) goto L5;
        pvs(r7, 137, "time is ".concat(String.valueOf(r0)));
    L6:
        return true;
    L5:
        this.Jd = ae.pvs().schedule(new pvs(this, 1, r7), r0, TimeUnit.MILLISECONDS);
        this.icD.pvs(new AnonymousClass1(this, r7));
        goto L6
    }
}
