package com.yy.hiyo.newhome.homgdialog.ad;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GetPopupsReq;
import net.ihago.rec.srv.home.PageType;
import net.ihago.rec.srv.home.PopupInfo;
import net.ihago.rec.srv.home.PopupList;
import net.ihago.rec.srv.home.PopupListType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ADDialogModel {

    @NotNull
    private static final a g = null;
    private boolean a;
    private int b;
    private long c;

    @NotNull
    private final List<PopupInfo> d;

    @NotNull
    private final List<Long> e;
    private boolean f;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            boolean r0 = d1.g("ENV_AD_DIALOG", false);
            if (com.yy.base.utils.g.e() == false) goto L7;
            if (r0 == false) goto L8;
            return true;
        L8:
            return false;
        L7:
            return false;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[HomeNaviType.ME.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[HomeNaviType.CHAT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    static {
        g = new a(null);
    }

    public ADDialogModel() {
        this.b = -1;
        this.c = -1;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public static /* synthetic */ void a(String r0) {
        v(r0);
    }

    public static final /* synthetic */ void b(ADDialogModel r0, List r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void c(ADDialogModel r0, List r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ void d(ADDialogModel r0, List r1) {
        r0.s(r1);
    }

    public static final /* synthetic */ void e(ADDialogModel r0, boolean r1) {
        r0.a = r1;
    }

    private final void f() {
        long r0 = System.currentTimeMillis();
        this.b++;
        this.c = r0;
        com.yy.base.logger.m.l("ADDialogModel", "cacheDialogShowCount " + this.b, new Object[0]);
        String r2 = m("AD_DIALOG_TODAY_SHOWN_TIMES_");
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('`');
        r3.append(this.b);
        d1.y(r2, r3.toString());
    }

    private final void g(PopupInfo r9) {
        h();
        List<Long> r0 = this.e;
        Long r10 = r9.id;
        Intrinsics.checkNotNullExpressionValue(r10, "ad.id");
        r0.add(0, r10);
        StringBuilder r11 = new StringBuilder();
        int r1 = this.e.size();
        Iterator<T> r2 = this.e.iterator();
        int r3 = 0;
    L4:
        if (r2.hasNext() == false) goto L15;
        Object r4 = r2.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L8;
        r.v();
    L8:
        long r6 = ((Number) r4).longValue();
        if (r3 >= 10) goto L14;
        r11.append(r6);
        if (r3 >= (r1 - 1)) goto L14;
        r11.append("-");
    L14:
        r3 = r5;
        goto L4
    L15:
        String r12 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "newShownCacheSb.toString()");
        com.yy.base.logger.m.l("ADDialogModel", "cacheHadShownAd " + r12, new Object[0]);
        d1.y(m("AD_DIALOG_HAD_SHOWN_ID_"), r12);
    }

    private final void h() {
        if (this.f == false) goto L5;
        return;
    L5:
        boolean r0 = true;
        this.f = true;
        String r3 = d1.p(m("AD_DIALOG_HAD_SHOWN_ID_"), "");
        com.yy.base.logger.m.l("ADDialogModel", "checkHadShowAdInit shownAdCache=" + r3, new Object[0]);
        if (r3 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        return;
    L14:
        Intrinsics.checkNotNullExpressionValue(r3, "hadShownAdCache");
        List r2 = kotlin.text.h.J0(r3, new String[]{"-"}, false, 0, 6, null);
        if (r2 != null) goto L17;
    L20:
        if (r0 == false) goto L22;
        return;
    L22:
        LinkedHashSet r4 = new LinkedHashSet();
        Iterator r5 = r2.iterator();
    L24:
        if (r5.hasNext() == false) goto L29;
        long r6 = p1.X((String) r5.next());
        if (r6 == 0) goto L24;
        r4.add(Long.valueOf(r6));
        goto L24
    L29:
        this.e.clear();
        this.e.addAll(r.U0(r4));
        return;
    L17:
        if (r2.isEmpty() == true) goto L20;
        r0 = false;
        goto L20
    L8:
        if (r3.length() == 0) goto L11;
        r1 = false;
        goto L12
    }

    private final boolean i(PopupInfo r2) {
        h();
        return this.e.contains(r2.id);
    }

    private final String k() {
        String r0 = l();     // Catch: Exception -> L6
        if (p1.G(r0) == false) goto L12;
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L6
        r1.put("campaign", r0);     // Catch: Exception -> L6
        return r1.toString();
    L12:
        return null;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("ADDialogModel", "getCampaignPostParam error: " + e, new Object[0]);
        return null;
    }

    private final String l() {
        String r2 = d1.p("key_dl_campaign_for_splash", null);
        if (p1.E(r2) == false) goto L18;
        return null;
    L18:
        Intrinsics.checkNotNullExpressionValue(r2, "cache");     // Catch: Exception -> L15
        List r0 = kotlin.text.h.J0(r2, new String[]{"`"}, false, 0, 6, null);     // Catch: Exception -> L15
        if (r0.size() != 2) goto L20;
        long r3 = Long.parseLong((String) r0.get(1));     // Catch: Exception -> L15
        if (r3 > 0) goto L10;
        return null;
    L10:
        if (r3 < System.currentTimeMillis()) goto L12;
        return null;
    L12:
        if ((r3 + ((long) 172800000)) <= System.currentTimeMillis()) goto L23;
        return (String) r0.get(0);
    L23:
        return null;
    L20:
        return null;
    L15:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private final String m(String r4) {
        return r4 + com.yy.appbase.account.b.n();
    }

    private final void o(List<PopupInfo> r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("parseShowList size=");
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.size());
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("ADDialogModel", r0.toString(), new Object[0]);
        if (r6 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L16;
        return;
    L16:
        if (g.a() == false) goto L19;
        this.d.clear();
        this.d.addAll(r6);
        return;
    L19:
        ArrayList r3 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L21:
        if (r7.hasNext() == false) goto L26;
        PopupInfo r4 = (PopupInfo) r7.next();
        if (i(r4) == true) goto L24;
        u(r4);
        r3.add(r4);
        goto L21
    L24:
        com.yy.base.logger.m.l("ADDialogModel", r4.id + " had shown before", new Object[0]);
        goto L21
    L26:
        this.d.clear();
        this.d.addAll(r3);
        com.yy.base.logger.m.l("ADDialogModel", "handleShowList valid ad size: " + r3.size(), new Object[0]);
        return;
    L9:
        if (r6.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final boolean p(String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return false;
    L12:
        return CommonExtensionsKt.k(ResPersistUtils.f(ResPersistUtils.Dir.HOME_AD, r3));
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void r(List<PopupInfo> r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("preload size ");
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.size());
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("ADDialogModel", r0.toString(), new Object[0]);
        if (r6 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        return;
    L15:
        HashSet r3 = new HashSet(r6.size());
        Iterator<T> r7 = r6.iterator();
    L17:
        if (r7.hasNext() == false) goto L28;
        PopupInfo r4 = (PopupInfo) r7.next();
        String r5 = r4.icon_url;
        if (r5 != null) goto L21;
    L24:
        boolean r8 = true;
    L25:
        if (r8 == true) goto L17;
        String r9 = r4.icon_url;
        Intrinsics.checkNotNullExpressionValue(r9, "item.icon_url");
        r3.add(r9);
        goto L17
    L21:
        if (r5.length() == 0) goto L24;
        r8 = false;
        goto L25
    L28:
        ResPersistUtils.o(ResPersistUtils.Dir.HOME_AD, r3);
        return;
    L9:
        if (r6.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final void s(List<PopupList> r5) {
        HashSet r0 = new HashSet();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L19;
        PopupList r1 = (PopupList) r6.next();
        Integer r2 = r1.list_type;
        int r3 = PopupListType.EPLT_PRELIST.getValue();
        if (r2 != null) goto L9;
    L10:
        Integer r4 = r1.list_type;
        int r7 = PopupListType.EPLT_SHOWLIST.getValue();
        if (r4 == null) goto L4;
        if (r4.intValue() != r7) goto L4;
    L15:
        List<PopupInfo> r8 = r1.popups;
        Intrinsics.checkNotNullExpressionValue(r8, "listItem.popups");
        Iterator<T> r9 = r8.iterator();
    L17:
        if (r9.hasNext() == false) goto L4;
        String r10 = ((PopupInfo) r9.next()).game_id;
        Intrinsics.checkNotNullExpressionValue(r10, "info.game_id");
        r0.add(r10);
        goto L17
    L9:
        if (r2.intValue() == r3) goto L15;
    L19:
        Iterator r11 = r0.iterator();
    L21:
        if (r11.hasNext() == false) goto L26;
        String r12 = (String) r11.next();
        GameInfo r13 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r12);
        com.yy.base.logger.m.l("ADDialogModel", "preloadGame gid=" + r12 + ", gameInfo=" + r13, new Object[0]);
        if (r13 == null) goto L21;
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).hf(r13, GameDownloadInfo.DownloadType.silent, 50);
        goto L21
    }

    private final void u(PopupInfo r11) {
        String r1 = r11.icon_url;
        Intrinsics.checkNotNullExpressionValue(r1, "item.icon_url");
        com.yy.appbase.resource.file.e r9 = new com.yy.appbase.resource.file.e(r1, "", null, -1, null, 16, null);
        ResPersistUtils.d(ResPersistUtils.Dir.HOME_AD, r9, new com.yy.hiyo.newhome.homgdialog.ad.a());
    }

    private static final void v(String r2) {
        com.yy.base.logger.m.l("ADDialogModel", "tryDownloadAdIcon onFetch path: %s", new Object[]{r2});
    }

    public final boolean j() {
        if (g.a() == false) goto L6;
        return true;
    L6:
        if (this.b >= 0) goto L28;
        String r6 = d1.p(m("AD_DIALOG_TODAY_SHOWN_TIMES_"), "");
        com.yy.base.logger.m.l("ADDialogModel", "checkShowTimeOneDayLimit cache=" + r6, new Object[0]);
        if (r6 != null) goto L10;
    L13:
        boolean r0 = true;
    L14:
        if (r0 == false) goto L16;
    L15:
        int r1 = 0;
    L27:
        this.b = r1;
        goto L28
    L16:
        Intrinsics.checkNotNullExpressionValue(r6, "showTimeLimitCache");
        List r2 = kotlin.text.h.J0(r6, new String[]{"`"}, false, 0, 6, null);
        if (r2 != null) goto L19;
    L21:
        boolean r5 = false;
    L22:
        if (r5 == false) goto L15;
        long r7 = p1.X((String) r2.get(0));
        this.c = r7;
        if (s1.r(r7, System.currentTimeMillis()) == false) goto L15;
        r1 = p1.W((String) r2.get(1), 0);
        goto L27
    L19:
        if (r2.size() != 2) goto L21;
        r5 = true;
        goto L22
    L10:
        if (r6.length() == 0) goto L13;
        r0 = false;
    L28:
        com.yy.base.logger.m.l("ADDialogModel", "checkShowTimeOneDayLimit " + this.b, new Object[0]);
        if (this.b < 2) goto L33;
        return false;
    L33:
        return true;
    }

    @Nullable
    public final PopupInfo n(@Nullable HomeNaviType r11) {
        Iterator r0 = r.U0(this.d).iterator();
    L3:
        Object r2 = null;
        if (r0.hasNext() == false) goto L64;
        PopupInfo r1 = (PopupInfo) r0.next();
        if (i(r1) == false) goto L10;
        if (g.a() == false) goto L3;
    L10:
        boolean r6 = false;
        if (p(r1.icon_url) == false) goto L12;
        if (CommonExtensionsKt.k(r1.game_id) == false) goto L18;
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1.game_id) != null) goto L18;
        com.yy.base.logger.m.l("ADDialogModel", "ad " + r1.id + " gameInfo is null", new Object[0]);
    L18:
        long r3 = (System.currentTimeMillis() - this.c) / ((long) 1000);
        Long r5 = r1.interval_for_last;
        Intrinsics.checkNotNullExpressionValue(r5, "adItem.interval_for_last");
        if (r3 >= r5.longValue()) goto L23;
        if (g.a() == false) goto L3;
    L23:
        if (r11 != null) goto L25;
        int r4 = -1;
    L27:
        if (r4 != 1) goto L29;
        PageType r7 = PageType.EPT_PARTY;
    L43:
        if (r1.page_types.isEmpty() == true) goto L45;
        List<Integer> r8 = r1.page_types;
        Intrinsics.checkNotNullExpressionValue(r8, "adItem.page_types");
        Iterator<T> r9 = r8.iterator();
    L49:
        if (r9.hasNext() == false) goto L59;
        Object r10 = r9.next();
        Integer r12 = (Integer) r10;
        int r13 = r7.getValue();
        if (r12 != null) goto L54;
    L56:
        boolean r14 = false;
    L57:
        if (r14 == false) goto L49;
        r2 = r10;
        goto L59
    L54:
        if (r12.intValue() != r13) goto L56;
        r14 = true;
    L59:
        if (r2 == null) goto L61;
        r6 = true;
    L61:
        if (r6 == false) goto L3;
    L63:
        return r1;
    L45:
        if (r7 == PageType.EPT_GAME) goto L63;
    L29:
        if (r4 != 2) goto L31;
        r7 = PageType.EPT_GAME;
        goto L43
    L31:
        if (r4 != 3) goto L33;
        r7 = PageType.EPT_DISCOVER;
        goto L43
    L33:
        if (r4 != 4) goto L35;
        r7 = PageType.EPT_ME;
        goto L43
    L35:
        if (r4 == 5) goto L37;
        r7 = PageType.UNRECOGNIZED;
        goto L43
    L37:
        r7 = PageType.EPT_MESSAGE;
        goto L43
    L25:
        r4 = b.a[r11.ordinal()];
        goto L27
    L12:
        com.yy.base.logger.m.l("ADDialogModel", "ad " + r1.id + " res is not ready", new Object[0]);
        u(r1);
        goto L3
    L64:
        return null;
    }

    public final void q(@NotNull PopupInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        f();
        g(r2);
    }

    public final void t() {
        com.yy.base.logger.m.l("ADDialogModel", "requestAd %b", new Object[]{Boolean.valueOf(this.a)});
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        GetPopupsReq r0 = new GetPopupsReq.Builder().campaign(k()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.rec.srv.home.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.rec.srv.home.a) ((com.yy.hiyo.proto.l) r2)).g(r0).a().a(new ADDialogModel$requestAdDialogData$1(this)).a(new ADDialogModel$requestAdDialogData$2(this));
    }
}
