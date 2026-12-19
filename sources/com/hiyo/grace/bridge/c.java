package com.hiyo.grace.bridge;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {

    @NotNull
    public static final a b = null;

    @NotNull
    private final Class<?> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull Object r2) {
            Intrinsics.checkNotNullParameter(r2, "any");
            return new c(r2.getClass());
        }
    }

    static {
        b = new a(null);
    }

    public c(@Nullable Object r2) {
        Intrinsics.f(r2, "null cannot be cast to non-null type java.lang.Class<*>");
        this.a = (Class) r2;
    }

    @NotNull
    public final Class<?> a() {
        return this.a;
    }
}
