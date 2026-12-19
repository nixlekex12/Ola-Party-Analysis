package com.bytedance.sdk.component.yiw.vG;

import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements com.bytedance.sdk.component.icD.pvs.so {
    private int pvs;

    public yiw() {
    }

    @Override // com.bytedance.sdk.component.icD.pvs.so
    public bNS pvs(com.bytedance.sdk.component.icD.pvs.so.pvs r8) throws IOException {
        Ju r0 = r8.pvs();
        if (so.pvs().pvs(this.pvs).icD() == null) goto L5;
        so.pvs().pvs(this.pvs).icD().NB();
    L5:
        String r1 = r0.icD().toString();
        String r2 = so.pvs().pvs(this.pvs).pvs(r1);
        if (r1.equals(r2) == true) goto L8;
        r0 = r0.Mxy().icD(r2).icD();
    L8:
        IOException r3 = null;
        bNS r4 = r8.pvs(r0);     // Catch: Exception -> L16
    L14:
        Exception e = e;
    L18:
        IOException r5 = new IOException(e.getMessage());
        so.pvs().pvs(this.pvs).pvs(r0, e);
        r3 = r5;
    L19:
        so.pvs().pvs(this.pvs).pvs(r0, r4);
        if (r3 != null) goto L25;
        if (r4 == null) goto L23;
        return r4;
    L23:
        return r8.pvs(r0);
    L25:
        throw r3;
    L11:
        if (r4.vG() != (-1)) goto L19;
        so.pvs().pvs(this.pvs).pvs(r0, new IOException());     // Catch: Exception -> L14
    L16:
        e = move-exception;
        r4 = null;
        e = e;
        goto L18
    }

    public void pvs(int r1) {
        this.pvs = r1;
    }
}
