package com.duowan.hiyo.dress.innner.service;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.dressup.BagItem;
import net.ihago.money.api.dressup.ListUserPriceBagRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressDataService$reqListUserPriceBag$1 extends Lambda implements Function1<ListUserPriceBagRes, Unit> {
    final /* synthetic */ Function1<List<BagItem>, Unit> $onSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    DressDataService$reqListUserPriceBag$1(Function1<? super List<BagItem>, Unit> r1) {
        this.$onSuccess = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListUserPriceBagRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ListUserPriceBagRes r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        Function1<List<BagItem>, Unit> r0 = this.$onSuccess;
        List<BagItem> r4 = r3.list;
        Intrinsics.checkNotNullExpressionValue(r4, "it.list");
        r0.invoke(r4);
    }
}
