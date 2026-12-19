package com.yy.hiyo.relation.findfriend.v2.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c extends f {
    private long f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;
    private boolean j;

    public static final class a extends c {
        public a() {
            super(null);
        }
    }

    public static final class b extends c {
        public b() {
            super(null);
        }
    }

    private c() {
        this.g = "";
        this.h = "";
        this.i = "";
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public final String i() {
        return this.g;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    @NotNull
    public final String k() {
        return this.h;
    }

    public final boolean l() {
        return this.j;
    }

    public final long m() {
        return this.f;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void q(boolean r1) {
        this.j = r1;
    }

    public final void r(long r1) {
        this.f = r1;
    }
}
