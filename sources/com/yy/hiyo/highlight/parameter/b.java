package com.yy.hiyo.highlight.parameter;

import android.graphics.RectF;
import android.view.View;
import android.view.animation.Animation;
import com.yy.hiyo.highlight.shape.HighlightShape;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private int a;

    @Nullable
    private View b;
    private int c;

    @Nullable
    private View d;

    @Nullable
    private HighlightShape e;

    @NotNull
    private RectF f;
    private float g;
    private float h;

    @NotNull
    private c i;

    @NotNull
    private final List<com.yy.hiyo.highlight.parameter.a> j;

    @Nullable
    private Animation k;
    private int l;

    @Nullable
    private Function1<? super View, Unit> m;

    public static final class a {

        @NotNull
        private final b a;

        public a() {
            this.a = new b();
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final a b(@NotNull List<? extends com.yy.hiyo.highlight.parameter.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "constraints");
            this.a.a().clear();
            this.a.a().addAll(r2);
            return this;
        }

        @NotNull
        public final a c(@NotNull HighlightShape r2) {
            Intrinsics.checkNotNullParameter(r2, "highlightShape");
            this.a.o(r2);
            return this;
        }

        @NotNull
        public final a d(float r2) {
            this.a.v(r2);
            return this;
        }

        @NotNull
        public final a e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "highLightView");
            this.a.n(r2);
            return this;
        }

        @NotNull
        public final a f(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "marginOffset");
            this.a.q(r2);
            return this;
        }

        @NotNull
        public final a g(@NotNull Function1<? super View, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.a.r(r2);
            return this;
        }

        @NotNull
        public final a h(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "tipsView");
            this.a.t(r2);
            return this;
        }

        @NotNull
        public final a i(int r2) {
            this.a.u(r2);
            return this;
        }
    }

    public b() {
        this.a = -1;
        this.c = -1;
        this.f = new RectF();
        this.i = new c(0, 0, 0, 0, 15, null);
        this.j = r.r(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.g.a, com.yy.hiyo.highlight.parameter.a.f.a});
        this.l = -1;
    }

    @NotNull
    public final List<com.yy.hiyo.highlight.parameter.a> a() {
        return this.j;
    }

    @Nullable
    public final View b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    @Nullable
    public final HighlightShape d() {
        return this.e;
    }

    public final int e() {
        return this.l;
    }

    public final float f() {
        return this.g;
    }

    @NotNull
    public final c g() {
        return this.i;
    }

    @Nullable
    public final Function1<View, Unit> h() {
        return this.m;
    }

    @NotNull
    public final RectF i() {
        return this.f;
    }

    @Nullable
    public final Animation j() {
        return this.k;
    }

    @Nullable
    public final View k() {
        return this.d;
    }

    public final int l() {
        return this.c;
    }

    public final float m() {
        return this.h;
    }

    public final void n(@Nullable View r1) {
        this.b = r1;
    }

    public final void o(@Nullable HighlightShape r1) {
        this.e = r1;
    }

    public final void p(int r1) {
        this.l = r1;
    }

    public final void q(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void r(@Nullable Function1<? super View, Unit> r1) {
        this.m = r1;
    }

    public final void s(@NotNull RectF r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void t(@Nullable View r1) {
        this.d = r1;
    }

    public final void u(int r1) {
        this.c = r1;
    }

    public final void v(float r1) {
        this.h = r1;
    }
}
