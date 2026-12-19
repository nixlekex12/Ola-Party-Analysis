package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3855ad implements AnonymousClass21 {
    public static byte[] A05;
    public static String[] A06;
    public AdError A00;
    public AnonymousClass20 A01;
    public AnonymousClass20 A02;
    public final AbstractC3852aa A03;
    public final C3780Yn A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A06;
        if (r2[7].charAt(1) != r2[5].charAt(1)) goto L6;
        A06[0] = "d2XCtNqKB2PlkmIVLWNasBjUSsZJOiBr";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 29);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A05 = new byte[]{-73, 11, 6, -73, 118, 104, -95, -73, -67, 104, -85, -87, -74, 104, -85, -80, -87, -74, -81, -83, 104, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, 104, -115, -70, -70, -73, -70, 104, -75, -73, -84, -83, 104, -86, -63, 104, -69, -83, -68, -68, -79, -74, -81, 104, -119, -84, -101, -83, -68, -68, -79, -74, -81, -69, 118, -69, -83, -68, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, -115, -70, -70, -73, -70, -107, -73, -84, -83, 112, 113, 112, 108, 107, -97, -114, -109, -113, -104, -115, -113, 120, -113, -98, -95, -103, -100, -107, -103, -59, -62, -64, 115, -41, -14, -17, -18, -25, -96, -23, -18, -12, -27, -14, -18, -31, -20, -96, -12, -14, -31, -18, -13, -23, -12, -23, -17, -18, -82, -15, 0, -7, -67, -64, -78, -75, 121, 122, -63, -74, -67, -59, 118, 119, 15, 3, -4, 15, -69, 4, 14, -69, -4, 7, 13, 0, -4, -1, 20, -69, -25, -22, -36, -33, -28, -23, -30, -57, -69, -25, -22, -36, -33, -32, -33, -69, 10, 13, -69, -18, -29, -22, -14, -28, -23, -30, -45, -57, -64, -45, 127, -56, -46, 127, -64, -53, -47, -60, -64, -61, -40, 127, -78, -89, -82, -74, -88, -83, -90, -14, -26, -33, -14, -98, -25, -15, -98, -20, -19, -14, -98, -54, -51, -65, -62, -61, -62};
    }

    static {
        A06 = new String[]{"iEaWyjzULIZCFnp1nESlU5XZjwcvRjHd", "KbGYZiX8Pduw0KfpYwrRe1NWFWC1OMxy", "fhu9engps4P6WEn4zln6smGq5lQXex4h", "tbT6PfDqIL055", "rKa5gX4b0", "TAsNWcfBygYGmj6nueBPL3we7Mc4FYi0", "mn5595Nd0", "gAb4cPpeQcskkpTdmUE6rt9G8rZq3FNo"};
        A01();
    }

    public C3855ad(C3780Yn r2, AbstractC3852aa r3) {
        this.A01 = AnonymousClass20.A03;
        this.A02 = AnonymousClass20.A03;
        this.A04 = r2;
        this.A03 = r3;
    }

    private void A02(AnonymousClass20 r9, AnonymousClass20 r10) {
        String r7 = A00(113, 26, 99);
        StringBuilder r3 = new StringBuilder();
        String errorTitle = A00(108, 5, 54);
        StringBuilder r4 = r3.append(errorTitle).append(r9);
        String errorTitle2 = A00(0, 4, 122);
        String r6 = r4.append(errorTitle2).append(r10).toString();
        AnonymousClass89 r5 = this.A04.A07();
        int r8 = C8A.A0e;
        C8B r11 = new C8B(r7, r6);
        String errorTitle3 = A00(139, 3, 115);
        r5.A9a(errorTitle3, r8, r11);
        String errorTitle4 = r7 + ' ' + r6;
        this.A04.A0E().AHI(errorTitle4);
    }

    private void A03(String r8, String r9, boolean r10) {
        AdSettings.IntegrationErrorMode r6 = AbstractC29781x.A00(this.A04);
        String r4 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), new Object[]{r8, r9});
        String r5 = A00(139, 3, 115);
        String r3 = A00(91, 17, 13);
        if (r10 == true) goto L7;
        Log.e(r3, r4);
        this.A04.A07().A9a(r5, C8A.A0c, new C8B(r4));
        this.A04.A0E().AHH(r4);
        return;
    L7:
        switch(C29801z.A00[r6.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            default: goto L8;
        };
    L8:
        Log.e(r3, r4);
        return;
    L10:
        this.A03.A08();
        this.A03.A0B(10, AdErrorType.INCORRECT_STATE_ERROR, r4);
        this.A04.A0E().AHH(r4);
        Log.e(r3, r4);
        this.A04.A07().A9a(r5, C8A.A0c, new C8B(r4));
        goto L8
    L11:
        String errorMessage = r4 + A00(4, 87, 43);
        throw new AnonymousClass22(errorMessage);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final boolean A5d() {
        if (this.A01 == AnonymousClass20.A03) goto L7;
        if (this.A01 == AnonymousClass20.A05) goto L7;
    L15:
        boolean r4 = false;
    L9:
        if (r4 == false) goto L14;
        this.A01 = AnonymousClass20.A07;
    L11:
        if (r4 == true) goto L13;
        return true;
    L13:
        return false;
    L14:
        A03(A00(142, 6, 52), A00(154, 42, 126), false);
    L7:
        if (this.A02 == AnonymousClass20.A08) goto L15;
        r4 = true;
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final boolean A5e() {
        if (this.A01 != AnonymousClass20.A05) goto L11;
        AdError r0 = this.A00;
        if (r0 == null) goto L11;
        if (r0.getErrorCode() != 2008) goto L11;
        this.A04.A0E().AEt();
        this.A03.A0B(10, AdErrorType.AD_PRESENTATION_ERROR, null);
        return true;
    L11:
        if (this.A01 == AnonymousClass20.A06) goto L13;
    L26:
        boolean r7 = false;
    L17:
        if (r7 == false) goto L22;
        this.A01 = AnonymousClass20.A03;
        this.A02 = AnonymousClass20.A08;
    L19:
        if (r7 == true) goto L21;
        return true;
    L21:
        return false;
    L22:
        AnonymousClass20 r5 = this.A01;
        AnonymousClass20 r4 = AnonymousClass20.A06;
        String r3 = A00(148, 6, 49);
        if (r5 == r4) goto L25;
        A03(r3, A00(219, 18, 97), true);
        goto L19
    L25:
        A03(r3, A00(196, 23, 66), false);
        goto L19
    L13:
        if (this.A02 == AnonymousClass20.A08) goto L15;
    L16:
        r7 = true;
        goto L17
    L15:
        if (C3369Ih.A0e(this.A04) == false) goto L26;
        goto L16
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final AnonymousClass20 A5v() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final AnonymousClass20 A5w() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final void AFw(AnonymousClass20 r1) {
        this.A01 = r1;
        this.A02 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final void AG0(AdError r2) {
        this.A01 = AnonymousClass20.A05;
        this.A02 = AnonymousClass20.A05;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final void AG5() {
        if (this.A01 == AnonymousClass20.A07) goto L5;
        A02(this.A01, AnonymousClass20.A06);
    L5:
        this.A01 = AnonymousClass20.A06;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass21
    public final void AGF() {
        if (this.A02 == AnonymousClass20.A08) goto L5;
        A02(this.A01, AnonymousClass20.A09);
    L5:
        this.A02 = AnonymousClass20.A09;
    }
}
