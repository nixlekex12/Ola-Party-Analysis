package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class NationFilterView extends FlexboxLayout {

    @NotNull
    public static final a k = null;

    @NotNull
    private static final com.yy.appbase.nation.a l = null;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;

    @NotNull
    private final List<com.yy.appbase.nation.a> a;

    @NotNull
    private final List<NationFilterItemView> b;

    @NotNull
    private final LinkedList<NationFilterItemView> c;

    @NotNull
    private final NationFilterItemView d;

    @NotNull
    private final NationFilterFoldView f;

    @Nullable
    private f g;

    @Nullable
    private com.yy.appbase.nation.a h;
    private boolean i;
    private int j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return NationFilterView.d();
        }

        @NotNull
        public final com.yy.appbase.nation.a b() {
            return NationFilterView.e();
        }
    }

    static {
        k = new a(null);
        String r4 = x0.k(R.string.title_nation_all);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.title_nation_all)");
        l = new com.yy.appbase.nation.a("ALL", r4, "", "", j0.h());
        int r0 = w0.d(5.0f);
        m = r0;
        int r1 = w0.d(25.0f);
        n = r1;
        int r2 = r1 + (r0 * 2);
        o = r2;
        p = r2 * 2;
        q = -1;
    }

    public NationFilterView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new LinkedList();
        NationFilterItemView r6 = new NationFilterItemView(getContext());
        r6.setFlagVisible(false);
        r6.setData(l);
        r6.setOnClickListener(new c(this));
        this.d = r6;
        NationFilterFoldView r0 = new NationFilterFoldView(getContext());
        r0.setOnClickListener(new d(this));
        this.f = r0;
        this.i = true;
        this.j = q;
        setFlexDirection(0);
        setFlexWrap(1);
        int r7 = n;
        addView(r6, g(-2, r7));
        FlexboxLayout.LayoutParams r8 = g(w0.d(30.0f), r7);
        int r9 = m;
        ((ViewGroup.MarginLayoutParams) r8).topMargin = r9;
        ((ViewGroup.MarginLayoutParams) r8).bottomMargin = r9;
        addView(r0, r8);
    }

    public NationFilterView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new LinkedList();
        NationFilterItemView r6 = new NationFilterItemView(getContext());
        r6.setFlagVisible(false);
        r6.setData(l);
        r6.setOnClickListener(new c(this));
        this.d = r6;
        NationFilterFoldView r7 = new NationFilterFoldView(getContext());
        r7.setOnClickListener(new d(this));
        this.f = r7;
        this.i = true;
        this.j = q;
        setFlexDirection(0);
        setFlexWrap(1);
        int r8 = n;
        addView(r6, g(-2, r8));
        FlexboxLayout.LayoutParams r9 = g(w0.d(30.0f), r8);
        int r10 = m;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = r10;
        ((ViewGroup.MarginLayoutParams) r9).bottomMargin = r10;
        addView(r7, r9);
    }

    public static /* synthetic */ void a(NationFilterView r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(NationFilterView r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(NationFilterView r0, com.yy.appbase.nation.a r1, View r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ int d() {
        return o;
    }

    public static final /* synthetic */ com.yy.appbase.nation.a e() {
        return l;
    }

    private static final void f(NationFilterView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.m(l);
    }

    private final FlexboxLayout.LayoutParams g(int r2, int r3) {
        FlexboxLayout.LayoutParams r0 = new FlexboxLayout.LayoutParams(r2, r3);
        int r4 = m;
        r0.setMargins(r4, r4, r4, r4);
        return r0;
    }

    private static final void h(NationFilterView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l();
    }

    private final void i() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        NationFilterItemView r1 = (NationFilterItemView) r0.next();
        removeView(r1);
        r1.r3();
        this.c.add(r1);
        goto L4
    L6:
        this.b.clear();
        Iterator<T> r2 = this.a.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        final com.yy.appbase.nation.a r3 = (com.yy.appbase.nation.a) r2.next();
        NationFilterItemView r4 = k();
        r4.setData(r3);
        addView(r4, getChildCount() - 1, g(-2, n));
        r4.setOnClickListener(new e(this, r3));
        this.b.add(r4);
        goto L8
    }

    private static final void j(NationFilterView r0, com.yy.appbase.nation.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$nation");
        r0.m(r1);
    }

    private final NationFilterItemView k() {
        NationFilterItemView r0 = this.c.poll();
        if (r0 != null) goto L6;
        NationFilterItemView r1 = new NationFilterItemView(getContext());
        r1.setFlagVisible(true);
        return r1;
    L6:
        return r0;
    }

    private final void l() {
        if (this.i == false) goto L5;
        this.f.setFolded(false);
    L6:
        int r0 = this.j;
        int r3 = r.o(this.b);
        if (r0 > r3) goto L15;
    L8:
        NationFilterItemView r4 = this.b.get(r0);
        if (this.i == false) goto L11;
        int r5 = 0;
    L12:
        r4.setVisibility(r5);
        if (r0 == r3) goto L15;
        r0 = r0 + 1;
        goto L8
    L11:
        r5 = 8;
    L15:
        this.i = !this.i;
        return;
    L5:
        this.f.setFolded(true);
        goto L6
    }

    private final void m(com.yy.appbase.nation.a r3) {
        com.yy.appbase.nation.a r0 = this.h;
        if (r0 == null) goto L5;
        n(r0, false);
    L5:
        n(r3, true);
        f r1 = this.g;
        if (r1 == null) goto L8;
        r1.a(r3);
    L8:
        this.h = r3;
    }

    private final void n(com.yy.appbase.nation.a r3, boolean r4) {
        if (Intrinsics.c(r3, l) == false) goto L5;
        NationFilterItemView r5 = this.d;
    L13:
        if (r5 == null) goto L16;
        r5.setItemSelected(r4);
        return;
    L16:
        return;
    L5:
        int r6 = this.a.indexOf(r3);
        boolean r0 = false;
        if (r6 >= 0) goto L8;
    L10:
        if (r0 == false) goto L12;
        r5 = this.b.get(r6);
        goto L13
    L12:
        r5 = null;
        goto L13
    L8:
        if (r6 >= this.b.size()) goto L10;
        r0 = true;
        goto L10
    }

    @Override // com.google.android.flexbox.FlexboxLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        if (this.j == q) goto L5;
        return;
    L5:
        if (getMeasuredHeight() <= p) goto L13;
        int r0 = r.o(this.b);
    L7:
        this.j = r0;
        int r1 = this.j;
        if (r1 <= 0) goto L12;
        this.b.get(r1).setVisibility(8);
        super.onMeasure(r4, r5);
        if (getMeasuredHeight() <= p) goto L12;
        r0 = this.j - 1;
    L12:
        this.f.setVisibility(0);
        this.f.setFolded(true);
        return;
    L13:
        this.f.setVisibility(8);
        this.j = this.b.size();
    }

    public final void setData(@NotNull List<com.yy.appbase.nation.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "nations");
        this.j = q;
        this.a.clear();
        this.a.addAll(r2);
        i();
        com.yy.appbase.nation.a r3 = l;
        n(r3, true);
        this.h = r3;
        this.i = true;
    }

    public final void setSelectedNationChangedListener(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
    }
}
