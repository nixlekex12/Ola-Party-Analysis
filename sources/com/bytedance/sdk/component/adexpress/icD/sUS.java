package com.bytedance.sdk.component.adexpress.icD;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class sUS implements Wyp {
    private pvs icD;
    private Context pvs;
    private Ju vG;

    public sUS(Context r1, Ju r2, pvs r3) {
        this.pvs = r1;
        this.icD = r3;
        this.vG = r2;
    }

    static /* synthetic */ pvs pvs(sUS r0) {
        return r0.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public void pvs() {
    }

    public void pvs(vG r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp
    public boolean pvs(final Wyp.pvs r3) {
        this.vG.NB().sUS();
        this.icD.pvs(new AnonymousClass1(this, r3));
        return true;
    }
}
