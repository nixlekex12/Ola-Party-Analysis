package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends qh {
    public pvs Mxy;
    public NB so;

    public Jd(qh.pvs r2) {
        super(r2);
        NB r3 = new NB();
        this.so = r3;
        this.Mxy = new pvs(r3.icD());
    }

    @Override // com.bytedance.sdk.component.icD.pvs.qh
    public com.bytedance.sdk.component.icD.pvs.Jd pvs() {
        return this.so;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.qh
    public com.bytedance.sdk.component.icD.pvs.icD pvs(Ju r3) {
        r3.pvs(this);
        if (r3.icD() != null) goto L5;
        return null;
    L5:
        if (r3.icD().pvs() != null) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r3.icD().pvs().toString()) == false) goto L10;
        return null;
    L10:
        if (pvs.pvs != null) goto L12;
    L18:
        icD r0 = new icD(r3, this.so);
        List<com.bytedance.sdk.component.icD.pvs.icD> r4 = this.so.vG();
    L19:
        r4.add(r0);
        return r0;
    L12:
        if (pvs.pvs.icD() == false) goto L18;
        if (this.Mxy.NB() == false) goto L18;
        if ("setting".equals(r3.sUS()) == true) goto L18;
        r0 = new icD(r3, this.Mxy);
        r4 = this.Mxy.vG();
        goto L19
    }
}
