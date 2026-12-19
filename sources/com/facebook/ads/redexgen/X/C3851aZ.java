package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3851aZ implements C8Z {
    public C3851aZ() {
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final String A6E() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final String A6S() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final C31187t A6k(C31087f r2) {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final String A7Q() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final String A87() {
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) goto L5;
        return null;
    L5:
        return AdSettings.getTestAdType().getAdTypeString();
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final boolean A99() {
        return AdSettings.isMixedAudience();
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final boolean A9E() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final Boolean A9J() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final boolean isTestMode(Context r2) {
        return AdSettings.isTestMode(r2);
    }
}
