package com.duowan.hiyo.dress.innner.business.mall;

import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.mall.a$a, reason: collision with other inner class name */
    public static final class C0275a {
        public static boolean a(@NotNull a r0) {
            return false;
        }

        public static void b(@NotNull a r0, @NotNull MallBaseItem r1, @NotNull SelectState r2) {
            Intrinsics.checkNotNullParameter(r1, "item");
            Intrinsics.checkNotNullParameter(r2, "select");
        }

        public static void c(@NotNull a r0, @NotNull MallBaseItem r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "item");
        }

        public static void d(@NotNull a r0, @Nullable MallBaseItem r1) {
        }
    }

    @NotNull
    b a();

    void b(@Nullable MallBaseItem r1);

    void c(@NotNull MallBaseItem r1, @NotNull SelectState r2);

    void d(@NotNull MallBaseItem r1, boolean r2);

    boolean e();
}
