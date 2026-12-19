package com.duowan.hiyo.dress.innner.business.coupons.history;

import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class f {

    @NotNull
    private final String a;

    @NotNull
    private final DressCouponState b;

    @Nullable
    private DressCouponHistoryPage c;
    private boolean d;

    public f(@NotNull String r2, @NotNull DressCouponState r3) {
        Intrinsics.checkNotNullParameter(r2, "tabName");
        Intrinsics.checkNotNullParameter(r3, "state");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final DressCouponHistoryPage a() {
        return this.c;
    }

    @NotNull
    public final DressCouponState b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final void e(@Nullable DressCouponHistoryPage r1) {
        this.c = r1;
    }

    public final void f(boolean r1) {
        this.d = r1;
    }
}
