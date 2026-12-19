package com.yy.appbase.ui.widget.horizontallist;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.SoundEffectConstants;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Checkable;
import android.widget.ListAdapter;
import android.widget.RemoteViews;
import androidx.collection.i;
import com.live.party.R;
import com.yy.base.logger.m;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@RemoteViews.RemoteView
public class HListView extends AbsHListView {
    private ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> h1;
    private ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> i1;
    Drawable j1;
    int k1;
    int l1;
    Drawable m1;
    Drawable n1;
    private boolean o1;
    private boolean p1;
    private boolean q1;
    private boolean r1;
    private boolean s1;
    private boolean t1;
    private final Rect u1;
    private Paint v1;
    private final b w1;
    private c x1;

    static /* synthetic */ class a {
    }

    private static class b {
        private int a;
        private int b;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        public int a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        void c(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private class c implements Runnable {
        private int a;
        private int b;
        final /* synthetic */ HListView c;

        private c(HListView r1) {
            this.c = r1;
        }

        /* synthetic */ c(HListView r1, a r2) {
            this(r1);
        }

        public c a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.G1(this.a, this.b);
        }
    }

    public HListView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.hlv_listViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HListView(Context r9, AttributeSet r10, int r11) {
        super(r9, r10, r11);
        this.h1 = new ArrayList();
        this.i1 = new ArrayList();
        boolean r0 = true;
        this.s1 = true;
        int r1 = 0;
        this.t1 = false;
        this.u1 = new Rect();
        CharSequence[] r3 = null;
        this.w1 = new b(0 == true ? 1 : 0);
        TypedArray r12 = r9.getTheme().obtainStyledAttributes(r10, new int[]{android.R.attr.entries, android.R.attr.divider, R.attr.hlv_dividerWidth, R.attr.hlv_footerDividersEnabled, R.attr.hlv_headerDividersEnabled, R.attr.hlv_measureWithChild, R.attr.hlv_overScrollFooter, R.attr.hlv_overScrollHeader}, r11, 0);
        int r13 = -1;
        if (r12 == null) goto L5;
        r3 = r12.getTextArray(0);
        Drawable r2 = r12.getDrawable(1);
        Drawable r4 = r12.getDrawable(7);
        Drawable r5 = r12.getDrawable(6);
        r1 = r12.getDimensionPixelSize(2, 0);
        boolean r6 = r12.getBoolean(4, true);
        boolean r7 = r12.getBoolean(3, true);
        r13 = r12.getInteger(5, -1);
        r12.recycle();
        boolean r14 = r7;
        r0 = r6;
    L6:
        if (r3 == null) goto L8;
        setAdapter(new ArrayAdapter(r9, android.R.layout.simple_list_item_1, r3));
    L8:
        if (r2 == null) goto L10;
        setDivider(r2);
    L10:
        if (r4 == null) goto L12;
        setOverscrollHeader(r4);
    L12:
        if (r5 == null) goto L14;
        setOverscrollFooter(r5);
    L14:
        if (r1 == 0) goto L16;
        setDividerWidth(r1);
    L16:
        this.q1 = r0;
        this.r1 = r14;
        this.l1 = r13;
        return;
    L5:
        r2 = null;
        r4 = null;
        r5 = null;
        r14 = true;
        goto L6
    }

    private View A1(View r10, View r11, int r12, int r13, int r14) {
        int r0 = getHorizontalFadingEdgeLength();
        int r7 = this.q;
        int r8 = n1(r13, r0, r7);
        int r1 = o1(r13, r0, r7);
        if (r12 <= 0) goto L11;
        View r15 = u1(r7 - 1, r10.getLeft(), true, this.U.top, false);
        int r16 = this.k1;
        View r17 = u1(r7, r15.getRight() + r16, true, this.U.top, true);
        if (r17.getRight() <= r1) goto L8;
        int r18 = -Math.min(Math.min(r17.getLeft() - r8, r17.getRight() - r1), (r14 - r13) / 2);
        r15.offsetLeftAndRight(r18);
        r17.offsetLeftAndRight(r18);
    L8:
        if (this.o0 == true) goto L10;
        j1(this.q - 2, r17.getLeft() - r16);
        R0();
        k1(this.q + 1, r17.getRight() + r16);
    L24:
        return r17;
    L10:
        k1(this.q + 1, r17.getRight() + r16);
        R0();
        j1(this.q - 2, r17.getLeft() - r16);
        goto L24
    L11:
        if (r12 >= 0) goto L18;
        if (r11 == null) goto L14;
        int r3 = r11.getLeft();
        boolean r4 = true;
    L15:
        r17 = u1(r7, r3, r4, this.U.top, true);
        if (r17.getLeft() >= r8) goto L23;
        r17.offsetLeftAndRight(Math.min(Math.min(r8 - r17.getLeft(), r1 - r17.getRight()), (r14 - r13) / 2));
    L23:
        f1(r17, r7);
        goto L24
    L14:
        r3 = r10.getLeft();
        r4 = false;
        goto L15
    L18:
        int r19 = r10.getLeft();
        r17 = u1(r7, r19, true, this.U.top, true);
        if (r19 >= r13) goto L23;
        if (r17.getRight() >= (r13 + 20)) goto L23;
        r17.offsetLeftAndRight(r13 - r17.getLeft());
        goto L23
    }

    private int C1(View r4) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        if (s1(r4, getChildAt(r1)) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return this.a + r1;
    L10:
        throw new IllegalArgumentException("newFocus is not a child of any of the children of the list!");
    }

    private void E1(View r5) {
        int r0 = r5.getMeasuredWidth();
        int r1 = r5.getMeasuredHeight();
        int r2 = this.U.top;
        int r3 = r5.getLeft();
        int r4 = r0 + r3;
        r5.layout(r3, r2, r4, r1 + r2);
    }

    private void F1(int r8) {
        l0(r8);
        int r0 = getWidth();
        Rect r1 = this.U;
        int r2 = r0 - r1.right;
        int r3 = r1.left;
        AbsHListView.k r4 = this.P;
        if (r8 >= 0) goto L21;
        int r9 = getChildCount();
        View r5 = getChildAt(r9 - 1);
    L6:
        if (r5.getRight() >= r2) goto L11;
        int r6 = (this.a + r9) - 1;
        if (r6 >= (this.t - 1)) goto L11;
        r5 = P0(r5, r6);
        r9 = r9 + 1;
    L11:
        if (r5.getBottom() >= r2) goto L13;
        l0(r2 - r5.getRight());
    L13:
        View r10 = getChildAt(0);
    L15:
        if (r10.getRight() >= r3) goto L38;
        if (r4.o(((AbsHListView.LayoutParams) r10.getLayoutParams()).a) == false) goto L19;
        detachViewFromParent(r10);
        r4.b(r10, this.a);
    L20:
        r10 = getChildAt(0);
        this.a++;
        goto L15
    L19:
        removeViewInLayout(r10);
        goto L20
    L38:
        return;
    L21:
        View r11 = getChildAt(0);
    L23:
        if (r11.getLeft() <= r3) goto L28;
        int r7 = this.a;
        if (r7 <= 0) goto L28;
        r11 = Q0(r11, r7);
        this.a--;
    L28:
        if (r11.getLeft() <= r3) goto L30;
        l0(r3 - r11.getLeft());
    L30:
        int r12 = getChildCount();
    L31:
        r12 = r12 - 1;
        View r13 = getChildAt(r12);
        if (r13.getLeft() <= r2) goto L49;
        if (r4.o(((AbsHListView.LayoutParams) r13.getLayoutParams()).a) == false) goto L36;
        detachViewFromParent(r13);
        r4.b(r13, this.a + r12);
        goto L31
    L36:
        removeViewInLayout(r13);
        goto L31
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(11)
    private void H1(View r17, int r18, int r19, boolean r20, int r21, boolean r22, boolean r23) {
        if (r22 == true) goto L5;
    L7:
        boolean r6 = false;
    L9:
        if (r6 == r17.isSelected()) goto L11;
        boolean r7 = true;
    L12:
        int r8 = this.i0;
        if (r8 > 0) goto L15;
    L19:
        boolean r9 = false;
    L21:
        if (r9 == r17.isPressed()) goto L23;
        boolean r10 = true;
    L24:
        if (r23 == false) goto L30;
        if (r7 == true) goto L30;
        if (r17.isLayoutRequested() == true) goto L30;
        boolean r11 = false;
    L31:
        AbsHListView.LayoutParams r12 = (AbsHListView.LayoutParams) r17.getLayoutParams();
        if (r12 != null) goto L34;
        r12 = (AbsHListView.LayoutParams) generateDefaultLayoutParams();
    L34:
        int r13 = this.f881J.getItemViewType(r18);
        r12.a = r13;
        int r14 = -1;
        if (r23 == false) goto L39;
        if (r12.c == true) goto L39;
    L41:
        if (r20 == true) goto L44;
        r14 = 0;
    L44:
        attachViewToParent(r17, r14, r12);
    L52:
        if (r7 == false) goto L54;
        r17.setSelected(r6);
    L54:
        if (r10 == false) goto L57;
        r17.setPressed(r9);
    L57:
        if (this.C == 0) goto L64;
        i<Boolean> r15 = this.F;
        if (r15 == null) goto L64;
        if ((r17 instanceof Checkable) == false) goto L63;
        ((Checkable) r17).setChecked(r15.h(r18, Boolean.FALSE).booleanValue());
        goto L64
    L63:
        r17.setActivated(r15.h(r18, Boolean.FALSE).booleanValue());
    L64:
        if (r11 == false) goto L70;
        int r16 = this.V;
        Rect r24 = this.U;
        int r25 = ViewGroup.getChildMeasureSpec(r16, r24.top + r24.bottom, ((ViewGroup.LayoutParams) r12).height);
        int r26 = ((ViewGroup.LayoutParams) r12).width;
        if (r26 <= 0) goto L68;
        int r5 = View.MeasureSpec.makeMeasureSpec(r26, 1073741824);
    L69:
        r17.measure(r5, r25);
    L71:
        int r27 = r17.getMeasuredWidth();
        int r28 = r17.getMeasuredHeight();
        if (r20 == false) goto L74;
        int r29 = r19;
    L75:
        if (r11 == false) goto L77;
        int r30 = r27 + r29;
        r17.layout(r29, r21, r30, r28 + r21);
    L79:
        if (this.b0 == true) goto L81;
    L83:
        if (r23 == true) goto L85;
        return;
    L85:
        if (((AbsHListView.LayoutParams) r17.getLayoutParams()).d == r18) goto L89;
        r17.jumpDrawablesToCurrentState();
        return;
    L89:
        return;
    L81:
        if (r17.isDrawingCacheEnabled() == true) goto L83;
        r17.setDrawingCacheEnabled(true);
        goto L83
    L77:
        r17.offsetLeftAndRight(r29 - r17.getLeft());
        r17.offsetTopAndBottom(r21 - r17.getTop());
        goto L79
    L74:
        r29 = r19 - r27;
        goto L75
    L68:
        r5 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L69
    L70:
        cleanupLayoutState(r17);
    L39:
        if (r12.b == false) goto L45;
        if (r13 == (-2)) goto L41;
    L45:
        r12.c = false;
        if (r13 != (-2)) goto L48;
        r12.b = true;
    L48:
        if (r20 == true) goto L51;
        r14 = 0;
    L51:
        addViewInLayout(r17, r14, r12, true);
    L30:
        r11 = true;
        goto L31
    L23:
        r10 = false;
        goto L24
    L15:
        if (r8 >= 3) goto L19;
        if (this.d0 != r18) goto L19;
        r9 = true;
        goto L21
    L11:
        r7 = false;
        goto L12
    L5:
        if (C0() == false) goto L7;
        r6 = true;
        goto L9
    }

    private boolean I1() {
        int r0 = getScrollX() + this.U.left;
        if (this.a <= 0) goto L5;
    L6:
        return true;
    L5:
        if (getChildAt(0).getLeft() > r0) goto L6;
        return false;
    }

    private boolean J1() {
        int r0 = getChildCount();
        int r1 = getChildAt(r0 - 1).getRight();
        int r2 = (this.a + r0) - 1;
        int r3 = (getScrollX() + getWidth()) - this.U.right;
        if (r2 < (this.t - 1)) goto L8;
        if (r1 < r3) goto L9;
        return false;
    L9:
        return true;
    L8:
        return true;
    }

    private View P0(View r9, int r10) {
        int r2 = r10 + 1;
        View r11 = k0(r2, this.M0);
        H1(r11, r2, r9.getRight() + this.k1, true, this.U.top, false, this.M0[0]);
        return r11;
    }

    private View Q0(View r9, int r10) {
        int r2 = r10 - 1;
        View r11 = k0(r2, this.M0);
        H1(r11, r2, r9.getLeft() - this.k1, false, this.U.top, false, this.M0[0]);
        return r11;
    }

    private void R0() {
        int r0 = getChildCount();
        if (r0 <= 0) goto L21;
        int r2 = 0;
        if (this.o0 == true) goto L12;
        int r1 = getChildAt(0).getLeft() - this.U.left;
        if (this.a == 0) goto L9;
        r1 = r1 - this.k1;
    L9:
        if (r1 < 0) goto L18;
        r2 = r1;
    L18:
        if (r2 == 0) goto L22;
        l0(-r2);
        return;
    L22:
        return;
    L12:
        int r3 = getChildAt(r0 - 1).getRight() - (getWidth() - this.U.right);
        if ((this.a + r0) >= this.t) goto L15;
        r3 = r3 + this.k1;
    L15:
        if (r3 > 0) goto L18;
        r2 = r3;
        goto L18
    }

    private int S0(int r8, int r9) {
        int r0 = getWidth();
        Rect r1 = this.U;
        int r2 = r0 - r1.right;
        int r3 = r1.left;
        int r4 = getChildCount();
        if (r8 != 130) goto L24;
        int r10 = r4 - 1;
        if (r9 == (-1)) goto L7;
        int r5 = r9 - this.a;
    L8:
        int r6 = this.a + r5;
        View r7 = getChildAt(r5);
        if (r6 >= (this.t - 1)) goto L11;
        int r11 = r2 - getArrowScrollPreviewLength();
    L13:
        if (r7.getRight() > r11) goto L15;
        return 0;
    L15:
        if (r9 != (-1)) goto L17;
    L19:
        int r12 = r7.getRight() - r11;
        if ((this.a + r4) != this.t) goto L23;
        r12 = Math.min(r12, getChildAt(r10).getRight() - r2);
    L23:
        return Math.min(r12, getMaxScrollAmount());
    L17:
        if ((r11 - r7.getLeft()) < getMaxScrollAmount()) goto L19;
        return 0;
    L11:
        r11 = r2;
        goto L13
    L7:
        r5 = r10;
        goto L8
    L24:
        if (r9 == (-1)) goto L26;
        int r13 = r9 - this.a;
    L27:
        int r14 = this.a + r13;
        View r15 = getChildAt(r13);
        if (r14 <= 0) goto L30;
        int r16 = getArrowScrollPreviewLength() + r3;
    L32:
        if (r15.getLeft() < r16) goto L34;
        return 0;
    L34:
        if (r9 != (-1)) goto L36;
    L38:
        int r17 = r16 - r15.getLeft();
        if (this.a != 0) goto L42;
        r17 = Math.min(r17, r3 - getChildAt(0).getLeft());
    L42:
        return Math.min(r17, getMaxScrollAmount());
    L36:
        if ((r15.getRight() - r16) < getMaxScrollAmount()) goto L38;
        return 0;
    L30:
        r16 = r3;
        goto L32
    L26:
        r13 = 0;
        goto L27
    }

    private int T0(int r2, View r3, int r4) {
        r3.getDrawingRect(this.u1);
        offsetDescendantRectToMyCoords(r3, this.u1);
        if (r2 != 33) goto L9;
        int r5 = this.u1.left;
        int r6 = this.U.left;
        if (r5 >= r6) goto L14;
        int r7 = r6 - r5;
        if (r4 > 0) goto L18;
        return r7;
    L18:
        return r7 + getArrowScrollPreviewLength();
    L14:
        return 0;
    L9:
        int r8 = getWidth() - this.U.right;
        Rect r9 = this.u1;
        if (r9.bottom <= r8) goto L14;
        r7 = r9.right - r8;
        if (r4 < (this.t - 1)) goto L18;
        return r7;
    }

    private b V0(int r7) {
        View r0 = getSelectedView();
        if (r0 != null) goto L5;
    L7:
        boolean r2 = true;
        int r4 = this.a;
        if (r7 != 130) goto L22;
        if (r4 > 0) goto L12;
        r2 = false;
    L12:
        int r5 = this.U.left;
        if (r2 == false) goto L15;
        int r3 = getArrowScrollPreviewLength();
    L16:
        int r6 = r5 + r3;
        if (r0 != null) goto L19;
    L34:
        this.u1.set(r6, 0, r6, 0);
        View r1 = FocusFinder.getInstance().findNextFocusFromRect(this, this.u1, r7);
    L36:
        if (r1 == null) goto L56;
        int r8 = C1(r1);
        int r9 = this.q;
        if (r9 == (-1)) goto L48;
        if (r8 == r9) goto L48;
        int r10 = t1(r7);
        if (r10 == (-1)) goto L48;
        if (r7 != 130) goto L45;
        if (r10 >= r8) goto L45;
    L47:
        return null;
    L45:
        if (r7 != 33) goto L48;
        if (r10 > r8) goto L47;
    L48:
        int r11 = T0(r7, r1, r8);
        int r12 = getMaxScrollAmount();
        if (r11 >= r12) goto L54;
        r1.requestFocus(r7);
        this.w1.c(r8, r11);
    L52:
        return this.w1;
    L54:
        if (b1(r1) >= r12) goto L56;
        r1.requestFocus(r7);
        this.w1.c(r8, r12);
    L56:
        return null;
    L19:
        if (r0.getLeft() <= r6) goto L34;
        r6 = r0.getLeft();
        goto L34
    L15:
        r3 = 0;
        goto L16
    L22:
        if (((r4 + getChildCount()) - 1) < this.t) goto L25;
        r2 = false;
    L25:
        int r13 = getWidth() - this.U.right;
        if (r2 == false) goto L28;
        int r14 = getArrowScrollPreviewLength();
    L29:
        r6 = r13 - r14;
        if (r0 == null) goto L34;
        if (r0.getRight() >= r6) goto L34;
        r6 = r0.getRight();
        goto L34
    L28:
        r14 = 0;
        goto L29
    L5:
        if (r0.hasFocus() == false) goto L7;
        View r15 = r0.findFocus();
        r1 = FocusFinder.getInstance().findNextFocus(this, r15, r7);
        goto L36
    }

    private boolean W0(int r11) {
        if (getChildCount() > 0) goto L5;
        return false;
    L5:
        View r0 = getSelectedView();
        int r2 = this.q;
        int r3 = t1(r11);
        int r4 = S0(r11, r3);
        View r6 = null;
        if (this.t1 == false) goto L8;
        b r5 = V0(r11);
    L9:
        if (r5 == null) goto L12;
        r3 = r5.b();
        r4 = r5.a();
    L12:
        if (r5 == null) goto L14;
        boolean r8 = true;
    L16:
        if (r3 == (-1)) goto L27;
        if (r5 == null) goto L19;
        boolean r7 = true;
    L20:
        q1(r0, r11, r3, r7);
        setSelectedPositionInt(r3);
        setNextSelectedPositionInt(r3);
        r0 = getSelectedView();
        if (this.t1 == false) goto L26;
        if (r5 != null) goto L26;
        View r9 = getFocusedChild();
        if (r9 == null) goto L26;
        r9.clearFocus();
    L26:
        f();
        r2 = r3;
        r8 = true;
        goto L27
    L19:
        r7 = false;
    L27:
        if (r4 <= 0) goto L34;
        if (r11 == 33) goto L32;
        r4 = -r4;
    L32:
        F1(r4);
        r8 = true;
    L34:
        if (this.t1 == false) goto L44;
        if (r5 != null) goto L44;
        if (r0 == null) goto L44;
        if (r0.hasFocus() == false) goto L44;
        View r12 = r0.findFocus();
        if (s1(r12, this) == true) goto L42;
    L43:
        r12.clearFocus();
        goto L44
    L42:
        if (b1(r12) > 0) goto L43;
    L44:
        if (r3 != (-1)) goto L49;
        if (r0 == null) goto L49;
        if (s1(r0, this) == true) goto L49;
        c0();
        this.t0 = -1;
    L50:
        if (r8 == false) goto L58;
        if (r6 == null) goto L54;
        r0(r2, r6);
        this.n0 = r6.getLeft();
    L54:
        if (awakenScrollBars() == true) goto L56;
        invalidate();
    L56:
        h0();
        return true;
    L58:
        return false;
    L49:
        r6 = r0;
        goto L50
    L14:
        r8 = false;
        goto L16
    L8:
        r5 = null;
        goto L9
    }

    private void X0(ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> r5) {
        if (r5 == null) goto L9;
        int r0 = r5.size();
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L13;
        AbsHListView.LayoutParams r3 = (AbsHListView.LayoutParams) r5.get(r2).a.getLayoutParams();
        if (r3 == null) goto L8;
        r3.b = false;
    L8:
        r2 = r2 + 1;
        goto L4
    L13:
        return;
    }

    @TargetApi(11)
    private boolean Y0(int r8, int r9, KeyEvent r10) {
        if (this.f881J != null) goto L5;
    L141:
        return false;
    L5:
        if (this.b1 == false) goto L141;
        if (this.n == false) goto L10;
        j0();
    L10:
        int r0 = r10.getAction();
        if (r0 != 1) goto L13;
    L128:
        boolean r4 = false;
    L129:
        if (r4 == false) goto L131;
        return true;
    L131:
        if (r0 == 0) goto L140;
        if (r0 == 1) goto L138;
        if (r0 == 2) goto L136;
        return false;
    L136:
        return super.onKeyMultiple(r8, r9, r10);
    L138:
        return super.onKeyUp(r8, r10);
    L140:
        return super.onKeyDown(r8, r10);
    L13:
        if (r8 == 62) goto L118;
        if (r8 == 66) goto L109;
        if (r8 == 92) goto L95;
        if (r8 == 93) goto L81;
        if (r8 == 122) goto L74;
        if (r8 == 123) goto L67;
        switch(r8) {
            case 19: goto L64;
            case 20: goto L61;
            case 21: goto L44;
            case 22: goto L27;
            case 23: goto L109;
            default: goto L128;
        };
    L27:
        if (r10.hasNoModifiers() == false) goto L37;
        r4 = y0();
        if (r4 == true) goto L129;
    L30:
        int r6 = r9 - 1;
        if (r9 <= 0) goto L35;
        if (U0(130) == false) goto L35;
        r9 = r6;
        r4 = true;
    L35:
        r9 = r6;
        goto L129
    L37:
        if (r10.hasModifiers(2) == false) goto L128;
        if (y0() == false) goto L41;
    L127:
        r4 = true;
        goto L129
    L41:
        if (m1(130) == false) goto L128;
    L44:
        if (r10.hasNoModifiers() == false) goto L54;
        r4 = y0();
        if (r4 == true) goto L129;
    L47:
        int r5 = r9 - 1;
        if (r9 <= 0) goto L52;
        if (U0(33) == false) goto L52;
        r9 = r5;
        r4 = true;
    L52:
        r9 = r5;
        goto L129
    L54:
        if (r10.hasModifiers(2) == false) goto L128;
        if (y0() == true) goto L127;
        if (m1(33) == false) goto L128;
    L61:
        if (r10.hasNoModifiers() == false) goto L128;
        r4 = p1(130);
        goto L129
    L64:
        if (r10.hasNoModifiers() == false) goto L128;
        r4 = p1(33);
        goto L129
    L67:
        if (r10.hasNoModifiers() == false) goto L128;
        if (y0() == true) goto L127;
        if (m1(130) == false) goto L128;
    L74:
        if (r10.hasNoModifiers() == false) goto L128;
        if (y0() == true) goto L127;
        if (m1(33) == false) goto L128;
    L81:
        if (r10.hasNoModifiers() == false) goto L88;
        if (y0() == true) goto L127;
        if (B1(130) == false) goto L128;
    L88:
        if (r10.hasModifiers(2) == false) goto L128;
        if (y0() == true) goto L127;
        if (m1(130) == false) goto L128;
    L95:
        if (r10.hasNoModifiers() == false) goto L102;
        if (y0() == true) goto L127;
        if (B1(33) == false) goto L128;
    L102:
        if (r10.hasModifiers(2) == false) goto L128;
        if (y0() == true) goto L127;
        if (m1(33) == false) goto L128;
    L109:
        if (r10.hasNoModifiers() == false) goto L128;
        r4 = y0();
        if (r4 == true) goto L129;
        if (r10.getRepeatCount() != 0) goto L129;
        if (getChildCount() <= 0) goto L129;
        i0();
        goto L127
    L118:
        if (r10.hasNoModifiers() == false) goto L123;
        if (y0() == true) goto L127;
        B1(130);
        goto L127
    L123:
        if (r10.hasModifiers(1) == false) goto L127;
        if (y0() == true) goto L127;
        B1(33);
        goto L127
    }

    private void Z0(int r7) {
        if (this.a != 0) goto L22;
        if (r7 <= 0) goto L23;
        int r0 = getChildAt(0).getLeft();
        int r1 = this.U.left;
        int r2 = (getRight() - getLeft()) - this.U.right;
        int r3 = r0 - r1;
        View r4 = getChildAt(r7 - 1);
        int r5 = r4.getRight();
        int r6 = (this.a + r7) - 1;
        if (r3 <= 0) goto L24;
        int r8 = this.t;
        if (r6 < (r8 - 1)) goto L15;
        if (r5 > r2) goto L15;
        if (r6 != (r8 - 1)) goto L25;
    L20:
        R0();
        return;
    L25:
        return;
    L15:
        if (r6 != (r8 - 1)) goto L17;
        r3 = Math.min(r3, r5 - r2);
    L17:
        l0(-r3);
        if (r6 >= (this.t - 1)) goto L26;
        k1(r6 + 1, r4.getRight() + this.k1);
        goto L20
    L26:
        return;
    L24:
        return;
    L23:
        return;
    }

    private void a1(int r5) {
        if (((this.a + r5) - 1) != (this.t - 1)) goto L17;
        if (r5 <= 0) goto L18;
        int r0 = ((getRight() - getLeft()) - this.U.right) - getChildAt(r5 - 1).getRight();
        View r6 = getChildAt(0);
        int r1 = r6.getLeft();
        if (r0 <= 0) goto L19;
        int r2 = this.a;
        if (r2 <= 0) goto L10;
    L11:
        if (r2 != 0) goto L13;
        r0 = Math.min(r0, this.U.top - r1);
    L13:
        l0(r0);
        int r3 = this.a;
        if (r3 <= 0) goto L21;
        j1(r3 - 1, r6.getLeft() - this.k1);
        R0();
        return;
    L21:
        return;
    L10:
        if (r1 < this.U.top) goto L11;
        return;
    L19:
        return;
    L18:
        return;
    }

    private int b1(View r4) {
        r4.getDrawingRect(this.u1);
        offsetDescendantRectToMyCoords(r4, this.u1);
        int r5 = getRight() - getLeft();
        Rect r0 = this.U;
        int r6 = r5 - r0.right;
        Rect r1 = this.u1;
        int r2 = r1.right;
        int r3 = r0.left;
        if (r2 < r3) goto L10;
        int r7 = r1.left;
        if (r7 > r6) goto L11;
        return 0;
    L11:
        return r7 - r6;
    L10:
        return r3 - r2;
    }

    private void f1(View r4, int r5) {
        int r0 = this.k1;
        if (this.o0 == true) goto L5;
        j1(r5 - 1, r4.getLeft() - r0);
        R0();
        k1(r5 + 1, r4.getRight() + r0);
        return;
    L5:
        k1(r5 + 1, r4.getRight() + r0);
        R0();
        j1(r5 - 1, r4.getLeft() - r0);
    }

    private View g1(int r3) {
        int r0 = Math.min(this.a, this.q);
        this.a = r0;
        int r1 = Math.min(r0, this.t - 1);
        this.a = r1;
        if (r1 >= 0) goto L6;
        this.a = 0;
    L6:
        return k1(this.a, r3);
    }

    private int getArrowScrollPreviewLength() {
        return Math.max(2, getHorizontalFadingEdgeLength());
    }

    private View h1(int r8, int r9) {
        int r10 = r9 - r8;
        int r6 = s0();
        View r11 = u1(r6, r8, true, this.U.top, true);
        this.a = r6;
        int r0 = r11.getMeasuredWidth();
        if (r0 > r10) goto L5;
        r11.offsetLeftAndRight((r10 - r0) / 2);
    L5:
        f1(r11, r6);
        if (this.o0 == true) goto L8;
        a1(getChildCount());
    L9:
        return r11;
    L8:
        Z0(getChildCount());
        goto L9
    }

    private View i1(int r9, int r10, int r11) {
        int r0 = getHorizontalFadingEdgeLength();
        int r7 = this.q;
        int r12 = n1(r10, r0, r7);
        int r13 = o1(r11, r0, r7);
        View r14 = u1(r7, r9, true, this.U.top, true);
        if (r14.getRight() <= r13) goto L7;
        int r15 = -Math.min(r14.getLeft() - r12, r14.getRight() - r13);
    L5:
        r14.offsetLeftAndRight(r15);
    L9:
        f1(r14, r7);
        if (this.o0 == true) goto L12;
        a1(getChildCount());
    L13:
        return r14;
    L12:
        Z0(getChildCount());
        goto L13
    L7:
        if (r14.getLeft() >= r12) goto L9;
        r15 = Math.min(r12 - r14.getLeft(), r13 - r14.getRight());
        goto L5
    }

    private View j1(int r8, int r9) {
        View r0 = null;
        int r3 = r9;
    L3:
        boolean r10 = true;
        if (r3 <= 0) goto L14;
        if (r8 < 0) goto L14;
        if (r8 == this.q) goto L10;
        r10 = false;
    L10:
        View r1 = u1(r8, r3, false, this.U.top, r10);
        r3 = r1.getLeft() - this.k1;
        if (r10 == false) goto L13;
        r0 = r1;
    L13:
        r8 = r8 - 1;
    L14:
        int r11 = r8 + 1;
        this.a = r11;
        B0(r11, (getChildCount() + r11) - 1);
        return r0;
    }

    private View k1(int r9, int r10) {
        int r0 = getRight() - getLeft();
        View r1 = null;
        int r4 = r10;
    L3:
        boolean r11 = true;
        if (r4 >= r0) goto L15;
        if (r9 >= this.t) goto L15;
        if (r9 == this.q) goto L11;
        r11 = false;
    L11:
        int r3 = r9;
        View r2 = u1(r3, r4, true, this.U.top, r11);
        int r5 = r2.getRight();
        r4 = this.k1 + r5;
        if (r11 == false) goto L14;
        r1 = r2;
    L14:
        r9 = r9 + 1;
    L15:
        int r12 = this.a;
        B0(r12, (getChildCount() + r12) - 1);
        return r1;
    }

    private View l1(int r10, int r11) {
        if (r10 != this.q) goto L5;
        boolean r0 = true;
    L6:
        View r12 = u1(r10, r11, true, this.U.top, r0);
        this.a = r10;
        int r2 = this.k1;
        if (this.o0 == true) goto L11;
        View r3 = j1(r10 - 1, r12.getLeft() - r2);
        R0();
        View r13 = k1(r10 + 1, r12.getRight() + r2);
        int r1 = getChildCount();
        if (r1 <= 0) goto L15;
        a1(r1);
    L15:
        if (r0 == false) goto L17;
        return r12;
    L17:
        if (r3 == null) goto L19;
        return r3;
    L19:
        return r13;
    L11:
        View r4 = k1(r10 + 1, r12.getRight() + r2);
        R0();
        View r14 = j1(r10 - 1, r12.getLeft() - r2);
        int r5 = getChildCount();
        if (r5 <= 0) goto L14;
        Z0(r5);
    L14:
        r3 = r14;
        r13 = r4;
        goto L15
    L5:
        r0 = false;
        goto L6
    }

    private int n1(int r1, int r2, int r3) {
        if (r3 > 0) goto L4;
        return r1;
    L4:
        return r1 + r2;
    }

    private int o1(int r2, int r3, int r4) {
        if (r4 != (this.t - 1)) goto L5;
        return r2;
    L5:
        return r2 - r3;
    }

    private boolean p1(int r4) {
        if (r4 != 33) goto L5;
    L9:
        int r0 = getChildCount();
        if (this.t1 == false) goto L30;
        if (r0 > 0) goto L13;
        return false;
    L13:
        if (this.q == (-1)) goto L33;
        View r1 = getSelectedView();
        if (r1 != null) goto L17;
        return false;
    L17:
        if (r1.hasFocus() == true) goto L19;
        return false;
    L19:
        if ((r1 instanceof ViewGroup) == false) goto L36;
        View r2 = r1.findFocus();
        View r3 = FocusFinder.getInstance().findNextFocus((ViewGroup) r1, r2, r4);
        if (r3 == null) goto L26;
        r2.getFocusedRect(this.u1);
        offsetDescendantRectToMyCoords(r2, this.u1);
        offsetRectIntoDescendantCoords(r3, this.u1);
        if (r3.requestFocus(r4, this.u1) == false) goto L26;
        return true;
    L26:
        View r5 = FocusFinder.getInstance().findNextFocus((ViewGroup) getRootView(), r2, r4);
        if (r5 != null) goto L29;
        return false;
    L29:
        return s1(r5, this);
    L36:
        return false;
    L33:
        return false;
    L30:
        return false;
    L5:
        if (r4 == 130) goto L9;
        throw new IllegalArgumentException("direction must be one of {View.FOCUS_UP, View.FOCUS_DOWN}");
    }

    private void q1(View r9, int r10, int r11, boolean r12) {
        if (r11 == (-1)) goto L23;
        int r0 = this.q;
        int r1 = this.a;
        int r2 = r0 - r1;
        int r13 = r11 - r1;
        boolean r3 = true;
        if (r10 != 33) goto L7;
        boolean r4 = true;
        View r14 = r9;
        r9 = getChildAt(r13);
        r2 = r13;
        r13 = r2;
    L8:
        int r5 = getChildCount();
        if (r9 == null) goto L15;
        if (r12 == true) goto L13;
        if (r4 == false) goto L13;
        boolean r6 = true;
    L14:
        r9.setSelected(r6);
        v1(r9, r2, r5);
    L13:
        r6 = false;
    L15:
        if (r14 == null) goto L24;
        if (r12 == true) goto L19;
        if (r4 == true) goto L19;
    L20:
        r14.setSelected(r3);
        v1(r14, r13, r5);
        return;
    L19:
        r3 = false;
        goto L20
    L24:
        return;
    L7:
        r14 = getChildAt(r13);
        r4 = false;
        goto L8
    L23:
        throw new IllegalArgumentException("newSelectedPosition needs to be valid");
    }

    private boolean r1(View r7) {
        ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> r0 = this.h1;
        int r1 = r0.size();
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L9;
        if (r7 == r0.get(r3).a) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L9:
        ArrayList<com.handmark.pulltorefresh.library.extras_view.a.C0411a> r2 = this.i1;
        int r4 = r2.size();
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L15;
        if (r7 == r2.get(r5).a) goto L13;
        r5 = r5 + 1;
        goto L10
    L13:
        return true;
    L15:
        return false;
    }

    private boolean s1(View r3, View r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        Object r5 = r3.getParent();
        if ((r5 instanceof ViewGroup) == true) goto L8;
    L10:
        return false;
    L8:
        if (s1((View) r5, r4) == false) goto L10;
        return true;
    }

    private int t1(int r6) {
        int r0 = this.a;
        if (r6 != 130) goto L21;
        int r7 = this.q;
        if (r7 == (-1)) goto L7;
        int r8 = r7 + 1;
    L9:
        if (r8 < this.f881J.getCount()) goto L11;
        return -1;
    L11:
        if (r8 >= r0) goto L13;
        r8 = r0;
    L13:
        int r2 = getLastVisiblePosition();
        ListAdapter r3 = getAdapter();
    L14:
        if (r8 > r2) goto L41;
        if (r3.isEnabled(r8) == false) goto L20;
        if (getChildAt(r8 - r0).getVisibility() != 0) goto L20;
        return r8;
    L20:
        r8 = r8 + 1;
    L41:
        return -1;
    L7:
        r8 = r0;
        goto L9
    L21:
        int r9 = (getChildCount() + r0) - 1;
        int r4 = this.q;
        if (r4 != (-1)) goto L25;
        r4 = getChildCount() + r0;
    L25:
        int r5 = r4 - 1;
        if (r5 < 0) goto L41;
        if (r5 >= this.f881J.getCount()) goto L41;
        if (r5 > r9) goto L33;
        r9 = r5;
    L33:
        ListAdapter r10 = getAdapter();
    L34:
        if (r9 < r0) goto L41;
        if (r10.isEnabled(r9) == false) goto L40;
        if (getChildAt(r9 - r0).getVisibility() != 0) goto L40;
        return r9;
    L40:
        r9 = r9 - 1;
        goto L34
    }

    private View u1(int r10, int r11, boolean r12, int r13, boolean r14) {
        if (this.n == true) goto L9;
        View r0 = this.P.f(r10);
        if (r0 == null) goto L9;
        boolean r8 = true;
    L7:
        H1(r0, r10, r11, r12, r13, r14, r8);
        return r0;
    L9:
        r0 = k0(r10, this.M0);
        r8 = this.M0[0];
        goto L7
    }

    private void v1(View r3, int r4, int r5) {
        int r0 = r3.getWidth();
        w1(r3);
        if (r3.getMeasuredWidth() == r0) goto L8;
        E1(r3);
        int r6 = r3.getMeasuredWidth() - r0;
    L5:
        r4 = r4 + 1;
        if (r4 >= r5) goto L10;
        getChildAt(r4).offsetLeftAndRight(r6);
        goto L5
    L10:
        return;
    }

    private void w1(View r5) {
        ViewGroup.LayoutParams r0 = r5.getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new ViewGroup.LayoutParams(-2, -1);
    L5:
        int r1 = this.V;
        Rect r2 = this.U;
        int r3 = ViewGroup.getChildMeasureSpec(r1, r2.top + r2.bottom, r0.height);
        int r4 = r0.width;
        if (r4 <= 0) goto L8;
        int r6 = View.MeasureSpec.makeMeasureSpec(r4, 1073741824);
    L9:
        r5.measure(r6, r3);
        return;
    L8:
        r6 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L9
    }

    private void x1(View r3, int r4, int r5) {
        AbsHListView.LayoutParams r0 = (AbsHListView.LayoutParams) r3.getLayoutParams();
        if (r0 != null) goto L5;
        r0 = (AbsHListView.LayoutParams) generateDefaultLayoutParams();
        r3.setLayoutParams(r0);
    L5:
        r0.a = this.f881J.getItemViewType(r4);
        r0.c = true;
        Rect r6 = this.U;
        int r7 = ViewGroup.getChildMeasureSpec(r5, r6.top + r6.bottom, ((ViewGroup.LayoutParams) r0).height);
        int r8 = ((ViewGroup.LayoutParams) r0).width;
        if (r8 <= 0) goto L8;
        int r9 = View.MeasureSpec.makeMeasureSpec(r8, 1073741824);
    L9:
        r3.measure(r9, r7);
        return;
    L8:
        r9 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L9
    }

    boolean B1(int r5) {
        if (r5 != 33) goto L6;
        int r6 = Math.max(0, (this.q - getChildCount()) - 1);
    L9:
        boolean r2 = false;
    L10:
        if (r6 < 0) goto L26;
        int r7 = m(r6, r2);
        if (r7 < 0) goto L26;
        this.H = 4;
        this.b = getPaddingLeft() + getHorizontalFadingEdgeLength();
        if (r2 == true) goto L16;
    L18:
        if (r2 == false) goto L20;
    L22:
        setSelectionInt(r7);
        h0();
        if (awakenScrollBars() == true) goto L25;
        invalidate();
    L25:
        return true;
    L20:
        if (r7 >= getChildCount()) goto L22;
        this.H = 1;
        goto L22
    L16:
        if (r7 <= (this.t - getChildCount())) goto L18;
        this.H = 3;
    L26:
        return false;
    L6:
        if (r5 != 130) goto L8;
        r6 = Math.min(this.t - 1, (this.q + getChildCount()) - 1);
        r2 = true;
        goto L10
    L8:
        r6 = -1;
        goto L9
    }

    @ViewDebug.ExportedProperty(category = "list")
    protected boolean D1() {
        return true;
    }

    public void G1(int r2, int r3) {
        if (this.f881J != null) goto L6;
        return;
    L6:
        if (isInTouchMode() == true) goto L10;
        r2 = m(r2, true);
        if (r2 < 0) goto L11;
        setNextSelectedPositionInt(r2);
    L11:
        if (r2 < 0) goto L17;
        this.H = 4;
        this.b = this.U.left + r3;
        if (this.g == false) goto L15;
        this.c = r2;
        this.d = this.f881J.getItemId(r2);
    L15:
        requestLayout();
        return;
    L17:
        return;
    L10:
        this.t0 = r2;
        goto L11
    }

    public void N0(View r3) {
        O0(r3, null, true);
    }

    public void O0(View r2, Object r3, boolean r4) {
        ListAdapter r0 = this.f881J;
        if (r0 != null) goto L5;
    L9:
        com.handmark.pulltorefresh.library.extras_view.a.C0411a r1 = new com.handmark.pulltorefresh.library.extras_view.a.C0411a();
        r1.a = r2;
        r1.b = r3;
        r1.c = r4;
        this.h1.add(r1);
        if (this.f881J == null) goto L15;
        AbsHListView.c r5 = this.I;
        if (r5 == null) goto L16;
        r5.onChanged();
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if ((r0 instanceof com.handmark.pulltorefresh.library.extras_view.a) == true) goto L9;
        throw new IllegalStateException("Cannot add header view to list -- setAdapter has already been called.");
    }

    boolean U0(int r3) {
        this.j = true;     // Catch: Throwable -> L8
        boolean r0 = W0(r3);     // Catch: Throwable -> L8
        if (r0 == false) goto L6;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r3));     // Catch: Throwable -> L8
    L6:
        this.j = false;
        return r0;
    L8:
        th = move-exception;
        this.j = false;
        throw th;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    protected void V(boolean r3) {
        int r0 = getChildCount();
        int r1 = 0;
        if (r3 == false) goto L7;
        if (r0 <= 0) goto L6;
        r1 = this.k1 + getChildAt(r0 - 1).getRight();
    L6:
        k1(this.a + r0, r1);
        a1(getChildCount());
        return;
    L7:
        if (r0 <= 0) goto L9;
        int r4 = getChildAt(0).getLeft() - this.k1;
    L10:
        j1(this.a - 1, r4);
        Z0(getChildCount());
        return;
    L9:
        r4 = getWidth() - 0;
        goto L10
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    protected int X(int r4) {
        int r0 = getChildCount();
        if (r0 > 0) goto L5;
        return -1;
    L5:
        if (this.o0 == true) goto L13;
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L26;
        if (r4 <= getChildAt(r1).getRight()) goto L11;
        r1 = r1 + 1;
        goto L7
    L11:
        return this.a + r1;
    L26:
        return -1;
    L13:
        int r2 = r0 - 1;
    L14:
        if (r2 < 0) goto L27;
        if (r4 >= getChildAt(r2).getLeft()) goto L18;
        r2 = r2 - 1;
        goto L14
    L18:
        return this.a + r2;
    L27:
        return -1;
    }

    void c1(Canvas r1, Rect r2, int r3) {
        Drawable r4 = this.j1;
        r4.setBounds(r2);
        r4.draw(r1);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.ViewGroup
    protected boolean canAnimate() {
        if (super.canAnimate() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.t <= 0) goto L7;
        return true;
    }

    void d1(Canvas r4, Drawable r5, Rect r6) {
        int r0 = r5.getMinimumWidth();
        r4.save();
        r4.clipRect(r6);
        int r1 = r6.right;
        int r2 = r6.left;
        if ((r1 - r2) >= r0) goto L5;
        r6.right = r2 + r0;
    L5:
        r5.setBounds(r6);
        r5.draw(r4);
        r4.restore();
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r25) {
        if (this.b0 == false) goto L5;
        this.c0 = true;
    L5:
        int r2 = this.k1;
        Drawable r4 = this.m1;
        Drawable r5 = this.n1;
        if (r4 == null) goto L8;
        int r7 = 1;
    L9:
        if (r5 == null) goto L11;
        boolean r8 = true;
    L12:
        if (r2 > 0) goto L14;
    L16:
        boolean r9 = false;
    L17:
        if (r9 == true) goto L20;
        if (r7 != 0) goto L20;
        if (r8 == true) goto L20;
    L120:
        super.dispatchDraw(r25);
        return;
    L20:
        Rect r10 = this.u1;
        r10.top = getPaddingTop();
        r10.bottom = (getBottom() - getTop()) - getPaddingBottom();
        int r11 = getChildCount();
        int r12 = this.h1.size();
        int r13 = this.t;
        int r14 = (r13 - this.i1.size()) - 1;
        boolean r15 = this.q1;
        boolean r3 = this.r1;
        int r6 = this.a;
        boolean r16 = this.s1;
        ListAdapter r17 = this.f881J;
        if (isOpaque() == true) goto L23;
    L25:
        boolean r18 = false;
    L26:
        if (r18 == false) goto L33;
        ListAdapter r20 = r17;
        if (this.v1 != null) goto L34;
        if (this.o1 == false) goto L34;
        Paint r19 = new Paint();
        this.v1 = r19;
        r19.setColor(getCacheColorHint());
    L34:
        Paint r21 = this.v1;
        Paint r22 = r21;
        int r110 = ((getRight() - getLeft()) - 0) + getScrollX();
        boolean r23 = r8;
        if (this.o0 == true) goto L81;
        int r24 = getScrollX();
        if (r11 <= 0) goto L44;
        if (r24 >= 0) goto L44;
        if (r7 == 0) goto L42;
        r10.right = 0;
        r10.left = r24;
        e1(r25, r4, r10);
        goto L44
    L42:
        if (r9 == false) goto L44;
        r10.right = 0;
        r10.left = -r2;
        c1(r25, r10, -1);
    L44:
        int r26 = 0;
        int r27 = 0;
    L45:
        if (r26 >= r11) goto L75;
        if (r15 == false) goto L48;
    L49:
        if (r3 == false) goto L51;
    L55:
        r27 = getChildAt(r26).getRight();
        if (r9 == true) goto L57;
    L53:
        ListAdapter r28 = r20;
        int r29 = r110;
    L54:
        Paint r111 = r22;
    L74:
        r26 = r26 + 1;
        r22 = r111;
        r110 = r29;
        r20 = r28;
        goto L45
    L57:
        if (r27 >= r110) goto L53;
        if (r23 == true) goto L60;
    L61:
        if (r16 == true) goto L72;
        int r30 = r6 + r26;
        r28 = r20;
        if (r28.isEnabled(r30) == false) goto L69;
        r29 = r110;
        if (r26 != (r11 - 1)) goto L67;
    L73:
        r111 = r22;
        r10.left = r27;
        r10.right = r27 + r2;
        c1(r25, r10, r26);
        goto L74
    L67:
        if (r28.isEnabled(r30 + 1) == true) goto L73;
    L70:
        if (r18 == false) goto L54;
        r10.left = r27;
        r10.right = r27 + r2;
        r111 = r22;
        r25.drawRect(r10, r111);
        goto L74
    L69:
        r29 = r110;
        goto L70
    L72:
        r28 = r20;
        r29 = r110;
        goto L73
    L60:
        if (r26 == (r11 - 1)) goto L53;
    L51:
        if ((r6 + r26) >= r14) goto L53;
    L48:
        if ((r6 + r26) < r12) goto L53;
    L75:
        int r31 = getRight() + getScrollX();
        if (r23 == false) goto L120;
        if ((r6 + r11) != r13) goto L120;
        if (r31 <= r27) goto L120;
        r10.left = r27;
        r10.right = r31;
    L117:
        d1(r25, r5, r10);
        goto L120
    L81:
        boolean r112 = r9;
        ListAdapter r32 = r20;
        int r33 = getScrollX();
        if (r11 <= 0) goto L86;
        if (r7 == 0) goto L86;
        r10.left = r33;
        r10.right = getChildAt(0).getLeft();
        e1(r25, r4, r10);
    L86:
        int r34 = r7;
    L87:
        if (r34 >= r11) goto L113;
        if (r15 == false) goto L90;
    L93:
        if (r3 == false) goto L95;
    L96:
        int r35 = getChildAt(r34).getLeft();
        if (r35 > 0) goto L98;
    L92:
        boolean r113 = r3;
        int r210 = r6;
    L112:
        r34 = r34 + 1;
        r3 = r113;
        r6 = r210;
        goto L87
    L98:
        r113 = r3;
        if (r16 != 0) goto L110;
        int r36 = r6 + r34;
        if (r32.isEnabled(r36) == false) goto L107;
        r210 = r6;
        if (r34 != (r11 - 1)) goto L105;
    L111:
        r10.left = r35 - r2;
        r10.right = r35;
        c1(r25, r10, r34 - 1);
        goto L112
    L105:
        if (r32.isEnabled(r36 + 1) == true) goto L111;
    L108:
        if (r18 == false) goto L112;
        r10.left = r35 - r2;
        r10.right = r35;
        r25.drawRect(r10, r22);
        goto L112
    L107:
        r210 = r6;
        goto L108
    L110:
        r210 = r6;
        goto L111
    L95:
        if ((r6 + r34) >= r14) goto L92;
    L90:
        if ((r6 + r34) < r12) goto L92;
    L113:
        if (r11 <= 0) goto L120;
        if (r33 <= 0) goto L120;
        if (r23 == false) goto L118;
        int r37 = getRight();
        r10.left = r37;
        r10.right = r37 + r33;
        goto L117
    L118:
        if (r112 == false) goto L120;
        r10.left = r110;
        r10.right = r110 + r2;
        c1(r25, r10, -1);
        goto L120
    L33:
        r20 = r17;
        goto L34
    L23:
        if (super.isOpaque() == true) goto L25;
        r18 = true;
        goto L26
    L14:
        if (this.j1 == null) goto L16;
        r9 = true;
        goto L17
    L11:
        r8 = false;
        goto L12
    L8:
        r7 = 0;
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r3) {
        boolean r0 = super.dispatchKeyEvent(r3);
        if (r0 == false) goto L5;
        return r0;
    L5:
        if (getFocusedChild() != null) goto L7;
        return r0;
    L7:
        if (r3.getAction() == 0) goto L9;
        return r0;
    L9:
        return onKeyDown(r3.getKeyCode(), r3);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r1, View r2, long r3) {
        boolean r4 = super.drawChild(r1, r2, r3);
        if (this.c0 == false) goto L5;
        this.c0 = false;
    L5:
        return r4;
    }

    void e1(Canvas r4, Drawable r5, Rect r6) {
        int r0 = r5.getMinimumWidth();
        r4.save();
        r4.clipRect(r6);
        int r1 = r6.right;
        if ((r1 - r6.left) >= r0) goto L5;
        r6.left = r1 - r0;
    L5:
        r5.setBounds(r6);
        r5.draw(r4);
        r4.restore();
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    public /* bridge */ /* synthetic */ Adapter getAdapter() {
        return getAdapter();
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    public ListAdapter getAdapter() {
        return this.f881J;
    }

    @Deprecated
    public long[] getCheckItemIds() {
        ListAdapter r0 = this.f881J;
        if (r0 == null) goto L9;
        if (r0.hasStableIds() == false) goto L9;
        return getCheckedItemIds();
    L9:
        if (this.C == 0) goto L25;
        i<Boolean> r1 = this.F;
        if (r1 == null) goto L25;
        if (this.f881J == null) goto L25;
        int r2 = r1.o();
        long[] r3 = new long[r2];
        ListAdapter r4 = this.f881J;
        int r5 = 0;
        int r6 = 0;
    L15:
        if (r5 >= r2) goto L20;
        if (r1.p(r5).booleanValue() == false) goto L19;
        r3[r6] = r4.getItemId(r1.k(r5));
        r6 = r6 + 1;
    L19:
        r5 = r5 + 1;
        goto L15
    L20:
        if (r6 != r2) goto L22;
        return r3;
    L22:
        long[] r7 = new long[r6];
        System.arraycopy(r3, 0, r7, 0, r6);
        return r7;
    L25:
        return new long[0];
    }

    public Drawable getDivider() {
        return this.j1;
    }

    public int getDividerWidth() {
        return this.k1;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    public int getFooterViewsCount() {
        return this.i1.size();
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    public int getHeaderViewsCount() {
        return this.h1.size();
    }

    public boolean getItemsCanFocus() {
        return this.t1;
    }

    public int getMaxScrollAmount() {
        return (int) ((getRight() - getLeft()) * 0.33f);
    }

    public Drawable getOverscrollFooter() {
        return this.n1;
    }

    public Drawable getOverscrollHeader() {
        return this.m1;
    }

    @Override // android.view.View
    public boolean isOpaque() {
        if (this.c0 == false) goto L9;
        if (this.o1 == false) goto L9;
        if (this.p1 == false) goto L9;
    L10:
        boolean r0 = true;
    L12:
        if (r0 == false) goto L31;
        Rect r3 = this.U;
        if (r3 == null) goto L16;
        int r4 = r3.left;
    L17:
        View r5 = getChildAt(0);
        if (r5 != null) goto L20;
    L30:
        return false;
    L20:
        if (r5.getLeft() > r4) goto L30;
        int r6 = getWidth();
        Rect r7 = this.U;
        if (r7 == null) goto L25;
        int r8 = r7.right;
    L26:
        int r9 = r6 - r8;
        View r1 = getChildAt(getChildCount() - 1);
        if (r1 == null) goto L30;
        if (r1.getRight() >= r9) goto L31;
    L25:
        r8 = getPaddingRight();
        goto L26
    L16:
        r4 = getPaddingLeft();
    L31:
        return r0;
    L9:
        if (super.isOpaque() == true) goto L10;
        r0 = false;
        goto L12
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    protected void j0() {
        boolean r8 = this.B;
        if (r8 == true) goto L155;
        boolean r0 = true;
        this.B = true;
        super.j0();     // Catch: Throwable -> L146
        invalidate();     // Catch: Throwable -> L146
        if (this.f881J != null) goto L11;
        w0();     // Catch: Throwable -> L146
        h0();     // Catch: Throwable -> L146
        if (r8 == true) goto L160;
        this.B = false;
        return;
    L160:
        return;
    L11:
        int r5 = this.U.left;     // Catch: Throwable -> L146
        int r6 = (getRight() - getLeft()) - this.U.right;     // Catch: Throwable -> L146
        int r1 = getChildCount();     // Catch: Throwable -> L146
        int r2 = this.H;     // Catch: Throwable -> L146
        if (r2 != 1) goto L14;
    L34:
        View r3 = null;
        View r4 = null;
    L35:
        int r7 = 0;
        View r12 = null;
    L36:
        boolean r13 = this.n;     // Catch: Throwable -> L146
        if (r13 == false) goto L39;
        b0();     // Catch: Throwable -> L146
    L39:
        int r14 = this.t;     // Catch: Throwable -> L146
        if (r14 != 0) goto L46;
        w0();     // Catch: Throwable -> L146
        h0();     // Catch: Throwable -> L146
        if (r8 == true) goto L161;
        this.B = false;
        return;
    L161:
        return;
    L46:
        if (r14 != this.f881J.getCount()) goto L145;
        setSelectedPositionInt(this.o);     // Catch: Throwable -> L146
        int r15 = this.a;     // Catch: Throwable -> L146
        AbsHListView.k r16 = this.P;     // Catch: Throwable -> L146
        if (r13 == false) goto L52;
        int r11 = 0;
    L50:
        if (r11 >= r1) goto L53;
        r16.b(getChildAt(r11), r15 + r11);     // Catch: Throwable -> L146
        r11 = r11 + 1;     // Catch: Throwable -> L146
    L53:
        View r9 = getFocusedChild();     // Catch: Throwable -> L146
        if (r9 == null) goto L64;
        if (r13 == true) goto L57;
    L60:
        View r10 = findFocus();     // Catch: Throwable -> L146
        if (r10 == null) goto L63;
        r10.onStartTemporaryDetach();     // Catch: Throwable -> L146
    L63:
        requestFocus();     // Catch: Throwable -> L146
    L65:
        detachAllViewsFromParent();     // Catch: Throwable -> L146
        r16.k();     // Catch: Throwable -> L146
        switch(this.H) {
            case 1: goto L78;
            case 2: goto L75;
            case 3: goto L73;
            case 4: goto L72;
            case 5: goto L70;
            case 6: goto L69;
            default: goto L67;
        };     // Catch: Throwable -> L146
    L67:
        if (r1 == 0) goto L79;
        int r17 = this.q;     // Catch: Throwable -> L146
        if (r17 >= 0) goto L85;
    L90:
        r17 = this.a;     // Catch: Throwable -> L146
        if (r17 >= this.t) goto L95;
        if (r12 == null) goto L89;
        r5 = r12.getLeft();     // Catch: Throwable -> L146
    L89:
        View r18 = l1(r17, r5);     // Catch: Throwable -> L146
    L96:
        r16.l();     // Catch: Throwable -> L146
        if (r18 != null) goto L99;
        int r19 = this.i0;     // Catch: Throwable -> L146
        if (r19 > 0) goto L122;
    L126:
        this.n0 = 0;     // Catch: Throwable -> L146
        this.O.setEmpty();     // Catch: Throwable -> L146
    L128:
        if (hasFocus() == false) goto L131;
        if (r10 == null) goto L131;
        r10.requestFocus();     // Catch: Throwable -> L146
    L131:
        if (r10 != null) goto L133;
    L135:
        this.H = 0;     // Catch: Throwable -> L146
        this.n = false;     // Catch: Throwable -> L146
        Runnable r20 = this.I0;     // Catch: Throwable -> L146
        if (r20 == null) goto L138;
        post(r20);     // Catch: Throwable -> L146
        this.I0 = null;     // Catch: Throwable -> L146
    L138:
        this.g = false;     // Catch: Throwable -> L146
        setNextSelectedPositionInt(this.q);     // Catch: Throwable -> L146
        K0();     // Catch: Throwable -> L146
        if (this.t <= 0) goto L141;
        f();     // Catch: Throwable -> L146
    L141:
        h0();     // Catch: Throwable -> L146
        if (r8 == true) goto L162;
        this.B = false;
        return;
    L162:
        return;
    L133:
        if (r10.getWindowToken() == null) goto L135;
        r10.onFinishTemporaryDetach();     // Catch: Throwable -> L146
        goto L135
    L122:
        if (r19 >= 3) goto L126;
        View r21 = getChildAt(this.d0 - this.a);     // Catch: Throwable -> L146
        if (r21 == null) goto L128;
        r0(this.d0, r21);     // Catch: Throwable -> L146
        goto L128
    L99:
        if (this.t1 == true) goto L101;
    L116:
        r0(-1, r18);     // Catch: Throwable -> L146
    L118:
        this.n0 = r18.getLeft();     // Catch: Throwable -> L146
        goto L131
    L101:
        if (hasFocus() == false) goto L116;
        if (r18.hasFocus() == true) goto L116;
        if (r18 != r9) goto L109;
        if (r10 == null) goto L109;
        if (r10.requestFocus() == false) goto L109;
    L112:
        if (r0 == true) goto L117;
        View r22 = getFocusedChild();     // Catch: Throwable -> L146
        if (r22 == null) goto L116;
        r22.clearFocus();     // Catch: Throwable -> L146
        goto L116
    L117:
        r18.setSelected(false);     // Catch: Throwable -> L146
        this.O.setEmpty();     // Catch: Throwable -> L146
    L109:
        if (r18.requestFocus() == true) goto L112;
        r0 = false;
        goto L112
    L95:
        r18 = l1(0, r5);     // Catch: Throwable -> L146
        goto L96
    L85:
        if (r17 >= this.t) goto L90;
        if (r3 == null) goto L89;
        r5 = r3.getLeft();     // Catch: Throwable -> L146
        goto L89
    L79:
        if (this.o0 == true) goto L81;
        setSelectedPositionInt(m(0, true));     // Catch: Throwable -> L146
        r18 = g1(r5);     // Catch: Throwable -> L146
        goto L96
    L81:
        setSelectedPositionInt(m(this.t - 1, false));     // Catch: Throwable -> L146
        r18 = j1(this.t - 1, r6);     // Catch: Throwable -> L146
        goto L96
    L69:
        r18 = A1(r3, r4, r7, r5, r6);     // Catch: Throwable -> L146
        goto L96
    L70:
        int r23 = this.c;     // Catch: Throwable -> L146
        int r24 = this.b;     // Catch: Throwable -> L146
    L71:
        r18 = l1(r23, r24);     // Catch: Throwable -> L146
        goto L96
    L72:
        r23 = s0();     // Catch: Throwable -> L146
        r24 = this.b;     // Catch: Throwable -> L146
        goto L71
    L73:
        r18 = j1(this.t - 1, r6);     // Catch: Throwable -> L146
    L74:
        R0();     // Catch: Throwable -> L146
        goto L96
    L75:
        if (r4 == null) goto L77;
        r18 = i1(r4.getLeft(), r5, r6);     // Catch: Throwable -> L146
        goto L96
    L77:
        r18 = h1(r5, r6);     // Catch: Throwable -> L146
        goto L96
    L78:
        this.a = 0;     // Catch: Throwable -> L146
        r18 = g1(r5);     // Catch: Throwable -> L146
        goto L74
    L57:
        if (r1(r9) == true) goto L60;
        r9 = null;
        r10 = null;
        goto L63
    L64:
        r9 = null;
        r10 = null;
        goto L65
    L52:
        r16.e(r1, r15);     // Catch: Throwable -> L146
        goto L53
    L145:
        throw new IllegalStateException("The content of the adapter has changed but ListView did not receive a notification. Make sure the content of your adapter is not modified from a background thread, but only from the UI thread. [in ListView(" + getId() + ", " + getClass() + ") with Adapter(" + this.f881J.getClass() + ")]");     // Catch: Throwable -> L146
    L14:
        if (r2 == 2) goto L30;
        if (r2 == 3) goto L34;
        if (r2 == 4) goto L34;
        if (r2 == 5) goto L34;
        int r25 = this.q - this.a;     // Catch: Throwable -> L146
        if (r25 < 0) goto L24;
        if (r25 >= r1) goto L24;
        View r26 = getChildAt(r25);     // Catch: Throwable -> L146
    L25:
        View r27 = getChildAt(0);     // Catch: Throwable -> L146
        int r110 = this.o;     // Catch: Throwable -> L146
        if (r110 < 0) goto L28;
        int r111 = r110 - this.q;     // Catch: Throwable -> L146
    L29:
        View r112 = r26;
        r4 = getChildAt(r25 + r111);     // Catch: Throwable -> L146
        r3 = r112;
        int r113 = r111;
        r12 = r27;
        r7 = r113;
        goto L36
    L28:
        r111 = 0;
    L24:
        r26 = null;
        goto L25
    L30:
        int r28 = this.o - this.a;     // Catch: Throwable -> L146
        if (r28 < 0) goto L34;
        if (r28 >= r1) goto L34;
        r4 = getChildAt(r28);     // Catch: Throwable -> L146
        r3 = null;
    L146:
        th = move-exception;
        m.d("HListView", "layoutChildren error! " + th, new Object[0]);     // Catch: Throwable -> L151
        if (r8 == true) goto L164;
        this.B = false;
        return;
    L164:
        return;
    L151:
        th = move-exception;
        if (r8 == true) goto L154;
        this.B = false;
    L154:
        throw th;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    protected int m(int r5, boolean r6) {
        ListAdapter r0 = this.f881J;
        if (r0 != null) goto L5;
    L29:
        return -1;
    L5:
        if (isInTouchMode() == true) goto L29;
        int r2 = r0.getCount();
        if (this.s1 == true) goto L25;
        if (r6 == false) goto L15;
        int r7 = Math.max(0, r5);
    L11:
        if (r7 >= r2) goto L20;
        if (r0.isEnabled(r7) == true) goto L20;
        r7 = r7 + 1;
    L20:
        if (r7 < 0) goto L24;
        if (r7 >= r2) goto L24;
        return r7;
    L24:
        return -1;
    L15:
        r7 = Math.min(r5, r2 - 1);
    L16:
        if (r7 < 0) goto L20;
        if (r0.isEnabled(r7) == true) goto L20;
        r7 = r7 - 1;
        goto L16
    L25:
        if (r5 < 0) goto L29;
        if (r5 >= r2) goto L29;
        return r5;
    }

    boolean m1(int r5) {
        boolean r0 = false;
        if (r5 != 33) goto L12;
        if (this.q == 0) goto L18;
        int r6 = m(0, true);
        if (r6 < 0) goto L10;
        this.H = 1;
    L9:
        setSelectionInt(r6);
        h0();
    L10:
        r0 = true;
    L18:
        if (r0 == true) goto L20;
    L22:
        return r0;
    L20:
        if (awakenScrollBars() == true) goto L22;
        awakenScrollBars();
        invalidate();
        goto L22
    L12:
        if (r5 != 130) goto L18;
        int r7 = this.q;
        int r2 = this.t;
        if (r7 >= (r2 - 1)) goto L18;
        r6 = m(r2 - 1, true);
        if (r6 < 0) goto L10;
        this.H = 3;
        goto L9
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int r0 = getChildCount();
        if (r0 <= 0) goto L10;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        N0(getChildAt(r1));
        r1 = r1 + 1;
        goto L5
    L7:
        removeAllViews();
        return;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.View
    protected void onFocusChanged(boolean r10, int r11, Rect r12) {
        super.onFocusChanged(r10, r11, r12);
        ListAdapter r0 = this.f881J;
        int r1 = 0;
        int r2 = -1;
        if (r0 == null) goto L19;
        if (r10 == false) goto L19;
        if (r12 == null) goto L19;
        r12.offset(getScrollX(), getScrollY());
        if (r0.getCount() >= (getChildCount() + this.a)) goto L9;
        this.H = 0;
        j0();
    L9:
        Rect r13 = this.u1;
        int r4 = getChildCount();
        int r5 = this.a;
        int r3 = 0;
        int r6 = -1;
        int r7 = Integer.MAX_VALUE;
    L10:
        if (r1 >= r4) goto L18;
        if (r0.isEnabled(r5 + r1) == false) goto L17;
        View r8 = getChildAt(r1);
        r8.getDrawingRect(r13);
        offsetDescendantRectToMyCoords(r8, r13);
        int r9 = AbsHListView.a0(r12, r13, r11);
        if (r9 >= r7) goto L17;
        r3 = r8.getLeft();
        r6 = r1;
        r7 = r9;
    L17:
        r1 = r1 + 1;
        goto L10
    L18:
        r1 = r3;
        r2 = r6;
    L19:
        if (r2 < 0) goto L21;
        G1(r2 + this.a, r1);
        return;
    L21:
        requestLayout();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
        super.onInitializeAccessibilityEvent(r2);
        r2.setClassName(HListView.class.getName());
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, com.yy.appbase.ui.widget.horizontallist.AdapterView, android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r2) {
        super.onInitializeAccessibilityNodeInfo(r2);
        r2.setClassName(HListView.class.getName());
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        return Y0(r2, 1, r3);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int r1, int r2, KeyEvent r3) {
        return Y0(r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, KeyEvent r3) {
        return Y0(r2, 1, r3);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.View
    @TargetApi(11)
    protected void onMeasure(int r12, int r13) {
        super.onMeasure(r12, r13);
        int r0 = View.MeasureSpec.getMode(r12);
        int r1 = View.MeasureSpec.getMode(r13);
        int r14 = View.MeasureSpec.getSize(r12);
        int r7 = View.MeasureSpec.getSize(r13);
        ListAdapter r2 = this.f881J;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        this.t = r4;
        if (r4 <= 0) goto L16;
        if (r0 == 0) goto L10;
        if (r1 != 0) goto L16;
    L10:
        View r5 = k0(0, this.M0);
        x1(r5, 0, r13);
        int r6 = r5.getMeasuredWidth();
        int r8 = r5.getMeasuredHeight();
        int r9 = View.combineMeasuredStates(0, r5.getMeasuredState());
        if (D1() == true) goto L13;
    L15:
        int r10 = r9;
        int r11 = r6;
        r3 = r8;
    L18:
        if (r1 != 0) goto L20;
        Rect r15 = this.U;
        int r16 = ((r15.top + r15.bottom) + r3) + getHorizontalScrollbarHeight();
    L27:
        if (r0 != 0) goto L29;
        Rect r17 = this.U;
        int r18 = (r17.left + r17.right) + r11;
        r14 = (getHorizontalFadingEdgeLength() * 2) + r18;
    L29:
        int r19 = r14;
        if (r0 != Integer.MIN_VALUE) goto L32;
        r19 = y1(r13, 0, -1, r19, -1);
    L32:
        setMeasuredDimension(r19, r16);
        this.V = r13;
        return;
    L20:
        if (r1 == Integer.MIN_VALUE) goto L22;
    L26:
        r16 = r7 | ((-16777216) & r10);
        goto L27
    L22:
        if (this.t <= 0) goto L26;
        int r20 = this.l1;
        if (r20 <= (-1)) goto L26;
        r16 = z1(r13, r20, r20, r14, r7, -1)[1];
        goto L27
    L13:
        if (this.P.o(((AbsHListView.LayoutParams) r5.getLayoutParams()).a) == false) goto L15;
        this.P.b(r5, -1);
    L16:
        r10 = 0;
        r11 = 0;
        goto L18
    L5:
        r4 = r2.getCount();
        goto L6
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, android.view.View
    protected void onSizeChanged(int r6, int r7, int r8, int r9) {
        if (getChildCount() <= 0) goto L10;
        View r0 = getFocusedChild();
        if (r0 == null) goto L10;
        int r1 = this.a + indexOfChild(r0);
        int r2 = Math.max(0, r0.getRight() - (r6 - getPaddingLeft()));
        int r3 = r0.getLeft() - r2;
        if (this.x1 != null) goto L9;
        this.x1 = new c(this, null);
    L9:
        post(this.x1.a(r1, r3));
    L10:
        super.onSizeChanged(r6, r7, r8, r9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r8, Rect r9, boolean r10) {
        int r11 = r9.left;
        r9.offset(r8.getLeft(), r8.getTop());
        r9.offset(-r8.getScrollX(), -r8.getScrollY());
        int r0 = getWidth();
        int r1 = getScrollX();
        int r2 = r1 + r0;
        int r3 = getHorizontalFadingEdgeLength();
        if (I1() == true) goto L5;
    L8:
        boolean r4 = true;
        int r12 = getChildAt(getChildCount() - 1).getRight();
        if (J1() == true) goto L11;
    L15:
        int r5 = r9.right;
        if (r5 <= r2) goto L25;
        if (r9.left <= r1) goto L25;
        if (r9.width() <= r0) goto L22;
        int r13 = r9.left - r1;
    L23:
        int r14 = Math.min(r13 + 0, r12 - r2);
    L33:
        if (r14 != 0) goto L36;
        r4 = false;
    L36:
        if (r4 == false) goto L38;
        F1(-r14);
        r0(-1, r8);
        this.n0 = r8.getTop();
        invalidate();
    L38:
        return r4;
    L22:
        r13 = r9.right - r2;
    L25:
        if (r9.left >= r1) goto L32;
        if (r5 >= r2) goto L32;
        if (r9.width() <= r0) goto L30;
        int r15 = 0 - (r2 - r9.right);
    L31:
        r14 = Math.max(r15, getChildAt(0).getLeft() - r1);
        goto L33
    L30:
        r15 = 0 - (r1 - r9.left);
    L32:
        r14 = 0;
        goto L33
    L11:
        if (this.q >= (this.t - 1)) goto L13;
    L14:
        r2 = r2 - r3;
        goto L15
    L13:
        if (r9.right >= (r12 - r3)) goto L15;
    L5:
        if (this.q > 0) goto L7;
        if (r11 <= r3) goto L8;
    L7:
        r1 = r1 + r3;
        goto L8
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView, com.yy.appbase.ui.widget.horizontallist.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((ListAdapter) r1);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    public void setAdapter(ListAdapter r4) {
        ListAdapter r0 = this.f881J;
        if (r0 == null) goto L7;
        AbsHListView.c r1 = this.I;
        if (r1 == null) goto L7;
        r0.unregisterDataSetObserver(r1);
    L7:
        w0();
        this.P.c();
        if (this.h1.size() <= 0) goto L10;
    L13:
        this.f881J = new com.handmark.pulltorefresh.library.extras_view.a(this.h1, this.i1, r4);
    L14:
        this.w = -1;
        this.x = Long.MIN_VALUE;
        super.setAdapter(r4);
        ListAdapter r5 = this.f881J;
        if (r5 == null) goto L23;
        this.s1 = r5.areAllItemsEnabled();
        this.u = this.t;
        this.t = this.f881J.getCount();
        e();
        AbsHListView.c r6 = new AbsHListView.c(this);
        this.I = r6;
        this.f881J.registerDataSetObserver(r6);
        this.P.n(this.f881J.getViewTypeCount());
        if (this.o0 == false) goto L19;
        int r7 = m(this.t - 1, false);
    L20:
        setSelectedPositionInt(r7);
        setNextSelectedPositionInt(r7);
        if (this.t == 0) goto L24;
    L25:
        requestLayout();
        return;
    L24:
        f();
        goto L25
    L19:
        r7 = m(0, true);
        goto L20
    L23:
        this.s1 = true;
        e();
        goto L24
    L10:
        if (this.i1.size() > 0) goto L13;
        this.f881J = r4;
        goto L14
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    public void setCacheColorHint(int r3) {
        if ((r3 >>> 24) != 255) goto L5;
        boolean r0 = true;
    L6:
        this.o1 = r0;
        if (r0 == true) goto L9;
    L12:
        super.setCacheColorHint(r3);
        return;
    L9:
        if (this.v1 != null) goto L11;
        this.v1 = new Paint();
    L11:
        this.v1.setColor(r3);
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    public void setDivider(Drawable r3) {
        boolean r0 = false;
        if (r3 == null) goto L5;
        this.k1 = r3.getIntrinsicWidth();
    L6:
        this.j1 = r3;
        if (r3 != null) goto L9;
    L10:
        r0 = true;
    L11:
        this.p1 = r0;
        requestLayout();
        invalidate();
        return;
    L9:
        if (r3.getOpacity() != (-1)) goto L11;
    L5:
        this.k1 = 0;
        goto L6
    }

    public void setDividerWidth(int r1) {
        this.k1 = r1;
        requestLayout();
        invalidate();
    }

    public void setFooterDividersEnabled(boolean r1) {
        this.r1 = r1;
        invalidate();
    }

    public void setHeaderDividersEnabled(boolean r1) {
        this.q1 = r1;
        invalidate();
    }

    public void setItemsCanFocus(boolean r1) {
        this.t1 = r1;
        if (r1 == true) goto L6;
        setDescendantFocusability(393216);
        return;
    }

    public void setOverscrollFooter(Drawable r1) {
        this.n1 = r1;
        invalidate();
    }

    public void setOverscrollHeader(Drawable r1) {
        this.m1 = r1;
        if (getScrollX() >= 0) goto L6;
        invalidate();
        return;
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AdapterView
    public void setSelection(int r2) {
        G1(r2, 0);
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    public void setSelectionInt(int r4) {
        setNextSelectedPositionInt(r4);
        int r0 = this.q;
        boolean r1 = true;
        if (r0 >= 0) goto L5;
    L10:
        r1 = false;
    L11:
        j0();
        if (r1 == false) goto L15;
        awakenScrollBars();
        return;
    L15:
        return;
    L5:
        if (r4 == (r0 - 1)) goto L11;
        if (r4 != (r0 + 1)) goto L10;
        goto L10
    }

    @Override // com.yy.appbase.ui.widget.horizontallist.AbsHListView
    protected void w0() {
        X0(this.h1);
        X0(this.i1);
        super.w0();
        this.H = 0;
    }

    final int y1(int r10, int r11, int r12, int r13, int r14) {
        ListAdapter r0 = this.f881J;
        if (r0 != null) goto L6;
        Rect r15 = this.U;
        return r15.left + r15.right;
    L6:
        Rect r1 = this.U;
        int r2 = r1.left + r1.right;
        int r3 = this.k1;
        int r4 = 0;
        if (r3 > 0) goto L9;
    L11:
        r3 = 0;
    L13:
        if (r12 != (-1)) goto L15;
        r12 = r0.getCount() - 1;
    L15:
        AbsHListView.k r5 = this.P;
        boolean r6 = D1();
        boolean[] r7 = this.M0;
    L16:
        if (r11 > r12) goto L36;
        View r8 = k0(r11, r7);
        x1(r8, r11, r10);
        if (r11 <= 0) goto L20;
        r2 = r2 + r3;
    L20:
        if (r6 == true) goto L22;
    L24:
        r2 = r2 + r8.getMeasuredWidth();
        if (r2 >= r13) goto L26;
        if (r14 < 0) goto L35;
        if (r11 < r14) goto L35;
        r4 = r2;
    L35:
        r11 = r11 + 1;
        goto L16
    L26:
        if (r14 < 0) goto L42;
        if (r11 <= r14) goto L43;
        if (r4 <= 0) goto L44;
        if (r2 != r13) goto L31;
        return r13;
    L31:
        return r4;
    L44:
        return r13;
    L43:
        return r13;
    L42:
        return r13;
    L22:
        if (r5.o(((AbsHListView.LayoutParams) r8.getLayoutParams()).a) == false) goto L24;
        r5.b(r8, -1);
        goto L24
    L36:
        return r2;
    L9:
        if (this.j1 == null) goto L11;
        goto L11
    }

    final int[] z1(int r18, int r19, int r20, int r21, int r22, int r23) {
        ListAdapter r1 = this.f881J;
        if (r1 != null) goto L6;
        Rect r2 = this.U;
        return new int[]{r2.left + r2.right, r2.top + r2.bottom};
    L6:
        Rect r5 = this.U;
        int r6 = r5.left + r5.right;
        int r7 = r5.top + r5.bottom;
        int r8 = this.k1;
        if (r8 > 0) goto L9;
    L11:
        r8 = 0;
    L12:
        int r9 = r20;
        if (r9 != (-1)) goto L15;
        r9 = r1.getCount() - 1;
    L15:
        AbsHListView.k r3 = this.P;
        boolean r10 = D1();
        boolean[] r11 = this.M0;
        int r12 = r19;
        int r13 = 0;
        int r14 = 0;
    L16:
        if (r12 > r9) goto L24;
        View r15 = k0(r12, r11);
        x1(r15, r12, r18);
        if (r10 == false) goto L22;
        if (r3.o(((AbsHListView.LayoutParams) r15.getLayoutParams()).a) == false) goto L22;
        r3.b(r15, -1);
    L22:
        r13 = Math.max(r13, r15.getMeasuredWidth() + r8);
        r14 = Math.max(r14, r15.getMeasuredHeight());
        r12 = r12 + 1;
        goto L16
    L24:
        return new int[]{Math.min(r6 + r13, r21), Math.min(r7 + r14, r22)};
    L9:
        if (this.j1 == null) goto L11;
        goto L11
    }
}
