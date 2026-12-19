package com.yy.hiyo.wallet.prop.common.pannel.bean;

import com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemViewType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends c {

    @NotNull
    private final String i;

    @NotNull
    private final String j;
    private final long k;

    public final long A() {
        return this.k;
    }

    @NotNull
    public final String B() {
        return this.j;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.bean.c
    @NotNull
    public GiftItemViewType v() {
        return GiftItemViewType.BANNER_ITEM;
    }

    @NotNull
    public final String z() {
        return this.i;
    }
}
