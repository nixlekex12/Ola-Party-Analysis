package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30464o {
    public static byte[] A0I;
    public static String[] A0J;
    public int A00;
    public C4C A01;
    public AnonymousClass51 A02;
    public C3263Eb A03;
    public C5B A04;
    public C5B A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public boolean A0E;
    public boolean A0F;
    public final AnonymousClass59 A0G;
    public final AnonymousClass59 A0H;

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0I, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 75);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        byte[] r3 = {-2, 33, 33, 34, 33, -35, 19, 38, 34, 52, -35, 37, 30, 48, -35, 15, 34, 32, 54, 32, 41, 34, 47, 19, 38, 34, 52, -35, 30, 48, -35, 45, 30, 47, 34, 43, 49, -35, 31, 50, 49, -35, 51, 38, 34, 52, -35, 38, 48, -35, 43, 44, 49, -35, 30, -35, 47, 34, 30, 41, -35, 32, 37, 38, 41, 33, -21, -35, 18, 43, 35, 38, 41, 49, 34, 47, 34, 33, -35, 38, 43, 33, 34, 53, -9, -35, -5, 8, 8, 9, 14, -70, 7, 9, 16, -1, -70, -5, -70, -3, 2, 3, 6, -2, -70, 0, 12, 9, 7, -70, 8, 9, 8, -57, -1, 18, 3, 13, 14, 3, 8, 1, -70, 3, 8, -2, -1, 18, -44};
        String[] r2 = A0J;
        String r1 = r2[2];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L7;
        A0J[6] = "kyP20liVKsmkdJ";
        A0I = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    public abstract int A1d(int r1, C30534w r2, AnonymousClass53 r3);

    public abstract int A1e(int r1, C30534w r2, AnonymousClass53 r3);

    public abstract int A1f(AnonymousClass53 r1);

    public abstract int A1g(AnonymousClass53 r1);

    public abstract int A1h(AnonymousClass53 r1);

    public abstract int A1i(AnonymousClass53 r1);

    public abstract int A1j(AnonymousClass53 r1);

    public abstract int A1k(AnonymousClass53 r1);

    public abstract Parcelable A1l();

    public abstract View A1n(View r1, int r2, C30534w r3, AnonymousClass53 r4);

    public abstract C30474p A1o();

    public abstract void A1p(int r1);

    public abstract void A1q(int r1, int r2, AnonymousClass53 r3, InterfaceC30444m r4);

    public abstract void A1r(int r1, InterfaceC30444m r2);

    public abstract void A1s(Parcelable r1);

    public abstract void A1u(C30534w r1, AnonymousClass53 r2);

    public abstract void A1x(C3263Eb r1, AnonymousClass53 r2, int r3);

    public abstract boolean A1z();

    public abstract boolean A20();

    public abstract boolean A21();

    public abstract boolean A22();

    static {
        A0J = new String[]{"NGwI4w5wjKKwr8vIXUEBgcadgt82Mvhc", "UEWVJJvMFTFlt7hH7ERCIJOXwkHPD", "VrTEPZjwbsMyuvHOm", "2WwBzOWctlsBfaK16SO", "SN9IkStz5", "kDHla2kaeJhueA2usdy0jZceB2KGO", "Oz8ehwpCKAgd43CqPtwSSE9zN5", "pRsAYaXPUkY6EiG3qKZOmbtQ8"};
        A08();
    }

    public AbstractC30464o() {
        C3798Zg r2 = new C3798Zg(this);
        this.A0G = r2;
        C3797Zf r1 = new C3797Zf(this);
        this.A0H = r1;
        this.A04 = new C5B(r2);
        this.A05 = new C5B(r1);
        this.A09 = false;
        this.A07 = false;
        this.A06 = false;
        this.A0F = true;
        this.A0E = true;
    }

    public static int A00(int r1, int r2, int r3) {
        int mode = View.MeasureSpec.getMode(r1);
        int size = View.MeasureSpec.getSize(r1);
        switch(mode) {
            case -2147483648: goto L7;
            case 1073741824: goto L6;
            default: goto L4;
        };
    L4:
        int mode2 = Math.max(r2, r3);
        return mode2;
    L6:
        return size;
    L7:
        int mode3 = Math.max(r2, r3);
        return Math.min(size, mode3);
    }

    public static int A01(int r4, int r5, int r6, int r7, boolean r8) {
        int r9 = Math.max(0, r4 - r6);
        int r3 = 0;
        int resultMode = 0;
        if (r8 == false) goto L19;
        if (r7 < 0) goto L9;
        r3 = r7;
        String[] r2 = A0J;
        String r1 = r2[5];
        String r0 = r2[1];
        int resultSize = r1.length();
        int size = r0.length();
        if (resultSize != size) goto L8;
        A0J[6] = "ru0BYCJI67FO4KgBABZqajada";
        resultMode = 1073741824;
    L31:
        int size2 = View.MeasureSpec.makeMeasureSpec(r3, resultMode);
        return size2;
    L8:
        throw new RuntimeException();
    L9:
        if (r7 != (-1)) goto L17;
        switch(r5) {
            case -2147483648: goto L16;
            case 0: goto L12;
            case 1073741824: goto L16;
            default: goto L31;
        };
    L12:
        r3 = 0;
        int resultSize2 = A0J[3].length();
        if (resultSize2 == 28) goto L15;
        A0J[7] = "Nw";
        resultMode = 0;
        goto L31
    L15:
        resultMode = 0;
        goto L31
    L16:
        r3 = r9;
        resultMode = r5;
        goto L31
    L17:
        if (r7 != (-2)) goto L31;
        r3 = 0;
        resultMode = 0;
        goto L31
    L19:
        if (r7 < 0) goto L21;
        r3 = r7;
        resultMode = 1073741824;
        goto L31
    L21:
        if (r7 != (-1)) goto L23;
        r3 = r9;
        resultMode = r5;
        goto L31
    L23:
        if (r7 != (-2)) goto L31;
        r3 = r9;
        if (r5 != Integer.MIN_VALUE) goto L27;
    L28:
        resultMode = Integer.MIN_VALUE;
        goto L31
    L27:
        if (r5 == 1073741824) goto L28;
        resultMode = 0;
        goto L31
    }

    private final int A02(View r2) {
        return ((C30474p) r2.getLayoutParams()).A03.bottom;
    }

    private final int A03(View r2) {
        return ((C30474p) r2.getLayoutParams()).A03.left;
    }

    private final int A04(View r2) {
        return ((C30474p) r2.getLayoutParams()).A03.right;
    }

    private final int A05(View r2) {
        return ((C30474p) r2.getLayoutParams()).A03.top;
    }

    private final int A06(C30534w r2, AnonymousClass53 r3) {
        return 0;
    }

    private final void A09(int r2) {
        A0C(r2, A0t(r2));
    }

    private final void A0A(int r2) {
        View child = A0t(r2);
        if (child == null) goto L6;
        this.A01.A0D(r2);
        return;
    }

    private final void A0B(int r5, int r6) {
        View view = A0t(r5);
        if (view == null) goto L7;
        A09(r5);
        A0E(view, r6);
        return;
    L7:
        throw new IllegalArgumentException(A07(85, 44, 79) + r5 + this.A03.toString());
    }

    private void A0C(int r2, View r3) {
        this.A01.A0C(r2);
    }

    private final void A0D(View r2) {
        this.A01.A0F(r2);
    }

    private final void A0E(View r2, int r3) {
        A0F(r2, r3, (C30474p) r2.getLayoutParams());
    }

    private final void A0F(View r6, int r7, C30474p r8) {
        AnonymousClass56 r4 = C3263Eb.A0F(r6);
        if (r4.A0a() == false) goto L7;
        this.A03.A0t.A09(r4);
    L5:
        this.A01.A0H(r6, r7, r8, r4.A0a());
        return;
    L7:
        C5E r3 = this.A03.A0t;
        String[] r2 = A0J;
        String r1 = r2[5];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L10;
        A0J[0] = "mtQ3Ck4zhf6OC1ISSa3eadAcnNcPftbe";
        r3.A0A(r4);
        goto L5
    L10:
        throw new RuntimeException();
    }

    private void A0G(View r9, int r10, boolean r11) {
        AnonymousClass56 r3 = C3263Eb.A0F(r9);
        if (r11 == false) goto L5;
    L6:
        this.A03.A0t.A09(r3);
    L7:
        C30474p r5 = (C30474p) r9.getLayoutParams();
        if (r3.A0g() == true) goto L12;
        if (r3.A0b() == true) goto L12;
        ViewParent r7 = r9.getParent();
        C3263Eb r6 = this.A03;
        String[] r2 = A0J;
        if (r2[5].length() != r2[1].length()) goto L23;
        A0J[7] = "5ABI9jSeQ";
        if (r7 != r6) goto L32;
        int currentIndex = this.A01.A07(r9);
        if (r10 != (-1)) goto L29;
        r10 = this.A01.A05();
    L29:
        if (currentIndex == (-1)) goto L39;
        if (currentIndex == r10) goto L16;
        this.A03.A06.A0B(currentIndex, r10);
    L16:
        if (r5.A02 == false) goto L40;
        r3.A0H.invalidate();
        r5.A02 = false;
        return;
    L40:
        return;
    L39:
        throw new IllegalStateException(A07(0, 85, 114) + this.A03.indexOfChild(r9) + this.A03.A1H());
    L32:
        this.A01.A0I(r9, r10, false);
        r5.A01 = true;
        AnonymousClass51 r0 = this.A02;
        if (r0 == null) goto L16;
        if (r0.A0F() == false) goto L16;
        this.A02.A0C(r9);
        goto L16
    L23:
        throw new RuntimeException();
    L12:
        if (r3.A0b() == false) goto L19;
        r3.A0S();
    L14:
        this.A01.A0H(r9, r10, r9.getLayoutParams(), false);
        goto L16
    L19:
        r3.A0O();
        goto L14
    L5:
        if (r3.A0a() == true) goto L6;
        this.A03.A0t.A0A(r3);
        goto L7
    }

    private final void A0H(View r1, Rect r2) {
        C3263Eb.A0o(r1, r2);
    }

    public static /* synthetic */ void A0I(AbstractC30464o r0, AnonymousClass51 r1) {
        r0.A0M(r1);
    }

    private void A0J(C30534w r3, int r4, View r5) {
        AnonymousClass56 r1 = C3263Eb.A0F(r5);
        if (r1.A0f() == false) goto L6;
        return;
    L6:
        if (r1.A0Z() == true) goto L8;
    L13:
        A09(r4);
        r3.A0S(r5);
        this.A03.A0t.A0C(r1);
        return;
    L8:
        if (r1.A0a() == true) goto L13;
        if (this.A03.A04.A0A() == true) goto L13;
        A0A(r4);
        r3.A0X(r1);
    }

    private final void A0K(C30534w r6, AnonymousClass53 r7, AccessibilityEvent r8) {
        C3263Eb r4 = this.A03;
        if (r4 == null) goto L5;
        if (r8 == null) goto L28;
        boolean r3 = true;
        if (A0J[6].length() == 1) goto L27;
        String[] r2 = A0J;
        r2[2] = "A1LbQwkKC8kdEmdjm";
        r2[4] = "mpAFCzQjd";
        if (r4.canScrollVertically(1) == false) goto L11;
    L16:
        r8.setScrollable(r3);
        if (A0J[7].length() == 8) goto L23;
        A0J[0] = "LKoEdNrfwYhRE769hHSL4lsoF7TmWWKx";
        if (this.A03.A04 == null) goto L29;
    L20:
        r8.setItemCount(this.A03.A04.A0E());
        return;
    L29:
        return;
    L23:
        if (this.A03.A04 != null) goto L20;
        return;
    L11:
        if (this.A03.canScrollVertically(-1) == true) goto L16;
        if (this.A03.canScrollHorizontally(-1) == true) goto L16;
        if (this.A03.canScrollHorizontally(1) == true) goto L16;
        r3 = false;
        goto L16
    L27:
        throw new RuntimeException();
    L28:
        return;
    }

    private final void A0L(C30534w r5, AnonymousClass53 r6, C30253s r7) {
        if (this.A03.canScrollVertically(-1) == false) goto L5;
    L6:
        r7.A0N(Segment.SIZE);
        r7.A0R(true);
    L8:
        if (this.A03.canScrollVertically(1) == false) goto L10;
    L11:
        r7.A0N(4096);
        String[] r2 = A0J;
        String r1 = r2[5];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L14;
        String[] r3 = A0J;
        r3[2] = "WKK7ZU1nOyoZ4isR3";
        r3[4] = "S1xUaVTVF";
        r7.A0R(true);
    L16:
        C30223p collectionInfo = C30223p.A00(A0r(r5, r6), A0q(r5, r6), A0P(r5, r6), A06(r5, r6));
        r7.A0P(collectionInfo);
        return;
    L14:
        throw new RuntimeException();
    L10:
        if (this.A03.canScrollHorizontally(1) == false) goto L16;
    L5:
        if (this.A03.canScrollHorizontally(-1) == false) goto L8;
        goto L6
    }

    private void A0M(AnonymousClass51 r2) {
        if (this.A02 != r2) goto L6;
        this.A02 = null;
        return;
    }

    private final boolean A0N() {
        AnonymousClass51 r0 = this.A02;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A0F() == false) goto L8;
        return true;
    }

    public static boolean A0O(int r4, int r5, int r6) {
        int r3 = View.MeasureSpec.getMode(r5);
        int r2 = View.MeasureSpec.getSize(r5);
        if (r6 <= 0) goto L7;
        if (r4 == r6) goto L7;
        return false;
    L7:
        switch(r3) {
            case -2147483648: goto L13;
            case 0: goto L12;
            case 1073741824: goto L9;
            default: goto L8;
        };
    L8:
        return false;
    L9:
        if (r2 != r4) goto L16;
        return true;
    L16:
        return false;
    L12:
        return true;
    L13:
        if (r2 < r4) goto L17;
        return true;
    L17:
        return false;
    }

    private final boolean A0P(C30534w r2, AnonymousClass53 r3) {
        return false;
    }

    private final boolean A0Q(C30534w r8, AnonymousClass53 r9, int r10, Bundle r11) {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return false;
    L5:
        int r5 = 0;
        int r4 = 0;
        switch(r10) {
            case 4096: goto L17;
            case 8192: goto L11;
            default: goto L7;
        };
    L7:
        if (r5 != 0) goto L22;
        if (r4 != 0) goto L22;
        return false;
    L22:
        C3263Eb r3 = this.A03;
        if (A0J[7].length() == 8) goto L27;
        A0J[7] = "6TTpYbQ6a4";
        r3.scrollBy(r4, r5);
        return true;
    L27:
        throw new RuntimeException();
    L11:
        if (r0.canScrollVertically(-1) == false) goto L14;
        r5 = -((A0X() - A0g()) - A0d());
    L14:
        if (this.A03.canScrollHorizontally(-1) == false) goto L7;
        r4 = -((A0h() - A0e()) - A0f());
        goto L7
    L17:
        if (r0.canScrollVertically(1) == false) goto L20;
        r5 = (A0X() - A0g()) - A0d();
    L20:
        if (this.A03.canScrollHorizontally(1) == false) goto L7;
        r4 = (A0h() - A0e()) - A0f();
        goto L7
    }

    private final boolean A0R(C30534w r2, AnonymousClass53 r3, View r4, int r5, Bundle r6) {
        return false;
    }

    private boolean A0S(C3263Eb r9, int r10, int r11) {
        View r7 = r9.getFocusedChild();
        if (r7 != null) goto L5;
        return false;
    L5:
        int parentBottom = A0e();
        int parentRight = A0g();
        int parentTop = A0h();
        int parentTop2 = parentTop - A0f();
        int parentLeft = A0X();
        int parentLeft2 = parentLeft - A0d();
        Rect r1 = this.A03.A0p;
        A0H(r7, r1);
        if ((r1.left - r10) < parentTop2) goto L8;
    L13:
        return false;
    L8:
        if ((r1.right - r10) <= parentBottom) goto L13;
        if ((r1.top - r11) >= parentLeft2) goto L13;
        if ((r1.bottom - r11) <= parentRight) goto L13;
        if (A0J[3].length() == 28) goto L19;
        A0J[0] = "D1nd79aIos3YYe4Hq7EzCaafqnQh2NEe";
        return true;
    L19:
        throw new RuntimeException();
    }

    @Deprecated
    private final boolean A0T(C3263Eb r2, View r3, View r4) {
        if (A0N() == false) goto L5;
    L6:
        return true;
    L5:
        if (r2.A1q() == true) goto L6;
        return false;
    }

    private int[] A0U(View r15, Rect r16) {
        int[] r4 = new int[2];
        int offScreenRight = A0e();
        int offScreenTop = A0g();
        int dy = A0h() - A0f();
        int offScreenLeft = A0X() - A0d();
        int childBottom = (r15.getLeft() + r16.left) - r15.getScrollX();
        int childRight = (r15.getTop() + r16.top) - r15.getScrollY();
        int childTop = r16.width() + childBottom;
        int parentLeft = r16.height();
        int childLeft = Math.min(0, childBottom - offScreenRight);
        int parentBottom = Math.min(0, childRight - offScreenTop);
        int parentTop = Math.max(0, childTop - dy);
        int parentLeft2 = Math.max(0, (parentLeft + childRight) - offScreenLeft);
        if (A0a() != 1) goto L12;
        if (parentTop == 0) goto L11;
    L5:
        if (parentBottom == 0) goto L10;
    L6:
        r4[0] = parentTop;
        r4[1] = parentBottom;
        if (A0J[0].charAt(31) == 'p') goto L16;
        A0J[0] = "97vXAXgJ0WxvI5IvBZpOR2Ky1DZNuVnu";
        return r4;
    L16:
        throw new RuntimeException();
    L10:
        parentBottom = Math.min(childRight - offScreenTop, parentLeft2);
        goto L6
    L11:
        parentTop = Math.max(childLeft, childTop - dy);
        goto L5
    L12:
        if (childLeft == 0) goto L14;
        parentTop = childLeft;
        goto L5
    L14:
        parentTop = Math.min(childBottom - offScreenRight, parentTop);
        goto L5
    }

    public final int A0V() {
        return -1;
    }

    public final int A0W() {
        C4C r0 = this.A01;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.A05();
    }

    public final int A0X() {
        return this.A0A;
    }

    public final int A0Y() {
        return this.A0B;
    }

    public final int A0Z() {
        C3263Eb r0 = this.A03;
        if (r0 == null) goto L9;
        AbstractC30344c a = r0.getAdapter();
    L5:
        if (a != null) goto L7;
        return 0;
    L7:
        return a.A0E();
    L9:
        a = null;
        goto L5
    }

    public final int A0a() {
        return C3T.A01(this.A03);
    }

    public final int A0b() {
        return C3T.A02(this.A03);
    }

    public final int A0c() {
        return C3T.A03(this.A03);
    }

    public final int A0d() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getPaddingBottom();
    }

    public final int A0e() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getPaddingLeft();
    }

    public final int A0f() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getPaddingRight();
    }

    public final int A0g() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getPaddingTop();
    }

    public final int A0h() {
        return this.A0C;
    }

    public final int A0i() {
        return this.A0D;
    }

    public final int A0j(View r3) {
        return r3.getBottom() + A02(r3);
    }

    public final int A0k(View r3) {
        return r3.getLeft() - A03(r3);
    }

    public final int A0l(View r4) {
        Rect r2 = ((C30474p) r4.getLayoutParams()).A03;
        return (r4.getMeasuredHeight() + r2.top) + r2.bottom;
    }

    public final int A0m(View r4) {
        Rect r2 = ((C30474p) r4.getLayoutParams()).A03;
        return (r4.getMeasuredWidth() + r2.left) + r2.right;
    }

    public final int A0n(View r3) {
        return r3.getRight() + A04(r3);
    }

    public final int A0o(View r3) {
        return r3.getTop() - A05(r3);
    }

    public final int A0p(View r2) {
        return ((C30474p) r2.getLayoutParams()).A00();
    }

    public int A0q(C30534w r3, AnonymousClass53 r4) {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
    L6:
        return 1;
    L5:
        if (r0.A04 == null) goto L6;
        if (A20() == true) goto L10;
        return 1;
    L10:
        return this.A03.A04.A0E();
    }

    public int A0r(C30534w r3, AnonymousClass53 r4) {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
    L6:
        return 1;
    L5:
        if (r0.A04 == null) goto L6;
        if (A21() == true) goto L10;
        return 1;
    L10:
        return this.A03.A04.A0E();
    }

    public final View A0s() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
        return null;
    L5:
        View r3 = r0.getFocusedChild();
        String[] r2 = A0J;
        String r1 = r2[5];
        String r4 = r2[1];
        if (r1.length() != r4.length()) goto L8;
        A0J[3] = "iiKud1wfkCloFGZ1U";
        if (r3 == null) goto L15;
        C4C r5 = this.A01;
        String[] r6 = A0J;
        String r7 = r6[5];
        String r8 = r6[1];
        if (r7.length() == r8.length()) goto L16;
        A0J[0] = "7ET4ZuKdeEmot2qkcvXky1gJdqYIXUUX";
        if (r5.A0K(r3) == true) goto L15;
    L19:
        return r3;
    L16:
        A0J[7] = "xPYIlKgRfeB9qWlMIQGlIgoODb";
        if (r5.A0K(r3) == false) goto L19;
    L15:
        return null;
    L8:
        throw new RuntimeException();
    }

    public final View A0t(int r2) {
        C4C r0 = this.A01;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.A09(r2);
    }

    public final View A0u(View r2, int r3) {
        return null;
    }

    public C30474p A0v(Context r2, AttributeSet r3) {
        return new C30474p(r2, r3);
    }

    public C30474p A0w(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof C30474p) == false) goto L7;
        return new C30474p((C30474p) r2);
    L7:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new C30474p((ViewGroup.MarginLayoutParams) r2);
    L11:
        return new C30474p(r2);
    }

    public final void A0x() {
        AnonymousClass51 r0 = this.A02;
        if (r0 == null) goto L6;
        r0.A09();
        return;
    }

    public final void A0y() {
        C3263Eb r0 = this.A03;
        if (r0 == null) goto L6;
        r0.requestLayout();
        return;
    }

    public final void A0z(int r2) {
        C3263Eb r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A1T(r2);
        return;
    }

    public final void A10(int r2) {
        C3263Eb r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A1U(r2);
        return;
    }

    public final void A11(int r3, int r4) {
        this.A0C = View.MeasureSpec.getSize(r3);
        int r0 = View.MeasureSpec.getMode(r3);
        this.A0D = r0;
        if (r0 == 0) goto L5;
    L7:
        this.A0A = View.MeasureSpec.getSize(r4);
        int r1 = View.MeasureSpec.getMode(r4);
        this.A0B = r1;
        if (r1 == 0) goto L10;
        return;
    L10:
        if (C3263Eb.A1B == true) goto L14;
        this.A0A = 0;
        return;
    L14:
        return;
    L5:
        if (C3263Eb.A1B == true) goto L7;
        this.A0C = 0;
        goto L7
    }

    public final void A12(int r10, int r11) {
        int r8 = A0W();
        if (r8 != 0) goto L6;
        this.A03.A1a(r10, r11);
        return;
    L6:
        int r6 = Integer.MAX_VALUE;
        int i = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxX = Integer.MIN_VALUE;
        int r7 = 0;
    L7:
        if (r7 >= r8) goto L21;
        View r2 = A0t(r7);
        Rect r1 = this.A03.A0p;
        A0H(r2, r1);
        int count = r1.left;
        if (count >= r6) goto L11;
        r6 = r1.left;
    L11:
        int count2 = r1.right;
        if (count2 <= maxY) goto L14;
        maxY = r1.right;
    L14:
        int count3 = r1.top;
        if (count3 >= i) goto L17;
        i = r1.top;
    L17:
        int count4 = r1.bottom;
        if (count4 <= maxX) goto L20;
        maxX = r1.bottom;
    L20:
        r7 = r7 + 1;
        goto L7
    L21:
        this.A03.A0p.set(r6, i, maxY, maxX);
        String[] r3 = A0J;
        String r4 = r3[2];
        String r0 = r3[4];
        int minX = r4.length();
        int count5 = r0.length();
        if (minX == count5) goto L26;
        String[] r5 = A0J;
        r5[2] = "hT857kPIBtMq0qM94";
        r5[4] = "qfhhOTku3";
        A15(this.A03.A0p, r10, r11);
        return;
    L26:
        throw new RuntimeException();
    }

    public final void A13(int r2, int r3) {
        C3263Eb.A0v(this.A03, r2, r3);
    }

    public final void A14(int r2, C30534w r3) {
        View view = A0t(r2);
        A0A(r2);
        r3.A0T(view);
    }

    public void A15(Rect r4, int r5, int r6) {
        int usedHeight = (r4.width() + A0e()) + A0f();
        int r2 = r4.height();
        int usedWidth = A0g();
        int r3 = r2 + usedWidth;
        int usedWidth2 = A0d();
        int width = r3 + usedWidth2;
        int usedWidth3 = A0c();
        int usedHeight2 = A00(r5, usedHeight, usedWidth3);
        int usedWidth4 = A0b();
        A13(usedHeight2, A00(r6, width, usedWidth4));
    }

    public final void A16(View r2) {
        A18(r2, -1);
    }

    public final void A17(View r2) {
        A19(r2, -1);
    }

    public final void A18(View r2, int r3) {
        A0G(r2, r3, true);
    }

    public final void A19(View r2, int r3) {
        A0G(r2, r3, false);
    }

    public final void A1A(View r8, int r9, int r10) {
        C30474p r6 = (C30474p) r8.getLayoutParams();
        Rect r2 = this.A03.A1D(r8);
        int r11 = r9 + (r2.left + r2.right);
        int r12 = r10 + (r2.top + r2.bottom);
        int r5 = A01(A0h(), A0i(), (((A0e() + A0f()) + r6.leftMargin) + r6.rightMargin) + r11, r6.width, A20());
        int r4 = A0X();
        int r3 = A0Y();
        int widthSpec = A0g();
        int r1 = A01(r4, r3, (((widthSpec + A0d()) + r6.topMargin) + r6.bottomMargin) + r12, r6.height, A21());
        if (A1W(r8, r5, r1, r6) == false) goto L6;
        r8.measure(r5, r1);
        return;
    }

    public final void A1B(View r6, int r7, int r8, int r9, int r10) {
        C30474p r4 = (C30474p) r6.getLayoutParams();
        Rect r3 = r4.A03;
        r6.layout((r3.left + r7) + r4.leftMargin, (r3.top + r8) + r4.topMargin, (r9 - r3.right) - r4.rightMargin, (r10 - r3.bottom) - r4.bottomMargin);
    }

    public final void A1C(View r4, C30253s r5) {
        AnonymousClass56 r2 = C3263Eb.A0F(r4);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.A0a() == false) goto L7;
        return;
    L7:
        if (this.A01.A0K(r2.A0H) == true) goto L12;
        A1K(this.A03.A0r, this.A03.A0s, r4, r5);
        return;
    }

    public final void A1D(View r1, C30534w r2) {
        A0D(r1);
        r2.A0T(r1);
    }

    public final void A1E(View r8, boolean r9, Rect r10) {
        if (r9 == false) goto L14;
        Rect r5 = ((C30474p) r8.getLayoutParams()).A03;
        r10.set(-r5.left, -r5.top, r8.getWidth() + r5.right, r8.getHeight() + r5.bottom);
    L5:
        if (this.A03 == null) goto L16;
        Matrix r1 = r8.getMatrix();
        if (r1 == null) goto L16;
        if (r1.isIdentity() == true) goto L16;
        RectF r6 = this.A03.A0q;
        r6.set(r10);
        r1.mapRect(r6);
        int r7 = (int) Math.floor(r6.left);
        int r4 = (int) Math.floor(r6.top);
        float r3 = r6.right;
        String[] r2 = A0J;
        if (r2[5].length() != r2[1].length()) goto L13;
        A0J[7] = "WbBFuKAltYM";
        r10.set(r7, r4, (int) Math.ceil(r3), (int) Math.ceil(r6.bottom));
        goto L16
    L13:
        throw new RuntimeException();
    L16:
        r10.offset(r8.getLeft(), r8.getTop());
        return;
    L14:
        r10.set(0, 0, r8.getWidth(), r8.getHeight());
        goto L5
    }

    public final void A1F(C30253s r3) {
        A0L(this.A03.A0r, this.A03.A0s, r3);
    }

    public final void A1G(C30534w r7) {
        int r5 = r7.A0E();
        int r4 = r5 - 1;
    L3:
        if (r4 < 0) goto L14;
        View r3 = r7.A0F(r4);
        AnonymousClass56 r2 = C3263Eb.A0F(r3);
        if (r2.A0f() == true) goto L6;
        r2.A0X(false);
        if (r2.A0c() == false) goto L11;
        this.A03.removeDetachedView(r3, false);
    L11:
        if (this.A03.A05 == null) goto L13;
        this.A03.A05.A0K(r2);
    L13:
        r2.A0X(true);
        r7.A0R(r3);
    L6:
        r4 = r4 - 1;
        goto L3
    L14:
        r7.A0L();
        if (r5 <= 0) goto L21;
        this.A03.invalidate();
        return;
    }

    public final void A1H(C30534w r3) {
        int childCount = A0W();
        int i = childCount - 1;
    L3:
        if (i < 0) goto L5;
        A0J(r3, i, A0t(i));
        i = i - 1;
        goto L3
    }

    public final void A1I(C30534w r3) {
        int r1 = A0W() - 1;
    L3:
        if (r1 < 0) goto L8;
        if (C3263Eb.A0F(A0t(r1)).A0f() == true) goto L7;
        A14(r1, r3);
    L7:
        r1 = r1 - 1;
        goto L3
    }

    public void A1J(C30534w r2, AnonymousClass53 r3, int r4, int r5) {
        this.A03.A1a(r4, r5);
    }

    public void A1K(C30534w r10, AnonymousClass53 r11, View r12, C30253s r13) {
        if (A21() == false) goto L13;
        int r3 = A0p(r12);
    L6:
        if (A20() == false) goto L12;
        int r5 = A0p(r12);
    L8:
        String[] r2 = A0J;
        String r1 = r2[5];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L11;
        A0J[3] = "h476R5jl";
        C30233q itemInfo = C30233q.A00(r3, 1, r5, 1, false, false);
        r13.A0Q(itemInfo);
        return;
    L11:
        throw new RuntimeException();
    L12:
        r5 = 0;
        goto L8
    L13:
        r3 = 0;
        goto L6
    }

    public final void A1L(AnonymousClass51 r2) {
        AnonymousClass51 r0 = this.A02;
        if (r0 == null) goto L8;
        if (r2 == r0) goto L8;
        if (r0.A0F() == false) goto L8;
        this.A02.A09();
    L8:
        this.A02 = r2;
        r2.A0D(this.A03, this);
    }

    public void A1M(C3263Eb r1) {
    }

    public final void A1N(C3263Eb r2) {
        this.A07 = true;
    }

    public final void A1O(C3263Eb r4) {
        A11(View.MeasureSpec.makeMeasureSpec(r4.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r4.getHeight(), 1073741824));
    }

    public final void A1P(C3263Eb r2) {
        if (r2 != null) goto L6;
        this.A03 = null;
        this.A01 = null;
        this.A0C = 0;
        this.A0A = 0;
    L4:
        this.A0D = 1073741824;
        this.A0B = 1073741824;
        return;
    L6:
        this.A03 = r2;
        this.A01 = r2.A01;
        this.A0C = r2.getWidth();
        this.A0A = r2.getHeight();
        goto L4
    }

    public final void A1Q(C3263Eb r2, C30534w r3) {
        this.A07 = false;
        A1w(r2, r3);
    }

    public final void A1R(boolean r1) {
        this.A06 = r1;
    }

    public final boolean A1S() {
        int r3 = A0W();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L11;
        ViewGroup.LayoutParams r1 = A0t(r2).getLayoutParams();
        int childCount = r1.width;
        if (childCount >= 0) goto L10;
        int childCount2 = r1.height;
        if (childCount2 >= 0) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }

    public final boolean A1T() {
        C3263Eb r0 = this.A03;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A0B == false) goto L8;
        return true;
    }

    public final boolean A1U() {
        return this.A0E;
    }

    public final boolean A1V(int r3, Bundle r4) {
        return A0Q(this.A03.A0r, this.A03.A0s, r3, r4);
    }

    public final boolean A1W(View r3, int r4, int r5, C30474p r6) {
        if (r3.isLayoutRequested() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.A0F == false) goto L10;
        if (A0O(r3.getWidth(), r4, r6.width) == false) goto L10;
        if (A0O(r3.getHeight(), r5, r6.height) == false) goto L10;
        return false;
    }

    public final boolean A1X(View r7, int r8, Bundle r9) {
        return A0R(this.A03.A0r, this.A03.A0s, r7, r8, r9);
    }

    public boolean A1Y(C30474p r2) {
        if (r2 == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A1Z(C3263Eb r7, View r8, Rect r9, boolean r10) {
        return A1a(r7, r8, r9, r10, false);
    }

    public final boolean A1a(C3263Eb r6, View r7, Rect r8, boolean r9, boolean r10) {
        int[] scrollAmount = A0U(r7, r8);
        int r3 = scrollAmount[0];
        int r1 = scrollAmount[1];
        if (r10 == true) goto L5;
    L6:
        if (r3 != 0) goto L8;
        if (r1 != 0) goto L8;
    L12:
        return false;
    L8:
        if (r9 == false) goto L11;
        r6.scrollBy(r3, r1);
    L10:
        return true;
    L11:
        r6.A1c(r3, r1);
        goto L10
    L5:
        if (A0S(r6, r3, r1) == false) goto L12;
        goto L6
    }

    public final boolean A1b(C3263Eb r2, AnonymousClass53 r3, View r4, View r5) {
        return A0T(r2, r4, r5);
    }

    public final boolean A1c(C3263Eb r2, ArrayList<View> views, int r4, int r5) {
        return false;
    }

    public View A1m(int r6) {
        int r4 = A0W();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L16;
        View child = A0t(r3);
        AnonymousClass56 r1 = C3263Eb.A0F(child);
        if (r1 == null) goto L6;
        int childCount = r1.A0I();
        if (childCount != r6) goto L6;
        if (r1.A0f() == true) goto L6;
        if (this.A03.A0s.A07() == true) goto L15;
        if (r1.A0a() == true) goto L6;
    L15:
        return child;
    L6:
        r3 = r3 + 1;
        goto L3
    L16:
        return null;
    }

    public void A1t(AccessibilityEvent r3) {
        A0K(this.A03.A0r, this.A03.A0s, r3);
    }

    public void A1v(AnonymousClass53 r1) {
    }

    public void A1w(C3263Eb r1, C30534w r2) {
    }

    public void A1y(String r2) {
        C3263Eb r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A1l(r2);
        return;
    }
}
