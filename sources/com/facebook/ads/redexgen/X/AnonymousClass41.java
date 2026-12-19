package com.facebook.ads.redexgen.X;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.41, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass41 extends AbstractC3211Bl {
    public final int A00;
    public final int A01;
    public final HG<? super InterfaceC3331Gu> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public AnonymousClass41(String r7, HG<? super InterfaceC3331Gu> r8) {
        this(r7, r8, JosStatusCodes.RTN_CODE_COMMON_ERROR, JosStatusCodes.RTN_CODE_COMMON_ERROR, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public AnonymousClass41(String r1, HG<? super InterfaceC3331Gu> r2, int r3, int r4, boolean r5) {
        this.A03 = r1;
        this.A02 = r2;
        this.A00 = r3;
        this.A01 = r4;
        this.A04 = r5;
    }

    private final C3212Bm A00(H5 r9) {
        return new C3212Bm(this.A03, null, this.A02, this.A00, this.A01, this.A04, r9);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3211Bl
    public final /* bridge */ /* synthetic */ InterfaceC3709Vr A01(H5 r2) {
        return A00(r2);
    }
}
