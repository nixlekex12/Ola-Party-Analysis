package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3867ap implements InterfaceC29520x {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ FR A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 74);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{82, 83, 82, 86, 5, 87, 81, 87, 1, 34, 45, 45, 38, 49, 99, 42, 46, 51, 49, 38, 48, 48, 42, 44, 45, 99, 37, 42, 49, 38, 39, 117, 116, 88, 123, 116, 116, 127, 104, 86, 117, 125, 125, 115, 116, 125, 83, 119, 106, 104, 127, 105, 105, 115, 117, 116};
    }

    static {
        A03 = new String[]{"iuD1Am5czCa4MMye", "gcECFoZ4kMj", "VbEWHR41ipzNZTdsnzBLSm9KpWNSPO68", "8haroAYsv73J79CcHBMVGUJPSuWBoF", "Cgc02UupeaYRNlOZ7cqHYIvfW0w", "E3EPi8nJQVjxwkGkPUQcK1wsbQ6s5nfw", "JigEA1pPhZ8", "b8nvHckQqbA7NUL6IeY5KDsLLhUs"};
        A01();
    }

    public C3867ap(FR r1, Runnable r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29520x
    public final void AAx(C3901bN r2) {
        FR.A02(this.A00).A0P().A3u();
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29520x
    public final void AAy(C3901bN r3, View r4) {
        InterfaceC3920bg r1 = FR.A02(this.A00).A0P();
        if (r3 != this.A00.A00) goto L8;
        boolean r0 = true;
    L5:
        r1.A3t(r0);
        if (r3 == this.A00.A00) goto L9;
        return;
    L9:
        this.A00.A0F().removeCallbacks(this.A01);
        InterfaceC29440p r2 = this.A00.A01;
        this.A00.A01 = r3;
        FR.A00(this.A00, r4);
        if (this.A00.A0C == true) goto L13;
        this.A00.A06.A0F(r3);
        return;
    L13:
        this.A00.A06.A0E(r4);
        this.A00.A0N(r2);
        return;
    L8:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29520x
    public final void AAz(C3901bN r6) {
        String r4 = A00(8, 23, 9);
        String r3 = A00(0, 8, 43);
        AbstractC3399Jp.A05(A00(31, 25, 80), r4, r3);
        FR.A02(this.A00).A0P().A3w();
        this.A00.A06.A0D();
        this.A00.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29520x
    public final void ABw(C3901bN r4, C3386Jb r5) {
        InterfaceC3920bg r2 = FR.A02(this.A00).A0P();
        if (r4 != this.A00.A00) goto L8;
        boolean r1 = true;
    L5:
        r2.A3v(r1, r5.A03().getErrorCode());
        if (r4 == this.A00.A00) goto L9;
        return;
    L9:
        this.A00.A0F().removeCallbacks(this.A01);
        this.A00.A0N(r4);
        if (A03[4].length() != 27) goto L12;
        A03[7] = "OPrDohYizjlmSYZvDBsQA2UDfw3b";
        this.A00.ABR(r5);
        return;
    L12:
        throw new RuntimeException();
    L8:
        r1 = false;
        goto L5
    }
}
