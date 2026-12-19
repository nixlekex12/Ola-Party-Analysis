package com.yy.hiyo.relation.findfriend.v2.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b extends f {
    private long f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    public static final class a extends b {
        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.data.b$b, reason: collision with other inner class name */
    public static final class C2286b extends b {
        public C2286b() {
            super(null);
        }
    }

    private b() {
        this.g = "";
        this.h = "";
        this.i = "";
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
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

    public final long l() {
        return this.f;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void p(long r1) {
        this.f = r1;
    }
}
