package com.yy.hiyo.channel.module.recommend.v2.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.module.recommend.base.bean.m0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.room.api.rrec.GetPartyMasterRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class DataFetcher$fetchPartyMasterList$2 extends Lambda implements kotlin.jvm.functions.n<GetPartyMasterRes, Long, String, Unit> {
    final /* synthetic */ com.yy.appbase.common.f<m0<com.yy.appbase.recommend.bean.n>> $callback;

    DataFetcher$fetchPartyMasterList$2(com.yy.appbase.common.f<m0<com.yy.appbase.recommend.bean.n>> r1) {
        this.$callback = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(GetPartyMasterRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable GetPartyMasterRes r1, long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        this.$callback.a(r2, r4);
    }
}
