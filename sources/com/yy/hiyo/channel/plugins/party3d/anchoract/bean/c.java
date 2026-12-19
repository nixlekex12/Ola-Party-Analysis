package com.yy.hiyo.channel.plugins.party3d.anchoract.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c {
    @NotNull
    public static final a a(@NotNull Reward r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        a r0 = new a();
        Long r1 = r3.amount;
        Intrinsics.checkNotNullExpressionValue(r1, "amount");
        r0.a(r1.longValue());
        Integer r2 = r3.reward_id;
        Intrinsics.checkNotNullExpressionValue(r2, "reward_id");
        r0.b(r2.intValue());
        r0.d(r3.getReward_typeValue());
        Float r4 = r3.reward_price;
        Intrinsics.checkNotNullExpressionValue(r4, "reward_price");
        r0.c(r4.floatValue());
        return r0;
    }

    @NotNull
    public static final List<a> b(@NotNull List<Reward> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(a((Reward) r3.next()));
        goto L4
    L6:
        return r0;
    }
}
