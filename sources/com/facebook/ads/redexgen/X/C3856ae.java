package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3856ae implements AnonymousClass18 {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ FG A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{81, 3, 5, 95, 81, 7, 7, 84, 112, 71, 85, 67, 80, 70, 71, 70, 2, 116, 75, 70, 71, 77, 2, 75, 79, 82, 80, 71, 81, 81, 75, 77, 76, 2, 68, 75, 80, 71, 70, 70, 71, 123, 76, 94, 72, 91, 77, 76, 77, 127, 64, 77, 76, 70, 104, 77, 101, 70, 78, 78, 64, 71, 78, 96, 68, 89, 91, 76, 90, 90, 64, 70, 71};
    }

    static {
        A03 = new String[]{"gOGPE1XGqnroAJihU7XGAfTAdWa21jWC", "Kcs30m2Uc1eFMAQARd2pOhOOSRswugkg", "xkwB", "vFLx4ryI8nKhSFQKGVnAMH5qObxMihWN", "NnwKyO2XMzRH0BXfVduboZ9DAJ5a5svW", "U3uRLxNZuwH", "U9y6Wp3Jad2LD1", "sOAhAPVwmiqriGnbgM61Uai8lTIQh97W"};
        A01();
    }

    public C3856ae(FG r1, Runnable r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void ACv(AbstractC3887b9 r2) {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void ACw(AbstractC3887b9 r2) {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void ACx(AbstractC3887b9 r2) {
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void ACy(AbstractC3887b9 r3) {
        this.A00.A0F().removeCallbacks(this.A01);
        this.A00.A01 = r3;
        FG.A03(this.A00);
        this.A00.A06.A0F(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void ACz(AbstractC3887b9 r6) {
        String r4 = A00(8, 31, 67);
        String r3 = A00(0, 8, 7);
        AbstractC3399Jp.A05(A00(39, 34, 72), r4, r3);
        this.A00.A06.A0D();
        this.A00.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void AD0(AbstractC3887b9 r2) {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void AD1(AbstractC3887b9 r5, AdError r6) {
        this.A00.A0F().removeCallbacks(this.A01);
        this.A00.A0B.A0E().A4t(r6.getErrorCode(), r6.getErrorMessage());
        if (AdError.AD_PRESENTATION_ERROR.equals(r6) == true) goto L5;
    L9:
        AdError r3 = AdError.NO_FILL;
        if (A03[2].length() != 4) goto L12;
        A03[2] = "s57s";
        if (r3.equals(r6) == false) goto L16;
        this.A00.A06.A0G(C3386Jb.A00(AdErrorType.NO_FILL));
    L7:
        this.A00.A0N(r5);
        return;
    L16:
        this.A00.A06.A0G(C3386Jb.A00(AdErrorType.INTERNAL_ERROR));
        goto L7
    L12:
        throw new RuntimeException();
    L5:
        if (C3369Ih.A1V(this.A00.A0B) == false) goto L9;
        this.A00.A06.A0G(C3386Jb.A00(AdErrorType.AD_PRESENTATION_ERROR));
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void onRewardedVideoActivityDestroyed() {
        this.A00.A06.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass18
    public final void onRewardedVideoClosed() {
        this.A00.A06.A0A();
    }
}
