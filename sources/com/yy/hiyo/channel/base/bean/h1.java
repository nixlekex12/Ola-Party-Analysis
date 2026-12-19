package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {

    @NotNull
    public static final a b = null;

    @NotNull
    private String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final h1 a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "token");
            h1 r0 = new h1();
            r0.b(r2);
            return r0;
        }
    }

    static {
        b = new a(null);
    }

    public h1() {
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
