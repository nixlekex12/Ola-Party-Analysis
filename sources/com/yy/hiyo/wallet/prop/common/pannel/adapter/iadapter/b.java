package com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void f();

    @NotNull
    List<com.yy.hiyo.wallet.base.revenue.gift.param.b> getData();

    int getItemCount();

    @NotNull
    RecyclerView.Adapter<? extends RecyclerView.a0> j();

    void k(int r1);

    void m(int r1);

    void n(@Nullable c r1);

    void p(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1);
}
