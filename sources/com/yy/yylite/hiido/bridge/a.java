package com.yy.yylite.hiido.bridge;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final boolean c;
    private final long d;
    private final int e;

    @NotNull
    private final String f;

    @Nullable
    private final com.yy.hiidostatis.api.dns.a g;

    /* JADX INFO: renamed from: com.yy.yylite.hiido.bridge.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2735a {

        @NotNull
        private String a;

        @NotNull
        private String b;
        private boolean c;
        private long d;
        private int e;

        @NotNull
        private String f;

        @Nullable
        private com.yy.hiidostatis.api.dns.a g;

        public C2735a() {
            this.a = "";
            this.b = "";
            this.f = "";
        }

        @NotNull
        public final C2735a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "appId");
            this.a = r2;
            return this;
        }

        @NotNull
        public final C2735a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "appKey");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a c() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @NotNull
        public final C2735a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "channelID");
            this.f = r2;
            return this;
        }

        @NotNull
        public final C2735a e(boolean r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final C2735a f(int r1) {
            this.e = r1;
            return this;
        }
    }

    public a(@NotNull String r2, @NotNull String r3, boolean r4, long r5, int r7, @NotNull String r8, @Nullable com.yy.hiidostatis.api.dns.a r9) {
        Intrinsics.checkNotNullParameter(r2, "appId");
        Intrinsics.checkNotNullParameter(r3, "appKey");
        Intrinsics.checkNotNullParameter(r8, "channelID");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiidostatis.api.dns.a d() {
        return this.g;
    }

    public final int e() {
        return this.e;
    }

    public final long f() {
        return this.d;
    }

    public final boolean g() {
        return this.c;
    }
}
