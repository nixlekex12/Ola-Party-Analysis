package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3364Ic {
    public final Handler A00;
    public final InterfaceC3365Id A01;

    public C3364Ic(Handler r2, InterfaceC3365Id r3) {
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

    public static /* synthetic */ InterfaceC3365Id A00(C3364Ic r0) {
        return r0.A01;
    }

    public final void A01(int r8, int r9, int r10, float r11) {
        if (this.A01 == null) goto L6;
        this.A00.post(new IZ(this, r8, r9, r10, r11));
        return;
    }

    public final void A02(int r3, long r4) {
        if (this.A01 == null) goto L6;
        this.A00.post(new IY(this, r3, r4));
        return;
    }

    public final void A03(Surface r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3362Ia(this, r3));
        return;
    }

    public final void A04(Format r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new IX(this, r3));
        return;
    }

    public final void A05(BC r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new RunnableC3363Ib(this, r3));
        return;
    }

    public final void A06(BC r3) {
        if (this.A01 == null) goto L6;
        this.A00.post(new IV(this, r3));
        return;
    }

    public final void A07(String r9, long r10, long r12) {
        if (this.A01 == null) goto L6;
        this.A00.post(new IW(this, r9, r10, r12));
        return;
    }
}
