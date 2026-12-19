package com.yy.hiyo.wallet.base.revenue.pay;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.pay.bean.d;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void a(@Nullable Activity r1, @Nullable com.yy.billing.base.b r2, @NonNull d r3, String r4, String r5, boolean r6, boolean r7, int r8, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r9);

    void b(String r1, String r2, @NonNull Activity r3, @NonNull d r4, com.yy.hiyo.wallet.base.pay.callback.c r5);

    void c();

    void d(@NonNull Activity r1, @NonNull d r2, com.yy.hiyo.wallet.base.pay.callback.c r3);

    void destroy();
}
