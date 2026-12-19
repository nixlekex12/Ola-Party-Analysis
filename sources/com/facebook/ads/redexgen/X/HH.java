package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HH implements InterfaceC3968ce {
    public final List<InterfaceC3606Rr> A00;

    public HH() {
        this.A00 = new ArrayList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3968ce
    public final InterfaceC3606Rr A5q(int r2) {
        this.A00.get(r2);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC3606Rr> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3968ce
    public final int size() {
        return this.A00.size();
    }
}
