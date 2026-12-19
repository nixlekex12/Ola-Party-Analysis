package com.yy.hiyo.channel.component.wish.data;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final WishItemInfo a;

    @Nullable
    private final a b;
    private final int c;

    @Nullable
    private final GiftItemInfo d;
    private final long e;

    public b(@NotNull WishItemInfo r2, @Nullable a r3, int r4, @Nullable GiftItemInfo r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "giftWishItem");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public final long a() {
        return this.e;
    }

    @Nullable
    public final GiftItemInfo b() {
        return this.d;
    }

    @NotNull
    public final WishItemInfo c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    @Nullable
    public final a e() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "{giftWishItem " + this.a + ", thanksData " + this.b + " step " + this.c + '}';
    }
}
