package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3694Vc implements InterfaceC3349Hn {
    public final Handler A00;

    public C3694Vc(Handler r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final Looper A7L() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final Message AAZ(int r2, int r3, int r4) {
        return this.A00.obtainMessage(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final Message AAa(int r2, int r3, int r4, Object r5) {
        return this.A00.obtainMessage(r2, r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final Message AAb(int r2, Object r3) {
        return this.A00.obtainMessage(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final void AF8(int r2) {
        this.A00.removeMessages(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final boolean AFn(int r2) {
        return this.A00.sendEmptyMessage(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3349Hn
    public final boolean AFo(int r2, long r3) {
        return this.A00.sendEmptyMessageAtTime(r2, r3);
    }
}
