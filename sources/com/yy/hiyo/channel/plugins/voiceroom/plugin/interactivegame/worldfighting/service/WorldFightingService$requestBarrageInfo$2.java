package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.ymicro.api.interactivegamematch.GetBarrageConfRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class WorldFightingService$requestBarrageInfo$2 extends Lambda implements n<GetBarrageConfRes, Long, String, Unit> {
    public static final WorldFightingService$requestBarrageInfo$2 INSTANCE = null;

    static {
        INSTANCE = new WorldFightingService$requestBarrageInfo$2();
    }

    WorldFightingService$requestBarrageInfo$2() {
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(GetBarrageConfRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable GetBarrageConfRes r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        m.d("WorldFightingService", "GetBarrageConfReq onError code: " + r3 + " , msg: " + r5, new Object[0]);
    }
}
