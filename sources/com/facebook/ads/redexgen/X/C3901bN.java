package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.widget.LinearLayout;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3901bN<NativeViewabilityLogger> implements InterfaceC29440p {
    public static byte[] A0I;
    public static String[] A0J;
    public static final String A0K = null;
    public InterfaceC29520x A00;
    public C29530y A01;
    public C3889bB A02;
    public FV A03;
    public EQ A04;
    public J2 A05;
    public C3439Lg A06;
    public InterfaceC3486Nb A07;
    public C3659Ts A08;
    public B0 A09;
    public RD A0A;
    public RE A0B;
    public Boolean A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final String A0H;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 19);
        if (A0J[2].length() == 29) goto L9;
        String[] r2 = A0J;
        r2[3] = "viF0h1063r6cbXDqGfnWrC6qPBVBGzAv";
        r2[7] = "3ywSXssJKLxMazlfVUMLvW6ymO505mlb";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A0B() {
        A0I = new byte[]{-28, -16, -18, -81, -25, -30, -28, -26, -29, -16, -16, -20, -81, -30, -27, -12, -81, -29, -30, -17, -17, -26, -13, -81, -28, -19, -22, -28, -20, -26, -27, -24, -39, -20, -24, -93, -36, -24, -31, -32, -68, -69, -83, 116, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0F(C8T r12, JSONObject r13) {
        this.A0F = false;
        C3891bD r4 = C3891bD.A00(this.A04, r13);
        this.A0D = r4.A6T();
        if (AbstractC29410l.A06(this.A04, r4, this.A05) == false) goto L10;
        this.A04.A0P().A4K();
        if (A0J[1].length() == 21) goto L9;
        String[] r3 = A0J;
        r3[5] = "gZR2JDZ5mWWs6r6NI6wXuGixksRp1MVw";
        r3[4] = "FWucwUozmNtfNObopNjSpGj6qBSknBll";
        this.A00.ABw(this, C3386Jb.A00(AdErrorType.NO_FILL));
        return;
    L9:
        throw new RuntimeException();
    L10:
        this.A07 = new C3290Fc(this, r4);
        C3659Ts r5 = new C3659Ts(this.A04, new WeakReference(this.A07), r12.A04(), A6T());
        this.A08 = r5;
        r5.A0G(r12.A07(), r12.A08());
        C3902bO r10 = new C3902bO(this);
        EQ r6 = this.A04;
        J2 r7 = this.A05;
        C3659Ts r8 = this.A08;
        C3889bB r9 = new C3889bB(r6, r7, r8, r8.getViewabilityChecker(), r10);
        this.A02 = r9;
        r9.A08(r4);
        this.A08.loadDataWithBaseURL(AbstractC3489Ne.A01(AdInternalSettings.getUrlPrefix()), r4.A04(), A08(31, 9, 97), A08(40, 5, 52), null);
        this.A0E = true;
        A0A();
    }

    static {
        A0J = new String[]{"1VlIdrj3fRAASVh0IRQbA", "AKXoeI10d8PJONEXEmQHjWIEkAB2E", "HfXt1ktTFXNYFvURT1ePpe", "VNbNAjzqH3UXN3t9RrTP5z6I5Qa6gPQJ", "DeawL9PzUIlDumNdtXISYTaSpfy6P3Cj", "KNbO6MhxkLbBAZAqlm1H7U8Ouut8mEhI", "i536pd2CEb7n0lc", "TelURl5RBqiFivFSJRRvco6RCKborqoX"};
        A0B();
        A0K = C3901bN.class.getSimpleName();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public C3901bN() {
        this.A0H = UUID.randomUUID().toString();
        this.A0E = false;
        this.A0F = false;
        this.A0G = false;
        this.A06 = new C3439Lg();
        this.A0C = false;
    }

    public static /* synthetic */ InterfaceC29520x A00(C3901bN r0) {
        return r0.A00;
    }

    public static /* synthetic */ C3889bB A01(C3901bN r0) {
        return r0.A02;
    }

    public static /* synthetic */ FV A02(C3901bN r0) {
        return r0.A03;
    }

    public static /* synthetic */ EQ A03(C3901bN r0) {
        return r0.A04;
    }

    public static /* synthetic */ J2 A04(C3901bN r0) {
        return r0.A05;
    }

    public static /* synthetic */ C3439Lg A05(C3901bN r0) {
        return r0.A06;
    }

    public static /* synthetic */ RE A06(C3901bN r0) {
        return r0.A0B;
    }

    public static /* synthetic */ String A07() {
        return A0K;
    }

    public static /* synthetic */ String A09(C3901bN r0) {
        return r0.A0H;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0A() {
        if (this.A00 != null) goto L5;
    L11:
        InterfaceC29520x r4 = this.A00;
        if (r4 != null) goto L14;
    L22:
        InterfaceC3920bg r1 = this.A04.A0P();
        if (this.A00 == null) goto L27;
        boolean r0 = true;
    L25:
        r1.A3i(r0);
        return;
    L27:
        r0 = false;
        goto L25
    L14:
        if (this.A0E == false) goto L22;
        boolean r3 = this.A0F;
        if (A0J[2].length() == 29) goto L29;
        A0J[2] = "DQYu3GBVfiN4Ml";
        if (r3 == false) goto L20;
    L21:
        r4.AAy(this, this.A08);
        goto L22
    L20:
        if (this.A0G == true) goto L22;
    L29:
        throw new RuntimeException();
    L5:
        if (this.A09 == null) goto L11;
        FV r2 = this.A03;
        if (r2 == null) goto L11;
        if (r2.A0m() == false) goto L11;
        this.A00.AAy(this, this.A09);
        goto L11
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0C(int r12, C8T r13) {
        C3904bQ r6 = new C3904bQ(this);
        this.A09 = new B0(this.A04, this.A05, r6, this.A03, A08(0, 31, 110), 2, this.A06);
        this.A0A = new C3903bP(this);
        RE r1 = new RE(this.A09, r13.A04(), r13.A09(), true, new WeakReference(this.A0A), this.A04);
        this.A0B = r1;
        r1.A0W(this.A03.A0C());
        this.A0B.A0X(this.A03.A0D());
        this.A09.setVisibility(0);
        this.A04.getResources();
        this.A09.setLayoutParams(new LinearLayout.LayoutParams(-1, r12));
        this.A09.AGY();
    }

    public static /* synthetic */ void A0D(C3901bN r0) {
        r0.A0A();
    }

    public static /* synthetic */ void A0E(C3901bN r0, int r1, C8T r2) {
        r0.A0C(r1, r2);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0G(EnumC3388Je r11, C8T r12) {
        if (this.A03 != null) goto L5;
        return;
    L5:
        if (this.A05 == null) goto L18;
        int r2 = (int) (r11.A02() * Resources.getSystem().getDisplayMetrics().density);
        if (C3369Ih.A1n(this.A04) == true) goto L10;
    L15:
        int bannerHeight = 0;
    L12:
        if (bannerHeight != 0) goto L16;
        A0C(r2, r12);
        return;
    L16:
        new AnonymousClass62(new C30856c(this.A04), this.A03.A0V(), this.A03.A0P(), this.A03.A0S(), true, new C3906bS(this, r2, r12, this)).A0B();
        return;
    L10:
        if (AnonymousClass62.A0A(this.A03.A0V()) == false) goto L15;
        bannerHeight = 1;
        goto L12
    }

    public static /* synthetic */ boolean A0H(C3901bN r0) {
        return r0.A0G;
    }

    public static /* synthetic */ boolean A0I(C3901bN r0, boolean r1) {
        r0.A0F = r1;
        return r1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public final void A0J(EQ r4, J2 r5, EnumC3388Je r6, InterfaceC29520x r7, JSONObject r8, C8T r9) {
        r4.A0P().A3h();
        this.A04 = r4;
        this.A05 = r5;
        this.A00 = r7;
        this.A0G = C3369Ih.A1M(r4.getApplicationContext());
        FV r0 = FV.A02(r8, this.A04);
        this.A03 = r0;
        if (r0.A0m() == false) goto L7;
        A0G(r6, r9);
    L5:
        C29530y r1 = new C29530y(this.A04, this.A0H, this, r7);
        this.A01 = r1;
        r1.A02();
        return;
    L7:
        A0F(r9, r8);
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final String A6T() {
        return this.A0D;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final AdPlacementType A7e() {
        return AdPlacementType.BANNER;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final boolean AGd() {
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bN != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final void onDestroy() {
        InterfaceC3920bg r1 = this.A04.A0P();
        if (this.A08 == null) goto L12;
        boolean r0 = true;
    L5:
        r1.A3f(r0);
        C3659Ts r2 = this.A08;
        if (r2 == null) goto L8;
        r2.destroy();
        this.A08 = null;
        this.A07 = null;
    L8:
        C29530y r3 = this.A01;
        if (r3 == null) goto L13;
        r3.A03();
        return;
    L13:
        return;
    L12:
        r0 = false;
        goto L5
    }
}
