package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Log;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3290Fc extends AbstractC3662Tv {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ C3901bN A00;
    public final /* synthetic */ C3891bD A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 74);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-113, -68, -68, -71, -68, 106, -81, -62, -81, -83, -65, -66, -77, -72, -79, 106, -85, -83, -66, -77, -71, -72, -1, -3, 8, 8, 1, 14, -16, 21, 12, 1, -25, -29, -30, -27, 17, 20, 23, 31, 16, 29, 16, 15, 10, 14, 23, 20, 14, 22, 10, 15, 16, 23, 12, 36, 10, 24, 30, 15, 25, 5, 9, 24, 11, 7, 26, 15, 28, 11, 5, 7, 25, 5, 9, 26, 7, 5, 28, -40, -60, -67, -72, -64, -60, -76, -104, -77};
    }

    static {
        A03 = new String[]{"RkD1OJxt7Cm", "85G", "rOg3VWXB3SEY3xQpEJ0sm9sa", "k8A4i4hEDbRwTbJ7ZqirbVmRMdyhqYao", "w8o7PtZgo3USKQqv4zP9Jz4sqmraE2my", "KkDuTncCOt8", "W5AvxWS2W", "p0drNpcb1k1QxXuNf36gE6"};
        A01();
    }

    public C3290Fc(C3901bN r1, C3891bD r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3486Nb
    public final void AAn() {
        C3901bN.A0I(this.A00, true);
        if (C3901bN.A0H(this.A00) == false) goto L6;
        C3901bN.A0D(this.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3662Tv, com.facebook.ads.redexgen.X.InterfaceC3486Nb
    public final void AB4(String r11, Map<String, String> r12) {
        C3901bN.A03(this.A00).A0P().A3j();
        Uri r7 = AbstractC3431Ky.A00(r11);
        String r3 = AdPlacementType.BANNER.name();
        r12.put(A00(22, 10, 82), r3);
        String r4 = C3901bN.A09(this.A00);
        r12.put(A00(80, 8, 5), r4);
        if (C3901bN.A02(this.A00) == null) goto L5;
        String r5 = String.valueOf(C3901bN.A02(this.A00).A0l());
        r12.put(A00(59, 21, 92), r5);
        String r6 = String.valueOf(C3901bN.A02(this.A00).A0H());
        r12.put(A00(36, 23, 97), r6);
    L5:
        EQ r8 = C3901bN.A03(this.A00);
        J2 r9 = C3901bN.A04(this.A00);
        String r10 = this.A01.A6T();
        if (C3901bN.A02(this.A00) != null) goto L11;
        C1U r13 = null;
    L8:
        AbstractC29370h r14 = C29380i.A00(r8, r9, r10, r7, r12, r13);
        EnumC29360g r15 = EnumC29360g.A08;
        if (r14 != null) goto L43;
    L15:
        boolean r16 = r14 instanceof C3292Fe;
        String[] r2 = A03;
        String r1 = r2[0];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L18;
        String[] r17 = A03;
        r17[1] = "yKt";
        r17[2] = "O3cmN93hsB9jwoMarcV7SE5e";
        if (r16 == true) goto L24;
        if ((r14 instanceof C3294Fg) == true) goto L24;
    L42:
        boolean r18 = false;
    L27:
        if (A00(32, 4, 55).equals(r7.getScheme()) == true) goto L29;
        return;
    L29:
        if (C29380i.A04(r7.getAuthority()) == false) goto L46;
        C3901bN r19 = this.A00;
        String[] r20 = A03;
        String r21 = r20[1];
        String r22 = r20[2];
        if (r21.length() == r22.length()) goto L39;
        String[] r23 = A03;
        r23[3] = "M83eNTNa8vARqiZhiytfGHWaWQaZAWG6";
        r23[4] = "l8FjrIknJvxUrl7LWCsoLe7lR5i3NNwU";
        if (C3901bN.A00(r19) == null) goto L47;
    L34:
        if (r18 == false) goto L36;
        return;
    L36:
        if (r15 == EnumC29360g.A05) goto L49;
        C3901bN.A00(this.A00).AAx(this.A00);
        return;
    L49:
        return;
    L47:
        return;
    L39:
        String[] r24 = A03;
        r24[0] = "riyOH90vrbS";
        r24[5] = "IRnMxNmFGTn";
        if (C3901bN.A00(r19) != null) goto L34;
        return;
    L46:
        return;
    L24:
        if (AbstractC3447Lo.A0e(C3901bN.A03(this.A00), r15, r12) == false) goto L42;
        r18 = true;
        goto L27
    L18:
        throw new RuntimeException();
    L43:
        C3901bN.A03(this.A00).A0P().A3g();     // Catch: Exception -> L13
        r15 = r14.A0C();     // Catch: Exception -> L13
    L13:
        e = move-exception;
        Log.e(C3901bN.A07(), A00(0, 22, 0), e);
        goto L15
    L11:
        r13 = C3901bN.A02(this.A00).A0y();
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3486Nb
    public final void ABj() {
        InterfaceC3920bg r1 = C3901bN.A03(this.A00).A0P();
        if (C3901bN.A01(this.A00) == null) goto L9;
        boolean r0 = true;
    L5:
        r1.A3k(r0);
        if (C3901bN.A01(this.A00) == null) goto L10;
        C3901bN.A01(this.A00).A02();
        return;
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3662Tv, com.facebook.ads.redexgen.X.InterfaceC3486Nb
    public final void ACU() {
        C3901bN.A03(this.A00).A0P().A3m();
        C3901bN.A01(this.A00).A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3486Nb
    public final void ADj() {
    }
}
