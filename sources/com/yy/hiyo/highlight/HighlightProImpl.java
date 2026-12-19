package com.yy.hiyo.highlight;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.yy.hiyo.highlight.view.ConstraintMaskContainer;
import com.yy.hiyo.highlight.view.MaskContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HighlightProImpl {

    @NotNull
    public static final a l = null;

    @NotNull
    private static final com.yy.hiyo.highlight.shape.c m = null;
    private boolean a;

    @Nullable
    private View b;
    private int c;

    @NotNull
    private final List<List<com.yy.hiyo.highlight.parameter.b>> d;
    private boolean e;

    @NotNull
    private final ViewGroup f;

    @NotNull
    private final com.yy.hiyo.highlight.view.b g;
    private boolean h;

    @Nullable
    private Function1<? super Integer, Unit> i;

    @Nullable
    private Function1<? super Boolean, Unit> j;

    @Nullable
    private Function1<? super View, Unit> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ ViewTreeObserver b;
        final /* synthetic */ HighlightProImpl c;

        public b(View r1, ViewTreeObserver r2, HighlightProImpl r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (HighlightProImpl.b(this.c) == true) goto L6;
            HighlightProImpl.d(this.c, false);
            this.c.r();
        L6:
            if (this.b.isAlive() == false) goto L8;
            ViewTreeObserver r0 = this.b;
        L9:
            r0.removeOnPreDrawListener(this);
            return true;
        L8:
            r0 = this.a.getViewTreeObserver();
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ ViewTreeObserver b;
        final /* synthetic */ HighlightProImpl c;

        public c(View r1, ViewTreeObserver r2, HighlightProImpl r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (HighlightProImpl.b(this.c) == true) goto L6;
            HighlightProImpl.d(this.c, false);
            this.c.r();
        L6:
            if (this.b.isAlive() == false) goto L8;
            ViewTreeObserver r0 = this.b;
        L9:
            r0.removeOnPreDrawListener(this);
            return true;
        L8:
            r0 = this.a.getViewTreeObserver();
            goto L9
        }
    }

    static {
        l = new a(null);
        m = new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(2.0f), com.yy.hiyo.highlight.util.a.b(2.0f), com.yy.hiyo.highlight.util.a.b(2.0f));
    }

    public HighlightProImpl(@NotNull Activity r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        this.d = new ArrayList();
        View r0 = r3.getWindow().getDecorView();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f = (ViewGroup) r0;
        this.g = h(r3, r4);
    }

    public HighlightProImpl(@NotNull ViewGroup r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.d = new ArrayList();
        this.f = r2;
        Context r4 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "view.context");
        this.g = h(r4, r3);
    }

    public static /* synthetic */ void a(HighlightProImpl r0, View r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ boolean b(HighlightProImpl r0) {
        return r0.e;
    }

    public static final /* synthetic */ com.yy.hiyo.highlight.view.b c(HighlightProImpl r0) {
        return r0.g;
    }

    public static final /* synthetic */ void d(HighlightProImpl r0, boolean r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void e(HighlightProImpl r0, boolean r1) {
        r0.t(r1);
    }

    private final void f(com.yy.hiyo.highlight.parameter.b r5) {
        if (r5.b() != null) goto L6;
        r5.n(this.f.findViewById(r5.c()));
    L6:
        if (r5.k() != null) goto L11;
        if (g(r5) == false) goto L11;
        r5.t(LayoutInflater.from(this.g.H0().getContext()).inflate(r5.l(), this.g.H0(), false));
    L11:
        if (r5.d() != null) goto L13;
        r5.o(m);
    L13:
        com.yy.hiyo.highlight.util.a.a(r5, this.f);
    }

    private final boolean g(com.yy.hiyo.highlight.parameter.b r2) {
        if (r2.l() == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.yy.hiyo.highlight.view.b h(Context r3, boolean r4) {
        int r0 = 2;
        AttributeSet r1 = null;
        Object[] r2 = 0;
        Object[] r5 = 0;
        Object[] r6 = 0;
        if (r4 == false) goto L7;
        return new ConstraintMaskContainer(r3, r1, r0, r6 == true ? 1 : 0);
    L7:
        return new MaskContainer(r3, r5 == true ? 1 : 0, r0, r2 == true ? 1 : 0);
    }

    public static /* synthetic */ void j(HighlightProImpl r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.i(r1);
    }

    private final boolean k() {
        return !this.d.isEmpty();
    }

    private static final void s(HighlightProImpl r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function1<? super View, Unit> r0 = r2.k;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.invoke(r3);
    L6:
        if (r2.g.getAutoNext() == false) goto L9;
        u(r2, false, 1, null);
        return;
    }

    private final void t(boolean r4) {
        if (this.h == false) goto L6;
        return;
    L6:
        if (k() == true) goto L8;
        i(r4);
        return;
    L8:
        Iterator<T> r5 = this.d.get(0).iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        f((com.yy.hiyo.highlight.parameter.b) r5.next());
        goto L10
    L12:
        Function1<? super Integer, Unit> r6 = this.i;
        if (r6 == null) goto L15;
        r6.invoke(Integer.valueOf(this.c));
    L15:
        this.c++;
        this.g.setRootWidth((this.f.getWidth() - this.f.getPaddingLeft()) - this.f.getPaddingRight());
        this.g.setRootHeight((this.f.getHeight() - this.f.getPaddingTop()) - this.f.getPaddingBottom());
        this.g.setHighLightParameters(this.d.get(0));
        this.d.remove(0);
    }

    static /* synthetic */ void u(HighlightProImpl r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.t(r1);
    }

    public final void i(boolean r3) {
        if (this.h == false) goto L5;
        return;
    L5:
        this.h = true;
        com.yy.hiyo.highlight.c.a.a();
        this.g.H0().setFocusable(false);
        this.g.H0().clearFocus();
        this.f.removeView(this.g.H0());
        this.g.H0().removeAllViews();
        Function1<? super Boolean, Unit> r0 = this.j;
        if (r0 == null) goto L9;
        r0.invoke(Boolean.valueOf(r3));
        return;
    }

    public final void l(boolean r2) {
        this.g.setInterceptBackPressed(r2);
    }

    public final void m(int r2) {
        this.g.H0().setBackgroundColor(r2);
    }

    public final void n(@NotNull Function0<com.yy.hiyo.highlight.parameter.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        if (this.h == false) goto L5;
        return;
    L5:
        this.d.add(r.e(r2.invoke()));
    }

    public final void o(@NotNull List<com.yy.hiyo.highlight.parameter.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "highlightParameters");
        if (this.h == false) goto L5;
        return;
    L5:
        this.d.add(r2);
    }

    public final void p(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "dismissCallback");
        this.j = r2;
    }

    public final void q(@NotNull Function1<? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "showCallback");
        this.i = r2;
    }

    public final void r() {
        if (this.h == false) goto L6;
        return;
    L6:
        if (com.yy.hiyo.highlight.c.a.b() == false) goto L8;
        return;
    L8:
        this.g.H0().setOnClickListener(new com.yy.hiyo.highlight.b(this));
        this.g.setOnHighlightClickCallback(new HighlightProImpl$show$2(this));
        if (this.a == true) goto L13;
        if (com.yy.hiyo.highlight.util.a.e(this.f) == false) goto L13;
    L22:
        if (this.g.H0().getParent() != null) goto L35;
        this.f.addView(this.g.H0(), new ViewGroup.LayoutParams(-1, -1));
        if (this.g.getInterceptBackPressed() == false) goto L26;
        ViewGroup r0 = this.g.H0();
        r0.setFocusable(true);
        r0.setFocusableInTouchMode(true);
        r0.requestFocus();
        this.g.setOnBackPressedCallback(new HighlightProImpl$show$4(this));
    L26:
        u(this, false, 1, null);
        return;
    L35:
        return;
    L13:
        if (this.a == false) goto L28;
        View r1 = this.b;
        if (r1 != null) goto L17;
    L19:
        boolean r2 = false;
    L20:
        if (r2 == true) goto L28;
    L17:
        if (r1.getWidth() != 0) goto L19;
        r2 = true;
    L28:
        if (this.a == false) goto L32;
        View r3 = this.b;
        if (r3 == null) goto L37;
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener r5 = new b(r3, r4, this);
    L33:
        r4.addOnPreDrawListener(r5);
        return;
    L37:
        return;
    L32:
        ViewGroup r6 = this.f;
        r4 = r6.getViewTreeObserver();
        r5 = new c(r6, r4, this);
        goto L33
    }
}
