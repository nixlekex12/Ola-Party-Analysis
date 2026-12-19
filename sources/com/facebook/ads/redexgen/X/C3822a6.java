package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3822a6<K, V> extends AbstractC30052y<K, V> {
    public final /* synthetic */ C3821a5 A00;

    public C3822a6(C3821a5 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final int A04() {
        return this.A00.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final int A05(Object r2) {
        return this.A00.A08(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final int A06(Object r2) {
        return this.A00.A07(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final Map<K, V> A07() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final Object A0B(int r3, int r4) {
        return this.A00.A02[(r3 << 1) + r4];
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final V A0C(int r2, V value) {
        return this.A00.A0C(r2, value);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final void A0E(int r2) {
        this.A00.A0A(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30052y
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
