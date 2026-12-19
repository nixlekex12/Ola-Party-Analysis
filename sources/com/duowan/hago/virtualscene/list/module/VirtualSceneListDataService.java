package com.duowan.hago.virtualscene.list.module;

import android.os.SystemClock;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.ThemeHistoryDbBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.r1;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.base.service.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.s0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.ranges.l;
import net.ihago.money.api.theme3d.BuyThemeReq;
import net.ihago.money.api.theme3d.BuyThemeRes;
import net.ihago.money.api.theme3d.ECode;
import net.ihago.money.api.theme3d.GetThemesReq;
import net.ihago.money.api.theme3d.GetThemesRes;
import net.ihago.money.api.theme3d.ThemeInfo;
import net.ihago.money.api.theme3d.ThemeRecBanner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualSceneListDataService implements com.duowan.hago.virtualscenelist.base.c {

    @NotNull
    public static final a g = null;

    @NotNull
    private final String a;

    @NotNull
    private final j b;
    private long c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<BuyThemeRes> {
        final /* synthetic */ com.yy.appbase.callback.b<String> d;
        final /* synthetic */ String f;

        b(com.yy.appbase.callback.b<String> r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.d(com.yy.appbase.extensions.b.a(this), "buyTheme retryWhenError code=" + r5 + ", reason=" + r4, new Object[0]);
            com.yy.appbase.callback.b<String> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(r5, "time out", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d(com.yy.appbase.extensions.b.a(this), "buyTheme retryWhenTimeout", new Object[0]);
            com.yy.appbase.callback.b<String> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "time out", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(BuyThemeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull BuyThemeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (((int) r3.result.errcode.longValue()) != ECode.OK.getValue()) goto L7;
            com.yy.appbase.callback.b<String> r5 = this.d;
            if (r5 == null) goto L11;
            r5.O1(this.f, new Object[0]);
            return;
        L11:
            return;
        L7:
            m.d(com.yy.appbase.extensions.b.a(this), "VirtualScene buyTheme fail=" + this.f + ", code =" + ((int) r3.result.errcode.longValue()), new Object[0]);
            com.yy.appbase.callback.b<String> r7 = this.d;
            if (r7 == null) goto L13;
            r7.W8((int) r3.result.errcode.longValue(), r3.result.errmsg, new Object[0]);
            return;
        }
    }

    public static final class c extends com.google.gson.reflect.a<Set<? extends String>> {
        c() {
        }
    }

    static {
        g = new a(null);
    }

    public VirtualSceneListDataService() {
        this.a = "VirtualSceneList";
        this.b = k.b(VirtualSceneListDataService$mVirtualSceneListData$2.INSTANCE);
        this.d = k.b(VirtualSceneListDataService$historyService$2.INSTANCE);
        this.f = k.b(VirtualSceneListDataService$rpcService$2.INSTANCE);
    }

    public static /* synthetic */ void b(List r0, VirtualSceneListDataService r1, List r2, com.yy.appbase.callback.b r3, GetThemesRes r4, List r5) {
        t(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(List r0, VirtualSceneListDataService r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ VirtualSceneListData d(VirtualSceneListDataService r0) {
        return r0.i();
    }

    public static final /* synthetic */ void e(VirtualSceneListDataService r0, com.yy.appbase.callback.b r1, GetThemesRes r2, String r3, List r4, List r5) {
        r0.s(r1, r2, r3, r4, r5);
    }

    private final r h() {
        return (r) this.d.getValue();
    }

    private final VirtualSceneListData i() {
        return (VirtualSceneListData) this.b.getValue();
    }

    private final net.ihago.money.api.theme3d.a l() {
        return (net.ihago.money.api.theme3d.a) this.f.getValue();
    }

    private final void p(final List<VirtualSceneListItemInfo> r2) {
        u.q(new com.duowan.hago.virtualscene.list.module.b(r2, this));
    }

    private static final void q(List r6, VirtualSceneListDataService r7) {
        Intrinsics.checkNotNullParameter(r6, "$data");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        File r0 = new File(g.b.getFilesDir(), "theme_ids_cache.cache");
        if (r0.exists() == false) goto L5;
        byte[] r1 = w1.p0(r0);
    L6:
        Intrinsics.checkNotNullExpressionValue(r1, "themeIdCacheBytes");
        Set r2 = (Set) com.yy.base.utils.json.a.k(new String(r1, kotlin.text.b.b), new c().getType());
        if (r2 != null) goto L9;
        r2 = s0.d();
    L9:
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator r8 = r6.iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        r3.add(((VirtualSceneListItemInfo) r8.next()).getThemeInfo().getTheme_id());
        goto L11
    L13:
        Set r9 = kotlin.collections.r.Y0(r3);
        String r4 = com.yy.base.utils.json.a.o(r9);
        Intrinsics.checkNotNullExpressionValue(r4, "toJson(themeIds)");
        byte[] r5 = r4.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).getBytes(charset)");
        w1.R0(r0, r5, false);
        Set r10 = kotlin.collections.r.K0(r9, r2);
        Set r11 = kotlin.collections.r.K0(r2, r9);
        if ((!r10.isEmpty()) == false) goto L17;
        d1.u("key_should_show_new_virtual_scene_tips", true);
    L17:
        if ((!r11.isEmpty()) == false) goto L22;
        m.l(r7.a, "remove theme: " + r11, new Object[0]);
        r7.h().ng(kotlin.collections.r.U0(r11));
        Iterator r12 = r11.iterator();
    L20:
        if (r12.hasNext() == false) goto L22;
        d1.t("key_exposure_status_" + ((String) r12.next()));
    L22:
        m.l(r7.a, "current theme size[" + r9.size() + "], new theme[" + r10 + ']', new Object[0]);
        return;
    L5:
        r1 = new byte[0];
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    private final void s(final com.yy.appbase.callback.b<GetThemesRes> r19, final GetThemesRes r20, String r21, List<ThemeInfo> r22, List<ThemeRecBanner> r23) {
        String r0 = r21;
        int r3 = 0;
        m.l(this.a, "parseList " + r22.size() + " defId" + r0, new Object[0]);
        final ArrayList r7 = new ArrayList();
        final ArrayList r4 = new ArrayList();
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L26;
        Iterator<T> r1 = i().getPageList().iterator();
    L12:
        if (r1.hasNext() == false) goto L16;
        Object r5 = r1.next();
        if (((VirtualSceneListViewItemInfo) r5).isSelected() == false) goto L12;
    L17:
        VirtualSceneListViewItemInfo r6 = (VirtualSceneListViewItemInfo) r5;
        if (r6 == null) goto L24;
        VirtualSceneListItemInfo r8 = r6.getItemInfo();
        if (r8 == null) goto L24;
        com.duowan.hago.virtualscenelist.base.bean.ThemeInfo r9 = r8.getThemeInfo();
        if (r9 == null) goto L24;
        r0 = r9.getTheme_id();
    L24:
        r0 = null;
        goto L26
    L16:
        r5 = null;
    L26:
        if (CommonExtensionsKt.k(r0) == false) goto L43;
        Iterator<T> r10 = r22.iterator();
    L29:
        if (r10.hasNext() == false) goto L33;
        Object r11 = r10.next();
        if (Intrinsics.c(((ThemeInfo) r11).theme_id, r0) == false) goto L29;
    L34:
        ThemeInfo r12 = (ThemeInfo) r11;
        if (r12 == null) goto L37;
        boolean r13 = Intrinsics.c(r12.valid, Boolean.TRUE);
    L38:
        if (r13 == true) goto L43;
        ThemeInfo r14 = (ThemeInfo) kotlin.collections.r.j0(r22);
        if (r14 == null) goto L42;
        r0 = r14.theme_id;
        goto L43
    L42:
        r0 = null;
        goto L43
    L37:
        r13 = false;
        goto L38
    L33:
        r11 = null;
    L43:
        Iterator<T> r15 = r22.iterator();
    L45:
        if (r15.hasNext() == false) goto L83;
        ThemeInfo r16 = (ThemeInfo) r15.next();
        com.duowan.hago.virtualscenelist.base.bean.ThemeInfo r17 = com.duowan.hago.virtualscenelist.base.bean.ThemeInfo.Companion.b(r16);
        String r18 = f(r17);
        GameInfo r110 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(r18);
        if (r110 != null) goto L49;
        m.d(this.a, "gameinfo not exist for " + r18, new Object[r3]);
    L81:
        r3 = 0;
        goto L45
    L49:
        VirtualSceneListItemInfo r111 = new VirtualSceneListItemInfo(r110, r17);
        r111.setExposed(d1.g("key_exposure_status_" + r16.theme_id, r3));
        long r112 = s1.k();
        if (r112 > 0) goto L52;
        r112 = System.currentTimeMillis();
    L52:
        long r113 = r112 / ((long) 1000);
        VirtualSceneListViewItemInfo r24 = new VirtualSceneListViewItemInfo(r111);
        Iterator<T> r114 = r23.iterator();
    L54:
        if (r114.hasNext() == false) goto L68;
        Object r115 = r114.next();
        ThemeRecBanner r116 = (ThemeRecBanner) r115;
        if (Intrinsics.c(r16.theme_id, r116.theme_id) == false) goto L64;
        Long r25 = r116.rec_begin_ts;
        Intrinsics.checkNotNullExpressionValue(r25, "rec.rec_begin_ts");
        if (r25.longValue() >= r113) goto L64;
        Long r26 = r116.rec_end_ts;
        Intrinsics.checkNotNullExpressionValue(r26, "rec.rec_end_ts");
        if (r26.longValue() <= r113) goto L64;
        Long r27 = r16.online_end_ts;
        Intrinsics.checkNotNullExpressionValue(r27, "it.online_end_ts");
        if (r27.longValue() <= r113) goto L64;
        boolean r28 = true;
    L65:
        if (r28 == false) goto L54;
    L69:
        ThemeRecBanner r117 = (ThemeRecBanner) r115;
        if (r117 == null) goto L72;
        boolean r29 = true;
    L73:
        r24.setBanner(r29);
        if (r117 == null) goto L76;
        String r30 = r117.rec_pic;
    L77:
        r24.setBannerUrl(r30);
        if (CommonExtensionsKt.k(r0) == false) goto L80;
        r24.setSelected(Intrinsics.c(r0, r16.theme_id));
    L80:
        r4.add(r24);
        r7.add(r111);
        goto L81
    L76:
        r30 = null;
        goto L77
    L72:
        r29 = false;
    L64:
        r28 = false;
        goto L65
    L68:
        r115 = null;
        goto L69
    L83:
        if ((!r7.isEmpty()) == false) goto L85;
        this.c = SystemClock.elapsedRealtime();
    L85:
        h().u4(new com.duowan.hago.virtualscene.list.module.a(r7, this, r4, r19, r20));
        p(r7);
        return;
    L5:
        if (r21.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void t(List r6, VirtualSceneListDataService r7, List r8, com.yy.appbase.callback.b r9, GetThemesRes r10, List r11) {
        Intrinsics.checkNotNullParameter(r6, "$list");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$viewList");
        Intrinsics.checkNotNullParameter(r10, "$message");
        Intrinsics.checkNotNullExpressionValue(r11, "history");
        LinkedHashMap r1 = new LinkedHashMap(l.c(j0.d(kotlin.collections.r.w(r11, 10)), 16));
        Iterator r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        ThemeHistoryDbBean r0 = (ThemeHistoryDbBean) r12.next();
        Pair r2 = new Pair(r0.getThemeId(), Long.valueOf(r0.getTimestamp()));
        r1.put(r2.getFirst(), r2.getSecond());
        goto L4
    L6:
        Iterator r13 = r6.iterator();
    L8:
        if (r13.hasNext() == false) goto L14;
        VirtualSceneListItemInfo r3 = (VirtualSceneListItemInfo) r13.next();
        Long r4 = (Long) r1.get(r3.getThemeInfo().getTheme_id());
        if (r4 == null) goto L12;
        long r5 = r4.longValue();
    L13:
        r3.setLastUsedTime(r5);
        goto L8
    L12:
        r5 = 0;
        goto L13
    L14:
        r7.i().setValue("kvo_itemPageList", r8);
        r7.i().setValue("kvo_itemList", r6);
        if (r9 == null) goto L22;
        r9.O1(r10, new Object[0]);
        return;
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    public void GI(@Nullable final com.yy.appbase.callback.b<GetThemesRes> r10, @Nullable final String r11, boolean r12) {
        if (r12 == true) goto L10;
        long r1 = SystemClock.elapsedRealtime() - this.c;
        r1.a r13 = r1.b;
        if (r1 >= r13.c()) goto L10;
        m.l(this.a, "refresh interval < " + r13.c(), new Object[0]);
        if (r10 == null) goto L17;
        r10.O1(null, new Object[0]);
        return;
    L17:
        return;
    L10:
        ArrayList r14 = new ArrayList();
        List<GameInfo> r2 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoList();
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IGameInfoServi….get3DSceneGameInfoList()");
        Iterator<T> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        String r4 = ((GameInfo) r3.next()).gid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.gid");
        r14.add(r4);
        goto L12
    L14:
        m.l(this.a, "fetchVirtualSceneList gidList" + r14, new Object[0]);
        GetThemesReq.Builder r0 = new GetThemesReq.Builder();
        r0.theme_ids = r14;
        GetThemesReq r15 = r0.build();
        net.ihago.money.api.theme3d.a r5 = l();
        Intrinsics.checkNotNullExpressionValue(r15, HiAnalyticsConstant.Direction.REQUEST);
        com.yy.hiyo.proto.j0.a.a(r5.a(r15), false, com.yy.hiyo.proto.d.b.a, 0, 5, null).a().a(new VirtualSceneListDataService$fetchVirtualSceneList$2(this, r10, r11)).a(new VirtualSceneListDataService$fetchVirtualSceneList$3(this, r10));
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    @NotNull
    public VirtualSceneListData a() {
        return i();
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    public void bG() {
        com.duowan.hago.virtualscenelist.base.c.a.a(this, null, "", false, 5, null);
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    @NotNull
    public String dq(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "gameId");
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L3:
        com.duowan.hago.virtualscenelist.base.bean.ThemeInfo r3 = null;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        VirtualSceneListItemInfo r4 = (VirtualSceneListItemInfo) r1;
        if (Intrinsics.c(r4.getThemeInfo().getLaya_game_id(), r7) == false) goto L8;
    L11:
        boolean r5 = true;
    L12:
        if (r5 == false) goto L3;
    L15:
        VirtualSceneListItemInfo r2 = (VirtualSceneListItemInfo) r1;
        if (r2 == null) goto L18;
        r3 = r2.getThemeInfo();
    L18:
        if (r3 != null) goto L20;
        m.d(this.a, "can not find theme_id by gameId " + r7, new Object[0]);
        return "";
    L20:
        return r3.getTheme_id();
    L8:
        if (Intrinsics.c(r4.getThemeInfo().getUnity_game_id(), r7) == true) goto L11;
        r5 = false;
        goto L12
    L14:
        r1 = null;
        goto L15
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    @Nullable
    public GameInfo em(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "themeId");
        String r0 = rF(r5);
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
        m.l(this.a, "getGameIdByThemeId " + r5 + " is empty", new Object[0]);
        return null;
    L8:
        return ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(r0);
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public String f(@NotNull com.duowan.hago.virtualscenelist.base.bean.ThemeInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "themeInfo");
        return r2.getUnity_game_id();
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    public void ie(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        BuyThemeReq.Builder r0 = new BuyThemeReq.Builder();
        r0.theme_id = r4;
        BuyThemeReq r1 = r0.build();
        com.yy.hiyo.proto.r.o().M(r1, new b(r5, r4));
    }

    @NotNull
    public final String n() {
        return this.a;
    }

    @Override // com.duowan.hago.virtualscenelist.base.c
    @NotNull
    public String rF(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "themeId");
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L3:
        com.duowan.hago.virtualscenelist.base.bean.ThemeInfo r2 = null;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((VirtualSceneListItemInfo) r1).getThemeInfo().getTheme_id(), r5) == false) goto L3;
    L9:
        VirtualSceneListItemInfo r3 = (VirtualSceneListItemInfo) r1;
        if (r3 == null) goto L12;
        r2 = r3.getThemeInfo();
    L12:
        if (r2 != null) goto L14;
        m.d(this.a, "can not find theme info by pluginid " + r5, new Object[0]);
        return "";
    L14:
        return f(r2);
    L8:
        r1 = null;
        goto L9
    }
}
