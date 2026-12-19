package com.yy.hiyo.gamelist.home.adapter.item.topchart;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.FlagType;
import net.ihago.rec.srv.home.GameRank;
import net.ihago.rec.srv.home.GameRankItem;
import net.ihago.rec.srv.home.GetRanksGamesReq;
import net.ihago.rec.srv.home.GetRanksGamesRes;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    public static final h a = null;

    @NotNull
    private static final List<g> b = null;
    private static final int c = 0;

    public interface a {
        void a(@NotNull List<g> r1);
    }

    public static final class b extends k<GetRanksGamesRes> {
        final /* synthetic */ a g;

        b(a r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRanksGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("TopChartsGameRequest", "onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            this.g.a(h.a());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRanksGamesRes) r1, r2, r4);
        }

        public void x(@NotNull GetRanksGamesRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            m.l("TopChartsGameRequest", "onResponse code: %d, msg: %s, gameRanks.size: %d", new Object[]{Long.valueOf(r5), r7, Integer.valueOf(r4.gameRanks.size())});
            if (q(r5) == false) goto L5;
            h r6 = h.a;
            List<GameRank> r8 = r4.gameRanks;
            Intrinsics.checkNotNullExpressionValue(r8, "message.gameRanks");
            h.b(r6, r8);
        L5:
            this.g.a(h.a());
        }
    }

    static {
        a = new h();
        b = new ArrayList();
        c = 2;
    }

    private h() {
    }

    public static final /* synthetic */ List a() {
        return b;
    }

    public static final /* synthetic */ void b(h r0, List r1) {
        r0.e(r1);
    }

    private final List<com.yy.hiyo.gamelist.home.adapter.item.topchart.a> d(List<GameRankItem> r16, int r17) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r16.iterator();
        String r3 = "";
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r1.hasNext() == false) goto L41;
        Object r6 = r1.next();
        int r7 = r4 + 1;
        if (r4 >= 0) goto L8;
        r.v();
    L8:
        GameRankItem r8 = (GameRankItem) r6;
        ShowDate r9 = ShowDate.VISIBLE;
        long r10 = 1 << FlagType.FlagTypeGray.getValue();
        Long r11 = r8.Flags;
        Intrinsics.checkNotNullExpressionValue(r11, "item.Flags");
        boolean r13 = true;
        if ((r10 & r11.longValue()) <= 0) goto L11;
        boolean r12 = true;
    L13:
        if (r4 != 0) goto L18;
        r3 = r8.updateDayStr;
        Intrinsics.checkNotNullExpressionValue(r3, "item.updateDayStr");
        if (r12 == true) goto L17;
        r5 = true;
    L17:
        boolean r14 = !r12;
    L20:
        if (r3.equals(r8.updateDayStr) == false) goto L24;
        if (r12 == true) goto L24;
        if (r5 == false) goto L24;
    L25:
        if (r4 <= 0) goto L31;
        if (r8.updateDayStr.equals(r16.get(r4 - 1).updateDayStr) == false) goto L31;
        ShowDate r15 = ShowDate.GONE;
    L32:
        if (r13 == false) goto L34;
        r0.add(f.a.a(r8, r15, r4));
    L40:
        r4 = r7;
        goto L4
    L34:
        if (r15 != r9) goto L39;
        if (r17 != c) goto L39;
        f r18 = f.a;
        String r19 = r8.updateDayStr;
        Intrinsics.checkNotNullExpressionValue(r19, "item.updateDayStr");
        r0.add(r18.c(r19));
    L39:
        r0.add(f.a.b(r8, r15, r4));
    L31:
        r15 = r9;
    L24:
        r13 = r14;
        goto L25
    L18:
        r14 = false;
        goto L20
    L11:
        r12 = false;
        goto L13
    L41:
        return r0;
    }

    private final void e(List<GameRank> r20) {
        b.clear();
        Iterator<T> r0 = r20.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L38;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        GameRank r5 = (GameRank) r3;
        long r6 = -1;
        Integer r7 = r5.rankType;
        int r8 = RankType.RankType_Latest.getValue();
        boolean r11 = true;
        if (r7 != null) goto L12;
    L20:
        int r9 = RankType.RankType_Trending.getValue();
        if (r7 != null) goto L24;
    L31:
        r11 = false;
    L32:
        String r14 = r5.rankName;
        Intrinsics.checkNotNullExpressionValue(r14, "item.rankName");
        Integer r10 = r5.rankType;
        Intrinsics.checkNotNullExpressionValue(r10, "item.rankType");
        int r15 = r10.intValue();
        Long r12 = r5.gRankTs;
        Intrinsics.checkNotNullExpressionValue(r12, "item.gRankTs");
        long r16 = r12.longValue();
        h r13 = a;
        List<GameRankItem> r17 = r5.gameRankItems;
        Intrinsics.checkNotNullExpressionValue(r17, "item.gameRankItems");
        Integer r1 = r5.rankType;
        Intrinsics.checkNotNullExpressionValue(r1, "item.rankType");
        g r18 = new g(r14, r15, r16, r13.d(r17, r1.intValue()));
        r18.h(r11);
        if (r6 < 0) goto L37;
        Long r19 = r5.gRankTs;
        Intrinsics.checkNotNullExpressionValue(r19, "item.gRankTs");
        if (r6 >= r19.longValue()) goto L37;
        r18.g(r5.rankTips);
    L37:
        b.add(r18);
        r2 = r4;
        goto L4
    L24:
        if (r7.intValue() != r9) goto L31;
        String r21 = "home_game_rank_trending_ts";
        long r22 = d1.n("home_game_rank_trending_ts", 0);
        if (r2 == 0) goto L15;
        Long r23 = r5.gRankTs;
        Intrinsics.checkNotNullExpressionValue(r23, "item.gRankTs");
        if (r22 < r23.longValue()) goto L18;
    L19:
        r6 = r22;
    L18:
        r6 = r22;
    L15:
        Long r24 = r5.gRankTs;
        Intrinsics.checkNotNullExpressionValue(r24, "item.gRankTs");
        d1.x(r21, r24.longValue());
        goto L19
    L12:
        if (r7.intValue() != r8) goto L20;
        r21 = "home_game_rank_latest_ts";
        r22 = d1.n("home_game_rank_latest_ts", 0);
        if (r2 == 0) goto L15;
        Long r25 = r5.gRankTs;
        Intrinsics.checkNotNullExpressionValue(r25, "item.gRankTs");
        if (r22 >= r25.longValue()) goto L19;
    }

    public final void c(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        m.l("TopChartsGameRequest", "getTopChartGames", new Object[0]);
        List<g> r0 = b;
        if (com.yy.base.utils.r.f(r0) == true) goto L5;
        r4.a(r0);
    L5:
        GetRanksGamesReq r1 = new GetRanksGamesReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r1, new b(r4));
    }
}
