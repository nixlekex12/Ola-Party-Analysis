package com.yy.hiyo.gamelist.home.tag;

import android.annotation.SuppressLint;
import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.big.GameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerModuleItemData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.BannerShowType;
import net.ihago.rec.srv.home.ClassifyBanner;
import net.ihago.rec.srv.home.ClassifyBannerShowType;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.GetAllTagReq;
import net.ihago.rec.srv.home.GetAllTagRes;
import net.ihago.rec.srv.home.GetGameIdsByActiveReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class GameTagModel {

    @NotNull
    public static final GameTagModel a = null;

    @NotNull
    private static final m b = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<List<m>> c = null;
    private static long d;
    private static volatile boolean e;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<List<String>> f = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<List<String>> g = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<Map<Integer, ClassifyBanner>> h = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.safelivedata.a a;

        public a(com.yy.appbase.safelivedata.a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
            if (r0 == null) goto L8;
            com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> r1 = r0.getOriginGameStatic();
            if (r1 == null) goto L9;
            r1.j(com.yy.hiyo.mvp.base.c.b.a(), new b(this.a));
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements androidx.lifecycle.u<Map<Long, ? extends GameItemStatic>> {
        final /* synthetic */ com.yy.appbase.safelivedata.a<List<com.yy.hiyo.gamelist.home.data.t>> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ b a;

            public a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
                if (r0 == null) goto L8;
                com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> r1 = r0.getOriginGameStatic();
                if (r1 == null) goto L9;
                r1.o(this.a);
                return;
            L9:
                return;
            }
        }

        b(com.yy.appbase.safelivedata.a<List<com.yy.hiyo.gamelist.home.data.t>> r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, GameItemStatic> r5) {
            com.yy.appbase.safelivedata.a<List<com.yy.hiyo.gamelist.home.data.t>> r0 = this.a;
            if (r5 == null) goto L5;
            Collection<GameItemStatic> r6 = r5.values();
        L6:
            if (r6 != null) goto L8;
            r6 = kotlin.collections.r.m();
        L8:
            ArrayList r1 = new ArrayList(kotlin.collections.r.w(r6, 10));
            Iterator<T> r7 = r6.iterator();
        L10:
            if (r7.hasNext() == false) goto L12;
            GameItemStatic r2 = (GameItemStatic) r7.next();
            r1.add(com.yy.hiyo.gamelist.home.data.t.q.a(r2));
            goto L10
        L12:
            r0.q(r1);
            com.yy.base.taskexecutor.u.X(new a(this), 0);
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Map<Long, ? extends GameItemStatic> r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.k<GetAllTagRes> {
        c() {
            super("GameTagModel");
        }

        public static /* synthetic */ int x(GetAllTagRes r0, m r1, m r2) {
            return z(r0, r1, r2);
        }

        private static final int z(GetAllTagRes r1, m r2, m r3) {
            Intrinsics.checkNotNullParameter(r1, "$message");
            List<String> r0 = r1.sortTags;
            if (r0 != null) goto L5;
            r0 = kotlin.collections.r.m();
        L5:
            int r4 = r0.indexOf(r2.a());
            List<String> r5 = r1.sortTags;
            if (r5 != null) goto L9;
            r5 = kotlin.collections.r.m();
        L9:
            return r4 - r5.indexOf(r3.a());
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetAllTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            GameTagModel.h().q(kotlin.collections.r.m());
            GameTagModel.j(false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetAllTagRes) r1, r2, r4);
        }

        public void y(@NotNull final GetAllTagRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            com.yy.appbase.safelivedata.a r7 = GameTagModel.h();
            Map<String, String> r9 = r5.tagMap;
            if (r9 != null) goto L5;
            r9 = kotlin.collections.j0.h();
        L5:
            ArrayList r10 = new ArrayList(r9.size());
            Iterator<Map.Entry<String, String>> r11 = r9.entrySet().iterator();
        L7:
            if (r11.hasNext() == false) goto L9;
            Map.Entry<String, String> r0 = r11.next();
            String r2 = r0.getKey();
            Intrinsics.checkNotNullExpressionValue(r2, "it.key");
            String r1 = r0.getValue();
            Intrinsics.checkNotNullExpressionValue(r1, "it.value");
            r10.add(new m(r2, r1));
            goto L7
        L9:
            r7.q(kotlin.collections.r.J0(r10, new q(r5)));
            GameTagModel.j(false);
        }
    }

    static {
        a = new GameTagModel();
        String r1 = x0.k(R.string.tips_recv_all);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_recv_all)");
        b = new m("android_local_all", r1);
        c = new com.yy.appbase.safelivedata.a();
        f = new com.yy.appbase.safelivedata.a();
        g = new com.yy.appbase.safelivedata.a();
        h = new com.yy.appbase.safelivedata.a();
    }

    private GameTagModel() {
    }

    public static /* synthetic */ List a(boolean r0, String r1, int r2, List r3) {
        return r(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(Function1 r0, Object r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(Function1 r0, Object r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a d() {
        return g;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a e() {
        return h;
    }

    public static final /* synthetic */ long f() {
        return d;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a g() {
        return f;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a h() {
        return c;
    }

    public static final /* synthetic */ void i(long r0) {
        d = r0;
    }

    public static final /* synthetic */ void j(boolean r0) {
        e = r0;
    }

    public static final /* synthetic */ void k(GameTagModel r0, long r1) {
        r0.x(r1);
    }

    private final LiveData<List<com.yy.hiyo.gamelist.home.data.t>> l() {
        com.yy.appbase.safelivedata.a r0 = new com.yy.appbase.safelivedata.a();
        com.yy.base.taskexecutor.u.X(new a(r0), 0);
        return r0;
    }

    private final LiveData<List<com.yy.hiyo.gamelist.home.data.t>> m(final boolean r14, final boolean r15) {
        if (r14 == false) goto L4;
        final com.yy.appbase.safelivedata.a<List<String>> r0 = f;
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append("fetchAllActiveIds cache ");
        List<String> r2 = r0.f();
        if (r2 == null) goto L8;
        Integer r3 = Integer.valueOf(r2.size());
    L9:
        r1.append(r3);
        boolean r4 = false;
        com.yy.base.logger.m.l("GameTagModel", r1.toString(), new Object[0]);
        if (r14 == true) goto L22;
        List<String> r5 = r0.f();
        if (r5 != null) goto L14;
    L15:
        r4 = true;
    L16:
        if (r4 == true) goto L22;
        if (r15 == true) goto L23;
        long r6 = d;
        if (r6 <= 0) goto L23;
        x(r6);
    L23:
        final LiveData<List<com.yy.hiyo.gamelist.home.data.t>> r16 = l();
        final androidx.lifecycle.r r7 = new androidx.lifecycle.r();
        final Function0<Unit> r8 = new GameTagModel$fetchAllActiveIds$merge$1(r16, r0, r14, r7);
        final Function1<List<? extends com.yy.hiyo.gamelist.home.data.t>, Unit> r17 = new GameTagModel$fetchAllActiveIds$3(r8);
        r7.r(r16, new o(r17));
        final Function1<List<? extends String>, Unit> r18 = new GameTagModel$fetchAllActiveIds$4(r8);
        r7.r(r0, new p(r18));
        return r7;
    L14:
        if (r5.isEmpty() == false) goto L16;
    L22:
        GetGameIdsByActiveReq r9 = new GetGameIdsByActiveReq.Builder().build();
        com.yy.hiyo.proto.r r10 = com.yy.hiyo.proto.r.o();
        Intrinsics.checkNotNullExpressionValue(r10, "getInstance()");
        com.yy.hiyo.mvp.base.k r11 = com.yy.hiyo.mvp.base.u.b(r10, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        com.yy.hiyo.mvp.base.k.a.a(r11, r9, null, null, null, new GameTagModel$fetchAllActiveIds$1(r14, r15), new GameTagModel$fetchAllActiveIds$2(r14, r0), 14, null);
        goto L23
    L8:
        r3 = null;
        goto L9
    L4:
        r0 = g;
        goto L5
    }

    private static final void n(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void o(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    public static /* synthetic */ LiveData q(GameTagModel r0, boolean r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = 0;
    L6:
        return r0.p(r1, r2, r3);
    }

    private static final List r(boolean r6, String r7, int r8, List r9) {
        Intrinsics.checkNotNullParameter(r7, "$tagId");
        ArrayList r0 = new ArrayList();
        Iterator r10 = r9.iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r10.hasNext() == false) goto L12;
        com.yy.hiyo.gamelist.home.data.t r3 = (com.yy.hiyo.gamelist.home.data.t) r10.next();
        if (r6 == true) goto L9;
        if (r3.n().containsKey(r7) == false) goto L4;
    L9:
        if (r8 <= 0) goto L11;
        if (r2 >= r8) goto L12;
    L11:
        CommonGameCardItemData r4 = new CommonGameCardItemData();
        r4.setUiType(0);
        r4.contentId = r3.f();
        com.yy.hiyo.gamelist.home.data.t.q.c(r4, r3);
        r0.add(r4);
        r2 = r2 + 1;
    L12:
        if (r6 == false) goto L31;
        if (r8 > 0) goto L31;
        Map<Integer, ClassifyBanner> r11 = h.f();
        if (r11 == null) goto L31;
        Iterator<Map.Entry<Integer, ClassifyBanner>> r12 = r11.entrySet().iterator();
        int r13 = 0;
    L18:
        if (r12.hasNext() == false) goto L31;
        Map.Entry<Integer, ClassifyBanner> r14 = r12.next();
        int r15 = r14.getKey().intValue();
        AItemData r16 = a.w(r14.getValue());
        if (r16 == null) goto L18;
        int r17 = (r15 - 1) + r13;
        if (r17 >= 0) goto L24;
    L29:
        r17 = 0;
    L30:
        r0.add(r17, r16);
        r13 = r13 + 1;
        goto L18
    L24:
        if (r0.size() == 0) goto L29;
        if (r17 < r0.size()) goto L30;
        r17 = r0.size() - 1;
    L31:
        Iterator r18 = r0.iterator();
    L33:
        if (r18.hasNext() == false) goto L38;
        Object r19 = r18.next();
        int r20 = r1 + 1;
        if (r1 >= 0) goto L37;
        kotlin.collections.r.v();
    L37:
        ((AItemData) r19).itemIndex = r20;
        r1 = r20;
        goto L33
    L38:
        return r0;
    }

    private final void v() {
        com.yy.base.logger.m.l("GameTagModel", "requestTags", new Object[0]);
        GetAllTagReq r0 = new GetAllTagReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new c());
    }

    private final AItemData w(ClassifyBanner r6) {
        if (r6.getNet_ihago_rec_srv_home_BannerShowTypeValue() != ClassifyBannerShowType.GameShowType.getValue()) goto L7;
        GameItemData r0 = new GameItemData();
        r0.setViewType(20038);
        r0.rectangleCover = r6.URL;
        r0.bgColor = com.yy.base.utils.i.b(r6.BColor);
        r0.title = r6.Title;
        String r1 = r6.BDesc;
        Intrinsics.checkNotNullExpressionValue(r1, "banner.BDesc");
        r0.desc = r1;
        r0.itemId = r6.GID;
        r0.jumpUri = r6.JumpUri;
        Long r3 = r6.Flags;
        Intrinsics.checkNotNullExpressionValue(r3, "banner.Flags");
        r0.setFlagIcon(new com.yy.hiyo.gamelist.home.data.c(r3.longValue()));
        r0.gameSvgaUrl = r6.ActSVGA;
        r0.contentId = r6.GID;
        return r0;
    L7:
        if (r6.getNet_ihago_rec_srv_home_BannerShowTypeValue() != ClassifyBannerShowType.H5ShowType.getValue()) goto L14;
        BannerModuleItemData r2 = new BannerModuleItemData();
        r2.contentMargin.a();
        BannerItemData r4 = new BannerItemData();
        if (((int) r6.ShowType.longValue()) != BannerShowType.BannerShowTypeHigh.getValue()) goto L11;
        boolean r5 = true;
    L12:
        r2.setHighQuality(r5);
        r4.bannerUrl = r6.URL;
        r4.jumpUri = r6.JumpUri;
        r4.moduleData = r2;
        r2.itemList.add(r4);
        String r7 = r6.GID;
        r4.contentId = r7;
        r4.itemId = r7;
        Long r8 = r6.Flags;
        Intrinsics.checkNotNullExpressionValue(r8, "banner.Flags");
        r4.flagId = r8.longValue();
        return r2;
    L11:
        r5 = false;
        goto L12
    L14:
        return null;
    }

    private final void x(long r2) {
        d1.x("home_game_classify_ts", r2);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.gamelist.base.constants.a.a.a()));
    }

    @NotNull
    public final LiveData<List<AItemData>> p(final boolean r3, @NotNull final String r4, final int r5) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        LiveData<List<AItemData>> r6 = androidx.lifecycle.c0.a(m(r3, false), new n(r3, r4, r5));
        Intrinsics.checkNotNullExpressionValue(r6, "map(gameData) { it ->\n  …@map resultList\n        }");
        return r6;
    }

    @NotNull
    public final m s() {
        return b;
    }

    @NotNull
    public final LiveData<List<m>> t() {
        com.yy.appbase.safelivedata.a<List<m>> r0 = c;
        List<m> r1 = r0.f();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
    L13:
        return r0;
    L11:
        if (e == true) goto L13;
        e = true;
        v();
        goto L13
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public final boolean u() {
        List<String> r0 = f.f();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        return !r1;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }
}
