package com.handmark.pulltorefresh.library;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Adapter;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.hiyo.hgimage.api.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshListView extends PullToRefreshAdapterViewBase<ListView> {
    private com.handmark.pulltorefresh.library.internal.d R;
    private com.handmark.pulltorefresh.library.internal.d S;
    private FrameLayout T;
    private boolean U;
    private boolean V;

    class a implements g<Bitmap> {
        final /* synthetic */ WeakReference a;
        final /* synthetic */ PullToRefreshListView b;

        a(PullToRefreshListView r1, WeakReference r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NonNull Exception r1) {
        }

        /* JADX INFO: renamed from: onResourceReady, reason: avoid collision after fix types in other method */
        public void onResourceReady2(@Nullable Bitmap r2, boolean r3, @Nullable DataSource r4) {
            com.handmark.pulltorefresh.library.internal.d r5 = (com.handmark.pulltorefresh.library.internal.d) this.a.get();
            if (r5 == null) goto L6;
            r5.setBackgroundDrawable(new BitmapDrawable(r5.getResources(), r2));
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(@Nullable Bitmap r1, boolean r2, @Nullable DataSource r3) {
            onResourceReady2(r1, r2, r3);
        }
    }

    class b implements g<Bitmap> {
        final /* synthetic */ WeakReference a;
        final /* synthetic */ PullToRefreshListView b;

        b(PullToRefreshListView r1, WeakReference r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NonNull Exception r1) {
        }

        /* JADX INFO: renamed from: onResourceReady, reason: avoid collision after fix types in other method */
        public void onResourceReady2(@Nullable Bitmap r2, boolean r3, @Nullable DataSource r4) {
            com.handmark.pulltorefresh.library.internal.d r5 = (com.handmark.pulltorefresh.library.internal.d) this.a.get();
            if (r5 == null) goto L6;
            r5.setBackgroundDrawable(new BitmapDrawable(r5.getResources(), r2));
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(@Nullable Bitmap r1, boolean r2, @Nullable DataSource r3) {
            onResourceReady2(r1, r2, r3);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Mode.values().length];
            a = r0;
            r0[PullToRefreshBase.Mode.MANUAL_REFRESH_ONLY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class d extends com.yy.base.imageloader.transform.d {
        private static final byte[] d = null;
        private int b;
        private String c;

        static {
            d = "com.handmark.pulltorefresh.library.CustomShapeTransformation".getBytes(com.bumptech.glide.load.c.a);
        }

        public d(int r1, String r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.bumptech.glide.load.c
        public void b(@NonNull MessageDigest r2) {
            r2.update(d);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.e
        public Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.d r2, Bitmap r3, int r4, int r5) {
            return com.yy.base.memoryrecycle.b.c(r3, 0, r3.getHeight() - this.b, r3.getWidth(), this.b);
        }

        @Override // com.bumptech.glide.load.c
        public boolean equals(Object r1) {
            return r1 instanceof d;
        }

        @Override // com.bumptech.glide.load.c
        public int hashCode() {
            return -54001138;
        }
    }

    protected class e extends ListView implements com.handmark.pulltorefresh.library.internal.a {
        private boolean a;
        final /* synthetic */ PullToRefreshListView b;

        public e(PullToRefreshListView r1, Context r2, AttributeSet r3) {
            this.b = r1;
            super(r2, r3);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas r3) {
            super.dispatchDraw(r3);     // Catch: IndexOutOfBoundsException -> L4
            return;
        L4:
            e = move-exception;
            Log.e("PullToRefreshListView", "printStackTrace", e);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent r3) {
            return super.dispatchTouchEvent(r3);
        L4:
            th = move-exception;
            Log.e("PullToRefreshListView", "printStackTrace", th);
            return false;
        }

        @Override // android.widget.ListView, android.widget.AbsListView
        public void onInitializeAccessibilityNodeInfoForItem(View r1, int r2, AccessibilityNodeInfo r3) {
            super.onInitializeAccessibilityNodeInfoForItem(r1, r2, r3);     // Catch: IndexOutOfBoundsException -> L4
            return;
        L4:
            e = move-exception;
            m.e(this, e);
        }

        @Override // android.widget.AbsListView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r2) {
            if (PullToRefreshListView.G0(this.b) == true) goto L7;
            return false;
        L7:
            return super.onInterceptTouchEvent(r2);
        }

        @Override // android.widget.AdapterView
        public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
            setAdapter((ListAdapter) r1);
        }

        @Override // android.widget.ListView, android.widget.AbsListView
        public void setAdapter(ListAdapter r4) {
            if (PullToRefreshListView.H0(this.b) != null) goto L5;
        L7:
            super.setAdapter(r4);
            return;
        L5:
            if (this.a == true) goto L7;
            addFooterView(PullToRefreshListView.H0(this.b), null, false);
            this.a = true;
            goto L7
        }

        @Override // android.widget.AdapterView
        public void setEmptyView(View r2) {
            this.b.setEmptyView(r2);
        }

        @Override // com.handmark.pulltorefresh.library.internal.a
        public void setEmptyViewInternal(View r1) {
            super.setEmptyView(r1);
        }
    }

    @TargetApi(9)
    final class f extends e {
        final /* synthetic */ PullToRefreshListView c;

        f(PullToRefreshListView r1, Context r2, AttributeSet r3) {
            this.c = r1;
            super(r1, r2, r3);
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshListView.e, android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas r1) {
            super.dispatchDraw(r1);     // Catch: IndexOutOfBoundsException -> L4
            return;
        L4:
            e = move-exception;
            m.e(this, e);
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshListView.e, android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent r1) {
            return super.dispatchTouchEvent(r1);
        L4:
            th = move-exception;
            m.e(this, th);
            return false;
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshListView.e, android.widget.ListView, android.widget.AbsListView
        public void onInitializeAccessibilityNodeInfoForItem(View r1, int r2, AccessibilityNodeInfo r3) {
            super.onInitializeAccessibilityNodeInfoForItem(r1, r2, r3);     // Catch: IndexOutOfBoundsException -> L4
            return;
        L4:
            e = move-exception;
            m.e(this, e);
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshListView.e, android.widget.AbsListView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r2) {
            if (PullToRefreshListView.G0(this.c) == true) goto L7;
            return false;
        L7:
            return super.onInterceptTouchEvent(r2);
        }

        @Override // android.view.View
        protected boolean overScrollBy(int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
            boolean r16 = super.overScrollBy(r7, r8, r9, r10, r11, r12, r13, r14, r15);
            com.handmark.pulltorefresh.library.c.d(this.c, r7, r9, r8, r10, r15);
            return r16;
        }
    }

    public PullToRefreshListView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.V = true;
    }

    static /* synthetic */ boolean G0(PullToRefreshListView r0) {
        return r0.V;
    }

    static /* synthetic */ FrameLayout H0(PullToRefreshListView r0) {
        return r0.T;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected com.handmark.pulltorefresh.library.b D(boolean r3, boolean r4) {
        com.handmark.pulltorefresh.library.b r0 = super.D(r3, r4);
        if (this.U == false) goto L13;
        PullToRefreshBase.Mode r1 = getMode();
        if (r3 == true) goto L7;
    L9:
        if (r4 == false) goto L13;
        if (r1.showFooterLoadingLayout() == false) goto L13;
        r0.a(this.S);
        goto L13
    L7:
        if (r1.showHeaderLoadingLayout() == false) goto L9;
        r0.a(this.R);
    L13:
        return r0;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected /* bridge */ /* synthetic */ View E(Context r1, AttributeSet r2) {
        return M0(r1, r2);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void J(TypedArray r8) {
        super.J(r8);
        boolean r0 = r8.getBoolean(11, true);
        this.U = r0;
        if (r0 == false) goto L8;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -2, 1);
        YYFrameLayout r2 = new YYFrameLayout(getContext());
        com.handmark.pulltorefresh.library.internal.d r3 = C(getContext(), PullToRefreshBase.Mode.PULL_FROM_START, r8);
        this.R = r3;
        r3.setBackgroundColor(this.E);
        this.R.setVisibility(8);
        r2.addView(this.R, r1);
        ((ListView) this.c).addHeaderView(r2, null, false);
        this.T = new YYFrameLayout(getContext());
        com.handmark.pulltorefresh.library.internal.d r4 = C(getContext(), PullToRefreshBase.Mode.PULL_FROM_END, r8);
        this.S = r4;
        r4.setVisibility(8);
        this.T.addView(this.S, r1);
        if (r8.hasValue(16) == true) goto L9;
        setScrollingWhileRefreshingEnabled(true);
        return;
    L9:
        return;
    }

    void J0() {
        if (this.d == null) goto L5;
        WeakReference r0 = new WeakReference(getHeaderLayout());
        com.yy.base.imageloader.g.I(com.yy.base.g.b, this.d, new b(this, r0), com.yy.base.imageloader.d.b().c().b(), com.yy.base.imageloader.d.b().c().a());
        return;
    L5:
        getHeaderLayout().setBackgroundColor(this.E);
    }

    protected ListView K0(Context r2, AttributeSet r3) {
        return new f(this, r2, r3);
    }

    protected ListView M0(Context r1, AttributeSet r2) {
        ListView r3 = K0(r1, r2);
        r3.setId(R.id.list);
        return r3;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void c0(boolean r10) {
        ListAdapter r0 = ((ListView) this.c).getAdapter();
        if (this.U == true) goto L5;
    L23:
        super.c0(r10);
        return;
    L5:
        if (getShowViewWhileRefreshing() == false) goto L23;
        if (r0 == null) goto L23;
        if (r0.isEmpty() == true) goto L23;
        super.c0(false);
        int r1 = c.a[getCurrentMode().ordinal()];
        if (r1 != 1) goto L13;
    L15:
        com.handmark.pulltorefresh.library.internal.d r2 = getFooterLayout();
        com.handmark.pulltorefresh.library.internal.d r3 = this.S;
        com.handmark.pulltorefresh.library.internal.d r4 = this.R;
        int r5 = ((ListView) this.c).getCount() - 1;
        int r6 = r5;
        int r7 = getScrollY() - getFooterSize();
    L16:
        r2.Ac(this.a);
        r2.gc();
        r4.setVisibility(8);
        r3.mc(this.a);
        r3.setVisibility(0);
        r3.uc(this.a);
        if (this.d == null) goto L19;
        com.yy.base.imageloader.g.t0(com.yy.base.g.b, this.d, new a(this, new WeakReference(r3))).y(com.yy.base.imageloader.d.b().c().b(), com.yy.base.imageloader.d.b().c().a()).u(DecodeFormat.PREFER_RGB_565).C(new com.bumptech.glide.load.resource.bitmap.e[]{new d(getHeaderSize(), this.d)}).m();
    L20:
        if (r10 == false) goto L25;
        F();
        setHeaderScroll(r7);
        ((ListView) this.c).setSelection(r6);
        o0(0);
        return;
    L25:
        return;
    L19:
        r3.setBackgroundColor(this.E);
        goto L20
    L13:
        if (r1 == 2) goto L15;
        r2 = getHeaderLayout();
        r3 = this.R;
        r4 = this.S;
        r7 = getScrollY() + getHeaderSize();
        r6 = 0;
        goto L16
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void e0() {
        if (this.U == true) goto L6;
        super.e0();
        return;
    L6:
        int r0 = c.a[getCurrentMode().ordinal()];
        int r1 = 0;
        int r2 = 1;
        if (r0 != 1) goto L9;
    L14:
        com.handmark.pulltorefresh.library.internal.d r3 = getFooterLayout();
        com.handmark.pulltorefresh.library.internal.d r4 = this.S;
        int r5 = ((ListView) this.c).getCount() - 1;
        int r6 = getFooterSize();
        if (Math.abs(((ListView) this.c).getLastVisiblePosition() - r5) > 1) goto L17;
        r1 = 1;
    L17:
        r2 = r1;
        r1 = r5;
        int r7 = r6;
    L18:
        r4.xc();
        if (r4.getVisibility() != 0) goto L25;
        r3.Cc();
        r4.setVisibility(8);
        if (r2 == 0) goto L25;
        if (getState() == PullToRefreshBase.State.MANUAL_REFRESHING) goto L25;
        ((ListView) this.c).setSelection(r1);
        setHeaderScroll(r7);
    L25:
        super.e0();
        return;
    L9:
        if (r0 == 2) goto L14;
        r3 = getHeaderLayout();
        r4 = this.R;
        r7 = -getHeaderSize();
        if (Math.abs(((ListView) this.c).getFirstVisiblePosition() - 0) <= 1) goto L18;
        r2 = 0;
        goto L18
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public com.handmark.pulltorefresh.library.internal.d getmFooterLoadingView() {
        return this.S;
    }

    public com.handmark.pulltorefresh.library.internal.d getmHeaderLoadingView() {
        return this.R;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if (this.V == true) goto L7;
        return false;
    L7:
        return super.onInterceptTouchEvent(r2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("PullToRefreshListView", e);
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public void setGoUpstairs(boolean r1) {
        super.setGoUpstairs(r1);
        J0();
    }

    public void setInterceptTouchEvent(boolean r1) {
        this.V = r1;
    }
}
