package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UE implements InterfaceC3561Py {
    public static byte[] A01;
    public final /* synthetic */ UD A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 95);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{29, 27, 13, 26, 11, 4, 1, 11, 3};
    }

    public UE(UD r1) {
        this.A00 = r1;
    }

    public /* synthetic */ UE(UD r1, UK r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3561Py
    public final void ABD() {
        UD.A0T(this.A00, true, A00(0, 9, 55));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3561Py
    public final void ABj() {
        if (TextUtils.isEmpty(UD.A00(this.A00).A12()) == true) goto L5;
        UD.A03(this.A00).A9g(UD.A00(this.A00).A12(), new C3493Ni().A03(UD.A0C(this.A00).getViewabilityChecker()).A02(UD.A0C(this.A00).getTouchDataRecorder()).A05());
        C1U.A07(UD.A00(this.A00).A0y(), UD.A02(this.A00));
        C2O.A00(UD.A00(this.A00).A0N());
        UD.A02(this.A00).A0E().A2k();
    L5:
        UD.A06(this.A00).A43(UD.A08(this.A00).A7B());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3561Py
    public final void AC4() {
        UD.A06(this.A00).A43(UD.A08(this.A00).A6y());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3561Py
    public final void ADj() {
        UD.A06(this.A00).AB0(15);
    }
}
