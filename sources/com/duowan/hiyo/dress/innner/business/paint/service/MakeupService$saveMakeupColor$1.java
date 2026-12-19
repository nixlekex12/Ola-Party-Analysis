package com.duowan.hiyo.dress.innner.business.paint.service;

import com.duowan.hiyo.dress.innner.service.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.SetDressupColorRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class MakeupService$saveMakeupColor$1 extends Lambda implements Function1<SetDressupColorRes, Unit> {
    final /* synthetic */ q $callback;
    final /* synthetic */ DressItem $dressItem;

    MakeupService$saveMakeupColor$1(q r1, DressItem r2) {
        this.$callback = r1;
        this.$dressItem = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SetDressupColorRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull SetDressupColorRes r7) {
        Intrinsics.checkNotNullParameter(r7, "it");
        Long r0 = r7.result.errcode;
        if (r0 != null) goto L6;
    L8:
        q r1 = this.$callback;
        Long r2 = r7.result.errcode;
        Intrinsics.checkNotNullExpressionValue(r2, "it.result.errcode");
        long r3 = r2.longValue();
        String r8 = r7.result.errmsg;
        Intrinsics.checkNotNullExpressionValue(r8, "it.result.errmsg");
        r1.b(r3, r8, this.$dressItem);
        return;
    L6:
        if (r0.longValue() != 0) goto L8;
        q r4 = this.$callback;
        Long r9 = r7.result.errcode;
        Intrinsics.checkNotNullExpressionValue(r9, "it.result.errcode");
        r4.a(r9.longValue(), this.$dressItem);
    }
}
