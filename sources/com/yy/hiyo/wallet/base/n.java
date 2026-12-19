package com.yy.hiyo.wallet.base;

import android.app.Activity;
import android.content.Intent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface n {

    public static final class a {
        public static void a(@NotNull n r0, int r1, int r2, @Nullable Intent r3) {
        }
    }

    void a(@NotNull com.yy.socialplatformbase.platform.google.billing.a r1, @NotNull Activity r2);

    void b(@NotNull ProductType r1, @NotNull List<String> r2, @NotNull com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> r3);

    @NotNull
    String c();

    void d(@NotNull ProductType r1, @NotNull com.yy.billing.base.a r2, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> r3);

    void e(@NotNull Activity r1, @NotNull String r2, @NotNull ProductType r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, @NotNull o<com.yy.billing.base.b> r7);

    void f(@Nullable String r1);

    void g(@NotNull ProductType r1, @NotNull com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> r2);

    void onActivityResult(int r1, int r2, @Nullable Intent r3);
}
