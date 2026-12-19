package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3633Ss extends FrameLayout implements MD {
    public static String[] A0D;
    public static final RelativeLayout.LayoutParams A0E = null;
    public boolean A00;
    public final AbstractC3883b5 A01;
    public final C30856c A02;
    public final C3780Yn A03;
    public final J2 A04;
    public final JA A05;
    public final C3439Lg A06;
    public final MB A07;
    public final MC A08;
    public final InterfaceC3468Mj A09;
    public final RE A0A;
    public final ViewOnSystemUiVisibilityChangeListenerC3434Lb A0B;
    public final RD A0C;

    public abstract void A0Q();

    public abstract void A0S(C5V r1);

    public abstract boolean A0T();

    static {
        A0D = new String[]{"2Xyaln6pEv", "U0a3JqFqqkDVhXbmlhDLXicSxteMexx", "xzpI97Jg3aS17fwtqg1jZWsfReheMZxV", "0HUxaz9ggnFIA", "Uunhkc3", "kqN9", "fWeU9xYsODnan54TmlbSL1hNy6Lef7fu", "qbKhPFfRzVPGu"};
        A0E = new RelativeLayout.LayoutParams(-1, -1);
    }

    public AbstractC3633Ss(C3780Yn r5, InterfaceC3468Mj r6, J2 r7, AbstractC3883b5 r8, C30856c r9, MC r10) {
        super(r5);
        C3637Sw r3 = new C3637Sw(this);
        this.A0C = r3;
        this.A06 = new C3439Lg();
        this.A00 = false;
        this.A03 = r5;
        this.A09 = r6;
        this.A04 = r7;
        this.A01 = r8;
        this.A02 = r9;
        this.A08 = r10;
        this.A05 = new JA(r8.A12(), r7);
        RE r1 = new RE(this, 1, new WeakReference(r3), r5);
        this.A0A = r1;
        r1.A0W(r8.A0C());
        r1.A0X(r8.A0D());
        this.A07 = A0N();
        ViewOnSystemUiVisibilityChangeListenerC3434Lb r2 = new ViewOnSystemUiVisibilityChangeListenerC3434Lb(this);
        this.A0B = r2;
        r2.A05(EnumC3433La.A03);
    }

    private FullScreenAdToolbar A0N() {
        FullScreenAdToolbar r4 = new FullScreenAdToolbar(this.A03, this.A08, this.A05, 1, this.A01.A0r());
        r4.setFullscreen(true);
        int r3 = this.A01.A0x().A0D().A03();
        r4.setPageDetails(this.A01.A10(), this.A01.A12(), r3, this.A01.A11());
        r4.A06(this.A01.A0w().A01(), ViewOnClickListenerC3652Tl.A08(this.A01));
        if (r3 >= 0) goto L9;
        C1G r5 = this.A01.A0x();
        int unskippableSeconds = A0D[4].length();
        if (unskippableSeconds == 31) goto L12;
        A0D[5] = "3phQ";
        if (r5.A0M() == false) goto L9;
        r4.setToolbarActionMode(4);
        goto L9
    L12:
        throw new RuntimeException();
    L9:
        r4.setToolbarListener(new C3634St(this));
        return r4;
    }

    private void A0O() {
        if (this.A01.A0x().A0P() == false) goto L6;
        C3543Pg r2 = new C3541Pe(this.A03, this.A01.A0x().A0E(), this.A01.A10()).A08(this.A01.A0w().A01()).A0B();
        JC.A04(r2, this.A05, J9.A0U);
        addView(r2, A0E);
        r2.A04(new C3635Su(this));
        return;
    L6:
        A0Q();
    }

    public final void A0P() {
        if (this.A00 == true) goto L6;
        this.A0A.A0U();
        this.A00 = true;
        return;
    }

    public final void A0R(int r3, KT r4) {
        new L9(r3, new C3636Sv(this, r3, r4)).A07();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r3, Bundle r4, C5V r5) {
        this.A08.A3U(this, A0E);
        A0S(r5);
        A0O();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A01.A12();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
    }

    public void onDestroy() {
        this.A0B.A03();
        if (TextUtils.isEmpty(this.A01.A12()) == true) goto L6;
        this.A04.A9X(this.A01.A12(), new C3493Ni().A03(this.A0A).A02(this.A06).A05());
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r3) {
        this.A06.A06(this.A03, r3, this, this);
        return super.onInterceptTouchEvent(r3);
    }

    public void setListener(MC r1) {
    }

    public void setUpFullscreenMode(boolean r3) {
        if (Build.VERSION.SDK_INT >= 19) goto L5;
        return;
    L5:
        if (r3 == false) goto L9;
        EnumC3433La r1 = EnumC3433La.A04;
    L7:
        this.A0B.A05(r1);
        return;
    L9:
        r1 = EnumC3433La.A03;
        goto L7
    }
}
