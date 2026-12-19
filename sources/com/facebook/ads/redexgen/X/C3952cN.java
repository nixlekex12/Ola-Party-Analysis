package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3952cN {
    public final Map<String, C3964ca> A00;
    public final Set<C3964ca> A01;

    public C3952cN() {
        this.A00 = new HashMap();
        this.A01 = new HashSet();
    }

    public /* synthetic */ C3952cN(C3953cO r1) {
        this();
    }

    private Collection<C3964ca> A00() {
        return this.A01;
    }

    private Collection<C3964ca> A01() {
        return this.A00.values();
    }

    public static /* synthetic */ Collection A02(C3952cN r0) {
        return r0.A01();
    }

    public static /* synthetic */ Collection A03(C3952cN r0) {
        return r0.A00();
    }

    private void A04() {
        this.A00.clear();
        Iterator<C3964ca> r3 = this.A01.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        C3964ca r2 = r3.next();
        this.A00.put(r2.A04, r2);
        goto L4
    L6:
        this.A01.clear();
    }

    public static /* synthetic */ void A05(C3952cN r0) {
        r0.A04();
    }

    private boolean A06(C3964ca r3) {
        if (this.A01.add(r3) == false) goto L6;
        this.A00.remove(r3.A04);
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean A07(C3952cN r0, C3964ca r1) {
        return r0.A06(r1);
    }
}
