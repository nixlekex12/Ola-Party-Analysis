package com.yy.hiyo.channel.module.recommend.v2.data;

import com.yy.hiyo.channel.module.recommend.base.bean.m0;
import common.Page;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.room.api.rrec.GetPartyMasterRes;
import net.ihago.room.api.rrec.PartyMaster;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class DataFetcher$fetchPartyMasterList$1 extends Lambda implements Function1<GetPartyMasterRes, Unit> {
    final /* synthetic */ com.yy.appbase.common.f<m0<com.yy.appbase.recommend.bean.n>> $callback;

    DataFetcher$fetchPartyMasterList$1(com.yy.appbase.common.f<m0<com.yy.appbase.recommend.bean.n>> r1) {
        this.$callback = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetPartyMasterRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetPartyMasterRes r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        com.yy.appbase.common.f<m0<com.yy.appbase.recommend.bean.n>> r0 = this.$callback;
        DataBeanFactory r1 = DataBeanFactory.a;
        List<PartyMaster> r2 = r5.party_master;
        Page r6 = r5.page;
        Intrinsics.checkNotNullExpressionValue(r6, "it.page");
        r0.onSuccess(r1.o(r2, r6));
    }
}
