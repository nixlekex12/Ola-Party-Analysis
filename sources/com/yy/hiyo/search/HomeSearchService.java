package com.yy.hiyo.search;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.mgr.CheckIsTagReq;
import net.ihago.bbs.srv.mgr.CheckIsTagRes;
import net.ihago.channel.srv.csearch.GetConfigReq;
import net.ihago.channel.srv.csearch.GetConfigRes;
import net.ihago.room.api.relationchainrrec.DeeplinkInfo;
import net.ihago.room.api.relationchainrrec.GetRecGroupReq;
import net.ihago.room.api.rrec.GetSearchRecommendChannelsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class HomeSearchService implements com.yy.hiyo.search.base.a {

    @NotNull
    public static final a d = null;
    private boolean a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final net.ihago.channel.srv.csearch.a c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ HomeSearchService a;

        b(HomeSearchService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
            HomeSearchService.f(this.a).getTagList().d(r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBeanList");
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
        }
    }

    static {
        d = new a(null);
    }

    public HomeSearchService() {
        this.b = kotlin.k.a(LazyThreadSafetyMode.NONE, HomeSearchService$mData$2.INSTANCE);
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.csearch.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.c = (net.ihago.channel.srv.csearch.a) ((com.yy.hiyo.proto.l) r1);
    }

    public static /* synthetic */ void b(HomeSearchService r0) {
        i(r0);
    }

    public static /* synthetic */ void c(HomeSearchService r0) {
        q(r0);
    }

    public static /* synthetic */ void d(HomeSearchService r0, List r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ void e(HomeSearchService r0, GetConfigRes r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ HomeSearchModuleData f(HomeSearchService r0) {
        return r0.n();
    }

    private final void h(GetConfigRes r3) {
        if (r.f(r3.tags) == false) goto L5;
        return;
    L5:
        List<Tag> r4 = r3.tags;
        Intrinsics.checkNotNullExpressionValue(r4, "res.tags");
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r0.add(((Tag) r5.next()).tid);
        goto L7
    L9:
        ((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.j.class)).QK(r0, new b(this));
    }

    private static final void i(final HomeSearchService r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "home_search_history_" + com.yy.appbase.account.b.n());     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r1, "jsonStr");     // Catch: Exception -> L12
        if (r1.length() <= 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L16;
        final List r3 = (List) com.yy.base.utils.json.a.k(r1, List.class);     // Catch: Exception -> L12
        if (r3 == null) goto L17;
        com.yy.base.thread.c.e(1, new c(r5, r3));     // Catch: Exception -> L12
        return;
    L17:
        return;
    L16:
        return;
    L6:
        r2 = false;
    L12:
        com.yy.base.logger.m.d("HomeSearchService", "readHistoryDataFromFile exception", new Object[0]);
    }

    private static final void l(HomeSearchService r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        r1.n().getHistoryData().d(r2);
    }

    private final HomeSearchModuleData n() {
        return (HomeSearchModuleData) this.b.getValue();
    }

    private final void p() {
        u.q(new com.yy.hiyo.search.a(this));
    }

    private static final void q(HomeSearchService r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        String r7 = com.yy.base.utils.json.a.p(r6.n().getHistoryData(), List.class);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r7, "strJson");     // Catch: Exception -> L10
        if (r7.length() <= 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L14;
        com.yy.base.utils.filestorage.b.l().D(true, r7, "home_search_history_" + com.yy.appbase.account.b.n());     // Catch: Exception -> L10
        return;
    L14:
        return;
    L6:
        r1 = false;
    L10:
        com.yy.base.logger.m.d("HomeSearchService", "saveListToFile exception", new Object[0]);
    }

    @Override // com.yy.hiyo.search.base.a
    public void PD(@NotNull String r3, @NotNull final Function1<? super CheckIsTagRes, Unit> r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "tagName");
        Intrinsics.checkNotNullParameter(r4, "onSuccess");
        Intrinsics.checkNotNullParameter(r5, "onFail");
        CheckIsTagReq r6 = new CheckIsTagReq.Builder().text(r3).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.bbs.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.bbs.srv.mgr.a) ((com.yy.hiyo.proto.l) r1)).a(r6).a().a(new HomeSearchService$checkIsTag$1(r4, r5)).a(new HomeSearchService$checkIsTag$2(r5));
    }

    @Override // com.yy.hiyo.search.base.a
    public void Ua() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        u.q(new com.yy.hiyo.search.b(this));
    }

    @Override // com.yy.hiyo.search.base.a
    public void Uz() {
        n().getHistoryData().clear();
        p();
    }

    @Override // com.yy.hiyo.search.base.a
    @NotNull
    public HomeSearchModuleData a() {
        return n();
    }

    @Override // com.yy.hiyo.search.base.a
    public void aa(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        String r4 = kotlin.text.h.f1(r3).toString();
        int r1 = n().getHistoryData().indexOf(r4);
        if (r1 < 0) goto L11;
        n().getHistoryData().b(r1, 0);
    L14:
        p();
        return;
    L11:
        n().getHistoryData().add(0, r4);
        if (n().getHistoryData().size() <= 50) goto L14;
        n().getHistoryData().c(50, n().getHistoryData().size());
        goto L14
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.search.base.a
    public void kd() {
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        net.ihago.channel.srv.csearch.a r1 = this.c;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new HomeSearchService$requestSearchConfig$1(this));
    }

    @Override // com.yy.hiyo.search.base.a
    public void u5() {
        GetRecGroupReq.Builder r0 = new GetRecGroupReq.Builder();
        String r1 = d1.p("key_deep_link", "");
        Intrinsics.checkNotNullExpressionValue(r1, "deepLink");
        if (r1.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L13;
    L11:
        p0.a r3 = p0.a;
        Object r4 = net.ihago.room.api.relationchainrrec.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        GetRecGroupReq r5 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r5, "reqBuilder.build()");
        ((net.ihago.room.api.relationchainrrec.a) ((com.yy.hiyo.proto.l) r4)).a(r5).a().a(new HomeSearchService$requestRecChannels$2(this)).a(HomeSearchService$requestRecChannels$3.INSTANCE);
        return;
    L13:
        DeeplinkInfo.Builder r6 = new DeeplinkInfo.Builder();     // Catch: Exception -> L9
        r6.url = r1;     // Catch: Exception -> L9
        r0.deeplink = r6.build();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("HomeSearchService", e);
        goto L11
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.search.base.a
    public void xD() {
        GetSearchRecommendChannelsReq r0 = new GetSearchRecommendChannelsReq.Builder().channel(com.yy.appbase.account.b.k()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.api.rrec.b) ((com.yy.hiyo.proto.l) r2)).h(r0).a().a(new HomeSearchService$requestRecVoiceRoom$1(this));
    }
}
