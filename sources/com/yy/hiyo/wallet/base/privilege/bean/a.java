package com.yy.hiyo.wallet.base.privilege.bean;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.yy.hiyo.wallet.base.revenue.privilege.a {

    @Nullable
    private final String b;

    @Nullable
    private final String c;

    public a(int r1, @Nullable String r2, @Nullable String r3) {
        super(r1);
        this.b = r2;
        this.c = r3;
    }

    @Nullable
    public final String b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.b;
    }
}
