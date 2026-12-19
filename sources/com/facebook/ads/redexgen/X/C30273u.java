package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30273u {
    public static final InterfaceC30263t A01 = null;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT < 19) goto L7;
        A01 = new C3267Ef();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 16) goto L9;
        A01 = new C3268Eg();
        return;
    L9:
        A01 = new C3810Zs();
    }

    public C30273u() {
        this.A00 = A01.AAW(this);
    }

    public C30273u(Object r1) {
        this.A00 = r1;
    }

    public final C30253s A00(int r2) {
        return null;
    }

    public final C30253s A01(int r2) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    public final List<C30253s> A03(String r2, int r3) {
        return null;
    }

    public final boolean A04(int r2, int r3, Bundle r4) {
        return false;
    }
}
