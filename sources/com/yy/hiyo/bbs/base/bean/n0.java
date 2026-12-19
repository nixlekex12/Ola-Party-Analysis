package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final n0 g = null;
    private int a;
    private int b;

    @Nullable
    private String c;
    private boolean d;
    private int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final n0 a() {
            return n0.a();
        }
    }

    static {
        f = new a(null);
        g = new n0();
    }

    public n0() {
    }

    public static final /* synthetic */ n0 a() {
        return g;
    }

    public final int b() {
        return this.e;
    }

    public final boolean c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final void e(int r1) {
        this.e = r1;
    }

    public final void f(boolean r1) {
        this.d = r1;
    }

    public final void g(@Nullable String r1) {
        this.c = r1;
    }

    public final void h(int r1) {
        this.a = r1;
    }

    public final void i(int r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "PostPermissionStatus(post=" + this.a + ", reply=" + this.b + ", policy=" + this.c + ", operation=" + this.d + ", createTag=" + this.e + ')';
    }
}
