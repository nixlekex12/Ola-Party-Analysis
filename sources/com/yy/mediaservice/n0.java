package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n0 {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public static final class a {

        @NotNull
        private final n0 a;

        public a() {
            this.a = new n0();
        }

        @NotNull
        public final n0 a() {
            return this.a;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "codeRate");
            n0.a(this.a, r2);
            return this;
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "codecType");
            n0.b(this.a, r2);
            return this;
        }

        @NotNull
        public final a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "streamInfo");
            n0.c(this.a, r2);
            return this;
        }
    }

    public n0() {
        this.a = "hd";
        this.b = "unknown";
        this.c = "";
    }

    public static final /* synthetic */ void a(n0 r0, String r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void b(n0 r0, String r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void c(n0 r0, String r1) {
        r0.c = r1;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.c;
    }
}
