package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3674Uh implements LU {
    public final Collection<String> A00;

    public C3674Uh() {
        this.A00 = new ArrayList();
    }

    public /* synthetic */ C3674Uh(LS r1) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void AE8(String r2) {
        this.A00.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void flush() {
    }

    public final String toString() {
        StringBuilder r2 = new StringBuilder();
        Iterator<String> r1 = this.A00.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r2.append(r1.next());
        r2.append('\n');
        goto L4
    L7:
        return r2.toString();
    }
}
