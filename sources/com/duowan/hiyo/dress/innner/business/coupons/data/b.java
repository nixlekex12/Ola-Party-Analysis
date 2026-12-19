package com.duowan.hiyo.dress.innner.business.coupons.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static final class a {
        public static void a(@NotNull b r0, @NotNull DressCouponItem r1) {
            Intrinsics.checkNotNullParameter(r1, "item");
        }

        public static void b(@NotNull b r0, @NotNull DressCouponItem r1) {
            Intrinsics.checkNotNullParameter(r1, "item");
        }
    }

    void D(@NotNull DressCouponItem r1);

    void S2(@NotNull DressCouponItem r1);

    void Z1(@NotNull DressCouponItem r1);
}
