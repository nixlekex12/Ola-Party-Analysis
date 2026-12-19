package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class UL extends RelativeLayout implements MD {
    public static byte[] A0F;
    public static String[] A0G;
    public View A00;
    public L9 A01;
    public C3543Pg A02;
    public boolean A03;
    public boolean A04;
    public C1C A05;
    public Q7 A06;
    public boolean A07;
    public final ViewOnSystemUiVisibilityChangeListenerC3434Lb A08;
    public final MC A09;
    public final AbstractC3883b5 A0A;
    public final C3780Yn A0B;
    public final J2 A0C;
    public final JA A0D;
    public final MB A0E;

    public static String A0L(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 81);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0O() {
        A0F = new byte[]{88, 84, 86, 21, 93, 90, 88, 94, 89, 84, 84, 80, 21, 90, 95, 72, 21, 82, 85, 79, 94, 73, 72, 79, 82, 79, 82, 90, 87, 21, 82, 86, 75, 73, 94, 72, 72, 82, 84, 85, 21, 87, 84, 92, 92, 94, 95};
    }

    public abstract boolean A0a();

    public abstract int getCloseButtonStyle();

    static {
        A0G = new String[]{"fqT9snXDZkE2N6bIU2twhbCcrvrF5wQR", "W8MK3buqarkLhDixdfnbfGeXuw3i87xB", "M5iWaw3OwwKxChS5bTa9KUrj63pwu1Od", "QKu8TlGQ3D7NsDDaY", "OUnrWL6BanKvWJF", "644mHU9zQQHAcSiNB", "MqQzuM0GD0HqxOL2854PPJvoiao7nama", "mSpdOD621tCilusEUOf234Jx9LR3KzyX"};
        A0O();
    }

    public UL(C3780Yn r7, J2 r8, MC r9, AbstractC3883b5 r10) {
        super(r7);
        this.A07 = false;
        this.A04 = false;
        this.A03 = false;
        this.A0B = r7;
        this.A0C = r8;
        this.A09 = r9;
        this.A08 = new ViewOnSystemUiVisibilityChangeListenerC3434Lb(this);
        this.A0A = r10;
        JA r3 = new JA(r10.A12(), r8);
        this.A0D = r3;
        this.A0E = new FullScreenAdToolbar(r7, getAudienceNetworkListener(), r3, 0, r10.A0r());
    }

    private C1P A0J(int r5) {
        if (r5 == 1) goto L5;
        C1C r3 = this.A05;
        if (A0G[2].charAt(7) != 'O') goto L9;
        A0G[0] = "MYlveE6g4wScBr3MsnlZwbj0w3RA4Q0m";
        return r3.A00();
    L9:
        throw new RuntimeException();
    L5:
        return this.A05.A01();
    }

    public static /* synthetic */ MC A0K(UL r0) {
        return r0.A09;
    }

    private void A0M() {
        removeAllViews();
        AbstractC3447Lo.A0J(this);
    }

    private void A0N() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        if (A0X() == true) goto L5;
    L8:
        this.A09.A3T(this, 0, r3);
        return;
    L5:
        if (this.A02 != null) goto L8;
        this.A04 = true;
        C3543Pg r2 = new C3541Pe(this.A0B, this.A0A.A0x().A0E(), this.A0A.A10()).A08(this.A0A.A0w().A01()).A0B();
        this.A02 = r2;
        JC.A04(r2, this.A0D, J9.A0U);
        this.A09.A3T(this, 0, r3);
        this.A09.A3T(this.A02, 1, r3);
        this.A02.A04(new UN(this));
    }

    private void A0P(C1P r4, boolean r5) {
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, this.A0E.getToolbarHeight());
        r2.addRule(10);
        this.A0E.A06(r4, ViewOnClickListenerC3652Tl.A08(this.A0A));
        addView(this.A0E, r2);
    }

    public static /* synthetic */ boolean A0Q(UL r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0R(UL r0, boolean r1) {
        r0.A03 = r1;
        return r1;
    }

    public final void A0S() {
        View r0 = this.A00;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof OL) == true) goto L8;
        return;
    L8:
        if (A0Y() == false) goto L11;
        ((OL) this.A00).A0z();
        return;
    L11:
        ((OL) this.A00).A0y();
    }

    public final void A0T(int r3) {
        this.A01 = new L9(r3, new UM(this, r3));
        this.A03 = true;
        A0S();
        this.A01.A07();
    }

    public final void A0U(View r5, boolean r6, int r7) {
        this.A0E.setFullscreen(r6);
        this.A00 = r5;
        this.A08.A05(EnumC3433La.A03);
        A0M();
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        if (r6 == false) goto L11;
        int r0 = 0;
    L5:
        r2.setMargins(0, r0, 0, 0);
        r2.addRule(12);
        addView(r5, r2);
        C1P r1 = A0J(r7);
        A0P(r1, r6);
        AbstractC3447Lo.A0M(this, r1.A07(false));
        if (this.A09 == null) goto L22;
        A0N();
        String[] r3 = A0G;
        String r4 = r3[3];
        String r8 = r3[5];
        if (r4.length() != r8.length()) goto L10;
        A0G[0] = "NsWlVTe7e8AxmZfep9MsD1WsEVvEb3lR";
        if (r6 == true) goto L15;
        return;
    L15:
        if (Build.VERSION.SDK_INT < 19) goto L24;
        ViewOnSystemUiVisibilityChangeListenerC3434Lb r9 = this.A08;
        if (A0G[0].charAt(10) == 'o') goto L21;
        A0G[2] = "LlUUcmlOaTawHlOzciUSj9DhXPbTXBAe";
        r9.A05(EnumC3433La.A04);
        return;
    L21:
        throw new RuntimeException();
    L24:
        return;
    L10:
        throw new RuntimeException();
    L22:
        return;
    L11:
        r0 = this.A0E.getToolbarHeight();
        goto L5
    }

    public final void A0V(C5V r6) {
        this.A08.A04(r6.A0J().getWindow());
        this.A05 = this.A0A.A0w();
        C1G r1 = null;
        C1G adInfo = this.A0A.A0x();
        if (adInfo == null) goto L7;
        C1G adInfo2 = this.A0A.A0x();
        if (adInfo2 == null) goto L7;
        r1 = this.A0A.A0x();
    L7:
        MB r4 = this.A0E;
        C29551a r3 = this.A0A.A10();
        String r2 = this.A0A.A12();
        if (r1 == null) goto L12;
        int r5 = r1.A0D().A03();
    L10:
        r4.setPageDetails(r3, r2, r5, this.A0A.A11());
        this.A0E.setToolbarListener(new UP(this, r6));
        return;
    L12:
        r5 = 0;
        goto L10
    }

    public final void A0W(C5V r5) {
        AlphaAnimation r2 = new AlphaAnimation(1.0f, 0.0f);
        r2.setDuration(200);
        r2.setAnimationListener(new MO(this, this, r5));
        startAnimation(r2);
    }

    public final boolean A0X() {
        if (this.A0A.A14().isEmpty() == true) goto L8;
        boolean r3 = this.A0A.A0x().A0P();
        if (A0G[6].charAt(3) != 'z') goto L7;
        A0G[2] = "rwsNokIOLx9Fj0KMvDMbhHWjcozH5rOe";
        if (r3 == false) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }

    public final boolean A0Y() {
        return this.A03;
    }

    public final boolean A0Z() {
        return this.A04;
    }

    public void ACW(boolean r2) {
        L9 r0 = this.A01;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.A05() == false) goto L9;
        this.A01.A06();
        return;
    }

    public void ACu(boolean r2) {
        L9 r0 = this.A01;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.A04() == true) goto L9;
        this.A01.A07();
        return;
    }

    public J2 getAdEventManager() {
        return this.A0C;
    }

    public MC getAudienceNetworkListener() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A0A.A12();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    public void onDestroy() {
        this.A08.A03();
        this.A0E.setToolbarListener(null);
        A0M();
    }

    public void setImpressionRecordingFlag(C3439Lg r5) {
        r5.A05();
        if (getAudienceNetworkListener() != null) goto L5;
        return;
    L5:
        if (this.A07 == false) goto L8;
        getAudienceNetworkListener().A43(new U8().A7B());
        return;
    L8:
        getAudienceNetworkListener().A43(A0L(0, 47, 106));
    }

    public void setListener(MC r1) {
    }

    public void setServerSideRewardHandler(Q7 r1) {
        this.A06 = r1;
    }
}
