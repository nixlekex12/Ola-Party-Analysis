package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UC implements MD {
    public static byte[] A02;
    public static String[] A03;
    public final C5V A00;
    public final C3780Yn A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 59);
        String[] r2 = A03;
        String r1 = r2[1];
        String r8 = r2[2];
        if (r1.charAt(10) != r8.charAt(10)) goto L8;
        A03[0] = "eCFHYnXZJROSM8T";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{106, 109, 119, 124, 113, 117, 124, 98, 115, 115, 124, 108, 113, 106, 102, 109, 119, 98, 119, 106, 108, 109, 124, 104, 102, 122, 73, 78, 72, 69, 91, 94, 69, 83, 94, 69, 81, 95, 67, 104, 100, 102, 37, 109, 106, 104, 110, 105, 100, 100, 96, 37, 106, 111, 120, 37, 98, 101, 127, 110, 121, 101, 106, 103, 37, 98, 123, 104, 37, 74, 126, 111, 98, 110, 101, 104, 110, 69, 110, 127, 124, 100, 121, 96, 78, 115, 123, 100, 121, 127, 110, 111, 74, 104, 127, 98, 125, 98, 127, 114};
    }

    static {
        A03 = new String[]{"aBntnUcGkPsHn32", "P4RcL0jDchydoovBiSoLIuxgLfrPrb6w", "mkuNE8OtHtyShCJf5aoxKrL8UBpqEuyM", "UhCp0DvERhIRIFEAVdlvvAHyWhzVDXme", "Bn", "", "xG", ""};
        A01();
    }

    public UC(C3780Yn r1, C5V r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    private final void A02() {
        Object r3 = this.A01.A0G();
        if ((r3 instanceof C2F) == false) goto L13;
        C2F r4 = (C2F) r3;
        if (A03[3].charAt(1) != 'h') goto L7;
        String[] r2 = A03;
        r2[1] = "Y2WnI7kTNoyl8yrnl5OB1Dl5fHFssRe6";
        r2[2] = "w1APvk8HFOytJ5hAXEfuvXVYTJSuGWRL";
        com.facebook.ads.Ad r0 = r4.A00();
        if (r0 == null) goto L13;
        if (r4.A01() == null) goto L13;
        r4.A01().onError(r0, AdError.AD_PRESENTATION_ERROR);
        goto L13
    L7:
        throw new RuntimeException();
    L13:
        this.A00.A0J().finish();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r5, Bundle r6, C5V r7) {
        ComponentName component = new ComponentName(AbstractC3371Ik.A04(AbstractC3371Ik.A01.get()), A00(39, 61, 48));
        Intent r3 = new Intent();
        r3.setComponent(component);
        String r1 = A00(26, 13, 33);
        r3.putExtra(r1, r5.getStringExtra(r1));
        String r2 = A00(0, 26, 24);
        r3.putExtra(r2, r5.getIntExtra(r2, -1));
        this.A01.A0E().AF1();     // Catch: C3416Kh -> L4
        C3418Kj.A08(r7.A0J(), r3);     // Catch: C3416Kh -> L4
        return;
    L4:
        A02();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final String getCurrentClientToken() {
        return A00(0, 0, 108);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r6, int r7, Intent r8) {
        this.A01.A0E().AEe();
        if (r7 == (-1)) goto L10;
        C3780Yn r3 = this.A01;
        String[] r2 = A03;
        String r1 = r2[1];
        String r4 = r2[2];
        if (r1.charAt(10) != r4.charAt(10)) goto L7;
        String[] r5 = A03;
        r5[6] = "Lp";
        r5[4] = "Ys";
        r3.A0E().AEd(r7);
        A02();
        return false;
    L7:
        throw new RuntimeException();
    L10:
        this.A00.A0J().finish();
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
    }
}
