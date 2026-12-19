package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3387Jc extends Exception {
    public final AdErrorType A00;
    public final String A01;

    public C3387Jc(AdErrorType r2, String r3) {
        this(r2, r3, null);
    }

    public C3387Jc(AdErrorType r1, String r2, Throwable r3) {
        super(r2, r3);
        this.A00 = r1;
        this.A01 = r2;
    }

    public final AdErrorType A00() {
        return this.A00;
    }

    public final String A01() {
        return this.A01;
    }
}
