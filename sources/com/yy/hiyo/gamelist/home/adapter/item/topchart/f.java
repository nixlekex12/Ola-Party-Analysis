package com.yy.hiyo.gamelist.home.adapter.item.topchart;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.data.t;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.GameRankItem;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    private final TopChartGameItemData d(HomeEntranceStatic r4) {
        t.a r0 = t.q;
        t r5 = r0.b(r4);
        TopChartGameItemData r1 = new TopChartGameItemData();
        r0.c(r1, r5);
        r1.gameInfo = ((i) ServiceManagerProxy.c().U(i.class)).getGameInfoByGid(r5.f());
        return r1;
    }

    @NotNull
    public final b a(@NotNull GameRankItem r11, @NotNull ShowDate r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "item");
        Intrinsics.checkNotNullParameter(r12, "showDate");
        Integer r1 = r11.changedRank;
        Intrinsics.checkNotNullExpressionValue(r1, "item.changedRank");
        int r2 = r1.intValue();
        Integer r3 = r11.rankStatus;
        Intrinsics.checkNotNullExpressionValue(r3, "item.rankStatus");
        int r4 = r3.intValue();
        HomeEntranceStatic r5 = r11.game;
        Intrinsics.checkNotNullExpressionValue(r5, "item.game");
        TopChartGameItemData r6 = d(r5);
        String r7 = r11.updateDayStr;
        Intrinsics.checkNotNullExpressionValue(r7, "item.updateDayStr");
        Long r14 = r11.Flags;
        Intrinsics.checkNotNullExpressionValue(r14, "item.Flags");
        return new b(r2, r4, r6, r12, r7, r14.longValue(), r13);
    }

    @NotNull
    public final d b(@NotNull GameRankItem r11, @NotNull ShowDate r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "item");
        Intrinsics.checkNotNullParameter(r12, "showDate");
        Integer r1 = r11.changedRank;
        Intrinsics.checkNotNullExpressionValue(r1, "item.changedRank");
        int r2 = r1.intValue();
        Integer r3 = r11.rankStatus;
        Intrinsics.checkNotNullExpressionValue(r3, "item.rankStatus");
        int r4 = r3.intValue();
        HomeEntranceStatic r5 = r11.game;
        Intrinsics.checkNotNullExpressionValue(r5, "item.game");
        TopChartGameItemData r6 = d(r5);
        String r7 = r11.updateDayStr;
        Intrinsics.checkNotNullExpressionValue(r7, "item.updateDayStr");
        Long r14 = r11.Flags;
        Intrinsics.checkNotNullExpressionValue(r14, "item.Flags");
        return new d(r2, r4, r6, r12, r7, r14.longValue(), r13);
    }

    @NotNull
    public final c c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return new c(r2);
    }
}
