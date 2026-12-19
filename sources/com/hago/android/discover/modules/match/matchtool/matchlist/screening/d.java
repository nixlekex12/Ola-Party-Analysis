package com.hago.android.discover.modules.match.matchtool.matchlist.screening;

import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.v;
import com.yy.hiyo.matchlistbase.card.MatchAuthTime;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.screening.FilterConfig;
import com.yy.hiyo.matchlistbase.screening.ScreeningConfig;
import com.yy.hiyo.matchlistbase.tag.MatchTagsData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class d extends l {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.hago.android.discover.modules.match.matchtool.matchlist.screening.a a;

    @Nullable
    private DefaultWindow b;
    private int c;
    private int d;

    @NotNull
    private String f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private com.yy.hiyo.matchlistbase.b h;

    @NotNull
    private com.yy.hiyo.matchlistbase.tag.a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetClientIPRes> {
        final /* synthetic */ d g;

        b(d r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(GetClientIPRes r0, d r1) {
            z(r0, r1);
        }

        private static final void z(GetClientIPRes r1, d r2) {
            Intrinsics.checkNotNullParameter(r1, "$res");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (TextUtils.isEmpty(r1.info.city) == true) goto L6;
            String r3 = r1.info.city;
            Intrinsics.checkNotNullExpressionValue(r3, "res.info.city");
            r2.g0(r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetClientIPRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetClientIPRes) r1, r2, r4);
        }

        public void y(@NotNull final GetClientIPRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r5, "msgTip");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            final d r4 = this.g;
            u.W(new e(r2, r4));
            return;
        L5:
            m.l("ScreeningPanel", "getLocationFromIp: onResponse code:" + r3 + ' ', new Object[0]);
            this.g.g0("");
        }
    }

    static {
        j = new a(null);
    }

    public static /* synthetic */ void U(IPInfo r0, d r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void V(d r0, com.yy.location.e r1) {
        X(r0, r1);
    }

    public static final /* synthetic */ void W(d r0) {
        r0.Z();
    }

    private static final void X(d r3, com.yy.location.e r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("ScreeningPanel", "getLocation locationInfo city != null", new Object[0]);
        String r5 = r4.a();
        Intrinsics.checkNotNullExpressionValue(r5, "locationInfo.city");
        r3.g0(r5);
    }

    private static final void Y(IPInfo r1, d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (TextUtils.isEmpty(r1.city) == true) goto L6;
        String r3 = r1.city;
        Intrinsics.checkNotNullExpressionValue(r3, "ipInfo.city");
        r2.g0(r3);
        return;
    }

    private final void Z() {
        if ((!this.h.getData().getFilterConfig().getAllCitys().isEmpty()) == false) goto L5;
    L8:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.o.d;
        r0.obj = null;
        r0.getData().putString("selectId", this.f);
        v.r().v(r0);
        com.hago.android.discover.modules.match.report.a.a.a();
        return;
    L5:
        if ((!this.h.getData().getFilterConfig().getPopularCitys().isEmpty()) == true) goto L8;
        m.l("ScreeningPanel", "没有城市数据", new Object[0]);
        ToastUtils.q(getContext(), x0.k(R.string.new_discover_screening_not_city), 0);
    }

    private final void b0() {
        this.h.getData().getFilterConfig();
        ScreeningConfig r0 = this.h.getData().getScreeningConfig();
        this.c = r0.getStartAge();
        this.d = r0.getEndAge();
        throw null;
    }

    private final void c0() {
        throw null;
    }

    private final void d0(MatchAuthTime r3) {
        if ((r3.getFreeTime() + r3.getPackageTimes()) == 0) goto L6;
        r3.getAboutToExpireTimes();
        throw null;
    L6:
        throw null;
    }

    private final void f0() {
        m.l("ScreeningPanel", "updateCountry", new Object[0]);
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        GlobalNationManager r1 = GlobalNationManager.a;
        String r2 = r0.country;
        Intrinsics.checkNotNullExpressionValue(r2, "user.country");
        if (GlobalNationManager.h(r1, r2, null, 2, null) != null) goto L5;
        return;
    L5:
        throw null;
    }

    private final void getLocation() {
        final com.yy.location.e r1 = com.yy.location.d.f(false);
        if (r1 != null) goto L5;
        m.l("ScreeningPanel", "getLocation locationInfo == null", new Object[0]);
    L9:
        getLocationFromIp();
        return;
    L5:
        if (TextUtils.isEmpty(r1.a()) == true) goto L7;
        u.W(new com.hago.android.discover.modules.match.matchtool.matchlist.screening.b(this, r1));
        return;
    L7:
        m.l("ScreeningPanel", "getLocation city == null", new Object[0]);
        goto L9
    }

    private final void getLocationFromIp() {
        final IPInfo r1 = ((g0) ServiceManagerProxy.getService(g0.class)).m9();
        if (r1 == null) goto L5;
        m.l("ScreeningPanel", "getLocationFromIp: " + r1.latwgs + ' ' + r1.lngwgs + ' ' + r1.city, new Object[0]);
        u.W(new c(r1, this));
        return;
    L5:
        m.l("ScreeningPanel", "getLocationFromIp: cache ipinfo is null", new Object[0]);
        ((g0) ServiceManagerProxy.getService(g0.class)).Lk(new b(this));
    }

    public final void g0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cityName");
        m.l("ScreeningPanel", "updateMyLocationDisplay cityName:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        m.l("ScreeningPanel", "获取当前城市为空 显示当前国家", new Object[0]);
    L26:
        f0();
        return;
    L5:
        if (TextUtils.isEmpty(this.f) == false) goto L24;
        m.l("ScreeningPanel", "real updateMyLocationDisplay", new Object[0]);
        Iterator<com.yy.hiyo.matchlistbase.screening.a> r0 = this.h.getData().getFilterConfig().getAllCitys().iterator();
    L8:
        if (r0.hasNext() == false) goto L15;
        com.yy.hiyo.matchlistbase.screening.a r1 = r0.next();
        p1.n(r1.b(), r5);
        if (p1.n(r1.a(), r5) == true) goto L14;
        if (p1.n(r1.b(), r5) == false) goto L8;
        throw null;
    L14:
        throw null;
    L15:
        Iterator<com.yy.hiyo.matchlistbase.screening.a> r2 = this.h.getData().getFilterConfig().getPopularCitys().iterator();
    L17:
        if (r2.hasNext() == false) goto L26;
        com.yy.hiyo.matchlistbase.screening.a r3 = r2.next();
        if (p1.n(r3.a(), r5) == true) goto L23;
        if (p1.n(r3.b(), r5) == false) goto L17;
        throw null;
    L23:
        throw null;
    L24:
        m.l("ScreeningPanel", "已经手动选了其他城市 不更新", new Object[0]);
    }

    @NotNull
    public final com.hago.android.discover.modules.match.matchtool.matchlist.screening.a getScreeningCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        m.l("ScreeningPanel", "onHidden", new Object[0]);
        this.g.a();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        this.g.d(this.h.getData().getRecommendModule());
        this.g.d(this.h.getData().getFilterConfig());
        this.g.d(this.i.getData());
    }

    @KvoMethodAnnotation(name = "kvo_filter_end_age", sourceClass = FilterConfig.class)
    public final void updateAgeRange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        b0();
    }

    @KvoMethodAnnotation(name = "kvo_filter_all_city_list", sourceClass = FilterConfig.class)
    public final void updateArea(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        b0();
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_auth_times", sourceClass = MatchModuleCard.class)
    public final void updateAuthTimes(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        d0(this.h.getData().getRecommendModule().getAuthTime());
    }

    @KvoMethodAnnotation(name = "kvo_filter_tag_list", sourceClass = FilterConfig.class)
    public final void updateTags(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        c0();
    }

    @KvoMethodAnnotation(name = "kvo_tags_config_list", sourceClass = MatchTagsData.class)
    public final void updateTagsConfig(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        c0();
    }
}
