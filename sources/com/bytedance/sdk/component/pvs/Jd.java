package com.bytedance.sdk.component.pvs;

import com.bytedance.component.sdk.annotation.CallSuper;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jd<P, R> extends com.bytedance.sdk.component.pvs.icD<P, R> {
    private pvs icD;
    private boolean pvs;
    private sUS vG;

    public interface icD {
        Jd pvs();
    }

    interface pvs {
        void pvs(Object r1);

        void pvs(Throwable r1);
    }

    public Jd() {
        this.pvs = true;
    }

    private boolean sUS() {
        if (this.pvs == true) goto L6;
        Mxy.pvs(new IllegalStateException("Jsb async call already finished: " + pvs() + ", hashcode: " + hashCode()));
        return false;
    L6:
        return true;
    }

    @CallSuper
    protected void Jd() {
        this.pvs = false;
        this.vG = null;
    }

    void NB() {
        Jd();
    }

    @Override // com.bytedance.sdk.component.pvs.icD
    public /* bridge */ /* synthetic */ String pvs() {
        return super.pvs();
    }

    protected final void pvs(R r2) {
        if (sUS() == false) goto L6;
        this.icD.pvs(r2);
        Jd();
        return;
    }

    protected abstract void pvs(P r1, sUS r2) throws Exception;

    void pvs(P r1, sUS r2, pvs r3) throws Exception {
        this.vG = r2;
        this.icD = r3;
        pvs(r1, r2);
    }

    protected final void pvs(Throwable r2) {
        if (sUS() == false) goto L6;
        this.icD.pvs(r2);
        Jd();
        return;
    }

    protected final void vG() {
        pvs(null);
    }
}
