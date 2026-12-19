package com.yy.game.gamerecom;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.game.gamerecom.domain.SortGameListUseCase;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.api.recommend.ChannelInfo;
import net.ihago.game.api.recommend.GameInfo;
import net.ihago.game.api.recommend.GetRecommendGamesRsp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class RecomGameApi$getRecommendListInner$1 extends Lambda implements Function1<GetRecommendGamesRsp, Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> $callback;
    final /* synthetic */ String $gid;
    final /* synthetic */ RecomGameApi this$0;

    RecomGameApi$getRecommendListInner$1(String r1, com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> r2, RecomGameApi r3) {
        this.$gid = r1;
        this.$callback = r2;
        this.this$0 = r3;
        super(1);
    }

    public static /* synthetic */ void a(List r0, com.yy.appbase.callback.b r1, List r2) {
        invoke$lambda$2(r0, r1, r2);
    }

    private static final void invoke$lambda$2(List r1, com.yy.appbase.callback.b r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "$result");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.addAll(r3);
        if (r2 == null) goto L6;
        r2.O1(r1, new Object[0]);
        return;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetRecommendGamesRsp r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetRecommendGamesRsp r26) {
        Intrinsics.checkNotNullParameter(r26, CrashHianalyticsData.MESSAGE);
        List<GameInfo> r2 = r26.infos;
        List<ChannelInfo> r3 = r26.cinfos;
        m.l("RecomApi", "getRecommendListInner, onResponse: isNew=" + r26.is_new_user + ", ginfoListCount=" + r.t(r2) + ", cinfoListCount=" + r.t(r3), new Object[0]);
        StringBuilder r4 = new StringBuilder();
        r4.append("gid:");
        r4.append(this.$gid);
        r4.append(", recom:");
        if (r.f(r2) == true) goto L5;
    L9:
        final ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        if (r.t(r3) <= 0) goto L20;
        Intrinsics.checkNotNullExpressionValue(r3, "cinfoList");
        RecomGameApi r7 = this.this$0;
        Iterator r8 = r3.iterator();
    L13:
        if (r8.hasNext() == false) goto L20;
        ChannelInfo r9 = (ChannelInfo) r8.next();
        i r10 = RecomGameApi.c(r7);
        if (r10 == null) goto L17;
        com.yy.hiyo.game.base.bean.GameInfo r20 = r10.getGameInfoByGid(r9.gid);
    L18:
        String r11 = r9.cid;
        Intrinsics.checkNotNullExpressionValue(r11, "it.cid");
        Long r12 = r9.owner;
        Intrinsics.checkNotNullExpressionValue(r12, "it.owner");
        long r13 = r12.longValue();
        String r14 = r9.nick_name;
        Intrinsics.checkNotNullExpressionValue(r14, "it.nick_name");
        String r15 = r9.cname;
        Intrinsics.checkNotNullExpressionValue(r15, "it.cname");
        String r16 = r9.curl;
        Intrinsics.checkNotNullExpressionValue(r16, "it.curl");
        Long r17 = r9.player_num;
        Iterator r23 = r8;
        Intrinsics.checkNotNullExpressionValue(r17, "it.player_num");
        long r18 = r17.longValue();
        RecomGameApi r24 = r7;
        int r19 = (int) r9.mode.longValue();
        Boolean r21 = r9.isLive;
        Intrinsics.checkNotNullExpressionValue(r21, "it.isLive");
        boolean r22 = r21.booleanValue();
        Boolean r25 = r26.is_new_user;
        Intrinsics.checkNotNullExpressionValue(r25, "message.is_new_user");
        r5.add(new com.yy.game.gamerecom.bean.b(r11, r13, r14, r15, r16, r18, r19, r20, r22, r25.booleanValue()));
        r8 = r23;
        r7 = r24;
        goto L13
    L17:
        r20 = null;
    L20:
        if (r.t(r5) < 2) goto L22;
        return;
    L22:
        if (r.t(r2) <= 0) goto L47;
        Intrinsics.checkNotNullExpressionValue(r2, "ginfoList");
        RecomGameApi r1 = this.this$0;
        Iterator<T> r27 = r2.iterator();
    L25:
        if (r27.hasNext() == false) goto L33;
        GameInfo r28 = (GameInfo) r27.next();
        i r29 = RecomGameApi.c(r1);
        if (r29 == null) goto L29;
        com.yy.hiyo.game.base.bean.GameInfo r110 = r29.getGameInfoByGid(r28.game_id);
    L30:
        if (r110 != null) goto L31;
        StringBuilder r30 = new StringBuilder();
        r30.append("game not valid: ");
        r30.append(r28.game_id);
        goto L25
    L31:
        r6.add(new com.yy.game.gamerecom.bean.c(r28.game_id, r28.recommend_text, r110, 0, 8, null));
        goto L25
    L29:
        r110 = null;
        goto L30
    L33:
        SortGameListUseCase r31 = new SortGameListUseCase();
        final com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> r32 = this.$callback;
        r31.e(r6, new d(r5, r32));
        return;
    L47:
        return;
    L5:
        if (r.f(r3) == false) goto L9;
        com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> r33 = this.$callback;
        if (r33 == null) goto L44;
        r33.W8(-4, "getRecoGameList gid:" + this.$gid + " empty list", new Object[0]);
        return;
    }
}
