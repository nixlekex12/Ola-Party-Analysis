package com.yy.hiyo.matchlist;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.ymicro.api.hmmatch.GetMatchHistoryResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class MatchListService$getMatchHistory$2 extends Lambda implements kotlin.jvm.functions.n<GetMatchHistoryResponse, Long, String, Unit> {
    public static final MatchListService$getMatchHistory$2 INSTANCE = null;

    static {
        INSTANCE = new MatchListService$getMatchHistory$2();
    }

    MatchListService$getMatchHistory$2() {
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(GetMatchHistoryResponse r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable GetMatchHistoryResponse r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("MatchListService", "getMatchHistory onError reason: " + r5 + " code:" + r3, new Object[0]);
    }
}
