package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P3 extends FrameLayout {
    public static byte[] A0L;
    public static String[] A0M;
    public QM A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC3883b5 A05;
    public final C30856c A06;
    public final C3780Yn A07;
    public final JA A08;
    public final MC A09;
    public final InterfaceC3468Mj A0A;
    public final P2 A0B;
    public final SF A0C;
    public final SA A0D;
    public final C9I A0E;
    public final AbstractC3557Pu A0F;
    public final AbstractC3555Ps A0G;
    public final AbstractC3524On A0H;
    public final O7 A0I;
    public final NX A0J;
    public final NQ A0K;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0L, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 38);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A0L = new byte[]{5, 19, 20, 20, 3, 8, 18, 50, 15, 11, 3, 78, 95, 88, 75, 94, 67, 69, 68, 95, 71, 70, 87, 86, 98, 115, 103, 97, 119, 118, 80, 107, 71, 97, 119, 96, 38, 36, 57, 49, 36, 51, 37, 37};
    }

    static {
        A0M = new String[]{"tg98T7YqorVxljyy5rC9rRviyjZQ3PWt", "vfHBQfbeXMWpx0Lt9J2p4bolhXFdVoUD", "nuD8gLvjahybAxP4K7AI7EnQPexhi40p", "Mle9DIn2BhVQrDGkT0Ym6c4cXgC65WVc", "K7R1lop0AG70QQAdOPTNlaEDkQeUTiOI", "yRh0uKXr8zSd48KJrOgjFYKLFGGCRN1w", "QQOq4rDYvkiUVU0ErOwgNbjJJCuazTiH", "YmsKh0Z7MVbEzdUA2tq2qo4jdnYDOoVM"};
        A0C();
    }

    public P3(C3780Yn r18, J2 r19, AbstractC3883b5 r20, C30856c r21, JA r22, MC r23, InterfaceC3468Mj r24, P2 r25) {
        super(r18);
        C3193At r12 = new C3193At(this);
        this.A0J = r12;
        C3190Aq r11 = new C3190Aq(this);
        this.A0I = r11;
        AZ r10 = new AZ(this);
        this.A0H = r10;
        AY r9 = new AY(this);
        this.A0K = r9;
        AX r8 = new AX(this);
        this.A0F = r8;
        AW r7 = new AW(this);
        this.A0G = r7;
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A01 = false;
        this.A07 = r18;
        this.A05 = r20;
        this.A06 = r21;
        this.A08 = r22;
        this.A09 = r23;
        this.A0A = r24;
        SA r13 = new SA(r18);
        this.A0D = r13;
        this.A0B = r25;
        r13.setFunnelLoggingHandler(r22);
        r13.getEventBus().A03(new AbstractC31428s[]{r12, r11, r10, r9, r8, r7});
        C9I r15 = new C9I(r18, r19, r13, r20.A12());
        this.A0E = r15;
        if (C3369Ih.A1X(r18) == false) goto L10;
        this.A0C = new SF(r18, r19, r13, r20.A12(), r15, null);
    L5:
        A0B();
        r13.setVideoURI(r21.A0S(r20.A0x().A0D().A08()));
        A09();
        AbstractC3447Lo.A0M(this, r20.A0w().A01().A07(true));
        String videoUrl = r20.A0x().A0D().A07();
        if (TextUtils.isEmpty(videoUrl) == true) goto L8;
        OA.A00(r18, this, videoUrl);
    L8:
        addView(r13, new FrameLayout.LayoutParams(-1, -1));
        return;
    L10:
        this.A0C = null;
        goto L5
    }

    public static /* synthetic */ P2 A00(P3 r0) {
        return r0.A0B;
    }

    public static /* synthetic */ SA A01(P3 r0) {
        return r0.A0D;
    }

    private JSONObject A03() {
        return A04(this.A0D.getCurrentPositionInMillis());
    }

    private JSONObject A04(int r5) {
        JSONObject r3 = new JSONObject();
        r3.put(A02(0, 11, 64), r5);     // Catch: JSONException -> L5
        r3.put(A02(11, 8, 12), this.A0D.getDuration());     // Catch: JSONException -> L5
        r3.put(A02(19, 5, 20), this.A0D.A0h());     // Catch: JSONException -> L5
        r3.put(A02(24, 12, 52), this.A0D.A0j());     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static /* synthetic */ JSONObject A05(P3 r0) {
        return r0.A03();
    }

    public static /* synthetic */ JSONObject A06(P3 r0, int r1) {
        return r0.A04(r1);
    }

    private void A07() {
        if (this.A02 == false) goto L6;
        return;
    L6:
        if (A0M[4].charAt(2) == 'n') goto L10;
        String[] r2 = A0M;
        r2[2] = "wYD5NcGpzh0isOAoVzlYli3P4mnoyMgF";
        r2[3] = "lJUNZHbcIhPOnD8CvxzjDicpi9xwJBJa";
        this.A02 = true;
        return;
    L10:
        throw new RuntimeException();
    }

    private void A08() {
        this.A0D.postDelayed(new TH(this), C3369Ih.A0K(this.A07));
    }

    private void A09() {
        this.A0D.postDelayed(new TG(this), C3369Ih.A0L(this.A07));
    }

    private void A0A() {
        this.A0B.ADY(A02(36, 8, 112), A03());
    }

    private void A0B() {
        if (TextUtils.isEmpty(this.A05.A0x().A0D().A07()) == true) goto L5;
        C7R r1 = new C7R(this.A07);
        this.A0D.A0c(r1);
        r1.setImage(this.A05.A0x().A0D().A07());
    L5:
        C7C r3 = new C7C(this.A07, true, this.A08);
        this.A0D.A0c(r3);
        this.A0D.A0c(new L7(r3, QZ.A03, true));
        this.A0D.A0c(new C7H(this.A07));
    }

    public static /* synthetic */ void A0D(P3 r0) {
        r0.A0A();
    }

    public static /* synthetic */ void A0E(P3 r0) {
        r0.A07();
    }

    public static /* synthetic */ void A0F(P3 r0, AnonymousClass93 r1) {
        r0.A0H(r1);
    }

    public static /* synthetic */ void A0G(P3 r0, String r1) {
        r0.A0I(r1);
    }

    private void A0H(AnonymousClass93 r5) {
        if (this.A0D.getState() == RB.A02) goto L6;
        return;
    L6:
        if (C3369Ih.A1D(this.A07) == false) goto L9;
        this.A0D.postDelayed(new TF(this, r5), 5000);
        return;
    }

    private void A0I(String r6) {
        this.A07.A0E().A2z(r6);
        if (C3369Ih.A1E(this.A07) == false) goto L6;
        A07();
        return;
    L6:
        MC r3 = this.A09;
        InterfaceC3468Mj r4 = this.A0A;
        String[] r2 = A0M;
        String r1 = r2[5];
        String r5 = r2[6];
        if (r1.charAt(16) != r5.charAt(16)) goto L9;
        String[] r7 = A0M;
        r7[2] = "EBONCaOY6he3EVwrjSVJVgPSsddIWnnf";
        r7[3] = "quoo3J1Esh1kTLqYeLvwyhMYZuOues3Q";
        r3.A43(r4.A6y());
        this.A09.A43(this.A0A.A6u());
        return;
    L9:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A0J(P3 r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A0K(P3 r0) {
        return r0.A04;
    }

    public static /* synthetic */ boolean A0L(P3 r0, boolean r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0M(P3 r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    public final void A0N() {
        SA r1 = this.A0D;
        if (this.A05.A0x().A0D().A09() == false) goto L7;
        float r0 = 0.0f;
    L5:
        r1.setVolume(r0);
        this.A0D.A0b(QM.A02, 26);
        A08();
        return;
    L7:
        r0 = 1.0f;
        goto L5
    }

    public final void A0O() {
        SA r1 = this.A0D;
        if (r1 != null) goto L5;
    L8:
        SF r0 = this.A0C;
        if (r0 == null) goto L11;
        r0.A0C();
    L11:
        this.A0E.A0i();
        return;
    L5:
        if (this.A02 == true) goto L7;
        r1.A0a(QH.A03);
    L7:
        this.A0D.getEventBus().A04(new AbstractC31428s[]{this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G});
        this.A0D.A0V();
        goto L8
    }

    public final void A0P() {
        this.A0D.A0Z(9);
        AbstractC3447Lo.A0T(this);
        AbstractC3447Lo.A0H(this.A0D);
        AbstractC3447Lo.A0a(new View[]{this.A0D});
    }

    public final void A0Q() {
        this.A0D.A0a(QH.A04);
    }

    public final void A0R(boolean r4) {
        if (r4 == false) goto L8;
        this.A0D.setVolume(0.0f);
    L4:
        A0A();
        if (A0M[7].charAt(5) == 'u') goto L10;
        A0M[4] = "yn69DofMHsLSVfdL7HK9OU5c1k1rZYJH";
        return;
    L10:
        throw new RuntimeException();
    L8:
        this.A0D.setVolume(1.0f);
        goto L4
    }

    public final void A0S(boolean r4) {
        if (this.A0D.A0i() == false) goto L5;
        return;
    L5:
        this.A00 = this.A0D.getVideoStartReason();
        this.A01 = r4;
        this.A0D.A0e(false, 19);
    }

    public final void A0T(boolean r6) {
        if (this.A0D.A0j() == false) goto L5;
        return;
    L5:
        if (this.A02 == false) goto L8;
        return;
    L8:
        if (this.A0D.getState() == RB.A06) goto L21;
        QM r3 = this.A00;
        if (r3 == null) goto L22;
        boolean r4 = this.A01;
        if (A0M[7].charAt(5) == 'u') goto L19;
        String[] r2 = A0M;
        r2[1] = "icjW3n8vZZxsaCmttUmjcTI7CQu2m51p";
        r2[0] = "kS3lp82K2YolC4kFtdcvtTBENFWE8ibh";
        if (r4 == false) goto L16;
        if (r6 == true) goto L16;
        return;
    L16:
        this.A0D.A0b(r3, 27);
        return;
    L19:
        throw new RuntimeException();
    L22:
        return;
    }

    public final void A0U(boolean r3) {
        this.A0D.A0e(r3, 18);
    }

    public final void A0V(boolean r4) {
        this.A0D.A0b(QM.A04, 25);
    }
}
