package com.yy.hiyo.bbs.home.second;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    @NotNull
    public static final a g = null;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.home.bean.b>> a;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.home.bean.b>> b;

    @NotNull
    private final androidx.lifecycle.t<Boolean> c;

    @NotNull
    private final androidx.lifecycle.t<Boolean> d;

    @NotNull
    private final List<String> e;
    private int f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.home.model.b.InterfaceC1172b {
        final /* synthetic */ boolean a;
        final /* synthetic */ m b;

        b(boolean r1, m r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.home.model.b.InterfaceC1172b
        public void a(@NotNull List<com.yy.hiyo.bbs.home.bean.b> r2, @NotNull List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, "followNoticeList");
            Intrinsics.checkNotNullParameter(r3, "ids");
            if (this.a == false) goto L5;
            androidx.lifecycle.t<List<com.yy.hiyo.bbs.home.bean.b>> r4 = this.b.h();
        L6:
            r4.q(r2);
            m r5 = this.b;
            m.b(r5, m.a(r5) + 20);
            return;
        L5:
            r4 = this.b.d();
            goto L6
        }

        @Override // com.yy.hiyo.bbs.home.model.b.InterfaceC1172b
        public void b(long r3, @Nullable String r5) {
            com.yy.base.logger.m.l("FollowingPageModel", "onFail reason=" + r5 + ", code=" + r3, new Object[0]);
            this.b.e().q(Boolean.valueOf(this.a));
        }
    }

    static {
        g = new a(null);
    }

    public m() {
        this.a = new androidx.lifecycle.t();
        this.b = new androidx.lifecycle.t();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.e = new ArrayList();
    }

    public static final /* synthetic */ int a(m r0) {
        return r0.f;
    }

    public static final /* synthetic */ void b(m r0, int r1) {
        r0.f = r1;
    }

    private final void c(List<String> r3, boolean r4) {
        com.yy.hiyo.bbs.home.model.b.a.b(r3, new b(r4, this));
    }

    private final List<String> g() {
        int r0 = this.f + 20;
        if (r0 <= this.e.size()) goto L6;
        r0 = this.e.size();
    L6:
        return this.e.subList(this.f, r0);
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.home.bean.b>> d() {
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> e() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> f() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.home.bean.b>> h() {
        return this.b;
    }

    public final void i() {
        if (this.f >= this.e.size()) goto L5;
        c(g(), true);
        return;
    L5:
        this.d.q(Boolean.FALSE);
    }

    public final void j(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "ids");
        if (r2.isEmpty() == false) goto L6;
        this.c.q(Boolean.FALSE);
        return;
    L6:
        this.e.clear();
        this.e.addAll(r2);
        this.f = 0;
        c(g(), false);
    }
}
