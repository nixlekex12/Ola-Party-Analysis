package com.yy.hiyo.bbs.bussiness.videolist;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    private final long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private long d;

    @Nullable
    private TagBean e;

    @NotNull
    private List<a> f;

    @NotNull
    private List<b> g;

    @NotNull
    private String h;
    private boolean i;

    public static final class a {

        @NotNull
        private String a;

        public a() {
            this.a = "";
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }
    }

    public final class b {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;
        private int d;
        private int e;
        private long f;
        final /* synthetic */ g g;

        public b(g r1) {
            this.g = r1;
            this.a = "";
            this.b = "";
            this.c = "";
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.e;
        }

        public final long c() {
            return this.f;
        }

        @NotNull
        public final String d() {
            return this.b;
        }

        public final int e() {
            return this.d;
        }

        public final void f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.c = r2;
        }

        public final void h(int r1) {
            this.e = r1;
        }

        public final void i(long r1) {
            this.f = r1;
        }

        public final void j(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void k(int r1) {
            this.d = r1;
        }
    }

    public g(long r1) {
        this.a = r1;
        this.b = "";
        this.c = "";
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = "";
        this.i = true;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.i;
    }

    @NotNull
    public final String c() {
        return this.h;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final long e() {
        return this.d;
    }

    @NotNull
    public final List<a> f() {
        return this.f;
    }

    @Nullable
    public final TagBean g() {
        return this.e;
    }

    public final long h() {
        return this.a;
    }

    @NotNull
    public final List<b> i() {
        return this.g;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void k(boolean r1) {
        this.i = r1;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void n(long r1) {
        this.d = r1;
    }

    public final void o(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void p(@Nullable TagBean r1) {
        this.e = r1;
    }

    public final void q(@NotNull List<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }
}
