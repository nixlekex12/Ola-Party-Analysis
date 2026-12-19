package com.yy.hiyo.emotion.base;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.appbase.util.n;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.container.widget.EmotionBottomRecy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout implements com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a, EmotionBottomRecy.b, com.yy.hiyo.emotion.base.container.page.b {

    @NotNull
    public static final b g = null;

    @NotNull
    private final com.yy.hiyo.emotion.base.b a;
    private final boolean b;

    @Nullable
    private EmotionBottomRecy c;

    @NotNull
    private final com.yy.hiyo.emotion.base.container.widget.a d;

    @NotNull
    private final com.yy.hiyo.emotion.base.container.page.d f;

    public static final class a extends DataSetObserver {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            c.gc(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new b(null);
    }

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, false);
    }

    public c(@NotNull Context r3, @NotNull com.yy.hiyo.emotion.base.b r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "emoticonConfig");
        super(r3);
        this.a = r4;
        this.b = r5;
        com.yy.hiyo.emotion.base.container.widget.a r6 = new com.yy.hiyo.emotion.base.container.widget.a(r3);
        this.d = r6;
        com.yy.hiyo.emotion.base.container.page.d r7 = r4.b();
        this.f = r7;
        setDescendantFocusability(262144);
        ViewCompat.C0(this, new ColorDrawable(x0.b(R.color.white)));
        addView(r6, 0, new FrameLayout.LayoutParams(-1, -1, 51));
        Ac();
        r6.e(this);
        r6.setAdapter(r7);
        r6.setOffscreenPageLimit(2);
        r7.registerDataSetObserver(new a(this));
    }

    public c(@NotNull Context r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        this(r5, new com.yy.hiyo.emotion.base.b.a().b(true).c(new com.yy.hiyo.emotion.base.container.page.d(null, 1, null)).a(), r6);
    }

    private final void Ac() {
        if (this.a.a() == true) goto L5;
        View r0 = this.c;
        if (r0 == null) goto L28;
        removeView(r0);
        ViewGroup.LayoutParams r1 = this.d.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        r2.bottomMargin = 0;
        this.d.setLayoutParams(r2);
        return;
    L28:
        return;
    L5:
        if (this.c != null) goto L10;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        EmotionBottomRecy r4 = new EmotionBottomRecy(r3, this, this.b);
        this.c = r4;
        addView(r4, new FrameLayout.LayoutParams(-1, -2, 83));
        EmotionBottomRecy r5 = this.c;
        if (r5 == null) goto L9;
        r5.B(this);
    L9:
        ViewGroup.LayoutParams r6 = this.d.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) r6;
        r7.bottomMargin = w0.d(46.0f) + com.yy.hiyo.emotion.base.utils.b.a.a();
        this.d.setLayoutParams(r7);
    L10:
        EmotionBottomRecy r8 = this.c;
        if (r8 == null) goto L14;
        r8.C(this.f.f());
    L14:
        if ((!this.f.f().isEmpty()) == false) goto L24;
        com.yy.hiyo.emotion.base.container.page.c r9 = this.d.getCurrentPage();
        if (r9 == null) goto L25;
        EmotionBottomRecy r10 = this.c;
        if (r10 == null) goto L26;
        r10.L(r9);
        return;
    L26:
        return;
    L25:
        return;
    }

    public static final /* synthetic */ void gc(c r0) {
        r0.Ac();
    }

    @Override // com.yy.hiyo.emotion.base.container.page.b
    public void b6() {
        com.yy.hiyo.emotion.base.container.page.c r0 = getCurrentPage();
        uc();
        xc(r0, false);
    }

    @Nullable
    public final com.yy.hiyo.emotion.base.container.page.c getCurrentPage() {
        return this.d.getCurrentPage();
    }

    public final int getCurrentPagePosition() {
        return this.d.getCurrentItem();
    }

    @Nullable
    public final EmotionBottomRecy getEmoticonBottomBar() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.widget.a getEmoticonViewPager() {
        return this.d;
    }

    public final int getListCount() {
        return this.f.getCount();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(@NotNull com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a r2) {
        Intrinsics.checkNotNullParameter(r2, "onEmoticonPageChangeListener");
        this.d.e(r2);
    }

    public final void jc(int r2, @Nullable com.yy.hiyo.emotion.base.container.page.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r2 >= 0) goto L6;
    L9:
        this.f.c(r3);
        return;
    L6:
        if (r2 > (this.f.f().size() - 1)) goto L9;
        this.f.b(r2, r3);
    }

    public final void lc(@Nullable com.yy.hiyo.emotion.base.container.page.c r2) {
        mc(r2, false);
    }

    public final void mc(@Nullable com.yy.hiyo.emotion.base.container.page.c r2, boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f.f().contains(r2) == true) goto L12;
        this.f.c(r2);
        if (r3 == false) goto L11;
        uc();
        return;
    L11:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean r1, int r2, @Nullable Rect r3) {
        super.onFocusChanged(r1, r2, r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        m.l("EmoticonContainerView", "onMeasure KeyboardHeight=%s", new Object[]{Integer.valueOf(n.a())});
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r3), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(n.a()), 1073741824));
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r1) {
        super.onWindowVisibilityChanged(r1);
    }

    public final void pc(@Nullable com.yy.hiyo.emotion.base.container.page.c r2, @Nullable com.yy.hiyo.emotion.base.container.page.c r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f.f().contains(r2) == true) goto L16;
        int r4 = this.f.f().indexOf(r3) + 1;
        if (r4 >= 0) goto L9;
    L12:
        this.f.c(r2);
    L13:
        uc();
        return;
    L9:
        if (r4 > (this.f.f().size() - 1)) goto L12;
        this.f.b(r4, r2);
        goto L13
    }

    public final int qc(@Nullable com.yy.hiyo.emotion.base.container.page.c r2) {
        if (r2 != null) goto L6;
        return -1;
    L6:
        return this.f.f().indexOf(r2);
    }

    @Override // com.yy.hiyo.emotion.base.container.widget.EmotionBottomRecy.b
    public void r9(@NotNull com.yy.hiyo.emotion.base.container.page.c r5) {
        Intrinsics.checkNotNullParameter(r5, "pageEntity");
        com.yy.hiyo.emotion.base.container.widget.a.g(this.d, r5, false, 2, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public final void setCurrentPage(@Nullable com.yy.hiyo.emotion.base.container.page.c r5) {
        com.yy.hiyo.emotion.base.container.widget.a.g(this.d, r5, false, 2, null);
    }

    public final void setCurrentPagePosition(int r2) {
        this.d.setCurrentItem(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    @Override // com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a
    public void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "pageEntity");
        EmotionBottomRecy r3 = this.c;
        if (r3 == null) goto L6;
        r3.L(r1);
        return;
    }

    public final void uc() {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        EmotionBottomRecy r2 = this.c;
        if (r2 == null) goto L19;
        CopyOnWriteArrayList<String> r3 = r2.getLocalList();
        if (r3 == null) goto L19;
        Iterator<T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        String r5 = (String) r4.next();
        Iterator<T> r6 = this.f.f().iterator();
    L11:
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
        if (Intrinsics.c(((com.yy.hiyo.emotion.base.container.page.c) r7).a(), r5) == false) goto L11;
    L16:
        com.yy.hiyo.emotion.base.container.page.c r8 = (com.yy.hiyo.emotion.base.container.page.c) r7;
        if (r8 == null) goto L8;
        r0.add(r8);
        goto L8
    L15:
        r7 = null;
    L19:
        Iterator<T> r9 = this.f.f().iterator();
    L20:
        boolean r10 = true;
        if (r9.hasNext() == false) goto L52;
        com.yy.hiyo.emotion.base.container.page.c r11 = (com.yy.hiyo.emotion.base.container.page.c) r9.next();
        EmotionBottomRecy r12 = this.c;
        if (r12 == null) goto L34;
        CopyOnWriteArrayList<String> r13 = r12.getLocalList();
        if (r13 == null) goto L34;
        Iterator<T> r14 = r13.iterator();
    L28:
        if (r14.hasNext() == false) goto L32;
        Object r15 = r14.next();
        if (Intrinsics.c((String) r15, r11.a()) == false) goto L28;
    L33:
        String r16 = (String) r15;
    L35:
        if (r16 != null) goto L20;
        EmotionBottomRecy r17 = this.c;
        if (r17 == null) goto L46;
        CopyOnWriteArrayList<String> r18 = r17.getLocalList();
        if (r18 == null) goto L46;
        if (r18.isEmpty() == false) goto L43;
        boolean r19 = true;
    L44:
        if (r19 != true) goto L46;
    L47:
        Intrinsics.checkNotNullExpressionValue(r11, "pageEntity");
        if (r10 == true) goto L49;
        r1.add(r11);
        goto L20
    L49:
        r0.add(r11);
        goto L20
    L43:
        r19 = false;
    L46:
        r10 = false;
        goto L47
    L32:
        r15 = null;
    L34:
        r16 = null;
        goto L35
    L52:
        if ((!r1.isEmpty()) == true) goto L54;
    L57:
        this.f.f().clear();
        this.f.f().addAll(r0);
        this.f.notifyDataSetChanged();
        return;
    L54:
        if (r0.size() >= 1) goto L56;
        r0.addAll(r1);
        goto L57
    L56:
        r0.addAll(1, r1);
        goto L57
    }

    public final void wc(@Nullable com.yy.hiyo.emotion.base.container.page.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.f.f().contains(r3) == true) goto L7;
        return;
    L7:
        if (this.f.g(r3) > this.d.getCurrentItem()) goto L9;
        this.d.setCurrentItem(0);
    L9:
        this.f.h(r3);
        EmotionBottomRecy r0 = this.c;
        if (r0 == null) goto L12;
        r0.H(r3);
    L12:
        uc();
    }

    public final void xc(@Nullable com.yy.hiyo.emotion.base.container.page.c r2, boolean r3) {
        this.d.f(r2, r3);
    }
}
