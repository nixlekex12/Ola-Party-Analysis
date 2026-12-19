package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.ymicro.api.interactivegamematch.BarrageInfo;
import net.ihago.ymicro.api.interactivegamematch.GetBarrageConfRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class WorldFightingService$requestBarrageInfo$1 extends Lambda implements Function1<GetBarrageConfRes, Unit> {
    final /* synthetic */ WorldFightingService this$0;

    WorldFightingService$requestBarrageInfo$1(WorldFightingService r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetBarrageConfRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetBarrageConfRes r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        m.l("WorldFightingService", "GetBarrageConfReq onSuccess.", new Object[0]);
        this.this$0.f().getRedTeamBarrages().clear();
        this.this$0.f().getBlueTeamBarrages().clear();
        List<BarrageInfo> r5 = r4.infos;
        if (r5 != null) goto L5;
        r5 = r.m();
    L5:
        Iterator<BarrageInfo> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L13;
        BarrageInfo r0 = r6.next();
        if (Intrinsics.c(r0.team, "red") == false) goto L11;
        Map<String, String> r1 = this.this$0.f().getRedTeamBarrages();
    L12:
        Map<String, String> r2 = r0.multi_barrage;
        Intrinsics.checkNotNullExpressionValue(r2, "barrage.multi_barrage");
        r1.putAll(r2);
        goto L7
    L11:
        r1 = this.this$0.f().getBlueTeamBarrages();
        goto L12
    }
}
