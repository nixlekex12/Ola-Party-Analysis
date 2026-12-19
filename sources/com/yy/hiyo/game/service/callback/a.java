package com.yy.hiyo.game.service.callback;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.game.service.callback.a$a, reason: collision with other inner class name */
    public static final class C1870a {
        public static void a(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "key");
        }

        public static void b(@NotNull a r0) {
        }

        public static void c(@NotNull a r0, boolean r1) {
        }

        public static void d(@NotNull a r0, boolean r1, long r2, int r4, int r5) {
        }

        public static void e(@NotNull a r0) {
        }

        public static void f(@NotNull a r0) {
        }

        public static void g(@NotNull a r0, @NotNull Function1<? super String, Unit> r1) {
            Intrinsics.checkNotNullParameter(r1, "callback");
        }

        @NotNull
        public static String h(@NotNull a r0) {
            return "";
        }

        public static void i(@NotNull a r0, @Nullable Function1<? super Boolean, Unit> r1) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void j(a r0, Function1 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.e6(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryShowFootballUI");
        }
    }

    void I3();

    void P5();

    void X7(boolean r1);

    void Xb();

    void Yb(boolean r1, long r2, int r4, int r5);

    void e6(@Nullable Function1<? super Boolean, Unit> r1);

    @NotNull
    String eb();
}
