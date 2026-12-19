package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B0 extends FrameLayout implements TD {
    public static byte[] A0A;
    public static String[] A0B;
    public RE A00;
    public final int A01;
    public final AbstractC3883b5 A02;
    public final C3780Yn A03;
    public final J2 A04;
    public final C3439Lg A05;
    public final P0 A06;
    public final PB A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 113);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0A = new byte[]{118, 84, 91, 18, 65, 21, 70, 65, 84, 71, 65, 21, 116, 64, 81, 92, 80, 91, 86, 80, 123, 80, 65, 66, 90, 71, 94, 116, 86, 65, 92, 67, 92, 65, 76, 27, 21, 120, 84, 94, 80, 21, 70, 64, 71, 80, 21, 65, 93, 84, 65, 21, 92, 65, 18, 70, 21, 92, 91, 21, 76, 90, 64, 71, 21, 116, 91, 81, 71, 90, 92, 81, 120, 84, 91, 92, 83, 80, 70, 65, 27, 77, 88, 89, 21, 83, 92, 89, 80, 27, 30, 26, 25, 45, 60, 49, 61, 54, 59, 61, 22, 61, 44, 47, 55, 42, 51, 54, 57, 8, 54, 52, 35, 62, 33, 62, 35, 46, 77, 66, 71, 77, 69, 113, 93, 65, 91, 92, 77, 75, 55, 56, 45, 48, 47, 60, 24, 61, 29, 56, 45, 56, 27, 44, 55, 61, 53, 60, 33, 39, 49, 38, 55, 56, 61, 55, Utf8.REPLACEMENT_BYTE, 22, 9, 5, 23, 52, 25, 16, 5};
    }

    static {
        A0B = new String[]{"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
        A02();
    }

    public B0(C3780Yn r8, J2 r9, P0 r10, AbstractC3883b5 r11, String r12, int r13, C3439Lg r14) {
        super(r8);
        this.A03 = r8;
        this.A04 = r9;
        this.A02 = r11;
        this.A08 = r12;
        this.A06 = r10;
        this.A01 = r13;
        PB preloadedDynamicWebViewController = PC.A02(r11.A0S());
        if (preloadedDynamicWebViewController == null) goto L13;
        this.A07 = preloadedDynamicWebViewController;
        this.A09 = true;
    L5:
        if (r14 == null) goto L12;
        this.A05 = r14;
        this.A07.A0Z(r14);
    L7:
        this.A07.A0c(new TK(this));
        this.A07.A0a(r10);
        LI.A04(this, LI.A0A);
        if (C3369Ih.A1W(r8) == false) goto L10;
        r8.A0A().AGx(this.A07.A0O(), r11.A12(), false, false, true);
    L10:
        A04();
        return;
    L12:
        this.A05 = this.A07.A0L();
        goto L7
    L13:
        PB preloadedDynamicWebViewController2 = new PB(r8, r11, r9, r13);
        this.A07 = preloadedDynamicWebViewController2;
        PC.A03(r11, preloadedDynamicWebViewController2);
        this.A09 = false;
        goto L5
    }

    public static /* synthetic */ P0 A00(B0 r0) {
        return r0.A06;
    }

    private final void A03() {
        this.A07.A0d(this);
        if (this.A09 == true) goto L7;
        this.A03.A0E().A5H();
        this.A07.A0X();
    L5:
        A08();
        return;
    L7:
        this.A03.A0E().A5I();
        String[] r2 = A0B;
        String r1 = r2[6];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L10;
        String[] r3 = A0B;
        r3[6] = "EW3rEVX7vA8fzU";
        r3[4] = "ztAtYR2DvpL08d";
        if (this.A07.A0k() == false) goto L5;
        if (this.A01 != 4) goto L21;
        P0 r4 = this.A06;
        if (r4 == null) goto L19;
        r4.ABO(this);
    L19:
        if (C3369Ih.A1W(this.A03) == false) goto L5;
        this.A03.A0A().ABG();
        goto L5
    L21:
        AGY();
        goto L5
    L10:
        throw new RuntimeException();
    }

    private final void A04() {
        PB.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent r4, AbstractC3883b5 r5) {
        r4.putExtra(A01(157, 8, 17), KB.A07);
        r4.putExtra(A01(130, 18, 40), r5);
        r4.addFlags(268435456);
    }

    private final void A06(AbstractC3883b5 r8) {
        AdActivityIntent r1 = C3418Kj.A04(this.A03);
        A05(r1, r8);
        C3418Kj.A0A(this.A03, r1);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        AnonymousClass89 r6 = this.A03.A07();
        int r4 = C8A.A0D;
        C8B r3 = new C8B(e);
        r6.A9a(A01(107, 11, 38), r4, r3);
        Log.e(A01(90, 17, 41), A01(0, 90, 68), e);
    }

    private void A07(String r13) {
        if (TextUtils.isEmpty(r13) == false) goto L5;
        return;
    L5:
        C3502Nr r5 = new C3502Nr(this.A03, this.A08, this.A00, this.A05, this.A04, this.A02.A0y());
        HashMap r4 = new HashMap();
        r4.put(A01(118, 12, 95), A01(148, 9, 37));
        r5.A07(this.A02.A12(), r13, r4);
    }

    public final void A08() {
        AbstractC3447Lo.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8S() {
        A07(this.A02.A0x().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8T(String r1) {
        A07(r1);
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8X() {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A9K() {
        new Handler(Looper.getMainLooper()).post(new TJ(this));
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ABb() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ABf() {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ACL(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void AD8() {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADc(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADe(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADr(String r1) {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void AGY() {
        P0 r0 = this.A06;
        if (r0 == null) goto L6;
        r0.ABO(this);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void close() {
    }

    public J2 getAdEventManager() {
        return this.A04;
    }

    public PB getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r2) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(r2);
    }

    public void setAdViewabilityChecker(RE r2) {
        this.A00 = r2;
        this.A07.A0e(r2);
    }
}
