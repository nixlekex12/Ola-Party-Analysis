package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3717Vz implements InterfaceC3330Gt {
    public final Context A00;
    public final InterfaceC3330Gt A01;
    public final HG<? super InterfaceC3331Gu> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C3717Vz(Context r2, HG<? super InterfaceC3331Gu> r3, InterfaceC3330Gt r4) {
        this.A00 = r2.getApplicationContext();
        this.A02 = r3;
        this.A01 = r4;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C3717Vz(Context r2, String r3, HG<? super InterfaceC3331Gu> r4) {
        this(r2, r4, new AnonymousClass41(r3, r4));
    }

    private final W0 A00() {
        return new W0(this.A00, this.A02, this.A01.A4X());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3330Gt
    public final /* bridge */ /* synthetic */ InterfaceC3331Gu A4X() {
        return A00();
    }
}
