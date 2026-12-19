package com.facebook.ads.redexgen.X;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.as, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3870as implements C6U {
    public final C29571c A00;
    public final InterfaceC29711q A01;
    public final C30856c A02;
    public final C3780Yn A03;
    public final boolean A04;

    public C3870as(C3780Yn r1, InterfaceC29711q r2, C30856c r3, C29571c r4, boolean r5) {
        this.A03 = r1;
        this.A01 = r2;
        this.A02 = r3;
        this.A00 = r4;
        this.A04 = r5;
    }

    private final void A00() {
        WebView r4 = new WebView(this.A03);
        r4.getSettings().setCacheMode(1);
        r4.setWebViewClient(new C29721r(this.A00, this.A01, this.A04));
        r4.loadUrl(this.A00.A0E());
    }

    private void A01(boolean r3) {
        if (this.A00.A09() != EnumC29581d.A05) goto L6;
        A00();
        return;
    L6:
        String r1 = this.A00.A0E();
        if (r3 == false) goto L9;
        C30856c r2 = this.A02;
        String markupUrlResult = this.A00.A0E();
        r1 = r2.A0R(markupUrlResult);
    L9:
        this.A00.A0H(r1);
        this.A01.ACa();
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        if (this.A04 == false) goto L6;
        this.A01.ACZ(AdError.CACHE_ERROR);
        return;
    L6:
        A01(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        A01(true);
    }
}
