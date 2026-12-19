package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$DecorView;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30143h extends ViewGroup {
    public static byte[] A0s;
    public static String[] A0t;
    public static final int[] A0u = null;
    public static final Interpolator A0v = null;
    public static final C30133g A0w = null;
    public static final Comparator<C3Z> A0x = null;
    public int A00;
    public C3E A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public Drawable A0S;
    public Parcelable A0T;
    public VelocityTracker A0U;
    public EdgeEffect A0V;
    public EdgeEffect A0W;
    public Scroller A0X;
    public InterfaceC30093c A0Y;
    public C30113e A0Z;
    public ClassLoader A0a;
    public ArrayList<View> A0b;
    public List<ViewPager.OnAdapterChangeListener> A0c;
    public List<InterfaceC30093c> A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public final Rect A0o;
    public final C3Z A0p;
    public final Runnable A0q;
    public final ArrayList<C3Z> A0r;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C3Z A03() {
        int r1 = getClientWidth();
        float r6 = 0.0f;
        if (r1 <= 0) goto L34;
        float r7 = getScrollX() / r1;
    L5:
        if (r1 <= 0) goto L7;
        r6 = this.A0M / r1;
    L7:
        int r9 = -1;
        float r3 = 0.0f;
        float r8 = 0.0f;
        boolean r2 = true;
        C3Z r10 = null;
        int r5 = 0;
    L9:
        if (r5 >= this.A0r.size()) goto L36;
        C3Z r4 = this.A0r.get(r5);
        if (r2 == false) goto L13;
    L15:
        r3 = r4.A00;
        float r11 = (r4.A01 + r3) + r6;
        if (r2 == true) goto L24;
        String[] r12 = A0t;
        if (r12[4].length() != r12[5].length()) goto L20;
        String[] r13 = A0t;
        r13[3] = "VrUwTTzuyHD2SkMMCenWDHvarMqbXCCI";
        r13[6] = "LX2NnyEsDXWEx3dFbPH8p7fzI1U1dTZ8";
        if (r7 >= r3) goto L24;
        return r10;
    L20:
        throw new RuntimeException();
    L24:
        if (r7 < r11) goto L29;
        int r14 = this.A0r.size() - 1;
        String[] r15 = A0t;
        if (r15[3].charAt(15) == r15[6].charAt(15)) goto L30;
        A0t[2] = "sbP3P6ChvdnfvWI";
        if (r5 == r14) goto L29;
    L33:
        r2 = false;
        r9 = r4.A02;
        r8 = r4.A01;
        r10 = r4;
        r5 = r5 + 1;
        goto L9
    L30:
        A0t[1] = "kvGf4Zg53U8bz7GLeUNnCLzy4o";
        if (r5 != r14) goto L33;
    L29:
        return r4;
    L13:
        if (r4.A02 == (r9 + 1)) goto L15;
        r4 = this.A0p;
        r4.A00 = (r3 + r8) + r6;
        r4.A02 = r9 + 1;
        r4.A01 = this.A01.A00(r4.A02);
        r5 = r5 - 1;
        goto L15
    L36:
        return r10;
    L34:
        r7 = 0.0f;
        goto L5
    }

    public static String A08(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0s, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 104);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A0s = new byte[]{-99, -70, -69, -99, -62, -14, 3, 9, 7, 20, -62, 5, 14, 3, 21, 21, -36, -62, -48, 0, 17, 23, 21, 34, -48, 25, 20, -22, -48, -34, 14, 48, 45, 32, 42, 35, 43, 31, 50, 39, 33, -34, 31, 34, 31, 46, 50, 35, 48, -8, -34, -30, 54, 49, 49, -30, 53, 47, 35, 46, 46, -3, -30, 38, 39, 40, 35, 55, 46, 54, 43, 48, 41, -30, 54, 49, -30, -66, -78, -8, 1, 7, 0, -10, -52, -78, -69, -39, -26, -26, -25, -20, -104, -39, -36, -36, -104, -24, -39, -33, -35, -22, -104, -36, -35, -37, -25, -22, -104, -18, -31, -35, -17, -104, -36, -19, -22, -31, -26, -33, -104, -28, -39, -15, -25, -19, -20, -10, 9, 21, 25, 9, 23, 24, 9, 8, -60, 19, 10, 10, 23, 7, 22, 9, 9, 18, -60, 20, 5, 11, 9, -60, 16, 13, 17, 13, 24, -60, -10, 10, 7, -62, 3, 18, 18, 14, 11, 5, 3, 22, 11, 17, 16, -55, 21, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -62, 5, 10, 3, 16, 9, 7, 6, -62, 22, 10, 7, -62, 3, 6, 3, 18, 22, 7, 20, -55, 21, -62, 5, 17, 16, 22, 7, 16, 22, 21, -62, 25, 11, 22, 10, 17, 23, 22, -62, 5, 3, 14, 14, 11, 16, 9, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -59, 16, 17, 22, 11, 8, 27, -26, 3, 22, 3, -11, 7, 22, -27, 10, 3, 16, 9, 7, 6, -61, -62, -25, 26, 18, 7, 5, 22, 7, 6, -62, 3, 6, 3, 18, 22, 7, 20, -62, 11, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -62, -19, 0, -4, 14, -25, -8, -2, -4, 9, 25, 42, 42, 39, 47, 11, 27, 42, 39, 36, 36, -40, 44, 42, 33, 29, 28, -40, 44, 39, -40, 30, 33, 38, 28, -40, 30, 39, 27, 45, 43, -40, 26, 25, 43, 29, 28, -40, 39, 38, -40, 38, 39, 38, -27, 27, 32, 33, 36, 28, -40, 27, 45, 42, 42, 29, 38, 44, -40, 30, 39, 27, 45, 43, 29, 28, -40, 46, 33, 29, 47, -40, 76, 75, 30, 65, 62, 77, 81, 66, 79, 32, 69, 62, 75, 68, 66, 65, 19, 18, -12, 5, 11, 9, -9, 7, 22, 19, 16, 16, 9, 8, -60, 8, 13, 8, -60, 18, 19, 24, -60, 7, 5, 16, 16, -60, 23, 25, 20, 9, 22, 7, 16, 5, 23, 23, -60, 13, 17, 20, 16, 9, 17, 9, 18, 24, 5, 24, 13, 19, 18, 85, 83, 66, 79, 84, 71, 80, 83, 78, 49, 66, 72, 70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final void A0J(int r14, int r15, int r16) {
        if (getChildCount() != 0) goto L6;
        setScrollingCacheEnabled(false);
        return;
    L6:
        Scroller r0 = this.A0X;
        if (r0 != null) goto L9;
    L23:
        boolean r1 = false;
    L11:
        if (r1 == true) goto L13;
        int r8 = getScrollX();
    L16:
        int r9 = getScrollY();
        int r10 = r14 - r8;
        int r11 = r15 - r9;
        if (r10 != 0) goto L24;
        if (r11 != 0) goto L24;
        A0R(false);
        A0f();
        setScrollState(0);
        return;
    L24:
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int r2 = getClientWidth();
        int r7 = r2 / 2;
        float r6 = r7 + (r7 * A00(Math.min(1.0f, (Math.abs(r10) * 1.0f) / r2)));
        int r3 = Math.abs(r16);
        if (r3 <= 0) goto L31;
        float r12 = r6 / r3;
        if (A0t[1].length() == 12) goto L33;
        String[] r4 = A0t;
        r4[4] = "";
        r4[5] = "";
        int r5 = Math.round(Math.abs(r12) * 1000.0f) * 4;
    L29:
        int r13 = Math.min(r5, 600);
        this.A0j = false;
        this.A0X.startScroll(r8, r9, r10, r11, r13);
        C3T.A07(this);
        return;
    L33:
        throw new RuntimeException();
    L31:
        r5 = (int) ((1.0f + (Math.abs(r10) / (this.A0M + (r2 * this.A01.A00(this.A00))))) * 100.0f);
        goto L29
    L13:
        if (this.A0j == false) goto L21;
        r8 = this.A0X.getCurrX();
    L15:
        this.A0X.abortAnimation();
        setScrollingCacheEnabled(false);
        goto L16
    L21:
        r8 = this.A0X.getStartX();
        goto L15
    L9:
        if (r0.isFinished() == true) goto L23;
        r1 = true;
        goto L11
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> r5) {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L13;
        View r2 = getChildAt(r3);
        if (r2.getVisibility() != 0) goto L12;
        C3Z r0 = A07(r2);
        if (r0 == null) goto L12;
        if (r0.A02 != this.A00) goto L12;
        r2.addTouchables(r5);
    L12:
        r3 = r3 + 1;
        goto L4
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View
    public void onMeasure(int r16, int r17) {
        setMeasuredDimension(getDefaultSize(0, r16), getDefaultSize(0, r17));
        int r3 = getMeasuredWidth();
        this.A0I = Math.min(r3 / 10, this.A0E);
        int r4 = (r3 - getPaddingLeft()) - getPaddingRight();
        int r5 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r7 = getChildCount();
        int r6 = 0;
    L4:
        if (r6 >= r7) goto L51;
        View r8 = getChildAt(r6);
        if (r8.getVisibility() == 8) goto L40;
        C30073a r9 = (C30073a) r8.getLayoutParams();
        if (A0t[1].length() == 12) goto L62;
        String[] r2 = A0t;
        r2[4] = "";
        r2[5] = "";
        if (r9 == null) goto L40;
        if (r9.A05 == false) goto L40;
        int r10 = r9.A04 & 7;
        int r1 = r9.A04 & 112;
        int r12 = Integer.MIN_VALUE;
        int r11 = Integer.MIN_VALUE;
        if (r1 != 48) goto L16;
    L17:
        boolean r14 = true;
    L19:
        if (r10 != 3) goto L21;
    L22:
        boolean r13 = true;
    L23:
        if (r14 == false) goto L47;
        r12 = 1073741824;
    L26:
        if (r9.width == (-2)) goto L46;
        r12 = 1073741824;
        if (r9.width == (-1)) goto L45;
        int r15 = r9.width;
    L31:
        if (r9.height == (-2)) goto L44;
        r11 = 1073741824;
        if (r9.height == (-1)) goto L43;
        int r18 = r9.height;
        if (A0t[1].length() == 12) goto L37;
        A0t[1] = "VKsSzAx6pk9J5wmYrW5ACp";
    L37:
        r8.measure(View.MeasureSpec.makeMeasureSpec(r15, r12), View.MeasureSpec.makeMeasureSpec(r18, r11));
        if (r14 == false) goto L41;
        r5 = r5 - r8.getMeasuredHeight();
        goto L40
    L41:
        if (r13 == false) goto L40;
        r4 = r4 - r8.getMeasuredWidth();
        goto L40
    L43:
        r18 = r5;
        goto L37
    L44:
        r18 = r5;
        goto L37
    L45:
        r15 = r4;
        goto L31
    L46:
        r15 = r4;
        goto L31
    L47:
        if (r13 == false) goto L26;
        r11 = 1073741824;
        goto L26
    L21:
        if (r10 == 5) goto L22;
        r13 = false;
        goto L23
    L16:
        if (r1 == 80) goto L17;
        r14 = false;
    L62:
        throw new RuntimeException();
    L40:
        r6 = r6 + 1;
        goto L4
    L51:
        this.A0B = View.MeasureSpec.makeMeasureSpec(r4, 1073741824);
        this.A0A = View.MeasureSpec.makeMeasureSpec(r5, 1073741824);
        this.A0h = true;
        A0f();
        this.A0h = false;
        int r19 = getChildCount();
        int r20 = 0;
    L52:
        if (r20 >= r19) goto L65;
        View r21 = getChildAt(r20);
        if (r21.getVisibility() == 8) goto L64;
        C30073a r110 = (C30073a) r21.getLayoutParams();
        if (r110 != null) goto L58;
    L59:
        float r111 = r4;
        String[] r22 = A0t;
        if (r22[4].length() != r22[5].length()) goto L62;
        A0t[1] = "11cm9STM7FlxGR3";
        r21.measure(View.MeasureSpec.makeMeasureSpec((int) (r111 * r110.A00), 1073741824), this.A0A);
        goto L64
    L58:
        if (r110.A05 == false) goto L59;
    L64:
        r20 = r20 + 1;
        goto L52
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r10) {
        if (this.A0f == false) goto L6;
        return true;
    L6:
        if (r10.getAction() == 0) goto L8;
    L10:
        C3E r0 = this.A01;
        if (r0 != null) goto L13;
    L14:
        return false;
    L13:
        if (r0.A01() == 0) goto L14;
        if (this.A0U != null) goto L18;
        this.A0U = VelocityTracker.obtain();
    L18:
        this.A0U.addMovement(r10);
        boolean r7 = false;
        switch((r10.getAction() & 255)) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L29;
            case 3: goto L26;
            case 4: goto L20;
            case 5: goto L24;
            case 6: goto L23;
            default: goto L20;
        };
    L20:
        if (r7 == false) goto L22;
        C3T.A07(this);
    L22:
        return true;
    L23:
        A0P(r10);
        this.A05 = r10.getX(r10.findPointerIndex(this.A08));
        goto L20
    L24:
        int r1 = r10.getActionIndex();
        this.A05 = r10.getX(r1);
        this.A08 = r10.getPointerId(r1);
        goto L20
    L50:
        this.A0X.abortAnimation();
        this.A0m = false;
        A0f();
        float r2 = r10.getX();
        this.A03 = r2;
        this.A05 = r2;
        float r3 = r10.getY();
        this.A04 = r3;
        this.A06 = r3;
        this.A08 = r10.getPointerId(0);
        goto L20
    L26:
        if (this.A0i == false) goto L20;
        A0M(this.A00, true, 0, false);
        r7 = A0U();
        goto L20
    L29:
        if (this.A0i == true) goto L44;
        int r4 = r10.findPointerIndex(this.A08);
        if (r4 != (-1)) goto L33;
        r7 = A0U();
        goto L20
    L33:
        float r6 = r10.getX(r4);
        float r5 = Math.abs(r6 - this.A05);
        float r8 = r10.getY(r4);
        float r9 = Math.abs(r8 - this.A06);
        if (r5 <= this.A0R) goto L44;
        if (r5 <= r9) goto L44;
        this.A0i = true;
        A0T(true);
        float r11 = this.A03;
        if ((r6 - r11) <= 0.0f) goto L46;
        float r12 = r11 + this.A0R;
    L40:
        this.A05 = r12;
        this.A06 = r8;
        setScrollState(1);
        setScrollingCacheEnabled(true);
        ViewParent r13 = getParent();
        if (r13 == null) goto L44;
        r13.requestDisallowInterceptTouchEvent(true);
        goto L44
    L46:
        r12 = r11 - this.A0R;
    L44:
        if (this.A0i == false) goto L20;
        r7 = false | A0X(r10.getX(r10.findPointerIndex(this.A08)));
        goto L20
    L48:
        if (this.A0i == false) goto L20;
        VelocityTracker r14 = this.A0U;
        r14.computeCurrentVelocity(1000, this.A0J);
        int r15 = (int) r14.getXVelocity(this.A08);
        this.A0m = true;
        int r16 = getClientWidth();
        int r17 = getScrollX();
        C3Z r18 = A03();
        A0O(A01(r18.A02, ((r17 / r16) - r18.A00) / (r18.A01 + (this.A0M / r16)), r15, (int) (r10.getX(r10.findPointerIndex(this.A08)) - this.A03)), true, true, r15);
        r7 = A0U();
        goto L20
    L8:
        if (r10.getEdgeFlags() == 0) goto L10;
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.facebook.ads.redexgen.X.3g] */
    static {
        A0t = new String[]{"Pb5dMBpLoD8olSqqN3M1wt71s6WfJWWx", "mawes8eGWKEfT5kg0DwbKE", "yCX0UAcI", "nBGVAWTalDrx8Q3Q0HTp4hPpqgaJoZ5h", "", "", "gKpLqM1fc4CgqUT7jB7tIrf4xsKdVFyY", "wKHjR3FqXT8StRIGs0zAAfuJmbbhub4H"};
        A0C();
        A0u = new int[]{R.attr.layout_gravity};
        A0x = new C3V();
        A0v = new C3W();
        A0w = new C30133g();
    }

    public C30143h(Context r3) {
        super(r3);
        this.A0r = new ArrayList();
        this.A0p = new C3Z();
        this.A0o = new Rect();
        this.A0O = -1;
        this.A0T = null;
        this.A0a = null;
        this.A02 = -3.4028235E38f;
        this.A07 = Float.MAX_VALUE;
        this.A0L = 1;
        this.A08 = -1;
        this.A0g = true;
        this.A0l = false;
        this.A0q = new C3X(this);
        this.A0P = 0;
        A0D();
    }

    private final float A00(float r4) {
        return (float) Math.sin((r4 - 0.5f) * 0.47123894f);
    }

    private int A01(int r4, float r5, int r6, int r7) {
        if (Math.abs(r7) > this.A0H) goto L5;
    L12:
        int targetPage = this.A00;
        if (r4 < targetPage) goto L16;
        float truncator = 0.4f;
    L15:
        r4 = ((int) (r5 + truncator)) + r4;
    L7:
        int targetPage2 = this.A0r.size();
        if (targetPage2 <= 0) goto L17;
        C3Z lastItem = this.A0r.get(0);
        ArrayList<C3Z> r1 = this.A0r;
        int targetPage3 = r1.size();
        C3Z r0 = r1.get(targetPage3 - 1);
        int r2 = lastItem.A02;
        int targetPage4 = r0.A02;
        return Math.max(r2, Math.min(r4, targetPage4));
    L17:
        return r4;
    L16:
        truncator = 0.6f;
        goto L15
    L5:
        if (Math.abs(r6) <= this.A0K) goto L12;
        if (r6 > 0) goto L7;
        r4 = r4 + 1;
        goto L7
    }

    private Rect A02(Rect r4, View r5) {
        if (r4 != null) goto L4;
        r4 = new Rect();
    L4:
        if (r5 != null) goto L7;
        r4.set(0, 0, 0, 0);
        return r4;
    L7:
        r4.left = r5.getLeft();
        r4.right = r5.getRight();
        r4.top = r5.getTop();
        r4.bottom = r5.getBottom();
        ViewParent r2 = r5.getParent();
    L9:
        if ((r2 instanceof ViewGroup) == false) goto L12;
        if (r2 == this) goto L12;
        ViewGroup r3 = (ViewGroup) r2;
        r4.left += r3.getLeft();
        r4.right += r3.getRight();
        r4.top += r3.getTop();
        r4.bottom += r3.getBottom();
        r2 = r3.getParent();
    L12:
        return r4;
    }

    private final C3Z A04(int r4) {
        int r2 = 0;
    L3:
        int i = this.A0r.size();
        if (r2 >= i) goto L9;
        C3Z ii = this.A0r.get(r2);
        int i2 = ii.A02;
        if (i2 == r4) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return ii;
    L9:
        return null;
    }

    private final C3Z A05(int r3, int r4) {
        C3Z r1 = new C3Z();
        r1.A02 = r3;
        r1.A03 = this.A01.A04(this, r3);
        r1.A01 = this.A01.A00(r3);
        if (r4 >= 0) goto L5;
    L6:
        this.A0r.add(r1);
    L7:
        return r1;
    L5:
        if (r4 >= this.A0r.size()) goto L6;
        this.A0r.add(r4, r1);
        goto L7
    }

    private final C3Z A06(View r3) {
    L2:
        Object r1 = r3.getParent();
        if (r1 == this) goto L11;
        if (r1 == null) goto L7;
        if ((r1 instanceof View) == false) goto L15;
        r3 = (View) r1;
        goto L2
    L15:
        return null;
    L7:
        return null;
    L11:
        return A07(r3);
    }

    private final C3Z A07(View r5) {
        int r3 = 0;
    L3:
        int i = this.A0r.size();
        if (r3 >= i) goto L9;
        C3Z r2 = this.A0r.get(r3);
        if (this.A01.A08(r5, r2.A03) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return r2;
    L9:
        String[] r4 = A0t;
        String r1 = r4[4];
        String r0 = r4[5];
        if (r1.length() != r0.length()) goto L12;
        A0t[1] = "T6ty";
        return null;
    L12:
        throw new RuntimeException();
    }

    private void A09() {
        this.A0i = false;
        this.A0k = false;
        VelocityTracker r0 = this.A0U;
        if (r0 == null) goto L10;
        r0.recycle();
        String[] r2 = A0t;
        String r1 = r2[7];
        String r3 = r2[0];
        if (r1.charAt(10) != r3.charAt(10)) goto L7;
        A0t[1] = "yoRarqzFlsm2scdQtgnfRphmjo";
        this.A0U = null;
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0A() {
        int r1 = 0;
    L3:
        int i = getChildCount();
        if (r1 >= i) goto L9;
        if (((C30073a) getChildAt(r1).getLayoutParams()).A05 == true) goto L8;
        removeViewAt(r1);
        r1 = r1 - 1;
    L8:
        r1 = r1 + 1;
        goto L3
    }

    private void A0B() {
        if (this.A0F == 0) goto L14;
        ArrayList<View> r0 = this.A0b;
        if (r0 != null) goto L10;
        this.A0b = new ArrayList();
    L7:
        int r3 = getChildCount();
        int r2 = 0;
    L8:
        if (r2 >= r3) goto L11;
        View r1 = getChildAt(r2);
        this.A0b.add(r1);
        r2 = r2 + 1;
        goto L8
    L11:
        Collections.sort(this.A0b, A0w);
        return;
    L10:
        r0.clear();
        goto L7
    }

    private final void A0D() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context r4 = getContext();
        this.A0X = new Scroller(r4, A0v);
        ViewConfiguration r3 = ViewConfiguration.get(r4);
        float r2 = r4.getResources().getDisplayMetrics().density;
        this.A0R = r3.getScaledPagingTouchSlop();
        this.A0K = (int) (400.0f * r2);
        this.A0J = r3.getScaledMaximumFlingVelocity();
        this.A0V = new EdgeEffect(r4);
        this.A0W = new EdgeEffect(r4);
        this.A0H = (int) (25.0f * r2);
        this.A0C = (int) (2.0f * r2);
        this.A0E = (int) (16.0f * r2);
        C3T.A0B(this, new C3816Zz(this));
        if (C3T.A00(this) != 0) goto L5;
        C3T.A09(this, 1);
    L5:
        C3T.A0C(this, new C3817a0(this));
    }

    private void A0E(int r4) {
        List<InterfaceC30093c> r0 = this.A0d;
        if (r0 == null) goto L7;
        int r2 = 0;
        int i = r0.size();
    L5:
        if (r2 >= i) goto L9;
        this.A0d.get(r2);
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    private void A0F(int r4) {
        List<InterfaceC30093c> r0 = this.A0d;
        if (r0 == null) goto L7;
        int r2 = 0;
        int i = r0.size();
    L5:
        if (r2 >= i) goto L9;
        this.A0d.get(r2);
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    private final void A0G(int r17) {
        C3Z curItem = null;
        int r0 = this.A00;
        if (r0 == r17) goto L6;
        curItem = A04(r0);
        this.A00 = r17;
    L6:
        if (this.A01 != null) goto L10;
        A0B();
        return;
    L10:
        if (this.A0m == false) goto L14;
        A0B();
        return;
    L14:
        if (getWindowToken() != null) goto L16;
        return;
    L16:
        int r2 = this.A0L;
        int pos = Math.max(0, this.A00 - r2);
        int startPos = this.A01.A01();
        int endPos = Math.min(startPos - 1, this.A00 + r2);
        if (startPos != this.A0G) goto L164;
        C3Z r6 = null;
        if (A0t[2].length() == 14) goto L126;
        A0t[1] = "Tot0RAE";
        int pageLimit = 0;
    L21:
        int curIndex = this.A0r.size();
        if (pageLimit >= curIndex) goto L28;
        C3Z r3 = this.A0r.get(pageLimit);
        int r1 = r3.A02;
        int curIndex2 = this.A00;
        if (r1 >= curIndex2) goto L25;
        pageLimit = pageLimit + 1;
        goto L21
    L25:
        int r4 = r3.A02;
        int curIndex3 = this.A00;
        if (r4 != curIndex3) goto L28;
        r6 = r3;
    L28:
        if (r6 != null) goto L33;
        if (startPos <= 0) goto L33;
        int N = this.A00;
        if (A0t[1].length() == 12) goto L112;
        A0t[2] = "0";
        r6 = A05(N, pageLimit);
        goto L33
    L112:
        String[] r5 = A0t;
        r5[4] = "";
        r5[5] = "";
        r6 = A05(N, pageLimit);
    L33:
        if (r6 == null) goto L62;
        float r15 = 0.0f;
        int r9 = pageLimit - 1;
        if (r9 < 0) goto L111;
        C3Z r11 = this.A0r.get(r9);
        String[] r7 = A0t;
        String r8 = r7[3];
        String r10 = r7[6];
        int r12 = r8.charAt(15);
        int curIndex4 = r10.charAt(15);
        if (r12 == curIndex4) goto L126;
        A0t[1] = "VNMCyWdkMCax4jTa2KYBa9F64T8dlp";
        C3Z r13 = r11;
    L39:
        int r14 = getClientWidth();
        if (r14 > 0) goto L110;
        float r16 = 0.0f;
    L42:
        int curIndex5 = this.A00;
        int itemIndex = curIndex5 - 1;
    L43:
        if (itemIndex < 0) goto L48;
        if (r15 < r16) goto L120;
        if (itemIndex >= pos) goto L120;
        if (r13 == null) goto L48;
        int curIndex6 = r13.A02;
        if (itemIndex != curIndex6) goto L134;
        if (r13.A04 == true) goto L134;
        this.A0r.remove(r9);
        this.A01.A07(this, itemIndex, r13.A03);
        r9 = r9 - 1;
        pageLimit = pageLimit - 1;
        if (r9 < 0) goto L109;
        r13 = this.A0r.get(r9);
        goto L134
    L109:
        r13 = null;
    L134:
        itemIndex = itemIndex - 1;
    L120:
        if (r13 != null) goto L122;
    L127:
        r15 = r15 + A05(itemIndex, r9 + 1).A01;
        pageLimit = pageLimit + 1;
        if (r9 < 0) goto L130;
        r13 = this.A0r.get(r9);
        goto L134
    L130:
        r13 = null;
        goto L134
    L122:
        if (itemIndex != r13.A02) goto L127;
        r15 = r15 + r13.A01;
        String[] r18 = A0t;
        if (r18[7].charAt(10) != r18[0].charAt(10)) goto L126;
        String[] r19 = A0t;
        r19[4] = "";
        r19[5] = "";
        r9 = r9 - 1;
        if (r9 < 0) goto L135;
        r13 = this.A0r.get(r9);
        goto L134
    L135:
        r13 = null;
    L48:
        float r110 = r6.A01;
        int r111 = pageLimit + 1;
        if (r110 >= 2.0f) goto L61;
        int curIndex7 = this.A0r.size();
        if (r111 >= curIndex7) goto L101;
        C3Z ii = this.A0r.get(r111);
    L53:
        if (r14 > 0) goto L96;
        float leftWidthNeeded = 0.0f;
    L55:
        int curIndex8 = this.A00;
        int r20 = curIndex8 + 1;
    L56:
        if (r20 >= startPos) goto L61;
        if (r110 < leftWidthNeeded) goto L84;
        if (r20 <= endPos) goto L84;
        if (ii == null) goto L61;
        int curIndex9 = ii.A02;
        if (r20 != curIndex9) goto L90;
        if (ii.A04 == true) goto L90;
        this.A0r.remove(r111);
        this.A01.A07(this, r20, ii.A03);
        int curIndex10 = this.A0r.size();
        if (r111 >= curIndex10) goto L83;
        C3Z ii2 = this.A0r.get(r111);
        ii = ii2;
        goto L90
    L83:
        ii = null;
    L90:
        r20 = r20 + 1;
    L84:
        if (ii == null) goto L92;
        int curIndex11 = ii.A02;
        if (r20 != curIndex11) goto L92;
        r110 = r110 + ii.A01;
        r111 = r111 + 1;
        int curIndex12 = this.A0r.size();
        if (r111 >= curIndex12) goto L91;
        C3Z ii3 = this.A0r.get(r111);
        ii = ii3;
        goto L90
    L91:
        ii = null;
    L92:
        C3Z r21 = A05(r20, r111);
        r111 = r111 + 1;
        r110 = r110 + r21.A01;
        int curIndex13 = this.A0r.size();
        if (r111 >= curIndex13) goto L95;
        C3Z ii4 = this.A0r.get(r111);
        ii = ii4;
        goto L90
    L95:
        ii = null;
        goto L90
    L96:
        int curIndex14 = getPaddingRight();
        float r22 = curIndex14;
        float rightWidthNeeded = r14;
        String[] r23 = A0t;
        String r24 = r23[4];
        String r25 = r23[5];
        int r26 = r24.length();
        int curIndex15 = r25.length();
        if (r26 != curIndex15) goto L99;
        String[] r27 = A0t;
        r27[4] = "";
        r27[5] = "";
        leftWidthNeeded = (r22 / rightWidthNeeded) + 2.0f;
        goto L55
    L99:
        throw new RuntimeException();
    L101:
        ii = null;
    L61:
        A0Q(r6, pageLimit, curItem);
        goto L62
    L110:
        float r112 = 2.0f - r6.A01;
        int curIndex16 = getPaddingLeft();
        r16 = r112 + (curIndex16 / r14);
        goto L42
    L111:
        r13 = null;
    L62:
        int N2 = getChildCount();
        int r28 = 0;
    L63:
        if (r28 >= N2) goto L136;
        View r29 = getChildAt(r28);
        C30073a r30 = (C30073a) r29.getLayoutParams();
        r30.A01 = r28;
        if (r30.A05 == true) goto L72;
        if (r30.A00 != 0.0f) goto L72;
        C3Z r31 = A07(r29);
        String[] r32 = A0t;
        String r33 = r32[7];
        String r34 = r32[0];
        int r35 = r33.charAt(10);
        int curIndex17 = r34.charAt(10);
        if (r35 == curIndex17) goto L73;
        if (r31 == null) goto L72;
    L71:
        r30.A00 = r31.A01;
        int curIndex18 = r31.A02;
        r30.A02 = curIndex18;
        goto L72
    L73:
        A0t[1] = "EEa7ILjnbFiKaMBJBW0FEjvS9loAIL";
        if (r31 != null) goto L71;
    L72:
        r28 = r28 + 1;
        goto L63
    L136:
        A0B();
        String[] r36 = A0t;
        String r37 = r36[4];
        String resName = r36[5];
        if (r37.length() != resName.length()) goto L139;
        String[] r38 = A0t;
        r38[7] = "fAvJTe45YQ8jwRLJzle6w88GhXZAW5fe";
        r38[0] = "XHTmtVqtTM8ykl9XiQ4ZuPNQzfhQsr72";
        if (hasFocus() == false) goto L159;
        View currentFocused = findFocus();
        String[] r39 = A0t;
        if (r39[3].charAt(15) == r39[6].charAt(15)) goto L163;
        String[] r40 = A0t;
        r40[3] = "98nQxxcA6vj5924MyChW7mkeiNJnWKv2";
        r40[6] = "ju5RZqhAYuaQhiOPGNIJcLOaoEeV3OP8";
        if (currentFocused == null) goto L161;
        C3Z r41 = A06(currentFocused);
    L147:
        if (r41 != null) goto L149;
    L150:
        int r42 = 0;
    L152:
        if (r42 >= getChildCount()) goto L201;
        View r43 = getChildAt(r42);
        C3Z r44 = A07(r43);
        if (r44 == null) goto L160;
        if (r44.A02 != this.A00) goto L160;
        if (r43.requestFocus(2) == false) goto L160;
        return;
    L160:
        r42 = r42 + 1;
        goto L152
    L201:
        return;
    L149:
        if (r41.A02 != this.A00) goto L150;
        return;
    L161:
        r41 = null;
        goto L147
    L163:
        throw new RuntimeException();
    L159:
        return;
    L139:
        throw new RuntimeException();
    L126:
        throw new RuntimeException();
    L164:
        Resources r45 = getResources();     // Catch: Resources.NotFoundException -> L115
        int curIndex19 = getId();     // Catch: Resources.NotFoundException -> L115
        String r46 = r45.getResourceName(curIndex19);     // Catch: Resources.NotFoundException -> L115
    L118:
        StringBuilder r47 = new StringBuilder();
        String resName2 = A08(158, 142, 58);
        StringBuilder r48 = r47.append(resName2).append(this.A0G);
        String resName3 = A08(77, 9, 42);
        StringBuilder r49 = r48.append(resName3).append(startPos);
        String resName4 = A08(18, 11, 72);
        StringBuilder r50 = r49.append(resName4).append(r46);
        String resName5 = A08(4, 14, 58);
        StringBuilder r51 = r50.append(resName5).append(getClass());
        String resName6 = A08(29, 22, 86);
        throw new IllegalStateException(r51.append(resName6).append(this.A01.getClass()).toString());
    L115:
        int curIndex20 = getId();
        r46 = Integer.toHexString(curIndex20);
        if (A0t[2].length() == 14) goto L126;
        A0t[2] = "3cJ8G";
        goto L118
    }

    private void A0H(int r4, float r5, int r6) {
        List<InterfaceC30093c> r0 = this.A0d;
        if (r0 == null) goto L7;
        int r2 = 0;
        int i = r0.size();
    L5:
        if (r2 >= i) goto L9;
        this.A0d.get(r2);
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    private final void A0I(int childLeft, float r11, int r12) {
        if (this.A0D <= 0) goto L22;
        int hgrav = getScrollX();
        int width = getPaddingLeft();
        int r7 = getPaddingRight();
        if (A0t[1].length() == 12) goto L21;
        String[] r2 = A0t;
        r2[3] = "hSwONVQ9BwzgmNPK4tziO3X6uj4eQvsQ";
        r2[6] = "gKhZoL4mhYlFRC9fFMXnjqdiW6EOuKfZ";
        int paddingLeft = getWidth();
        int scrollX = getChildCount();
        int childCount = 0;
    L7:
        if (childCount >= scrollX) goto L22;
        View r5 = getChildAt(childCount);
        C30073a r6 = (C30073a) r5.getLayoutParams();
        if (r6.A05 == false) goto L10;
        int paddingRight = r6.A04;
        switch((paddingRight & 7)) {
            case 1: goto L19;
            case 2: goto L13;
            case 3: goto L18;
            case 4: goto L13;
            case 5: goto L17;
            default: goto L13;
        };
    L13:
        int r8 = width;
    L14:
        int paddingRight2 = r5.getLeft();
        int r9 = (r8 + hgrav) - paddingRight2;
        if (r9 == 0) goto L10;
        r5.offsetLeftAndRight(r9);
        goto L10
    L17:
        int paddingRight3 = r5.getMeasuredWidth();
        r8 = (paddingLeft - r7) - paddingRight3;
        int paddingRight4 = r5.getMeasuredWidth();
        r7 = r7 + paddingRight4;
        goto L14
    L18:
        r8 = width;
        int paddingRight5 = r5.getWidth();
        width = width + paddingRight5;
        goto L14
    L19:
        int paddingRight6 = r5.getMeasuredWidth();
        r8 = Math.max((paddingLeft - paddingRight6) / 2, width);
    L10:
        childCount = childCount + 1;
        goto L7
    L21:
        throw new RuntimeException();
    L22:
        A0H(childLeft, r11, r12);
        if (0 == 0) goto L31;
        getScrollX();
        int r3 = getChildCount();
        int i = 0;
    L25:
        if (i >= r3) goto L31;
        View r1 = getChildAt(i);
        if (((C30073a) r1.getLayoutParams()).A05 == false) goto L29;
        i = i + 1;
        goto L25
    L29:
        r1.getLeft();
        getClientWidth();
        throw new NullPointerException(A08(450, 13, 121));
    L31:
        this.A0e = true;
    }

    private void A0K(int r5, int r6, int r7, int r8) {
        if (r6 <= 0) goto L7;
        ArrayList<C3Z> r3 = this.A0r;
        String[] r2 = A0t;
        if (r2[7].charAt(10) != r2[0].charAt(10)) goto L6;
        A0t[1] = "xS6wP2kv8Ukjp2mlI4OFB7EI";
        if (r3.isEmpty() == true) goto L7;
        boolean r4 = this.A0X.isFinished();
        if (A0t[1].length() == 12) goto L24;
        A0t[2] = "M3IvNYMGgF0qb538wmgDMK0nNkgqAt";
        if (r4 == true) goto L21;
        this.A0X.setFinalX(getCurrentItem() * getClientWidth());
        return;
    L21:
        int r9 = ((r5 - getPaddingLeft()) - getPaddingRight()) + r7;
        int widthWithMargin = getPaddingLeft();
        int r10 = r6 - widthWithMargin;
        int widthWithMargin2 = getPaddingRight();
        int r11 = (r10 - widthWithMargin2) + r8;
        int widthWithMargin3 = getScrollX();
        int oldWidthWithMargin = (int) (r9 * (widthWithMargin3 / r11));
        int widthWithMargin4 = getScrollY();
        scrollTo(oldWidthWithMargin, widthWithMargin4);
        return;
    L24:
        throw new RuntimeException();
    L6:
        throw new RuntimeException();
    L7:
        C3Z ii = A04(this.A00);
        if (ii == null) goto L22;
        float scrollOffset = Math.min(ii.A00, this.A07);
    L10:
        int r1 = (int) (((r5 - getPaddingLeft()) - getPaddingRight()) * scrollOffset);
        if (r1 == getScrollX()) goto L25;
        A0R(false);
        scrollTo(r1, getScrollY());
        return;
    L25:
        return;
    L22:
        scrollOffset = 0.0f;
        goto L10
    }

    private final void A0L(int r2, boolean r3) {
        this.A0m = false;
        A0N(r2, r3, false);
    }

    private void A0M(int r6, boolean r7, int r8, boolean r9) {
        C3Z r1 = A04(r6);
        int r4 = 0;
        if (r1 == null) goto L5;
        r4 = (int) (getClientWidth() * Math.max(this.A02, Math.min(r1.A00, this.A07)));
    L5:
        int destX = A0t[2].length();
        if (destX == 14) goto L17;
        String[] r2 = A0t;
        r2[3] = "qWyJthdIKprwmupmlWytZXkwKuTz6nwm";
        r2[6] = "fDmSwMvEmt93O90vXMKXMmFP8biUMO95";
        if (r7 == false) goto L13;
        A0J(r4, 0, r8);
        if (r9 == false) goto L18;
        A0E(r6);
        return;
    L18:
        return;
    L13:
        if (r9 == false) goto L15;
        A0E(r6);
    L15:
        A0R(false);
        scrollTo(r4, 0);
        A0Z(r4);
        return;
    L17:
        throw new RuntimeException();
    }

    private final void A0N(int r2, boolean r3, boolean r4) {
        A0O(r2, r3, r4, 0);
    }

    private final void A0O(int r7, boolean r8, boolean r9, int r10) {
        C3E r0 = this.A01;
        boolean r3 = false;
        if (r0 != null) goto L5;
    L6:
        setScrollingCacheEnabled(false);
        return;
    L5:
        if (r0.A01() <= 0) goto L6;
        if (r9 == true) goto L16;
        if (this.A00 != r7) goto L16;
        if (this.A0r.size() == 0) goto L16;
        setScrollingCacheEnabled(false);
        return;
    L16:
        if (r7 >= 0) goto L25;
        r7 = 0;
    L18:
        int r1 = this.A0L;
        int r5 = this.A00;
        if (r7 > (r5 + r1)) goto L29;
        int r6 = r5 - r1;
        String[] r2 = A0t;
        if (r2[7].charAt(10) != r2[0].charAt(10)) goto L23;
        String[] r4 = A0t;
        r4[3] = "HdD8kb8A1NTv0LjA3C8pNf8B8Uhf5Rjf";
        r4[6] = "hEPxY7plOgAB5ujpSYVhyDABeqG0KedF";
        if (r7 < r6) goto L29;
    L34:
        if (this.A00 == r7) goto L36;
        r3 = true;
    L36:
        boolean dispatchSelected = this.A0g;
        if (dispatchSelected == false) goto L43;
        this.A00 = r7;
        if (r3 == false) goto L41;
        A0E(r7);
    L41:
        requestLayout();
        return;
    L43:
        A0G(r7);
        A0M(r7, r8, r10, r3);
        return;
    L23:
        throw new RuntimeException();
    L29:
        int r11 = 0;
    L31:
        if (r11 >= this.A0r.size()) goto L34;
        this.A0r.get(r11).A04 = true;
        r11 = r11 + 1;
        goto L31
    L25:
        if (r7 < this.A01.A01()) goto L18;
        r7 = this.A01.A01() - 1;
        goto L18
    }

    private void A0P(MotionEvent r5) {
        int r2 = r5.getActionIndex();
        int pointerId = r5.getPointerId(r2);
        int pointerIndex = this.A08;
        if (pointerId != pointerIndex) goto L15;
        if (r2 != 0) goto L10;
        int r3 = 1;
    L6:
        this.A05 = r5.getX(r3);
        String[] r4 = A0t;
        String r1 = r4[4];
        String r0 = r4[5];
        int pointerId2 = r1.length();
        int pointerIndex2 = r0.length();
        if (pointerId2 != pointerIndex2) goto L9;
        String[] r6 = A0t;
        r6[4] = "";
        r6[5] = "";
        int pointerIndex3 = r5.getPointerId(r3);
        this.A08 = pointerIndex3;
        VelocityTracker r7 = this.A0U;
        if (r7 == null) goto L16;
        r7.clear();
        return;
    L16:
        return;
    L9:
        throw new RuntimeException();
    L10:
        r3 = 0;
        goto L6
    }

    private void A0Q(C3Z r13, int r14, C3Z r15) {
        int r11 = this.A01.A01();
        int width = getClientWidth();
        if (width <= 0) goto L25;
        int N = this.A0M;
        float r3 = N / width;
    L5:
        if (r15 == null) goto L48;
        int width2 = r15.A02;
        int N2 = r13.A02;
        if (width2 >= N2) goto L28;
        int r5 = 0;
        float r4 = (r15.A00 + r15.A01) + r3;
        int r6 = width2 + 1;
    L9:
        int N3 = r13.A02;
        if (r6 > N3) goto L48;
        int N4 = this.A0r.size();
        if (r5 >= N4) goto L48;
        C3Z r7 = this.A0r.get(r5);
    L14:
        C3Z r8 = r7;
        int N5 = r8.A02;
        if (r6 <= N5) goto L19;
        int N6 = this.A0r.size();
        if (r5 >= (N6 - 1)) goto L19;
        r5 = r5 + 1;
        r7 = this.A0r.get(r5);
    L19:
        int N7 = r8.A02;
        if (r6 >= N7) goto L24;
        C3E r9 = this.A01;
        if (A0t[2].length() == 14) goto L27;
        A0t[2] = "unjnr1JPHveRA3A";
        r4 = r4 + (r9.A00(r6) + r3);
        r6 = r6 + 1;
        goto L19
    L27:
        throw new RuntimeException();
    L24:
        r8.A00 = r4;
        r4 = r4 + (r8.A01 + r3);
        r6 = r6 + 1;
        goto L9
    L28:
        int N8 = r13.A02;
        if (width2 <= N8) goto L48;
        int N9 = this.A0r.size();
        int r10 = N9 - 1;
        float r12 = r15.A00;
        int r16 = width2 - 1;
    L31:
        int N10 = r13.A02;
        if (r16 < N10) goto L48;
        if (r10 < 0) goto L48;
        C3Z r17 = this.A0r.get(r10);
    L35:
        C3Z r18 = r17;
        int N11 = r18.A02;
        if (r16 >= N11) goto L39;
        if (r10 <= 0) goto L39;
        r10 = r10 - 1;
        r17 = this.A0r.get(r10);
    L39:
        int r19 = r18.A02;
        String[] r2 = A0t;
        String r1 = r2[4];
        String r0 = r2[5];
        int width3 = r1.length();
        int N12 = r0.length();
        if (width3 == N12) goto L44;
        A0t[1] = "tUoZSKhLB59JJ";
        if (r16 > r19) goto L43;
    L47:
        r12 = r12 - (r18.A01 + r3);
        r18.A00 = r12;
        r16 = r16 - 1;
    L43:
        r12 = r12 - (this.A01.A00(r16) + r3);
        r16 = r16 - 1;
        goto L39
    L44:
        A0t[2] = "eK1wjFwqyv9CJUk";
        if (r16 <= r19) goto L47;
    L48:
        int i = this.A0r.size();
        float offset = r13.A00;
        int N13 = r13.A02;
        int pos = N13 - 1;
        int N14 = r13.A02;
        if (N14 != 0) goto L65;
        float r20 = r13.A00;
    L51:
        this.A02 = r20;
        int N15 = r11 - 1;
        if (r13.A02 != N15) goto L64;
        float r21 = (r13.A00 + r13.A01) - 1.0f;
    L54:
        this.A07 = r21;
        int r22 = r14 - 1;
    L55:
        if (r22 < 0) goto L66;
        C3Z r23 = this.A0r.get(r22);
    L57:
        int N16 = r23.A02;
        if (pos <= N16) goto L60;
        offset = offset - (this.A01.A00(pos) + r3);
        pos = pos - 1;
        goto L57
    L60:
        offset = offset - (r23.A01 + r3);
        r23.A00 = offset;
        int N17 = r23.A02;
        if (N17 != 0) goto L63;
        this.A02 = offset;
    L63:
        r22 = r22 - 1;
        pos = pos - 1;
        goto L55
    L66:
        float offset2 = r13.A00;
        float offset3 = (offset2 + r13.A01) + r3;
        int N18 = r13.A02;
        int r24 = N18 + 1;
        int r25 = r14 + 1;
    L67:
        if (r25 >= i) goto L81;
        C3Z r26 = this.A0r.get(r25);
    L69:
        int N19 = r26.A02;
        if (r24 >= N19) goto L72;
        offset3 = offset3 + (this.A01.A00(r24) + r3);
        r24 = r24 + 1;
        goto L69
    L72:
        int r27 = r26.A02;
        if (A0t[2].length() == 14) goto L78;
        String[] r28 = A0t;
        r28[3] = "LKMrFShf3NXE5XfaxsCGHUW3hns0S8Wh";
        r28[6] = "xptjAJKkekqR5TDnJjimQZvUd22mQJJ9";
        int N20 = r11 - 1;
        if (r27 != N20) goto L77;
    L76:
        this.A07 = (r26.A01 + offset3) - 1.0f;
    L77:
        r26.A00 = offset3;
        offset3 = offset3 + (r26.A01 + r3);
        r25 = r25 + 1;
        r24 = r24 + 1;
        goto L67
    L78:
        int N21 = r11 - 1;
        if (r27 != N21) goto L77;
    L81:
        this.A0l = false;
        return;
    L64:
        r21 = Float.MAX_VALUE;
        goto L54
    L65:
        r20 = -3.4028235E38f;
        goto L51
    L25:
        r3 = 0.0f;
        goto L5
    }

    private void A0R(boolean r7) {
        if (this.A0P != 2) goto L23;
        boolean r5 = true;
    L5:
        if (r5 == false) goto L16;
        setScrollingCacheEnabled(false);
        boolean needPopulate = this.A0X.isFinished();
        if ((!needPopulate) == false) goto L16;
        this.A0X.abortAnimation();
        if (A0t[1].length() == 12) goto L30;
        A0t[1] = "La7";
        int r3 = getScrollX();
        int oldX = getScrollY();
        int r1 = this.A0X.getCurrX();
        int r0 = this.A0X.getCurrY();
        if (r3 != r1) goto L13;
        if (oldX == r0) goto L16;
    L13:
        scrollTo(r1, r0);
        if (r1 == r3) goto L16;
        A0Z(r1);
        goto L16
    L30:
        throw new RuntimeException();
    L16:
        this.A0m = false;
        int r2 = 0;
    L18:
        if (r2 >= this.A0r.size()) goto L24;
        C3Z r4 = this.A0r.get(r2);
        boolean needPopulate2 = r4.A04;
        if (needPopulate2 == false) goto L22;
        r5 = true;
        r4.A04 = false;
    L22:
        r2 = r2 + 1;
        goto L18
    L24:
        if (r5 == false) goto L34;
        if (r7 == false) goto L28;
        C3T.A0D(this, this.A0q);
        return;
    L28:
        this.A0q.run();
        return;
    L34:
        return;
    L23:
        r5 = false;
        goto L5
    }

    private void A0S(boolean r6) {
        int r4 = getChildCount();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L8;
        if (r6 == false) goto L7;
        int layerType = this.A0N;
    L6:
        getChildAt(r3).setLayerType(layerType, null);
        r3 = r3 + 1;
        goto L3
    L7:
        layerType = 0;
        goto L6
    }

    private void A0T(boolean r2) {
        ViewParent parent = getParent();
        if (parent == null) goto L6;
        parent.requestDisallowInterceptTouchEvent(r2);
        return;
    }

    private boolean A0U() {
        this.A08 = -1;
        A09();
        this.A0V.onRelease();
        this.A0W.onRelease();
        if (this.A0V.isFinished() == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A0W.isFinished() == true) goto L6;
        return false;
    }

    private final boolean A0V() {
        int r1 = this.A00;
        if (r1 <= 0) goto L6;
        A0L(r1 - 1, true);
        return true;
    L6:
        return false;
    }

    private final boolean A0W() {
        C3E r0 = this.A01;
        if (r0 == null) goto L9;
        if (this.A00 >= (r0.A01() - 1)) goto L9;
        A0L(this.A00 + 1, true);
        return true;
    L9:
        if (A0t[2].length() == 14) goto L13;
        String[] r2 = A0t;
        r2[7] = "AXA5EDUbYu85ntxkUdYhY3hIIlQIUQar";
        r2[0] = "7HhQN1X94o8BEMOAnE9vO9t08zapWTmy";
        return false;
    L13:
        throw new RuntimeException();
    }

    private boolean A0X(float r13) {
        boolean r11 = false;
        float r1 = this.A05 - r13;
        this.A05 = r13;
        float scrollX = getScrollX() + r1;
        int r8 = getClientWidth();
        float r6 = r8 * this.A02;
        float deltaX = r8;
        float deltaX2 = deltaX * this.A07;
        boolean rightAbsolute = true;
        boolean leftAbsolute = true;
        C3Z r2 = this.A0r.get(0);
        ArrayList<C3Z> r3 = this.A0r;
        C3Z r7 = r3.get(r3.size() - 1);
        if (r2.A02 == 0) goto L8;
        rightAbsolute = false;
        float r9 = r2.A00;
        if (A0t[1].length() == 12) goto L26;
        A0t[1] = "a";
        r6 = r9 * r8;
        goto L8
    L26:
        throw new RuntimeException();
    L8:
        if (r7.A02 == (this.A01.A01() - 1)) goto L11;
        leftAbsolute = false;
        float deltaX3 = r7.A00;
        deltaX2 = deltaX3 * r8;
    L11:
        if (scrollX >= r6) goto L18;
        if (rightAbsolute == false) goto L14;
        this.A0V.onPull(Math.abs(r6 - scrollX) / r8);
        r11 = true;
    L14:
        scrollX = r6;
    L15:
        this.A05 += scrollX - ((int) scrollX);
        scrollTo((int) scrollX, getScrollY());
        A0Z((int) scrollX);
        return r11;
    L18:
        if (scrollX <= deltaX2) goto L15;
        if (leftAbsolute == false) goto L23;
        EdgeEffect r10 = this.A0W;
        float r12 = Math.abs(scrollX - deltaX2);
        float scrollX2 = r8;
        String[] r4 = A0t;
        if (r4[4].length() == r4[5].length()) goto L24;
        r10.onPull(r12 / scrollX2);
        r11 = true;
        goto L23
    L24:
        A0t[1] = "TwKB2lBmR";
        r10.onPull(r12 / scrollX2);
        r11 = true;
    L23:
        scrollX = deltaX2;
        goto L15
    }

    private final boolean A0Y(float r5, float r6) {
        if (r5 >= this.A0I) goto L7;
        if (r6 <= 0.0f) goto L7;
    L12:
        return true;
    L7:
        if (r5 > (getWidth() - this.A0I)) goto L9;
    L14:
        return false;
    L9:
        if (A0t[2].length() == 14) goto L16;
        String[] r2 = A0t;
        r2[3] = "LoLbwLodEQ0RZhoADzk4YxqyeMxGbPNe";
        r2[6] = "uXFtlpuRRgamX4n9Zkql1HjWorEkSQ7b";
        if (r6 >= 0.0f) goto L14;
    L16:
        throw new RuntimeException();
    }

    private boolean A0Z(int r10) {
        int r5 = this.A0r.size();
        String r3 = A08(397, 53, 60);
        if (r5 == 0) goto L5;
        C3Z r8 = A03();
        int r7 = getClientWidth();
        int r0 = this.A0M;
        int currentPage = r7 + r0;
        int r2 = r8.A02;
        float r1 = ((r10 / r7) - r8.A00) / (r8.A01 + (r0 / r7));
        this.A0e = false;
        A0I(r2, r1, (int) (currentPage * r1));
        if (this.A0e == false) goto L21;
        return true;
    L21:
        throw new IllegalStateException(r3);
    L5:
        if (this.A0g == false) goto L7;
        return false;
    L7:
        this.A0e = false;
        A0I(0, 0.0f, 0);
        String[] r4 = A0t;
        if (r4[4].length() != r4[5].length()) goto L10;
        A0t[2] = "c3ramapljB1reDSufYjA";
        if (this.A0e == false) goto L15;
        return false;
    L15:
        throw new IllegalStateException(r3);
    L10:
        throw new RuntimeException();
    }

    private final boolean A0a(int r6) {
        View r3 = findFocus();
        if (r3 != this) goto L31;
        r3 = null;
    L5:
        boolean r4 = false;
        View nextFocused = FocusFinder.getInstance().findNextFocus(this, r3, r6);
        if (nextFocused == null) goto L23;
        if (nextFocused == r3) goto L23;
        if (r6 != 17) goto L17;
        int r1 = A02(this.A0o, nextFocused).left;
        int r0 = A02(this.A0o, r3).left;
        if (r3 == null) goto L16;
        if (r1 < r0) goto L16;
        r4 = A0V();
    L13:
        if (r4 == false) goto L15;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r6));
    L15:
        return r4;
    L16:
        r4 = nextFocused.requestFocus();
        goto L13
    L17:
        if (r6 != 66) goto L13;
        int r2 = A02(this.A0o, nextFocused).left;
        int r5 = A02(this.A0o, r3).left;
        if (r3 == null) goto L22;
        if (r2 > r5) goto L22;
        r4 = A0W();
    L22:
        r4 = nextFocused.requestFocus();
    L23:
        if (r6 != 17) goto L25;
    L26:
        r4 = A0V();
        goto L13
    L25:
        if (r6 == 1) goto L26;
        if (r6 != 66) goto L29;
    L30:
        r4 = A0W();
        goto L13
    L29:
        if (r6 != 2) goto L13;
    L31:
        if (r3 == null) goto L5;
        boolean r7 = false;
        ViewParent r8 = r3.getParent();
    L34:
        if ((r8 instanceof ViewGroup) == false) goto L37;
        if (r8 == this) goto L36;
        r8 = r8.getParent();
        goto L34
    L36:
        r7 = true;
    L37:
        if (r7 == true) goto L5;
        StringBuilder r9 = new StringBuilder();
        r9.append(r3.getClass().getSimpleName());
        ViewParent parent = r3.getParent();
    L40:
        if ((parent instanceof ViewGroup) == false) goto L43;
        r9.append(A08(0, 4, 21)).append(parent.getClass().getSimpleName());
        parent = parent.getParent();
        goto L40
    L43:
        Log.e(A08(300, 9, 47), A08(309, 72, 80) + r9.toString());
        r3 = null;
        goto L5
    }

    private final boolean A0b(KeyEvent r5) {
        if (r5.getAction() == 0) goto L5;
        return false;
    L5:
        switch(r5.getKeyCode()) {
            case 21: goto L21;
            case 22: goto L13;
            case 61: goto L7;
            default: goto L25;
        };
    L7:
        boolean handled = r5.hasNoModifiers();
        if (handled == true) goto L26;
        boolean handled2 = r5.hasModifiers(1);
        if (handled2 == true) goto L28;
        return false;
    L28:
        return A0a(1);
    L26:
        return A0a(2);
    L13:
        boolean r3 = r5.hasModifiers(2);
        String[] r2 = A0t;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L16;
        A0t[1] = "lC1XoLB2bpdljamdt6Vm";
        if (r3 == false) goto L30;
        return A0W();
    L30:
        return A0a(66);
    L16:
        throw new RuntimeException();
    L21:
        boolean handled3 = r5.hasModifiers(2);
        if (handled3 == false) goto L32;
        return A0V();
    L32:
        return A0a(17);
    L25:
        return false;
    }

    public static boolean A0c(View r1) {
        if (r1.getClass().getAnnotation(ViewPager$DecorView.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0d(View r15, boolean r16, int r17, int r18, int r19) {
        if ((r15 instanceof ViewGroup) == false) goto L22;
        ViewGroup r3 = (ViewGroup) r15;
        int i = r15.getScrollX();
        int count = r15.getScrollY();
        int r2 = r3.getChildCount() - 1;
    L5:
        if (r2 < 0) goto L22;
        View r9 = r3.getChildAt(r2);
        if ((r18 + i) < r9.getLeft()) goto L19;
        if ((r18 + i) >= r9.getRight()) goto L19;
        if ((r19 + count) < r9.getTop()) goto L19;
        if ((r19 + count) >= r9.getBottom()) goto L19;
        int r12 = (r18 + i) - r9.getLeft();
        int r13 = r19 + count;
        if (A0t[1].length() == 12) goto L21;
        String[] r4 = A0t;
        r4[4] = "";
        r4[5] = "";
        if (A0d(r9, true, r17, r12, r13 - r9.getTop()) == false) goto L19;
        return true;
    L21:
        throw new RuntimeException();
    L19:
        r2 = r2 - 1;
    L22:
        if (r16 == true) goto L24;
    L26:
        return false;
    L24:
        if (r15.canScrollHorizontally(-r17) == false) goto L26;
        return true;
    }

    public final void A0e() {
        int r3 = this.A01.A01();
        this.A0G = r3;
        int r1 = this.A0r.size();
        int adapterCount = this.A0L;
        if (r1 >= ((adapterCount * 2) + 1)) goto L27;
        int adapterCount2 = this.A0r.size();
        if (adapterCount2 >= r3) goto L27;
        boolean r10 = true;
    L7:
        int i = this.A00;
        boolean r9 = false;
        int newCurrItem = 0;
    L8:
        int adapterCount3 = this.A0r.size();
        if (newCurrItem >= adapterCount3) goto L28;
        C3Z r8 = this.A0r.get(newCurrItem);
        int r7 = this.A01.A02(r8.A03);
        if (r7 == (-1)) goto L12;
        if (r7 != (-2)) goto L21;
        this.A0r.remove(newCurrItem);
        newCurrItem = newCurrItem - 1;
        if (r9 == true) goto L18;
        r9 = true;
    L18:
        this.A01.A07(this, r8.A02, r8.A03);
        r10 = true;
        int r2 = this.A00;
        int adapterCount4 = r8.A02;
        if (r2 != adapterCount4) goto L12;
        int adapterCount5 = r3 - 1;
        i = Math.max(0, Math.min(this.A00, adapterCount5));
        r10 = true;
        goto L12
    L21:
        int adapterCount6 = r8.A02;
        if (adapterCount6 == r7) goto L12;
        int r4 = r8.A02;
        int adapterCount7 = this.A00;
        if (r4 != adapterCount7) goto L26;
        i = r7;
    L26:
        r8.A02 = r7;
        r10 = true;
    L12:
        newCurrItem = newCurrItem + 1;
        goto L8
    L28:
        Collections.sort(this.A0r, A0x);
        if (r10 == false) goto L51;
        int r5 = getChildCount();
        int newCurrItem2 = 0;
    L31:
        if (newCurrItem2 >= r5) goto L36;
        C30073a r6 = (C30073a) getChildAt(newCurrItem2).getLayoutParams();
        if (r6.A05 == true) goto L35;
        r6.A00 = 0.0f;
    L35:
        newCurrItem2 = newCurrItem2 + 1;
        goto L31
    L36:
        A0N(i, false, true);
        if (A0t[2].length() == 14) goto L41;
        A0t[2] = "iBz2AIJ6C";
        requestLayout();
        return;
    L41:
        throw new RuntimeException();
    L51:
        return;
    L27:
        r10 = false;
        goto L7
    }

    public final void A0f() {
        A0G(this.A00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> r7, int r8, int r9) {
        int r5 = r7.size();
        int r4 = getDescendantFocusability();
        if (r4 == 393216) goto L16;
        int r3 = 0;
    L5:
        int focusableCount = getChildCount();
        if (r3 >= focusableCount) goto L16;
        View r2 = getChildAt(r3);
        int focusableCount2 = r2.getVisibility();
        if (focusableCount2 != 0) goto L14;
        C3Z r0 = A07(r2);
        if (r0 == null) goto L14;
        int descendantFocusability = r0.A02;
        int focusableCount3 = this.A00;
        if (descendantFocusability != focusableCount3) goto L14;
        r2.addFocusables(r7, r8, r9);
    L14:
        r3 = r3 + 1;
    L16:
        if (r4 != 262144) goto L20;
        int focusableCount4 = r7.size();
        if (r5 == focusableCount4) goto L20;
        return;
    L20:
        if (isFocusable() == true) goto L22;
        return;
    L22:
        int descendantFocusability2 = r9 & 1;
        if (descendantFocusability2 == 1) goto L25;
    L29:
        if (r7 == null) goto L38;
        r7.add(this);
        return;
    L38:
        return;
    L25:
        if (isInTouchMode() == false) goto L29;
        if (isFocusableInTouchMode() == true) goto L29;
    }

    @Override // android.view.ViewGroup
    public final void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        if (checkLayoutParams(r6) == true) goto L5;
        r6 = generateLayoutParams(r6);
    L5:
        C30073a r2 = (C30073a) r6;
        r2.A05 |= A0c(r4);
        if (this.A0h == false) goto L14;
        if (r2 != null) goto L9;
    L10:
        r2.A03 = true;
        if (A0t[2].length() == 14) goto L16;
        A0t[1] = "XL6oa3uLuKs2IOpHyjfCXdHiJnTalh";
        addViewInLayout(r4, r5, r6);
        return;
    L16:
        throw new RuntimeException();
    L9:
        if (r2.A05 == false) goto L10;
        throw new IllegalStateException(A08(86, 41, 16));
    L14:
        super.addView(r4, r5, r6);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r5) {
        if (this.A01 != null) goto L5;
        return false;
    L5:
        int width = getClientWidth();
        int scrollX = getScrollX();
        if (r5 < 0) goto L8;
        if (r5 > 0) goto L13;
        return false;
    L13:
        if (scrollX >= ((int) (width * this.A07))) goto L18;
        return true;
    L18:
        return false;
    L8:
        if (scrollX <= ((int) (width * this.A02))) goto L17;
        return true;
    L17:
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof C30073a) == true) goto L5;
    L8:
        return false;
    L5:
        if (super.checkLayoutParams(r2) == false) goto L8;
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.A0j = true;
        if (this.A0X.isFinished() == false) goto L5;
    L14:
        A0R(true);
        return;
    L5:
        if (this.A0X.computeScrollOffset() == false) goto L14;
        int r4 = getScrollX();
        int y = getScrollY();
        int x = this.A0X.getCurrX();
        int oldY = this.A0X.getCurrY();
        if (r4 != x) goto L9;
        if (y != oldY) goto L9;
    L12:
        C3T.A07(this);
        return;
    L9:
        scrollTo(x, oldY);
        if (A0Z(x) == true) goto L12;
        this.A0X.abortAnimation();
        scrollTo(0, oldY);
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r2) {
        if (super.dispatchKeyEvent(r2) == false) goto L5;
    L6:
        return true;
    L5:
        if (A0b(r2) == true) goto L6;
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r8) {
        if (r8.getEventType() == 4096) goto L5;
        int r5 = getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L23;
        View r6 = getChildAt(r4);
        int childCount = r6.getVisibility();
        if (childCount != 0) goto L22;
        C3Z r0 = A07(r6);
        if (r0 == null) goto L22;
        int r3 = r0.A02;
        String[] r2 = A0t;
        String r1 = r2[7];
        String r7 = r2[0];
        int i = r1.charAt(10);
        int childCount2 = r7.charAt(10);
        if (i != childCount2) goto L15;
        String[] r9 = A0t;
        r9[4] = "";
        r9[5] = "";
        int childCount3 = this.A00;
        if (r3 != childCount3) goto L22;
        if (r6.dispatchPopulateAccessibilityEvent(r8) == false) goto L22;
        return true;
    L15:
        throw new RuntimeException();
    L22:
        r4 = r4 + 1;
        goto L7
    L23:
        return false;
    L5:
        return super.dispatchPopulateAccessibilityEvent(r8);
    }

    @Override // android.view.View
    public final void draw(Canvas r8) {
        super.draw(r8);
        boolean r6 = false;
        int r0 = getOverScrollMode();
        if (r0 != 0) goto L5;
    L14:
        boolean r3 = this.A0V.isFinished();
        int overScrollMode = A0t[1].length();
        if (overScrollMode == 12) goto L25;
        A0t[1] = "sR19g1oBfMrUqPxbyG4ArbsnA";
        if (r3 == true) goto L19;
    L18:
        int r5 = r8.save();
        int width = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int height = getWidth();
        r8.rotate(270.0f);
        int overScrollMode2 = -width;
        r8.translate(overScrollMode2 + getPaddingTop(), this.A02 * height);
        this.A0V.setSize(width, height);
        boolean needsInvalidate = this.A0V.draw(r8);
        r6 = false | needsInvalidate;
        r8.restoreToCount(r5);
    L19:
        boolean needsInvalidate2 = this.A0W.isFinished();
        if (needsInvalidate2 == true) goto L22;
        int width2 = r8.save();
        int r7 = getWidth();
        int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        r8.rotate(90.0f);
        r8.translate(-getPaddingTop(), (-(this.A07 + 1.0f)) * r7);
        this.A0W.setSize(height2, r7);
        boolean needsInvalidate3 = this.A0W.draw(r8);
        r6 = r6 | needsInvalidate3;
        r8.restoreToCount(width2);
    L22:
        if (r6 == false) goto L29;
        C3T.A07(this);
        return;
    L29:
        return;
    L25:
        String[] r2 = A0t;
        r2[4] = "";
        r2[5] = "";
        if (r3 == true) goto L19;
    L5:
        if (r0 != 1) goto L28;
        C3E r4 = this.A01;
        String[] r9 = A0t;
        String r1 = r9[7];
        String r10 = r9[0];
        int overScrollMode3 = r1.charAt(10);
        if (overScrollMode3 != r10.charAt(10)) goto L9;
        A0t[1] = "uCo1AgFx4bPu4bwpitwpleYcuNfeFds";
        if (r4 == null) goto L28;
        if (r4.A01() <= 1) goto L28;
    L9:
        throw new RuntimeException();
    L28:
        this.A0V.finish();
        this.A0W.finish();
        goto L22
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r1 = this.A0S;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.isStateful() == false) goto L9;
        r1.setState(getDrawableState());
        return;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C30073a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new C30073a(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return generateDefaultLayoutParams();
    }

    public C3E getAdapter() {
        return this.A01;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r3, int r4) {
        if (this.A0F != 2) goto L7;
        int result = (r3 - 1) - r4;
    L5:
        int index = ((C30073a) this.A0b.get(result).getLayoutParams()).A01;
        return index;
    L7:
        result = r4;
        goto L5
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public int getCurrentItem() {
        return this.A00;
    }

    public int getOffscreenPageLimit() {
        return this.A0L;
    }

    public int getPageMargin() {
        return this.A0M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.A0q);
        Scroller r0 = this.A0X;
        if (r0 != null) goto L5;
    L7:
        super.onDetachedFromWindow();
        return;
    L5:
        if (r0.isFinished() == true) goto L7;
        this.A0X.abortAnimation();
        goto L7
    }

    @Override // android.view.View
    public final void onDraw(Canvas r18) {
        super.onDraw(r18);
        if (this.A0M > 0) goto L5;
        return;
    L5:
        if (this.A0S != null) goto L7;
        return;
    L7:
        if (this.A0r.size() > 0) goto L9;
        return;
    L9:
        if (this.A01 == null) goto L45;
        int lastPos = getScrollX();
        int firstPos = getWidth();
        float r7 = this.A0M / firstPos;
        int r6 = 0;
        C3Z r3 = this.A0r.get(0);
        float r2 = r3.A00;
        int r5 = this.A0r.size();
        int itemIndex = r3.A02;
        int r0 = this.A0r.get(r5 - 1).A02;
    L12:
        if (itemIndex >= r0) goto L47;
    L14:
        if (itemIndex <= r3.A02) goto L22;
        if (r6 >= r5) goto L22;
        r6 = r6 + 1;
        C3Z r4 = this.A0r.get(r6);
        String[] r12 = A0t;
        String r1 = r12[7];
        String r13 = r12[0];
        int scrollX = r1.charAt(10);
        if (scrollX != r13.charAt(10)) goto L19;
        A0t[2] = "Qpfq";
        r3 = r4;
    L19:
        throw new RuntimeException();
    L22:
        if (itemIndex != r3.A02) goto L35;
        float r14 = (r3.A00 + r3.A01) * firstPos;
        r2 = (r3.A00 + r3.A01) + r7;
    L25:
        if ((this.A0M + r14) <= lastPos) goto L29;
        Drawable r15 = this.A0S;
        int r16 = Math.round(r14);
        int r17 = this.A0Q;
        int scrollX2 = Math.round(this.A0M + r14);
        r15.setBounds(r16, r17, scrollX2, this.A09);
        Drawable r19 = this.A0S;
        String[] r110 = A0t;
        String r8 = r110[7];
        String r111 = r110[0];
        int scrollX3 = r8.charAt(10);
        if (scrollX3 == r111.charAt(10)) goto L34;
        A0t[1] = "";
        r19.draw(r18);
        goto L29
    L34:
        String[] r112 = A0t;
        r112[4] = "";
        r112[5] = "";
        r19.draw(r18);
    L29:
        int r113 = lastPos + firstPos;
        int scrollX4 = A0t[1].length();
        if (scrollX4 == 12) goto L19;
        A0t[1] = "DrXdt";
        if (r14 > r113) goto L46;
        itemIndex = itemIndex + 1;
        goto L12
    L46:
        return;
    L35:
        float r9 = this.A01.A00(itemIndex);
        r14 = (r2 + r9) * firstPos;
        r2 = r2 + (r9 + r7);
        goto L25
    L47:
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r18) {
        int r2 = r18.getAction() & 255;
        if (r2 != 3) goto L5;
    L6:
        A0U();
        String[] r3 = A0t;
        if (r3[4].length() != r3[5].length()) goto L9;
        A0t[2] = "iW5W";
        return false;
    L9:
        throw new RuntimeException();
    L5:
        if (r2 == 1) goto L6;
        if (r2 != 0) goto L14;
    L19:
        switch(r2) {
            case 0: goto L59;
            case 1: goto L20;
            case 2: goto L28;
            case 3: goto L20;
            case 4: goto L20;
            case 5: goto L20;
            case 6: goto L27;
            default: goto L20;
        };
    L20:
        VelocityTracker r5 = this.A0U;
        if (A0t[2].length() == 14) goto L66;
        String[] r4 = A0t;
        r4[3] = "qZEBvpK5WM51NnTYZj9Wv9V85vPNkfCF";
        r4[6] = "8DoAZte0LwUXg2aXlHvSBWFBy3vUeqDy";
        if (r5 != null) goto L25;
        this.A0U = VelocityTracker.obtain();
    L25:
        this.A0U.addMovement(r18);
        return this.A0i;
    L66:
        throw new RuntimeException();
    L27:
        A0P(r18);
        goto L20
    L28:
        int r1 = this.A08;
        if (r1 == (-1)) goto L20;
        int r6 = r18.findPointerIndex(r1);
        float r7 = r18.getX(r6);
        float r8 = r7 - this.A05;
        float r10 = Math.abs(r8);
        float r9 = r18.getY(r6);
        float y = Math.abs(r9 - this.A04);
        if (r8 != 0.0f) goto L34;
    L39:
        int r11 = this.A0R;
        if (r10 <= r11) goto L57;
        if ((0.5f * r10) <= y) goto L57;
        this.A0i = true;
        A0T(true);
        setScrollState(1);
        if (r8 <= 0.0f) goto L55;
        float r12 = this.A03;
        int r13 = this.A0R;
        String[] r14 = A0t;
        if (r14[7].charAt(10) == r14[0].charAt(10)) goto L54;
        float r15 = r12 + r13;
    L48:
        this.A05 = r15;
        this.A06 = r9;
        setScrollingCacheEnabled(true);
    L50:
        if (this.A0i == false) goto L20;
        if (A0X(r7) == false) goto L20;
        C3T.A07(this);
        goto L20
    L54:
        String[] r16 = A0t;
        r16[7] = "WpQimEPBWZ8vG05HKhTxshBMY3NNEur0";
        r16[0] = "BEtp4ufX6D8x3OZlDxdpMoFh1oKQqP0t";
        r15 = r12 + r13;
        goto L48
    L55:
        r15 = this.A03 - this.A0R;
    L57:
        if (y <= r11) goto L50;
        this.A0k = true;
        goto L50
    L34:
        if (A0Y(this.A05, r8) == true) goto L39;
        if (A0d(this, false, (int) r8, (int) r7, (int) r9) == false) goto L39;
        this.A05 = r7;
        this.A06 = r9;
        this.A0k = true;
        return false;
    L59:
        float r0 = r18.getX();
        this.A03 = r0;
        this.A05 = r0;
        float r17 = r18.getY();
        this.A04 = r17;
        this.A06 = r17;
        this.A08 = r18.getPointerId(0);
        this.A0k = false;
        this.A0j = true;
        this.A0X.computeScrollOffset();
        if (this.A0P == 2) goto L62;
    L64:
        A0R(false);
        this.A0i = false;
        goto L20
    L62:
        if (Math.abs(this.A0X.getFinalX() - this.A0X.getCurrX()) <= this.A0C) goto L64;
        this.A0X.abortAnimation();
        this.A0m = false;
        A0f();
        this.A0i = true;
        A0T(true);
        setScrollState(1);
        goto L20
    L14:
        if (this.A0i == false) goto L17;
        return true;
    L17:
        if (this.A0k == false) goto L19;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        int paddingLeft = getChildCount();
        int paddingRight = r22 - r20;
        int r5 = r23 - r21;
        int scrollX = getPaddingLeft();
        int decorCount = getPaddingTop();
        int childLeft = getPaddingRight();
        int r16 = getPaddingBottom();
        int hgrav = getScrollX();
        int paddingBottom = 0;
        int i = 0;
    L3:
        int r13 = 8;
        String[] r2 = A0t;
        String r1 = r2[4];
        String r0 = r2[5];
        int count = r1.length();
        if (count != r0.length()) goto L6;
        A0t[1] = "";
        if (i >= paddingLeft) goto L29;
        View r11 = getChildAt(i);
        if (r11.getVisibility() == 8) goto L19;
        C30073a r3 = (C30073a) r11.getLayoutParams();
        if (r3.A05 == false) goto L19;
        int count2 = r3.A04 & 7;
        int childTop = r3.A04 & 112;
        switch(count2) {
            case 1: goto L28;
            case 2: goto L15;
            case 3: goto L27;
            case 4: goto L15;
            case 5: goto L23;
            default: goto L15;
        };
    L15:
        int r12 = scrollX;
    L16:
        switch(childTop) {
            case 16: goto L22;
            case 48: goto L21;
            case 80: goto L20;
            default: goto L17;
        };
    L17:
        int count3 = decorCount;
    L18:
        int r14 = r12 + hgrav;
        int width = r14 + r11.getMeasuredWidth();
        r11.layout(r14, count3, width, r11.getMeasuredHeight() + count3);
        paddingBottom = paddingBottom + 1;
        goto L19
    L20:
        int count4 = r5 - r16;
        count3 = count4 - r11.getMeasuredHeight();
        r16 = r16 + r11.getMeasuredHeight();
        goto L18
    L21:
        count3 = decorCount;
        decorCount = decorCount + r11.getMeasuredHeight();
        goto L18
    L22:
        count3 = Math.max((r5 - r11.getMeasuredHeight()) / 2, decorCount);
        goto L18
    L23:
        int r15 = paddingRight - childLeft;
        int r17 = r11.getMeasuredWidth();
        String[] r4 = A0t;
        String r6 = r4[7];
        String r7 = r4[0];
        int count5 = r6.charAt(10);
        if (count5 != r7.charAt(10)) goto L6;
        A0t[1] = "51Hkg";
        r12 = r15 - r17;
        childLeft = childLeft + r11.getMeasuredWidth();
        goto L16
    L27:
        r12 = scrollX;
        scrollX = scrollX + r11.getMeasuredWidth();
        goto L16
    L28:
        r12 = Math.max((paddingRight - r11.getMeasuredWidth()) / 2, scrollX);
    L19:
        i = i + 1;
        goto L3
    L29:
        int paddingRight2 = (paddingRight - scrollX) - childLeft;
        int i2 = 0;
    L30:
        if (i2 >= paddingLeft) goto L42;
        View r18 = getChildAt(i2);
        if (r18.getVisibility() == r13) goto L41;
        C30073a r8 = (C30073a) r18.getLayoutParams();
        if (r8.A05 == true) goto L41;
        C3Z r9 = A07(r18);
        if (r9 == null) goto L41;
        int childWidth = scrollX + ((int) (paddingRight2 * r9.A00));
        if (r8.A03 == false) goto L40;
        r8.A03 = false;
        int widthSpec = View.MeasureSpec.makeMeasureSpec((int) (paddingRight2 * r8.A00), 1073741824);
        r18.measure(widthSpec, View.MeasureSpec.makeMeasureSpec((r5 - decorCount) - r16, 1073741824));
    L40:
        int heightSpec = r18.getMeasuredWidth();
        int widthSpec2 = r18.getMeasuredHeight();
        int r10 = decorCount;
        r18.layout(childWidth, r10, heightSpec + childWidth, widthSpec2 + r10);
    L41:
        i2 = i2 + 1;
        r13 = 8;
        goto L30
    L42:
        this.A0Q = decorCount;
        this.A09 = r5 - r16;
        this.A0D = paddingBottom;
        if (this.A0g == false) goto L48;
        int r24 = this.A00;
        boolean r25 = false;
        String[] r26 = A0t;
        if (r26[4].length() != r26[5].length()) goto L47;
        String[] r27 = A0t;
        r27[4] = "";
        r27[5] = "";
        A0M(r24, false, 0, false);
    L50:
        this.A0g = r25;
        return;
    L47:
        throw new RuntimeException();
    L48:
        r25 = false;
    L6:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r8, Rect r9) {
        int i = getChildCount();
        int count = r8 & 2;
        if (count == 0) goto L19;
        int end = 0;
        int r6 = 1;
    L5:
        if (end == i) goto L22;
        View child = getChildAt(end);
        int index = A0t[2].length();
        if (index == 14) goto L21;
        String[] r2 = A0t;
        r2[3] = "wvs0VrXDMEHK1ZrgMliCmQkmYIqFRPYZ";
        r2[6] = "yeuyy9yC0QSIfk9tyj8D1No5khczL5F7";
        int count2 = child.getVisibility();
        if (count2 != 0) goto L18;
        C3Z r0 = A07(child);
        if (r0 == null) goto L18;
        int index2 = r0.A02;
        int count3 = this.A00;
        if (index2 != count3) goto L18;
        if (child.requestFocus(r8, r9) == false) goto L18;
        return true;
    L18:
        end = end + r6;
        goto L5
    L21:
        throw new RuntimeException();
    L22:
        return false;
    L19:
        end = i - 1;
        r6 = -1;
        i = -1;
        goto L5
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r5) {
        if ((r5 instanceof WrappedParcelable) == true) goto L6;
        super.onRestoreInstanceState(r5);
        return;
    L6:
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) goto L11;
        Context r3 = getContext();
        String[] r2 = A0t;
        String r1 = r2[3];
        String r4 = r2[6];
        if (r1.charAt(15) == r4.charAt(15)) goto L21;
        String[] r6 = A0t;
        r6[7] = "Ly8LvMv3iU8o2fiJAVqvd6K7Aqz3gZKY";
        r6[0] = "HcNmsPXina8Ul250FP3kUGj1pgK53N1r";
        classLoader = r3.getClassLoader();
        goto L11
    L21:
        throw new RuntimeException();
    L11:
        Parcelable state = ((WrappedParcelable) r5).unwrap(classLoader);
        if ((state instanceof ViewPager$SavedState) == true) goto L15;
        super.onRestoreInstanceState(state);
        return;
    L15:
        ViewPager$SavedState r7 = (ViewPager$SavedState) state;
        super.onRestoreInstanceState(r7.A02());
        if (this.A01 == null) goto L19;
        A0N(r7.A00, false, true);
        return;
    L19:
        this.A0O = r7.A00;
        this.A0T = r7.A01;
        this.A0a = r7.A02;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable superState = super.onSaveInstanceState();
        ViewPager$SavedState ss = new ViewPager$SavedState(superState);
        ss.A00 = this.A00;
        C3E r0 = this.A01;
        if (r0 == null) goto L5;
        Parcelable superState2 = r0.A03();
        ss.A01 = superState2;
    L5:
        Parcelable superState3 = new WrappedParcelable(ss);
        return superState3;
    }

    @Override // android.view.View
    public final void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        if (r2 == r4) goto L6;
        int r0 = this.A0M;
        A0K(r2, r4, r0, r0);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View r2) {
        if (this.A0h == false) goto L6;
        removeViewInLayout(r2);
        return;
    L6:
        super.removeView(r2);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.facebook.ads.redexgen.X.3e] */
    public void setAdapter(C3E r7) {
        C3E r0 = this.A01;
        if (r0 == null) goto L9;
        r0.A06(null);
        int r5 = 0;
    L5:
        int i = this.A0r.size();
        if (r5 >= i) goto L8;
        C3Z r1 = this.A0r.get(r5);
        this.A01.A07(this, r1.A02, r1.A03);
        r5 = r5 + 1;
        goto L5
    L8:
        this.A0r.clear();
        A0A();
        this.A00 = 0;
        scrollTo(0, 0);
    L9:
        this.A01 = r7;
        this.A0G = 0;
        if (r7 != null) goto L12;
    L17:
        List<ViewPager.OnAdapterChangeListener> r2 = this.A0c;
        if (r2 != null) goto L20;
        return;
    L20:
        if (r2.isEmpty() == false) goto L22;
        return;
    L22:
        if (0 >= this.A0c.size()) goto L31;
        this.A0c.get(0);
        throw new NullPointerException(A08(381, 16, 117));
    L31:
        return;
    L12:
        if (this.A0Z != null) goto L14;
        this.A0Z = new C30113e(this);
    L14:
        this.A01.A06(this.A0Z);
        this.A0m = false;
        boolean r3 = this.A0g;
        this.A0g = true;
        C3E oldAdapter = this.A01;
        this.A0G = oldAdapter.A01();
        if (this.A0O < 0) goto L25;
        A0N(this.A0O, false, true);
        this.A0O = -1;
        this.A0T = null;
        this.A0a = null;
        goto L17
    L25:
        if (r3 == true) goto L27;
        A0f();
        goto L17
    L27:
        requestLayout();
        goto L17
    }

    public void setCurrentItem(int r3) {
        this.A0m = false;
        A0N(r3, !this.A0g, false);
    }

    public void setOffscreenPageLimit(int r6) {
        if (r6 >= 1) goto L6;
        Log.w(A08(300, 9, 47), A08(127, 31, 60) + r6 + A08(51, 26, 90) + 1);
        r6 = 1;
    L6:
        if (r6 == this.A0L) goto L9;
        this.A0L = r6;
        A0f();
        return;
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC30093c r1) {
        this.A0Y = r1;
    }

    public void setPageMargin(int r3) {
        int width = this.A0M;
        this.A0M = r3;
        int oldMargin = getWidth();
        A0K(oldMargin, oldMargin, r3, width);
        requestLayout();
    }

    public void setPageMarginDrawable(int r2) {
        setPageMarginDrawable(AbstractC29912k.A00(getContext(), r2));
    }

    public void setPageMarginDrawable(Drawable r2) {
        this.A0S = r2;
        if (r2 == null) goto L5;
        refreshDrawableState();
    L5:
        if (r2 != null) goto L9;
        boolean r0 = true;
    L7:
        setWillNotDraw(r0);
        invalidate();
        return;
    L9:
        r0 = false;
        goto L7
    }

    public void setScrollState(int r2) {
        if (this.A0P != r2) goto L5;
        return;
    L5:
        this.A0P = r2;
        if (0 == 0) goto L10;
        if (r2 == 0) goto L12;
        boolean r0 = true;
    L9:
        A0S(r0);
        goto L10
    L12:
        r0 = false;
    L10:
        A0F(r2);
    }

    private void setScrollingCacheEnabled(boolean r2) {
        if (this.A0n == r2) goto L6;
        this.A0n = r2;
        return;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable r2) {
        if (super.verifyDrawable(r2) == false) goto L5;
    L6:
        return true;
    L5:
        if (r2 == this.A0S) goto L6;
        return false;
    }
}
