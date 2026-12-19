package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B3 extends FrameLayout implements MD, TD {
    public static byte[] A0I;
    public static String[] A0J;
    public C5T A00;
    public C5V A01;
    public PL A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final AbstractC3883b5 A06;
    public final C3780Yn A07;
    public final J2 A08;
    public final JA A09;
    public final ViewOnSystemUiVisibilityChangeListenerC3434Lb A0A;
    public final C3439Lg A0B;
    public final MC A0C;
    public final InterfaceC3468Mj A0D;
    public final P3 A0E;
    public final PB A0F;
    public final RD A0G;
    public final RE A0H;

    public static String A0B(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0I, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0I = new byte[]{-88, -43, -43, -46, -43, -125, -58, -43, -56, -60, -41, -52, -47, -54, -125, -58, -46, -47, -55, -52, -54, -125, -83, -74, -78, -79, 6, 11, 4, 12, 17, 8, 7, 2, 4, 7, -95, -90, -97, -89, -84, -93, -94, -99, -97, -94, -99, -89, -84, -94, -93, -74, -107, -102, -109, -101, -96, -105, -106, -111, -109, -106, -111, -90, -95, -90, -109, -98, -115, -110, -117, -109, -104, -113, -114, -119, -98, -109, -105, -113, -119, -99, -102, -113, -104, -98, -90, -81, -84, -90, -82, -94, -74, -78, -72, -75, -90, -88, 25, 23, 9, 22, 7, 16, 13, 7, 15};
    }

    static {
        A0J = new String[]{"Ky6zrcoV7NYtZpO3AnBVhERgUe61TP4A", "7", "MIS71VG0t7feKobdqgnq1TwubiJ1N09z", "nEwmQOfqxRkjYDAAu8TY0n89Pulsb82", "nm6mhrtocmSPL4qM7u9wOkkvqXPHcra", "ADTrDSFqqVysA22fSklmKPGMwsWvvDiN", "oNlgPu", "28CTXOUAXLtNi6XFaROwO0buCKC9QIVi"};
        A0D();
    }

    public B3(C3780Yn r18, J2 r19, MC r20, AbstractC3883b5 r21, InterfaceC3468Mj r22, int r23) {
        super(r18);
        this.A00 = new TQ(this);
        TP r3 = new TP(this);
        this.A0G = r3;
        this.A03 = true;
        this.A07 = r18;
        this.A08 = r19;
        this.A0C = r20;
        this.A06 = r21;
        this.A0D = r22;
        PB r0 = PC.A02(r21.A0S());
        if (r0 == null) goto L12;
        this.A0F = r0;
        this.A04 = true;
    L5:
        JA r13 = this.A0F.A0K();
        this.A09 = r13;
        this.A0B = this.A0F.A0L();
        this.A0F.A0c(new TO(this));
        AbstractC3447Lo.A0G(1003, this.A0F.A0O());
        if (r21.A0g() == false) goto L11;
        int r2 = 0;
        P3 r8 = new P3(r18, r19, r21, new C30856c(r18), r13, r20, r22, new TN(this));
        this.A0E = r8;
        r8.A0N();
        this.A0F.A0O().setOnTouchListener(new ViewOnTouchListenerC3536Oz(this));
        addView(r8, new FrameLayout.LayoutParams(-1, -1));
    L8:
        ViewGroup r6 = getMediaView();
        RE r4 = new RE(r6, 1, new WeakReference(r3), r18);
        this.A0H = r4;
        r4.A0W(r21.A0C());
        r4.A0X(r21.A0D());
        this.A0F.A0e(r4);
        ViewOnSystemUiVisibilityChangeListenerC3434Lb r5 = new ViewOnSystemUiVisibilityChangeListenerC3434Lb(this);
        this.A0A = r5;
        r5.A05(EnumC3433La.A03);
        setBackgroundColor(r2);
        if (C3369Ih.A1W(r18) == false) goto L24;
        r18.A0A().AGx(r6, r21.A12(), false, false, true);
    L24:
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L22
        boolean r10 = r21.A18();     // Catch: JSONException -> L22
        String r9 = A0B(68, 18, 1);
        String r11 = A0B(36, 16, 21);
        String r12 = A0B(52, 16, 9);
        String r14 = A0B(26, 10, 122);
        if (r10 == false) goto L19;
        r7.put(r14, true);     // Catch: JSONException -> L22
        r7.put(r12, 2);     // Catch: JSONException -> L22
        r7.put(r11, r2);     // Catch: JSONException -> L22
        r7.put(r9, r21.A0I());     // Catch: JSONException -> L22
    L21:
        this.A0F.A0j(r7);     // Catch: JSONException -> L22
        return;
    L19:
        if (C3432Kz.A05(r21.A0O()) == false) goto L21;
        r7.put(r14, true);     // Catch: JSONException -> L22
        r7.put(r12, 2);     // Catch: JSONException -> L22
        r7.put(r11, 1);     // Catch: JSONException -> L22
        r7.put(r9, r21.A0I());     // Catch: JSONException -> L22
    L22:
        this.A0F.A0M().A04(C8A.A15, A0B(0, 26, 58));
        return;
    L11:
        r2 = 0;
        this.A0E = null;
        goto L8
    L12:
        this.A0F = new PB(r18, r21, r19, r23);
        this.A04 = false;
        goto L5
    }

    public static /* synthetic */ AbstractC3883b5 A00(B3 r0) {
        return r0.A06;
    }

    public static /* synthetic */ C5V A01(B3 r0) {
        return r0.A01;
    }

    public static /* synthetic */ C3780Yn A02(B3 r0) {
        return r0.A07;
    }

    public static /* synthetic */ J2 A03(B3 r0) {
        return r0.A08;
    }

    public static /* synthetic */ JA A04(B3 r0) {
        return r0.A09;
    }

    public static /* synthetic */ C3439Lg A05(B3 r0) {
        return r0.A0B;
    }

    public static /* synthetic */ MC A06(B3 r0) {
        return r0.A0C;
    }

    public static /* synthetic */ InterfaceC3468Mj A07(B3 r0) {
        return r0.A0D;
    }

    public static /* synthetic */ P3 A08(B3 r0) {
        return r0.A0E;
    }

    public static /* synthetic */ PB A09(B3 r0) {
        return r0.A0F;
    }

    public static /* synthetic */ RE A0A(B3 r0) {
        return r0.A0H;
    }

    private void A0C() {
        C3543Pg r2 = new C3541Pe(this.A07, this.A06.A0x().A0E(), this.A06.A10()).A08(this.A06.A0w().A01()).A0B();
        addView(r2, new FrameLayout.LayoutParams(-1, -1));
        r2.A04(new TL(this));
    }

    private final void A0E() {
        this.A0F.A0d(this);
        if (this.A04 == true) goto L14;
        this.A07.A0E().A5H();
        this.A0F.A0X();
    L5:
        ViewGroup r1 = (ViewGroup) this.A0F.A0O().getParent();
        if (r1 == null) goto L8;
        ViewGroup parent = this.A0F.A0O();
        r1.removeView(parent);
    L8:
        addView(this.A0F.A0O(), new FrameLayout.LayoutParams(-1, -1));
        this.A0C.A3U(this, new RelativeLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 19) goto L11;
        return;
    L11:
        if (this.A06.A0h() == false) goto L24;
        this.A0A.A05(EnumC3433La.A04);
        return;
    L24:
        return;
    L14:
        this.A07.A0E().A5I();
        if (this.A0F.A0k() == false) goto L5;
        AGY();
        C3780Yn r3 = this.A07;
        if (A0J[6].length() != 6) goto L19;
        A0J[7] = "2uXfZ95rl8UwGJAIvPTgfy7qu4p9pGiW";
        if (C3369Ih.A1W(r3) == false) goto L5;
        this.A07.A0A().ABG();
        goto L5
    L19:
        throw new RuntimeException();
    }

    private void A0F(String r14) {
        if (TextUtils.isEmpty(r14) == false) goto L5;
        return;
    L5:
        C3502Nr r5 = new C3502Nr(this.A07, this.A0D.A6R(), this.A0H, this.A0B, this.A08, this.A06.A0y(), this.A0C);
        HashMap r4 = new HashMap();
        r4.put(A0B(86, 12, 26), A0B(98, 9, 123));
        r5.A07(this.A06.A12(), r14, r4);
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8S() {
        A0F(this.A06.A0x().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8T(String r1) {
        A0F(r1);
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A8X() {
        this.A0C.A43(this.A0D.A5s());
        Q7 serverSideRewardHandler = new Q7(this.A07, this.A0D, this.A06.A0T(), this.A0C);
        serverSideRewardHandler.A05();
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void A9K() {
        new Handler(Looper.getMainLooper()).post(new TM(this));
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r2, Bundle r3, C5V r4) {
        PB.A0B().incrementAndGet();
        r4.A0N(this.A00);
        this.A01 = r4;
        A0E();
        if (this.A06.A0x().A0P() == false) goto L6;
        A0C();
        return;
    L6:
        this.A0F.A0W();
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ABb() {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ABf() {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        r0.A0P();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ACL(boolean r2) {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        r0.A0R(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r2) {
        P3 r0 = this.A0E;
        if (r0 == null) goto L5;
        r0.A0S(r2);
    L5:
        if (r2 == false) goto L8;
        this.A0F.A0Q();
        return;
    L8:
        this.A0F.A0T();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r5) {
        P3 r0 = this.A0E;
        if (r0 == null) goto L5;
        r0.A0T(r5);
    L5:
        boolean r3 = this.A03;
        if (A0J[1].length() == 11) goto L16;
        A0J[5] = "5WCDyt3aDRAQqvSthuq2O6x8YHnGvtvN";
        if (r3 == false) goto L11;
        this.A03 = false;
        return;
    L11:
        if (r5 == false) goto L14;
        this.A0F.A0P();
        return;
    L14:
        this.A0F.A0Y();
        return;
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void AD8() {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        r0.A0Q();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADc(boolean r2) {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        r0.A0U(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADe(boolean r2) {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        r0.A0V(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void ADr(String r5) {
        String urlString = this.A06.A13(r5);
        if (urlString != null) goto L5;
        return;
    L5:
        C3428Kv.A0M(new C3428Kv(), this.A07, AbstractC3431Ky.A00(urlString), this.A06.A12());
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void AGY() {
        if (this.A05 == true) goto L6;
        this.A0H.A0U();
        this.A05 = true;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TD
    public final void close() {
        C5V r1 = this.A01;
        if (r1 != null) goto L5;
        return;
    L5:
        r1.finish(4);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A06.A12();
    }

    private ViewGroup getMediaView() {
        P3 r0 = this.A0E;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.A0F.A0O();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        if (C3369Ih.A1W(this.A07) == false) goto L5;
        this.A07.A0A().AGk(getMediaView());
    L5:
        P3 r0 = this.A0E;
        if (r0 == null) goto L8;
        r0.A0O();
    L8:
        this.A0A.A03();
        this.A08.A9X(this.A06.A12(), new C3493Ni().A02(this.A0B).A03(this.A0H).A05());
        this.A00 = null;
        this.A02 = null;
        this.A01 = null;
        PC.A04(this.A06.A0S());
        PB.A0B().decrementAndGet();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r2) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(r2);
    }

    public void setListener(MC r1) {
    }

    public void setRtfActionsJavascriptListener(PL r1) {
        this.A02 = r1;
    }
}
