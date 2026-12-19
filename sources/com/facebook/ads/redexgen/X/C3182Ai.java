package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3182Ai {
    public final Handler A00;
    public final InterfaceC3183Aj A01;

    public C3182Ai(Handler r2, InterfaceC3183Aj r3) {
        if (r3 == null) goto L7;
        Handler r0 = (Handler) AbstractC3336Ha.A01(r2);
    L5:
        this.A00 = r0;
        this.A01 = r3;
        return;
    L7:
        r0 = null;
        goto L5
    }

    public static /* synthetic */ InterfaceC3183Aj A00(C3182Ai r0) {
        return r0.A01;
    }

    public final void A01(int r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3181Ah(this, r3));
        return;
    }

    public final void A02(int r9, long r10, long r12) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3179Af(this, r9, r10, r12));
        return;
    }

    public final void A03(Format r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3178Ae(this, r3));
        return;
    }

    public final void A04(BC r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3180Ag(this, r3));
        return;
    }

    public final void A05(BC r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3176Ac(this, r3));
        return;
    }

    public final void A06(String r9, long r10, long r12) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3177Ad(this, r9, r10, r12));
        return;
    }
}
