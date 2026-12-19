package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C29671m extends C29822b {
    public C29671m() {
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final C30173k A08(View r3, C30173k r4) {
        WindowInsets result = (WindowInsets) C30173k.A01(r4);
        WindowInsets unwrapped = r3.dispatchApplyWindowInsets(result);
        if (unwrapped == result) goto L6;
        result = new WindowInsets(unwrapped);
    L6:
        return C30173k.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final C30173k A09(View r3, C30173k r4) {
        WindowInsets result = (WindowInsets) C30173k.A01(r4);
        WindowInsets unwrapped = r3.onApplyWindowInsets(result);
        if (unwrapped == result) goto L6;
        result = new WindowInsets(unwrapped);
    L6:
        return C30173k.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0B(View r1) {
        r1.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0F(View r2, final C3D r3) {
        if (r3 != null) goto L5;
        r2.setOnApplyWindowInsetsListener(null);
        return;
    L5:
        r2.setOnApplyWindowInsetsListener(new C3R(this, r3));
    }
}
