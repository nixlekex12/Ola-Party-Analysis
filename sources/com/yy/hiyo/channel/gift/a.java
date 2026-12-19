package com.yy.hiyo.channel.gift;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final Map<Integer, GiftProgressItemInfo> a;

    public a() {
        this.a = new LinkedHashMap();
    }

    @NotNull
    public final GiftProgressItemInfo a(@NotNull GiftItemInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "giftItemInfo");
        if (this.a.containsKey(Integer.valueOf(r4.getPropsId())) == true) goto L5;
        this.a.put(Integer.valueOf(r4.getPropsId()), new GiftProgressItemInfo(r4));
    L5:
        GiftProgressItemInfo r5 = this.a.get(Integer.valueOf(r4.getPropsId()));
        Intrinsics.e(r5);
        return r5;
    }

    public final void b() {
        this.a.clear();
    }
}
