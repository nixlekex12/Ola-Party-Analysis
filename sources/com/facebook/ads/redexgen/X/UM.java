package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UM implements L8 {
    public static String[] A02;
    public final /* synthetic */ int A00;
    public final /* synthetic */ UL A01;

    static {
        A02 = new String[]{"loUGRX1wFwfO8pi8DgxPrGsPJe85sO42", "t9Fx4", "3oarn8HbUVUj6u6EULIVhfy23k9jn", "", "MOoTM", "MayuUyWiOMYLrKJeDUJbe9Zh46", "X9niQtR04keYRbnSLMpJZHmvyyUcrdIf", "5gFPyDfRsmHweMwy7A1yA2IFiPZ"};
    }

    public UM(UL r1, int r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        UL.A0R(this.A01, false);
        this.A01.A0S();
        this.A01.A0E.setToolbarActionMode(this.A01.getCloseButtonStyle());
        if (this.A01.A07 == false) goto L12;
        Q7 r3 = this.A01.A06;
        if (A02[2].length() == 15) goto L11;
        String[] r2 = A02;
        r2[7] = "KtnVXPQG8pyake3V1oVxr2XzOzf";
        r2[3] = "";
        if (r3 == null) goto L13;
        this.A01.A06.A05();
        UL.A0K(this.A01).A43(new U8().A5s());
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r4) {
        this.A01.A0E.setProgress(100.0f * (1.0f - (r4 / this.A00)));
    }
}
