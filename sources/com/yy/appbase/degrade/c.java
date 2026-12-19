package com.yy.appbase.degrade;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface c<T> {

    public static final class a {
        public static <T> boolean a(@NotNull c<T> r0) {
            return false;
        }

        @Nullable
        public static <T> List<T> b(@NotNull c<T> r0, @NotNull List<? extends T> r1, float r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "items");
            return null;
        }

        @NotNull
        public static <T> DiscardResult c(@NotNull c<T> r0, T r1, float r2, int r3, int r4) {
            return DiscardResult.NONE;
        }

        public static <T> void d(@NotNull c<T> r0) {
        }

        public static <T> void e(@NotNull c<T> r0) {
        }
    }

    void a();

    void b();

    @NotNull
    DiscardResult c(T r1, float r2, int r3, int r4);

    @Nullable
    List<T> d(@NotNull List<? extends T> r1, float r2, int r3, int r4);

    boolean e();

    boolean f(T r1);

    void g(T r1);
}
