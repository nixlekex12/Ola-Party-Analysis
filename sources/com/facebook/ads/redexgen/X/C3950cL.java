package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3950cL {
    public final InterfaceC3954cP A00;
    public final String A01;
    public final Collection<C3964ca> A02;
    public final Collection<C3964ca> A03;
    public final List<Rect> A04;

    public C3950cL(String r2, InterfaceC3954cP r3, List<Rect> rects, Collection<C3964ca> r5, Collection<C3964ca> r6) {
        this.A01 = r2;
        this.A00 = r3;
        this.A04 = new ArrayList(rects);
        this.A02 = r5;
        this.A03 = r6;
    }
}
