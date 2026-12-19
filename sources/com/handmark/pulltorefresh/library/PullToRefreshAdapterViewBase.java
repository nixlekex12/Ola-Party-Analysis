package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private AbsListView.OnScrollListener f842J;
    private AbsListView.OnScrollListener K;
    private PullToRefreshBase.g L;
    private View M;
    private com.handmark.pulltorefresh.library.internal.c N;
    private com.handmark.pulltorefresh.library.internal.c O;
    private boolean P;
    private boolean Q;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Mode.values().length];
            a = r0;
            r0[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public PullToRefreshAdapterViewBase(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.Q = true;
        ((AbsListView) this.c).setOnScrollListener(this);
    }

    private boolean A0() {
        Adapter r0 = ((AbsListView) this.c).getAdapter();
        if (r0 != null) goto L5;
    L17:
        return true;
    L5:
        if (r0.isEmpty() == true) goto L17;
        if (((AbsListView) this.c).getFirstVisiblePosition() > 1) goto L16;
        View r1 = ((AbsListView) this.c).getChildAt(0);
        if (r1 == null) goto L16;
        if (r1.getTop() >= ((AbsListView) this.c).getTop()) goto L18;
        return false;
    L18:
        return true;
    L16:
        return false;
    }

    private boolean B0() {
        Adapter r0 = ((AbsListView) this.c).getAdapter();
        if (r0 != null) goto L5;
    L17:
        return true;
    L5:
        if (r0.isEmpty() == true) goto L17;
        int r1 = ((AbsListView) this.c).getCount() - 1;
        int r2 = ((AbsListView) this.c).getLastVisiblePosition();
        if (r2 < (r1 - 1)) goto L16;
        int r3 = r2 - ((AbsListView) this.c).getFirstVisiblePosition();
        View r4 = ((AbsListView) this.c).getChildAt(r3);
        if (r4 == null) goto L16;
        if (r4.getBottom() <= ((AbsListView) this.c).getBottom()) goto L18;
        return false;
    L18:
        return true;
    L16:
        return false;
    }

    private void C0() {
        if (this.N == null) goto L6;
        getRefreshableViewWrapper().removeView(this.N);
        this.N = null;
    L6:
        if (this.O == null) goto L9;
        getRefreshableViewWrapper().removeView(this.O);
        this.O = null;
        return;
    }

    private void D0() {
        if (this.N == null) goto L15;
        if (T() == true) goto L12;
        if (P() == false) goto L12;
        if (this.N.gc() == true) goto L15;
        this.N.show();
    L12:
        if (this.N.gc() == false) goto L15;
        this.N.hide();
    L15:
        if (this.O != null) goto L17;
        return;
    L17:
        if (T() == true) goto L24;
        if (O() == false) goto L24;
        if (this.O.gc() == true) goto L28;
        this.O.show();
        return;
    L28:
        return;
    L24:
        if (this.O.gc() == false) goto L30;
        this.O.hide();
        return;
    }

    private boolean getShowIndicatorInternal() {
        if (this.P == true) goto L5;
    L7:
        return false;
    L5:
        if (L() == false) goto L7;
        return true;
    }

    private void y0() {
        PullToRefreshBase.Mode r0 = getMode();
        RelativeLayout r1 = getRefreshableViewWrapper();
        if (r0.showHeaderLoadingLayout() == false) goto L8;
        if (this.N != null) goto L8;
        this.N = new com.handmark.pulltorefresh.library.internal.c(getContext(), PullToRefreshBase.Mode.PULL_FROM_START);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -2);
        r2.rightMargin = getResources().getDimensionPixelSize(R.dimen.indicator_right_padding);
        r2.gravity = 53;
        r1.addView(this.N, r2);
    L13:
        if (r0.showFooterLoadingLayout() == false) goto L18;
        if (this.O != null) goto L18;
        this.O = new com.handmark.pulltorefresh.library.internal.c(getContext(), PullToRefreshBase.Mode.PULL_FROM_END);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-2, -2);
        r3.rightMargin = getResources().getDimensionPixelSize(R.dimen.indicator_right_padding);
        r3.gravity = 85;
        r1.addView(this.O, r3);
        return;
    L18:
        if (r0.showFooterLoadingLayout() == true) goto L24;
        com.handmark.pulltorefresh.library.internal.c r4 = this.O;
        if (r4 == null) goto L25;
        r1.removeView(r4);
        this.O = null;
        return;
    L25:
        return;
    L24:
        return;
    L8:
        if (r0.showHeaderLoadingLayout() == true) goto L13;
        com.handmark.pulltorefresh.library.internal.c r5 = this.N;
        if (r5 == null) goto L13;
        r1.removeView(r5);
        this.N = null;
        goto L13
    }

    private static FrameLayout.LayoutParams z0(ViewGroup.LayoutParams r2) {
        if (r2 == null) goto L8;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r2);
        if ((r2 instanceof LinearLayout.LayoutParams) == false) goto L6;
        int r3 = ((LinearLayout.LayoutParams) r2).gravity;
    L7:
        r0.gravity = r3;
        return r0;
    L6:
        r3 = 17;
        goto L7
    L8:
        return null;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void J(TypedArray r3) {
        this.P = r3.getBoolean(17, !M());
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean O() {
        return B0();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean P() {
        return A0();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void Y() {
        super.Y();
        if (getShowIndicatorInternal() == false) goto L13;
        int r0 = a.a[getCurrentMode().ordinal()];
        if (r0 != 1) goto L7;
        com.handmark.pulltorefresh.library.internal.c r1 = this.O;
    L11:
        r1.hc();
        return;
    L7:
        if (r0 != 2) goto L14;
        r1 = this.N;
        goto L11
    L14:
        return;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void c0(boolean r1) {
        super.c0(r1);
        if (getShowIndicatorInternal() == false) goto L6;
        D0();
        return;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void d0() {
        super.d0();
        if (getShowIndicatorInternal() == false) goto L13;
        int r0 = a.a[getCurrentMode().ordinal()];
        if (r0 != 1) goto L7;
        com.handmark.pulltorefresh.library.internal.c r1 = this.O;
    L11:
        r1.jc();
        return;
    L7:
        if (r0 != 2) goto L14;
        r1 = this.N;
        goto L11
    L14:
        return;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void e0() {
        super.e0();
        if (getShowIndicatorInternal() == false) goto L6;
        D0();
        return;
    }

    public boolean getShowIndicator() {
        return this.P;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView r3, int r4, int r5, int r6) {
        if (this.L == null) goto L11;
        if (r6 > 0) goto L6;
    L8:
        boolean r0 = false;
    L9:
        this.I = r0;
        goto L11
    L6:
        if ((r4 + r5) < (r6 - 1)) goto L8;
        r0 = true;
    L11:
        if (getShowIndicatorInternal() == false) goto L13;
        D0();
    L13:
        AbsListView.OnScrollListener r1 = this.f842J;
        if (r1 == null) goto L16;
        r1.onScroll(r3, r4, r5, r6);
    L16:
        AbsListView.OnScrollListener r2 = this.K;
        if (r2 == null) goto L20;
        r2.onScroll(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r1, int r2, int r3, int r4) {
        super.onScrollChanged(r1, r2, r3, r4);
        View r5 = this.M;
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.Q == true) goto L9;
        r5.scrollTo(-r1, -r2);
        return;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView r3, int r4) {
        if (r4 != 0) goto L8;
        PullToRefreshBase.g r0 = this.L;
        if (r0 == null) goto L8;
        if (this.I == false) goto L8;
        r0.a();
    L8:
        AbsListView.OnScrollListener r1 = this.f842J;
        if (r1 == null) goto L11;
        r1.onScrollStateChanged(r3, r4);
    L11:
        AbsListView.OnScrollListener r2 = this.K;
        if (r2 == null) goto L15;
        r2.onScrollStateChanged(r3, r4);
        return;
    }

    public void setAdapter(ListAdapter r2) {
        ((AdapterView) this.c).setAdapter(r2);
    }

    public final void setEmptyView(View r4) {
        RelativeLayout r0 = getRefreshableViewWrapper();
        if (r4 == null) goto L13;
        r4.setClickable(true);
        ViewParent r1 = r4.getParent();
        if (r1 != null) goto L7;
    L9:
        FrameLayout.LayoutParams r2 = z0(r4.getLayoutParams());
        if (r2 == null) goto L12;
        r0.addView(r4, r2);
        goto L13
    L12:
        r0.addView(r4);
        goto L13
    L7:
        if ((r1 instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) r1).removeView(r4);
    L13:
        T r3 = this.c;
        if ((r3 instanceof com.handmark.pulltorefresh.library.internal.a) == false) goto L16;
        ((com.handmark.pulltorefresh.library.internal.a) r3).setEmptyViewInternal(r4);
    L17:
        this.M = r4;
        return;
    L16:
        ((AbsListView) r3).setEmptyView(r4);
        goto L17
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener r2) {
        ((AbsListView) this.c).setOnItemClickListener(r2);
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.g r1) {
        this.L = r1;
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener r1) {
        this.f842J = r1;
    }

    public final void setOnScrollListener2(AbsListView.OnScrollListener r1) {
        this.K = r1;
    }

    public final void setScrollEmptyView(boolean r1) {
        this.Q = r1;
    }

    public void setShowIndicator(boolean r1) {
        this.P = r1;
        if (getShowIndicatorInternal() == false) goto L5;
        y0();
        return;
    L5:
        C0();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void w0() {
        super.w0();
        if (getShowIndicatorInternal() == false) goto L5;
        y0();
        return;
    L5:
        C0();
    }
}
