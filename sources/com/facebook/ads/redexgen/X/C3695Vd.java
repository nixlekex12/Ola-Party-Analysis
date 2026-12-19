package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3695Vd implements InterfaceC3339Hd {
    public C3695Vd() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3339Hd
    public final C3694Vc A4c(Looper r3, Handler.Callback r4) {
        return new C3694Vc(new Handler(r3, r4));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3339Hd
    public final long A5T() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3339Hd
    public final long AGs() {
        return SystemClock.uptimeMillis();
    }
}
