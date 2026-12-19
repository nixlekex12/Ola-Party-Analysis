package com.yy.hiyo.wallet.base.revenue.internal;

import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c<T> {

    public static final class a {
        public static <T> void a(@NotNull c<T> r0, @NotNull Object r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }
    }

    void Y0(@Nullable com.yy.hiyo.wallet.base.pay.callback.b r1);

    @NotNull
    String a();

    void b(@NotNull com.yy.hiyo.wallet.base.pay.bean.c r1);

    @NotNull
    com.yy.hiyo.wallet.base.revenue.pay.b c(@NotNull PayPlatform r1, @NotNull Function1<? super com.yy.hiyo.wallet.base.revenue.pay.b, Unit> r2);

    @NotNull
    d d(int r1);

    void e(@NotNull Object r1);

    void f();

    void f1(@NotNull String r1, @Nullable Function2<? super Integer, ? super String, Unit> r2);

    void g(int r1, int r2, @NotNull String r3, @Nullable Map<String, ? extends Object> r4, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r5);

    void r1(@NotNull String r1);
}
