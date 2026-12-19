package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3828aC implements C2Y {
    public final SharedPreferences A00;

    public C3828aC(SharedPreferences r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C2Y
    public final C3829aD A5S() {
        return new C3829aD(this.A00.edit(), null);
    }

    @Override // com.facebook.ads.redexgen.X.C2Y
    public final long A7K(String r3, long r4) {
        return this.A00.getLong(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.C2Y
    public final String A85(String r2, String r3) {
        return this.A00.getString(r2, r3);
    }
}
