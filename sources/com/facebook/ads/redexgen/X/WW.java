package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class WW implements InterfaceC3278Eq {
    public static String[] A05;
    public Y6 A00;
    public AH A01;
    public Object A02;
    public final F1 A03;
    public final ArrayList<InterfaceC3277Ep> A04;

    public abstract void A02();

    public abstract void A03(Y6 r1, boolean r2);

    static {
        A05 = new String[]{"2", "A1R5XmGNdue", "Xf2fF", "2MZr802CwBgh98iwI2LX9r8AFH0stAP", "PWtCslqWMOhLlWMecFeGOSMcL", "Nab9jbcw8W2RSLeSFi8qaY40Uhnm56i", "UlYKNWRAV2IAyBS", "QHLbHyQnMMy3J3Z"};
    }

    public WW() {
        this.A04 = new ArrayList(1);
        this.A03 = new F1();
    }

    public final F1 A00(C3276Eo r5) {
        return this.A03.A02(0, r5, 0);
    }

    public final void A01(AH r3, Object r4) {
        this.A01 = r3;
        this.A02 = r4;
        Iterator<InterfaceC3277Ep> r1 = this.A04.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().ADA(this, r3, r4);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void A3O(Handler r2, F4 r3) {
        this.A03.A07(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void AE7(Y6 r3, boolean r4, InterfaceC3277Ep r5) {
        Y6 r0 = this.A00;
        if (r0 == null) goto L5;
        if (r0 == r3) goto L5;
        boolean r1 = false;
    L6:
        AbstractC3336Ha.A03(r1);
        this.A04.add(r5);
        if (this.A00 != null) goto L10;
        this.A00 = r3;
        A03(r3, r4);
        return;
    L10:
        AH r2 = this.A01;
        if (r2 == null) goto L14;
        r5.ADA(this, r2, this.A02);
        return;
    L14:
        return;
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void AEb(InterfaceC3277Ep r5) {
        this.A04.remove(r5);
        if (this.A04.isEmpty() == false) goto L10;
        this.A00 = null;
        this.A01 = null;
        if (A05[2].length() == 23) goto L9;
        A05[2] = "TEgrTEJPhaeJK53iaQZF";
        this.A02 = null;
        A02();
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void AF7(F4 r2) {
        this.A03.A0D(r2);
    }
}
