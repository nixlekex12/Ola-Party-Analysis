package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3862ak implements AnonymousClass10 {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ FQ A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = (r3[r7] ^ r6) ^ 34;
        String[] r2 = A03;
        String r1 = r2[5];
        String r9 = r2[1];
        if (r1.charAt(5) == r9.charAt(5)) goto L9;
        String[] r10 = A03;
        r10[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
        r10[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
        r3[r7] = (byte) r8;
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A02 = new byte[]{104, 104, 62, 99, 105, 111, 108, Utf8.REPLACEMENT_BYTE, 15, 42, 47, 62, 58, 43, 60, 110, 39, 61, 110, 32, 59, 34, 34, 110, 33, 32, 110, 34, 33, 47, 42, 7, 32, 58, 43, 60, 61, 58, 39, 58, 39, 47, 34, 15, 42, 93, 122, 96, 113, 102, 103, 96, 125, 96, 125, 117, 120, 52, 125, 121, 100, 102, 113, 103, 103, 125, 123, 122, 52, 114, 125, 102, 113, 112, 106, 101, 84, 106, 104, 127, 98, 125, 98, 127, 114, 47, 32, 42, 60, 33, 39, 42, 96, 39, 32, 58, 43, 32, 58, 96, 47, 45, 58, 39, 33, 32, 96, 24, 7, 11, 25, 110, 127, 102, 11, 10, 45, 10, 16, 1, 22, 23, 16, 13, 16, 13, 5, 8, 40, 11, 3, 3, 13, 10, 3, 45, 9, 20, 22, 1, 23, 23, 13, 11, 10};
    }

    static {
        A03 = new String[]{"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
        A01();
    }

    public C3862ak(FQ r1, Runnable r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABl(C3900bM r7, String r8, boolean r9) {
        this.A00.A06.A0C();
        boolean r0 = !TextUtils.isEmpty(r8);
        if (r9 == false) goto L14;
        if (r0 == false) goto L15;
        Intent r1 = new Intent(A00(85, 26, 108));     // Catch: C3416Kh -> L6
        r1.setData(AbstractC3431Ky.A00(r8));     // Catch: C3416Kh -> L6
        C3418Kj.A0C(this.A00.A0B, r1);     // Catch: C3416Kh -> L6
        return;
    L6:
        e = move-exception;
        Throwable r2 = e.getCause();
        C3416Kh r3 = e;
        if (r2 == null) goto L10;
        r3 = e.getCause();
    L10:
        this.A00.A0B.A07().A9a(A00(74, 11, 41), C8A.A04, new C8B(r3));
        return;
    L15:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABm(C3900bM r2) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABn(C3900bM r2) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABo(C3900bM r7) {
        if (r7 == this.A00.A00) goto L5;
        return;
    L5:
        if (r7 != null) goto L8;
        AnonymousClass89 r5 = this.A00.A0B.A07();
        int r4 = C8A.A0X;
        C8B r3 = new C8B(A00(8, 37, 108));
        r5.A9a(A00(111, 3, 45), r4, r3);
        ABp(r7, AdError.internalError(AdError.INTERNAL_ERROR_2004));
        return;
    L8:
        this.A00.A0F().removeCallbacks(this.A01);
        this.A00.A01 = r7;
        FQ.A01(this.A00);
        this.A00.A06.A0F(r7);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABp(C3900bM r5, AdError r6) {
        if (r5 == this.A00.A00) goto L5;
        return;
    L5:
        this.A00.A0F().removeCallbacks(this.A01);
        this.A00.A0N(r5);
        this.A00.A0B.A0E().A4t(r6.getErrorCode(), r6.getErrorMessage());
        this.A00.A06.A0G(new C3386Jb(r6.getErrorCode(), r6.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABq(C3900bM r6) {
        String r4 = A00(45, 29, 54);
        String r3 = A00(0, 8, 121);
        AbstractC3399Jp.A05(A00(114, 31, 70), r4, r3);
        this.A00.A06.A0D();
        this.A00.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABr() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABs() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void ABt() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass10
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
