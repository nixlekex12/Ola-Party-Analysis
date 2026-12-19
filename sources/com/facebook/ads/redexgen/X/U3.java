package com.facebook.ads.redexgen.X;

import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U3 implements NT {
    public final /* synthetic */ NJ A00;

    public U3(NJ r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.NT
    public final void AAv(boolean r3) {
        if (NJ.A0B(this.A00) == true) goto L5;
        return;
    L5:
        if (NJ.A02(this.A00) == null) goto L13;
        NJ.A02(this.A00).setEnabled(r3);
        ImageView r1 = NJ.A02(this.A00);
        if (r3 == false) goto L11;
        float r0 = 1.0f;
    L9:
        r1.setAlpha(r0);
        return;
    L11:
        r0 = 0.3f;
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.NT
    public final void ABZ(boolean r3) {
        if (NJ.A0B(this.A00) == true) goto L5;
        return;
    L5:
        if (NJ.A03(this.A00) == null) goto L13;
        NJ.A03(this.A00).setEnabled(r3);
        ImageView r1 = NJ.A03(this.A00);
        if (r3 == false) goto L11;
        float r0 = 1.0f;
    L9:
        r1.setAlpha(r0);
        return;
    L11:
        r0 = 0.3f;
        goto L9
    }
}
