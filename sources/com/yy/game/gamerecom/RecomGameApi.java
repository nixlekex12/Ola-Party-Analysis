package com.yy.game.gamerecom;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.game.gamerecom.domain.SortGameListUseCase;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.random.Random;
import net.ihago.game.api.recommend.GetGameConfReq;
import net.ihago.game.api.recommend.GetRecommendGamesReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class RecomGameApi {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public RecomGameApi() {
        this.a = k.b(RecomGameApi$gameInfoService$2.INSTANCE);
    }

    public static /* synthetic */ void a(RecomGameApi r0, String r1, long r2, com.yy.appbase.callback.b r4, List r5) {
        h(r0, r1, r2, r4, r5);
    }

    public static /* synthetic */ void b(Function1 r0, List r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ i c(RecomGameApi r0) {
        return r0.f();
    }

    private static final void e(Function1 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$cb");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.invoke(r2);
    }

    private final i f() {
        return (i) this.a.getValue();
    }

    private static final void h(RecomGameApi r6, String r7, long r8, com.yy.appbase.callback.b r10, List r11) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$gid");
        Intrinsics.checkNotNullExpressionValue(r11, "it");
        r6.j(r7, r8, r11, r10);
    }

    private final void j(final String r4, long r5, List<String> r7, final com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> r8) {
        m.l("RecomApi", "getRecommendListInner, gid=" + r4 + ", channelLimitCount=" + r5 + ", historyList=" + r.t(r7), new Object[0]);
        GetRecommendGamesReq r6 = new GetRecommendGamesReq.Builder().game_id(r4).limit(Long.valueOf(r5)).filter_cids(e.a.e()).history_cids(r7).build();
        p0.a r9 = p0.a;
        Object r10 = net.ihago.game.api.recommend.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r10, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.game.api.recommend.a) ((l) r10)).b(r6).a().a(new RecomGameApi$getRecommendListInner$1(r4, r8, this)).a(new RecomGameApi$getRecommendListInner$2(r8, r4));
    }

    private final List<String> k(List<String> r6, int r7) {
        if (r6.size() > r7) goto L5;
        return r6;
    L5:
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L6:
        if (r2 >= r7) goto L8;
        r0.add(r6.remove(kotlin.ranges.l.l(kotlin.ranges.l.o(0, r6.size()), Random.Default)));
        r2 = r2 + 1;
        goto L6
    L8:
        return r0;
    }

    static /* synthetic */ List l(RecomGameApi r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = 2;
    L6:
        return r0.k(r1, r2);
    }

    public final void d(@NotNull List<String> r12, @NotNull final Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r13) {
        Intrinsics.checkNotNullParameter(r12, "gidList");
        Intrinsics.checkNotNullParameter(r13, "cb");
        ArrayList r0 = new ArrayList();
        Iterator r14 = l(this, r12, 0, 2, null).iterator();
    L4:
        if (r14.hasNext() == false) goto L11;
        String r5 = (String) r14.next();
        i r1 = f();
        if (r1 == null) goto L8;
        GameInfo r7 = r1.getGameInfoByGid(r5);
    L9:
        if (r7 == null) goto L4;
        r0.add(new com.yy.game.gamerecom.bean.c(r5, "", r7, 0, 8, null));
        goto L4
    L8:
        r7 = null;
        goto L9
    L11:
        new SortGameListUseCase().e(r0, new b(r13));
    }

    public final void g(@NotNull final String r9, @Nullable final com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> r10) {
        Intrinsics.checkNotNullParameter(r9, "gid");
        m.l("RecomApi", "getRecoGameList, LimitChannelListCount=" + r.t(e.a.e()), new Object[0]);
        if (com.yy.appbase.account.b.s() == true) goto L5;
        final long r4 = 2;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).c8(new c(this, r9, r4, r10));
        return;
    L5:
        j(r9, 2, new ArrayList(), r10);
    }

    public final void i(@Nullable final com.yy.appbase.callback.b<com.yy.game.gamerecom.bean.d> r4) {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.game.api.recommend.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetGameConfReq r2 = new GetGameConfReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.game.api.recommend.a) ((l) r1)).a(r2).a().a(new RecomGameApi$getRecomGameConfig$1(r4)).a(new RecomGameApi$getRecomGameConfig$2(r4));
    }
}
