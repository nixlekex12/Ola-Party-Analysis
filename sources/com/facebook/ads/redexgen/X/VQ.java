package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VQ implements J2 {
    public static J2 A03;
    public static byte[] A04;
    public static final String A05 = null;
    public static volatile boolean A06;
    public final C3779Ym A00;
    public final C8w A01;
    public final J1 A02;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{-90, -21, -4, -21, -12, -6, -76, -88, -37, -37, -52, -44, -41, -37, -48, -43, -50, -121, -37, -42, -121, -45, -42, -50, -121, -56, -43, -121, -48, -43, -35, -56, -45, -48, -53, -121, -43, -13, -30, -28, -26, -24, -26, -17, -26, -13, -22, -28, 46, 51, 42, 31};
    }

    static {
        A03();
        A05 = VQ.class.getSimpleName();
        A06 = false;
    }

    public VQ(C3779Ym r3) {
        this.A00 = r3;
        if (Ij.A0T(r3) == false) goto L7;
        C8w r0 = AbstractC31448u.A00(r3);
        this.A01 = r0;
        J0 dispatchCallback = J7.A00(r3, r0);
    L5:
        this.A02 = new VT(r3, dispatchCallback);
        ExecutorC3452Lt.A08.execute(new VS(this));
        A04(r3);
        return;
    L7:
        EN r1 = AbstractC31448u.A01(r3);
        dispatchCallback = J7.A01(r3, r1);
        this.A01 = r1;
        goto L5
    }

    public static /* synthetic */ J1 A00(VQ r0) {
        return r0.A02;
    }

    public static synchronized J2 A01(C3779Ym r2) {
        monitor-enter(VQ.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A03 != null) goto L7;
        A03 = new VQ(r2);     // Catch: Throwable -> L10
    L7:
        J2 r0 = A03;     // Catch: Throwable -> L10
        monitor-exit(VQ.class);
        return r0;
    }

    public static synchronized void A04(C3779Ym r2) {
        monitor-enter(VQ.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (A06 == false) goto L8;
        monitor-exit(VQ.class);
        return;
    L8:
        r2.A03().AAd();     // Catch: Throwable -> L11
        A06 = true;     // Catch: Throwable -> L11
        monitor-exit(VQ.class);
    }

    private void A05(C3385Iz r6) {
        if (r6.A0A() == true) goto L6;
        Log.e(A05, A02(7, 29, 24) + r6.A06() + A02(0, 7, 55));
        return;
    L6:
        A06(r6);
        this.A01.AHE(r6, new VR(this, r6));
    }

    private void A06(C3385Iz r7) {
        switch(J3.A00[r7.A06().ordinal()]) {
            case 1: goto L5;
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        C8B r5 = new C8B(new Exception(A02(36, 5, 50)));
        r5.A05(1);
        r5.A07(new JSONObject().put(A02(48, 4, 107), r7.A06().toString()));     // Catch: JSONException -> L8
    L7:
        AnonymousClass89 r4 = this.A00.A07();
        int r3 = C8A.A1H;
        r4.A9b(A02(41, 7, 50), r3, r5);
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9T(String r4, Map<String, String> data) {
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9V(String r4, Map<String, String> data) {
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9W(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A07).A06(JC.A0A(r4, J9.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9X(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A08).A06(JC.A0A(r4, J9.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9Z(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9d(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9g(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0D).A06(JC.A0A(r4, J9.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9h(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9i(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0F).A06(JC.A0A(r4, J9.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9j(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0K).A06(JC.A0A(r4, J9.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9s(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0H).A06(JC.A0A(r4, J9.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9u(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A0J).A06(JC.A0A(r4, J9.A0Y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9v(String r4, Map<String, String> data, String r6, J4 r7) {
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(r7).A02(J5.A00(r6)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void A9w(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        C3385Iz adEvent = new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA0(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0N).A06(JC.A0A(r4, J9.A0a)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA1(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0O).A06(JC.A0A(r4, J9.A0b)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA3(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A01(J4.A04).A02(J5.A0P).A06(JC.A0A(r4, J9.A0c)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA4(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A04).A02(J5.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA8(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0Q).A06(JC.A0A(r4, J9.A0g)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AA9(String r4, Map<String, String> data) {
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0V).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AAB(String r4, Map<String, String> data) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        A05(new C3384Iy().A04(r4).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(J4.A05).A02(J5.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.J2
    public final void AE1(String r4) {
        new AsyncTaskC3593Re(this.A00).execute(new String[]{r4});
    }
}
