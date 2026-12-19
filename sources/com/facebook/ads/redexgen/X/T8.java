package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class T8 extends PQ {
    public static String[] A07;
    public static final RelativeLayout.LayoutParams A08 = null;
    public L9 A00;
    public OL A01;
    public final int A02;
    public final ImageView A03;
    public final MB A04;
    public final InterfaceC3540Pd A05;
    public final AtomicBoolean A06;

    static {
        A07 = new String[]{"itiy11Wl5lP7QtpB3", "v6A5WW2CB", "SYp5FzxPKMl", "MKN0lN1Uug", "IQIXhYysWoH9a5YMZx5hFMUL6lEdxT5q", "FECz3BMfLn4pJfwLFVrIm2wrzlNMsWJ3", "RmVgcuWcoU56A5AXkQhrmgSRFj76ryom", "F5uv5dts8QHAu8Ovw"};
        A08 = new RelativeLayout.LayoutParams(-1, -1);
    }

    public T8(C3780Yn r13, InterfaceC3468Mj r14, int r15, J2 r16, AbstractC3883b5 r17, MC r18, FullScreenAdToolbar r19, boolean r20, boolean r21, InterfaceC3540Pd r22, int r23) {
        super(r13, r14, r16, r17, r15, r20, r21, r18);
        this.A06 = new AtomicBoolean(false);
        this.A02 = r23;
        this.A05 = r22;
        ImageView r1 = new ImageView(getContext());
        this.A03 = r1;
        this.A04 = r19;
        r1.setScaleType(ImageView.ScaleType.CENTER);
        r1.setAdjustViewBounds(true);
        new AsyncTaskC3657Tq(r1, r13).A05(r17.A0x().A0D().A00(), r17.A0x().A0D().A01()).A06(new TA(this)).A07(r17.A0x().A0D().A07());
        A08(r13.getResources().getConfiguration().orientation);
    }

    public static /* synthetic */ int A03(T8 r0) {
        return r0.A02;
    }

    private OL A04(int r13) {
        if (this.A03.getParent() == null) goto L10;
        ImageView r3 = this.A03;
        if (A07[4].charAt(16) != 'Z') goto L7;
        String[] r2 = A07;
        r2[3] = "PnJcnL34IR";
        r2[1] = "4gIzhBkuZ";
        AbstractC3447Lo.A0J(r3);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (A07[4].charAt(16) != 'Z') goto L12;
        A07[4] = "hUws06ULbo6w3OlBZNW9WYMgHjAED42u";
        if (r13 == 2) goto L18;
        boolean r4 = true;
    L16:
        OP params = new OO(this.A06, this.A07, this.A09, this.A05, this.A03, this.A0B, this.A08).A0E(this.A04.getToolbarHeight()).A0H(this.A04).A0D(r13).A0J(r4).A0K();
        return OM.A00(params, null, true);
    L18:
        r4 = false;
        goto L16
    L12:
        throw new RuntimeException();
    }

    public static /* synthetic */ InterfaceC3540Pd A05(T8 r0) {
        return r0.A05;
    }

    public static /* synthetic */ AtomicBoolean A06(T8 r0) {
        return r0.A06;
    }

    private void A07() {
        if (this.A06.get() == false) goto L6;
        A03();
        return;
    }

    private void A08(int r4) {
        AbstractC3447Lo.A0J(this.A01);
        OL r2 = A04(r4);
        this.A01 = r2;
        addView(r2, 0, A08);
    }

    public static /* synthetic */ void A09(T8 r0) {
        r0.A07();
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A0z() {
        if (C3369Ih.A1W(this.A06) == false) goto L5;
        this.A06.A0A().AGk(this.A03);
    L5:
        OL r0 = this.A01;
        if (r0 == null) goto L9;
        r0.A0v();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A10() {
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A11() {
        int r2 = this.A02;
        if (r2 <= 0) goto L6;
        L9 r1 = new L9(r2, 100.0f, 100, new Handler(Looper.getMainLooper()), new T9(this));
        this.A00 = r1;
        r1.A07();
        return;
    L6:
        this.A05.AD7(false);
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A12(boolean r2) {
        L9 r0 = this.A00;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.A05() == false) goto L9;
        this.A00.A06();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A13(boolean r2) {
        L9 r0 = this.A00;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.A04() == true) goto L9;
        this.A00.A07();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A14() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A15() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public C3539Pc getFullScreenAdStyle() {
        C1P r5 = this.A01.getColors();
        if (this.A01.A11() == false) goto L5;
    L6:
        boolean r1 = true;
    L8:
        return new C3539Pc(this.A01.A11(), C3539Pc.A07, r5, ViewOnClickListenerC3652Tl.A08(this.A05), r5.A07(r1), null);
    L5:
        if ((this.A01 instanceof AbstractC3647Tg) == true) goto L6;
        r1 = false;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.PQ, android.view.View
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        if (this.A05.A0x().A0N() == true) goto L6;
        A08(r2.orientation);
        return;
    }
}
