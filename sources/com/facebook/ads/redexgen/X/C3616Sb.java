package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3616Sb extends AbstractC30514t {
    public static byte[] A0H;
    public static String[] A0I;
    public float A00;
    public int A01;
    public InterfaceC3526Op A02;
    public InterfaceC3528Or A03;
    public RE A04;
    public List<C3552Pp> A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C3806Zo A0C;
    public final AnonymousClass51 A0D;
    public final InterfaceC3529Os A0E;
    public final InterfaceC3530Ot A0F;
    public final Set<Integer> A0G;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0H, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0H = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, 29, 4, 7, 16, 17, 18, 29, 20, 7, 2, 3, 13, 29, 14, -1, 16, -1, 11, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A0I = new String[]{"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};
        A08();
    }

    public C3616Sb(C30243r r3, int r4, List<C3552Pp> r5, RE r6, Bundle r7) {
        this.A0G = new HashSet();
        this.A08 = true;
        this.A06 = true;
        this.A07 = true;
        this.A01 = -1;
        this.A00 = 0.0f;
        this.A0F = new C3619Se(this);
        this.A03 = new C3618Sd(this);
        this.A0E = new C3617Sc(this);
        this.A0C = r3.getLayoutManager();
        this.A0A = r4;
        this.A05 = r5;
        this.A04 = r6;
        this.A0D = new C3805Zn(r3.getContext());
        this.A0B = r3.getContext();
        r3.A1f(this);
        A0D(r7);
    }

    private TS A03(int r2, int r3) {
        return A04(r2, r3, true);
    }

    private TS A04(int r7, int r8, boolean r9) {
        TS r5 = null;
    L3:
        if (r7 > r8) goto L30;
        TS r3 = (TS) this.A0C.A1m(r7);
        if (r3 == null) goto L8;
        if (r3.A17() == true) goto L38;
        boolean r4 = A0a(r3);
        int i = A0I[2].length();
        if (i != 16) goto L13;
        A0I[0] = "";
        if (r5 != null) goto L26;
        if (r3.A18() == false) goto L26;
        if (r4 == false) goto L26;
        if (this.A0G.contains(Integer.valueOf(r7)) == true) goto L26;
        if (r9 == true) goto L23;
    L24:
        r5 = r3;
        goto L26
    L23:
        if (A0I(r3, this.A0A) == true) goto L24;
    L26:
        if (r3.A18() == false) goto L29;
        if (r4 == true) goto L29;
        A0C(r7, false);
    L29:
        r7 = r7 + 1;
        goto L3
    L13:
        throw new RuntimeException();
    L38:
        return null;
    L8:
        return null;
    L30:
        return r5;
    }

    private void A06() {
        if (this.A07 == true) goto L5;
        return;
    L5:
        int lastVisibleItem = this.A0C.A24();
        int firstVisibleItem = this.A0C.A25();
        TS r0 = A03(lastVisibleItem, firstVisibleItem);
        if (r0 == null) goto L9;
        r0.A15();
        return;
    }

    private void A07() {
        int r1 = this.A0C.A23();
        if (r1 == (-1)) goto L8;
        int curPos = this.A05.size();
        if (r1 >= (curPos - 1)) goto L9;
        int curPos2 = r1 + 1;
        A0U(curPos2);
        return;
    L9:
        return;
    }

    private void A09(int r4) {
        TS r1 = A04(r4 + 1, this.A0C.A25(), false);
        if (r1 == null) goto L6;
        r1.A15();
        A0U(((Integer) r1.getTag(-1593835536)).intValue());
        return;
    }

    private void A0A(int r1, int r2) {
    L2:
        if (r1 > r2) goto L4;
        A0T(r1);
        r1 = r1 + 1;
        goto L2
    }

    private final void A0B(int r1, int r2) {
        A0S(r1);
        A0S(r2);
    }

    private void A0C(int r3, boolean r4) {
        if (r4 == false) goto L5;
        this.A0G.add(Integer.valueOf(r3));
        return;
    L5:
        this.A0G.remove(Integer.valueOf(r3));
    }

    private void A0D(Bundle r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.A00 = r5.getFloat(A05(43, 18, 39), 0.0f);
        this.A07 = r5.getBoolean(A05(0, 23, 39), true);
        this.A08 = r5.getBoolean(A05(23, 20, 64), true);
    }

    public static /* synthetic */ void A0E(C3616Sb r0) {
        r0.A07();
    }

    public static /* synthetic */ void A0F(C3616Sb r0, int r1) {
        r0.A09(r1);
    }

    public static /* synthetic */ void A0G(C3616Sb r0, int r1, boolean r2) {
        r0.A0C(r1, r2);
    }

    private boolean A0H() {
        if (this.A0A != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean A0I(OL r7, int r8) {
        if (r8 != 2) goto L8;
        int r3 = LD.A03.widthPixels;
        if (A0I[5].charAt(29) != '5') goto L7;
        A0I[0] = "Sny8hSa0LYjBAej7q";
        int allowedAreaMaxX = r3 - 1;
    L10:
        if (r8 != 2) goto L18;
        int furthestX = 1;
    L12:
        float r1 = r7.getX();
        int allowedAreaMinX = r7.getWidth();
        if (((int) (r1 + allowedAreaMinX)) <= allowedAreaMaxX) goto L15;
    L17:
        return false;
    L15:
        if (r7.getX() < furthestX) goto L17;
        return true;
    L18:
        int r2 = LD.A03.widthPixels;
        int allowedAreaMinX2 = r7.getWidth();
        furthestX = (int) (((r2 - allowedAreaMinX2) * 0.7f) / 2.0f);
        goto L12
    L7:
        throw new RuntimeException();
    L8:
        allowedAreaMaxX = (int) (((r7.getWidth() + LD.A03.widthPixels) * 1.3f) / 2.0f);
        goto L10
    }

    private boolean A0J(TS r3) {
        if (this.A08 == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.A18() == false) goto L8;
        this.A08 = false;
        return true;
    }

    public static /* synthetic */ boolean A0K(C3616Sb r0) {
        return r0.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30514t
    public void A0L(C3263Eb r2, int r3) {
        super.A0L(r2, r3);
        if (r3 != 0) goto L6;
        this.A09 = true;
        A06();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30514t
    public void A0M(C3263Eb r3, int r4, int r5) {
        super.A0M(r3, r4, r5);
        this.A09 = false;
        if (this.A06 == false) goto L5;
        this.A09 = true;
        A06();
        this.A06 = false;
    L5:
        int lastVisibleItem = this.A0C.A24();
        int firstVisibleItem = this.A0C.A25();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0V(lastVisibleItem, firstVisibleItem, r4);
    }

    public final InterfaceC3528Or A0N() {
        return this.A03;
    }

    public final InterfaceC3529Os A0O() {
        return this.A0E;
    }

    public final InterfaceC3530Ot A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int r3 = this.A0C.A24();
        int i = this.A0C.A25();
    L3:
        if (r3 > i) goto L17;
        if (r3 < 0) goto L18;
        TS r1 = (TS) this.A0C.A1m(r3);
        if (r1 == null) goto L11;
        if (r1.A17() == false) goto L11;
        this.A01 = r3;
        r1.A14();
        return;
    L11:
        r3 = r3 + 1;
        goto L3
    L18:
        return;
    }

    public final void A0R() {
        TS r1 = (TS) this.A0C.A1m(this.A01);
        if (r1 != null) goto L5;
        return;
    L5:
        if (this.A01 < 0) goto L9;
        r1.A15();
        return;
    }

    public final void A0S(int r6) {
        TS r4 = (TS) this.A0C.A1m(r6);
        if (r4 != null) goto L5;
        return;
    L5:
        if (A0a(r4) == true) goto L13;
        String[] r2 = A0I;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L11;
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0Z(r4, false);
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A0T(int r4) {
        TS r2 = (TS) this.A0C.A1m(r4);
        if (r2 != null) goto L6;
        return;
    L6:
        if (A0a(r2) == false) goto L9;
        A0Z(r2, true);
    L9:
        if (A0J(r2) == false) goto L18;
        List<C3552Pp> r1 = this.A05;
        if (r1 == null) goto L19;
        C3552Pp r0 = r1.get(((Integer) r2.getTag(-1593835536)).intValue());
        InterfaceC3530Ot r3 = this.A0F;
        if (r0.A03().A0D().A09() == false) goto L17;
        float r5 = 0.0f;
    L15:
        r3.setVolume(r5);
        return;
    L17:
        r5 = 1.0f;
        goto L15
    L19:
        return;
    }

    public final void A0U(int r3) {
        this.A0D.A0A(r3);
        this.A0C.A1L(this.A0D);
    }

    public final void A0V(int r3, int r4, int r5) {
        if (A0H() == true) goto L5;
        return;
    L5:
        if (this.A02 == null) goto L14;
        int recomputeFrom = this.A0C.A23();
        if (recomputeFrom == (-1)) goto L11;
    L9:
        this.A02.AGp(recomputeFrom);
        return;
    L11:
        if (r5 >= 0) goto L13;
        recomputeFrom = r3;
        goto L9
    L13:
        recomputeFrom = r4;
        goto L9
    }

    public final void A0W(Bundle r4) {
        r4.putFloat(A05(43, 18, 39), this.A00);
        r4.putBoolean(A05(0, 23, 39), this.A07);
        r4.putBoolean(A05(23, 20, 64), this.A08);
    }

    public void A0X(View r2, boolean r3) {
        if (r3 == false) goto L6;
        float r0 = 1.0f;
    L4:
        r2.setAlpha(r0);
        return;
    L6:
        r0 = 0.5f;
        goto L4
    }

    public final void A0Y(InterfaceC3526Op r1) {
        this.A02 = r1;
    }

    public void A0Z(TS r5, boolean r6) {
        if (A0H() == false) goto L5;
        A0X(r5, r6);
    L5:
        if (r6 == true) goto L14;
        boolean r3 = r5.A17();
        String[] r2 = A0I;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L13;
        A0I[2] = "slnyAJQBNPORwedJ";
        if (r3 == false) goto L15;
        r5.A14();
        return;
    L15:
        return;
    L13:
        throw new RuntimeException();
    }

    public boolean A0a(View r3) {
        Rect rect = new Rect();
        r3.getGlobalVisibleRect(rect);
        if ((rect.width() / r3.getWidth()) < 0.15f) goto L6;
        return true;
    L6:
        return false;
    }
}
