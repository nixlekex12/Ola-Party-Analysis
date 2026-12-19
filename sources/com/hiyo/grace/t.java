package com.hiyo.grace;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class t {

    @Nullable
    private final o1 a;

    @Nullable
    private final com.hiyo.grace.singlerequest.metric.a b;

    @Nullable
    private final u1 c;

    @Metadata
    public static final class a {

        @Nullable
        private o1 a;

        @Nullable
        private com.hiyo.grace.singlerequest.metric.a b;

        @Nullable
        private u1 c;

        public a() {
        }

        public a(@NotNull t r2) {
            Intrinsics.checkNotNullParameter(r2, "config");
            this.a = r2.a();
            this.b = r2.c();
            this.c = r2.b();
        }

        @NotNull
        public final t a() {
            return new t(this.a, this.b, this.c, null);
        }

        @NotNull
        public final a b(@Nullable o1 r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final a c(@Nullable u1 r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a d(@Nullable com.hiyo.grace.singlerequest.metric.a r1) {
            this.b = r1;
            return this;
        }
    }

    private t(o1 r1, com.hiyo.grace.singlerequest.metric.a r2, u1 r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ t(o1 r1, com.hiyo.grace.singlerequest.metric.a r2, u1 r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @Nullable
    public final o1 a() {
        return this.a;
    }

    @Nullable
    public final u1 b() {
        return this.c;
    }

    @Nullable
    public final com.hiyo.grace.singlerequest.metric.a c() {
        return this.b;
    }

    @NotNull
    public final a d() {
        return new a(this);
    }
}
