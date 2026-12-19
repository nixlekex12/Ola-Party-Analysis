package com.yy.hiyo.cactivity.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final c d = null;
    private boolean a;

    @NotNull
    private final e b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a() {
            return d.a();
        }
    }

    static {
        c = new a(null);
        d = new c();
    }

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.b = new e();
    }

    public static final /* synthetic */ c a() {
        return d;
    }

    @NotNull
    public final e b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final void d(boolean r1) {
        this.a = r1;
    }
}
