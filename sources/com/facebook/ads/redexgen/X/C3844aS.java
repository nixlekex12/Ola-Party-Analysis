package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardedVideoAd;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3844aS extends AbstractC29450q {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3842aQ A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A02 = new String[]{"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
        A01();
    }

    public C3844aS(C3842aQ r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A06() {
        C3842aQ.A04(this.A00).onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A07() {
        C3842aQ.A04(this.A00).onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A08() {
        if (C3842aQ.A02(this.A00) != null) goto L6;
        C3842aQ.A04(this.A00).onRewardedVideoCompleted();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A09() {
        if (C3842aQ.A02(this.A00) != null) goto L6;
        C3842aQ.A04(this.A00).onRewardedVideoActivityDestroyed();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0A() {
        if (C3842aQ.A02(this.A00) != null) goto L6;
        C3842aQ.A04(this.A00).onRewardedVideoClosed();
        return;
    L6:
        C30825z r4 = (C30825z) C3842aQ.A02(this.A00).buildShowAdConfig();
        r4.A02(System.currentTimeMillis() - C3842aQ.A01(this.A00));
        C3842aQ.A02(this.A00).show(r4.build());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0C() {
        this.A00.A07.A0E().A2j();
        C3842aQ.A04(this.A00).onAdClicked(C3842aQ.A08(this.A00).A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0D() {
        C3842aQ.A04(this.A00).onLoggingImpression(C3842aQ.A08(this.A00).A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0F(InterfaceC29440p r7) {
        if (C3842aQ.A07(this.A00) != null) goto L6;
        AnonymousClass89 r5 = this.A00.A07.A07();
        int r4 = C8A.A0N;
        C8B r3 = new C8B(A00(3, 18, 43));
        r5.A9a(A00(0, 3, 70), r4, r3);
        return;
    L6:
        AbstractC3887b9 r8 = (AbstractC3887b9) r7;
        if (C3842aQ.A08(this.A00).A03 == null) goto L9;
        r8.A02(C3842aQ.A08(this.A00).A03);
    L9:
        C2F r6 = C3842aQ.A08(this.A00);
        int r9 = r8.A0G();
        String[] r2 = A02;
        String r1 = r2[4];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L12;
        String[] r10 = A02;
        r10[4] = "61YjDYRNNN";
        r10[7] = "vT3ubuaNP5";
        r6.A00 = r9;
        C3842aQ.A0E(this.A00, true);
        C3842aQ r11 = this.A00;
        C3842aQ.A06(r11, C3842aQ.A07(r11).A0G());
        if (C3842aQ.A05(this.A00) == null) goto L23;
        int r12 = 0;
        if (C3842aQ.A05(this.A00).A0j() == true) goto L18;
        r12 = ((AbstractC3883b5) C3842aQ.A05(this.A00)).A0v();
    L18:
        if (r12 <= 0) goto L23;
        C3432Kz r13 = new C3432Kz();
        if (r13.A09(this.A00.A07, C3842aQ.A08(this.A00).A06, r12) == false) goto L27;
        r13.A08(this.A00.A07, true);
        C3842aQ r14 = this.A00;
        C3842aQ.A03(r14, r13.A07(r14.A07, C3842aQ.A08(this.A00).A0D, C3842aQ.A08(this.A00).A06));
        goto L23
    L27:
        C3842aQ r15 = this.A00;
        String[] r16 = A02;
        String r17 = r16[4];
        String r18 = r16[7];
        if (r17.length() == r18.length()) goto L30;
        String[] r19 = A02;
        r19[4] = "df15N9yr5s";
        r19[7] = "rrfEFjVt4q";
        r13.A08(r15.A07, false);
        goto L23
    L30:
        String[] r20 = A02;
        r20[1] = "7AaEv1vCH3bw";
        r20[5] = "Y1uo0lYkjhkOAjcvNvodbhiOq3C";
        r13.A08(r15.A07, false);
    L23:
        if (C3842aQ.A02(this.A00) == null) goto L26;
        ((AbstractC3883b5) C3842aQ.A05(this.A00)).A17(true);
        RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = C3842aQ.A02(this.A00).buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(C3842aQ.A05(this.A00).A0J()).withAdExperience(C3842aQ.A08(this.A00).A02).withAdListener(new AnonymousClass25(this)).build();
        C3842aQ.A02(this.A00).loadAd(loadAdConfig);
        return;
    L26:
        C3842aQ.A04(this.A00).onAdLoaded(C3842aQ.A08(this.A00).A00());
        return;
    L12:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0G(C3386Jb r6) {
        C3842aQ.A0B(this.A00, true);
        C3842aQ.A08(this.A00).A0B.A0E().A2m(C3438Lf.A01(C3842aQ.A00(this.A00)), r6.A03().getErrorCode(), r6.A04());
        C3842aQ.A04(this.A00).onError(C3842aQ.A08(this.A00).A00(), L1.A00(r6));
    }
}
