package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends n {
    private final long j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    @NotNull
    private final List<a> m;
    private int n;

    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;
        private long c;

        @NotNull
        private String d;

        @Nullable
        private d0 e;

        public a() {
            this.a = "";
            this.b = "";
            this.d = "";
        }

        @Nullable
        public final d0 a() {
            return this.e;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.d;
        }

        @NotNull
        public final String d() {
            return this.b;
        }

        public final long e() {
            return this.c;
        }

        public final void f(@Nullable d0 r1) {
            this.e = r1;
        }

        public final void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.d = r2;
        }

        public final void i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void j(long r1) {
            this.c = r1;
        }
    }

    public d0(long r1) {
        this.j = r1;
        this.k = "";
        this.l = "";
        this.m = new ArrayList();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.l;
    }

    @NotNull
    public final String r() {
        return this.k;
    }

    @NotNull
    public final List<a> s() {
        return this.m;
    }

    public final int t() {
        return this.n;
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void w(int r1) {
        this.n = r1;
    }
}
