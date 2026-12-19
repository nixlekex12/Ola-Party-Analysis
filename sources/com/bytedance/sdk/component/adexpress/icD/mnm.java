package com.bytedance.sdk.component.adexpress.icD;

import android.content.Context;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class mnm implements Wyp {
    private Ju Jd;
    private ScheduledFuture<?> NB;
    private com.bytedance.sdk.component.adexpress.NB.pvs icD;
    private Context pvs;
    private AtomicBoolean sUS;
    private so vG;

    private class pvs implements Runnable {
        final /* synthetic */ mnm icD;
        Wyp.pvs pvs;
        private int vG;

        public pvs(mnm r1, int r2, Wyp.pvs r3) {
            this.icD = r1;
            this.vG = r2;
            this.pvs = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.vG != 1) goto L6;
            mnm.icD(this.icD).pvs(true);
            mnm.pvs(this.icD, this.pvs, 107, null);
            return;
        }
    }

    public mnm(Context r1, Ju r2, com.bytedance.sdk.component.adexpress.NB.pvs r3, so r4) {
        this.pvs = r1;
        this.Jd = r2;
        this.vG = r4;
        this.sUS = new AtomicBoolean(false);
        this.icD = r3;
        r3.pvs(this.vG);
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.NB.pvs icD(mnm r0) {
        return r0.icD;
    }

    private void pvs(Wyp.pvs r2, int r3, String r4) {
        if (r2.vG() == false) goto L6;
        return;
    L6:
        if (this.sUS.get() == false) goto L8;
        return;
    L8:
        vG();
        this.Jd.NB().pvs(r3, r4);
        if (r2.icD(this) == false) goto L12;
        r2.pvs(this);
    L18:
        this.sUS.getAndSet(true);
        return;
    L12:
        if (r2.vG() == false) goto L14;
        return;
    L14:
        bNS r5 = r2.icD();
        if (r5 != null) goto L17;
        return;
    L17:
        r2.pvs(true);
        r5.a_(r3);
        goto L18
    }

    static /* synthetic */ void pvs(mnm r0) {
        r0.vG();
    }

    static /* synthetic */ void pvs(mnm r0, Wyp.pvs r1, int r2, String r3) {
        r0.pvs(r1, r2, r3);
    }

    private void vG() {
        ScheduledFuture<?> r0 = this.NB;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        this.NB.cancel(false);     // Catch: Throwable -> L8
        this.NB = null;     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    public com.bytedance.sdk.component.adexpress.NB.pvs icD() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public void pvs() {
        this.icD.Jd();
        vG();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public boolean pvs(final Wyp.pvs r6) {
        int r0 = this.Jd.sUS();
        if (r0 >= 0) goto L5;
        pvs(r6, 107, "time is ".concat(String.valueOf(r0)));
    L6:
        return true;
    L5:
        this.NB = com.bytedance.sdk.component.adexpress.Jd.vG.pvs(new pvs(this, 1, r6), r0, TimeUnit.MILLISECONDS);
        this.icD.pvs(new AnonymousClass1(this, r6));
        goto L6
    }
}
