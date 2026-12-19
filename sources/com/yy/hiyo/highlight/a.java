package com.yy.hiyo.highlight;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C1941a b = null;

    @NotNull
    private final HighlightProImpl a;

    /* JADX INFO: renamed from: com.yy.hiyo.highlight.a$a, reason: collision with other inner class name */
    public static final class C1941a {
        private C1941a() {
        }

        public /* synthetic */ C1941a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ a c(C1941a r0, Activity r1, boolean r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            return r0.a(r1, r2);
        }

        public static /* synthetic */ a d(C1941a r0, FrameLayout r1, boolean r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            return r0.b(r1, r2);
        }

        @NotNull
        public final a a(@NotNull Activity r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "activity");
            return new a(r3, r4, null);
        }

        @NotNull
        public final a b(@NotNull FrameLayout r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "container");
            return new a(r3, r4, null);
        }
    }

    static {
        b = new C1941a(null);
    }

    private a(Activity r2, boolean r3) {
        this.a = new HighlightProImpl(r2, r3);
    }

    public /* synthetic */ a(Activity r1, boolean r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private a(ViewGroup r2, boolean r3) {
        this.a = new HighlightProImpl(r2, r3);
    }

    public /* synthetic */ a(ViewGroup r1, boolean r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public void a() {
        HighlightProImpl.j(this.a, false, 1, null);
    }

    @NotNull
    public final a b(boolean r2) {
        this.a.l(r2);
        return this;
    }

    @NotNull
    public final a c(int r2) {
        this.a.m(r2);
        return this;
    }

    @NotNull
    public final a d(@NotNull Function0<com.yy.hiyo.highlight.parameter.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.a.n(r2);
        return this;
    }

    @NotNull
    public final a e(@NotNull List<com.yy.hiyo.highlight.parameter.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "highlightParameters");
        this.a.o(r2);
        return this;
    }

    @NotNull
    public final a f(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "dismissCallback");
        this.a.p(r2);
        return this;
    }

    @NotNull
    public final a g(@NotNull Function1<? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "showCallback");
        this.a.q(r2);
        return this;
    }

    public void h() {
        this.a.r();
    }
}
