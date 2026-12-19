package com.opensource.svgaplayer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private final boolean a;
    private final boolean b;

    @Nullable
    private final a0 c;

    @Nullable
    private final com.opensource.svgaplayer.a d;

    @Nullable
    private final c e;

    public static final class a {
        private boolean a;
        private boolean b;

        @Nullable
        private a0 c;

        @Nullable
        private com.opensource.svgaplayer.a d;

        @Nullable
        private c e;

        public a() {
        }

        @NotNull
        public final g a() {
            return new g(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final a b(boolean r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final a c(@NotNull com.opensource.svgaplayer.a r2) {
            Intrinsics.checkNotNullParameter(r2, "downSamplerConfig");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a d(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "memoryCacheConfig");
            this.e = r2;
            return this;
        }

        @NotNull
        public final a e(@NotNull a0 r2) {
            Intrinsics.checkNotNullParameter(r2, "skipFrameConfig");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a f(boolean r1) {
            this.b = r1;
            return this;
        }
    }

    public g(boolean r1, boolean r2, @Nullable a0 r3, @Nullable com.opensource.svgaplayer.a r4, @Nullable c r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    @Nullable
    public final com.opensource.svgaplayer.a a() {
        return this.d;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    @Nullable
    public final c d() {
        return this.e;
    }

    @Nullable
    public final a0 e() {
        return this.c;
    }
}
