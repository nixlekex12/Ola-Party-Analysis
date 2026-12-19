package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3958cT {
    public final Map<InterfaceC3945cG, C3964ca> A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized C3964ca A00(InterfaceC3945cG r2) {
        monitor-enter(this);
        C3964ca r0 = this.A00.get(r2);     // Catch: Throwable -> L10
        if (r0 != null) goto L8;
        C3964ca r1 = C3964ca.A08;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L8:
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public C3958cT() {
        this.A00 = new WeakHashMap();
    }

    public final synchronized void A01(InterfaceC3945cG r2) {
        monitor-enter(this);
        this.A00.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A02(InterfaceC3945cG r2, C3964ca r3) {
        monitor-enter(this);
        this.A00.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A03(Collection<InterfaceC3945cG> r3) {
        monitor-enter(this);
        Iterator<InterfaceC3945cG> r1 = this.A00.keySet().iterator();     // Catch: Throwable -> L9
    L5:
        if (r1.hasNext() == false) goto L7;
        r3.add(r1.next());     // Catch: Throwable -> L9
        goto L5
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
