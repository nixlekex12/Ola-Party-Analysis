package com.duowan.hiyo.dress.innner.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.dressup.ListUserPriceBagRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class DressDataService$reqListUserPriceBag$2 extends Lambda implements kotlin.jvm.functions.n<ListUserPriceBagRes, Long, String, Unit> {
    final /* synthetic */ Function2<Integer, String, Unit> $onFail;

    /* JADX WARN: Multi-variable type inference failed */
    DressDataService$reqListUserPriceBag$2(Function2<? super Integer, ? super String, Unit> r1) {
        this.$onFail = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(ListUserPriceBagRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable ListUserPriceBagRes r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.d("FTDress.DressDataService", "reqListUserPriceBag code: %d, msg: %s", new Object[]{Long.valueOf(r4), r6});
        this.$onFail.invoke(Integer.valueOf((int) r4), r6);
    }
}
