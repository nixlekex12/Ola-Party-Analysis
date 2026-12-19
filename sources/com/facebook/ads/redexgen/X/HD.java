package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HD implements InterfaceC3960cV {
    public final /* synthetic */ C3959cU A00;

    public HD(C3959cU r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3960cV
    public final void AD2() {
        LinkedHashMap r3 = C3959cU.A02(this.A00);
        monitor-enter(r3);
        ArrayList r0 = new ArrayList(C3959cU.A02(this.A00).size());     // Catch: Throwable -> L20
        Iterator<Runnable> it2 = C3959cU.A02(this.A00).values().iterator();     // Catch: Throwable -> L20
    L6:
        if (it2.hasNext() == false) goto L10;
        Runnable r1 = it2.next();     // Catch: Throwable -> L20
        if (r1 == null) goto L6;
        r0.add(r1);     // Catch: Throwable -> L20
        goto L6
    L10:
        C3959cU.A02(this.A00).clear();     // Catch: Throwable -> L20
        monitor-exit(r3);     // Catch: Throwable -> L20
        Iterator r2 = r0.iterator();
    L14:
        if (r2.hasNext() == false) goto L17;
        ((Runnable) r2.next()).run();
        goto L14
    L17:
        if (C3959cU.A00(this.A00) == null) goto L31;
        C3959cU.A00(this.A00).AD2();
        return;
    L31:
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
