package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3829aD implements C2X {
    public final SharedPreferences.Editor A00;

    public C3829aD(SharedPreferences.Editor r1) {
        this.A00 = r1;
    }

    public /* synthetic */ C3829aD(SharedPreferences.Editor r1, C2Z r2) {
        this(r1);
    }

    public final C3829aD A00(String r2, long r3) {
        this.A00.putLong(r2, r3);
        return this;
    }

    public final C3829aD A01(String r2, String r3) {
        this.A00.putString(r2, r3);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}
