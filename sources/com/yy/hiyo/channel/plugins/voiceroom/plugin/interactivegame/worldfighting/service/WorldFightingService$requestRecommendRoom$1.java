package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.h;
import net.ihago.ymicro.api.interactivegamematch.GetRecomRoomRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class WorldFightingService$requestRecommendRoom$1 extends Lambda implements Function1<GetRecomRoomRes, Unit> {
    final /* synthetic */ WorldFightingService this$0;

    WorldFightingService$requestRecommendRoom$1(WorldFightingService r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetRecomRoomRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetRecomRoomRes r9) {
        Intrinsics.checkNotNullParameter(r9, "it");
        String r0 = r9.cid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        m.d("WorldFightingService", "GetRecomRoomReq cid is invalid.", new Object[0]);
        return;
    L11:
        WorldFightingService r2 = this.this$0;
        String r3 = r9.cid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.cid");
        Long r4 = r9.user.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.user.uid");
        long r5 = r4.longValue();
        String r6 = r9.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "it.user.avatar");
        String r7 = r9.user.nick;
        Intrinsics.checkNotNullExpressionValue(r7, "it.user.nick");
        WorldFightingService.c(r2, r3, r5, r6, r7);
        return;
    L5:
        if (h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }
}
