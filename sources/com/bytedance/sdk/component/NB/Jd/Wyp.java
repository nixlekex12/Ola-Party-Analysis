package com.bytedance.sdk.component.NB.Jd;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.NB.cR;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Wyp extends pvs {
    public Wyp() {
    }

    private Bitmap icD(com.bytedance.sdk.component.NB.vG.vG r4) {
        Collection<cR> r0 = r4.zM().pvs();
        Bitmap r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator<cR> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L10;
        r1 = r2.next().pvs(r4.NB());
        if (r1 == null) goto L7;
    L10:
        return r1;
    }

    private Bitmap vG(com.bytedance.sdk.component.NB.vG.vG r3) {
        return r3.zM().pvs(r3.uc()).pvs(r3.NB());
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r5) {
        int r0 = r5.kj();
        if (r0 == 2) goto L9;
        if (r0 == 1) goto L9;
        Bitmap r1 = null;
    L15:
        if (r1 != null) goto L18;
        r5.pvs(new kj());
        return;
    L18:
        r5.pvs(new Ju(r1, null, false));
        return;
    L9:
        if (r5.rCZ() == false) goto L11;
    L14:
        r1 = icD(r5);
        goto L15
    L11:
        if (r5.uc().sUS() == true) goto L14;
        r1 = vG(r5);
        goto L15
    }
}
