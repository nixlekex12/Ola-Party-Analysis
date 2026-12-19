package com.yy.hiyo.wallet.base.revenue.prop;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftMulBroadcastMessage;

/* JADX INFO: loaded from: classes9.dex */
public interface b<T> {
    void a(GiftBroadcastMessage r1);

    @MainThread
    void d(@NonNull T r1);

    void i(GiftMulBroadcastMessage r1);
}
