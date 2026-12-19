package com.yy.hiyo.wallet.base.revenue.redpacket.room;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    String a();

    @Nullable
    com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b c(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r1);

    void d();

    void destroy();

    void f(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c r1, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b> r2);

    void o(@NonNull ViewGroup r1);

    void pause();
}
