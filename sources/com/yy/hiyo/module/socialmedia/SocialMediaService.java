package com.yy.hiyo.module.socialmedia;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.d0;
import com.yy.appbase.service.i0;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.appbase.socialmdeia.SocialMediaSource;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.t1;
import com.yy.framework.core.x;
import com.yy.hiyo.coins.base.g;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.cointaskcenter.AddSpecialTaskCoinReq;
import net.ihago.act.api.cointaskcenter.AddSpecialTaskCoinRsp;
import net.ihago.act.api.cointaskcenter.ETaskID;
import net.ihago.act.api.cointaskcenter.GetSpecialTaskInfoReq;
import net.ihago.act.api.cointaskcenter.GetSpecialTaskInfoRsp;
import net.ihago.omega.api.socialmedia.GetHomePageBarReq;
import net.ihago.omega.api.socialmedia.GetHomePageBarRsp;
import net.ihago.omega.api.socialmedia.GetPersonalCenterReq;
import net.ihago.omega.api.socialmedia.SendOfficialIMReq;
import net.ihago.omega.api.socialmedia.SendOfficialIMRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class SocialMediaService implements d0 {
    private boolean a;
    private boolean b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public static final class a extends k<AddSpecialTaskCoinRsp> {
        final /* synthetic */ SocialMediaService g;

        a(SocialMediaService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AddSpecialTaskCoinRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AddSpecialTaskCoinRsp) r1, r2, r4);
        }

        public void x(@NotNull AddSpecialTaskCoinRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            m.l("SocialMediaService", "completeCoinTask, code=" + r3 + ", msg=" + r5, new Object[0]);
            if (r.u(r3) == true) goto L5;
            return;
        L5:
            if (SocialMediaService.b(this.g) == true) goto L7;
            SocialMediaService.f(this.g, true);
        L7:
            SocialMediaService.h(this.g, true);
        }
    }

    public static final class b extends k<GetSpecialTaskInfoRsp> {
        final /* synthetic */ SocialMediaService g;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.appbase.socialmdeia.a> h;

        b(SocialMediaService r1, com.yy.appbase.callback.b<com.yy.appbase.socialmdeia.a> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSpecialTaskInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSpecialTaskInfoRsp) r1, r2, r4);
        }

        public void x(@NotNull GetSpecialTaskInfoRsp r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            m.l("SocialMediaService", "getCoinTaskInfo, code=" + r5 + ", msg=" + r7 + ", taskCompleted=" + r4.is_finish, new Object[0]);
            if (r.u(r5) == false) goto L8;
            SocialMediaService r6 = this.g;
            Boolean r8 = r4.is_finish;
            Intrinsics.checkNotNullExpressionValue(r8, "message.is_finish");
            SocialMediaService.h(r6, r8.booleanValue());
            Boolean r9 = r4.is_finish;
            Intrinsics.checkNotNullExpressionValue(r9, "message.is_finish");
            boolean r10 = r9.booleanValue();
            Long r11 = r4.coins;
            Intrinsics.checkNotNullExpressionValue(r11, "message.coins");
            com.yy.appbase.socialmdeia.a r12 = new com.yy.appbase.socialmdeia.a(r10, r11.longValue());
            com.yy.appbase.callback.b<com.yy.appbase.socialmdeia.a> r13 = this.h;
            if (r13 == null) goto L9;
            r13.O1(r12, new Object[0]);
            return;
        L9:
            return;
        }
    }

    public static final class c extends k<GetHomePageBarRsp> {
        final /* synthetic */ SocialMediaService g;
        final /* synthetic */ com.yy.appbase.callback.b<SocialMediaInfo> h;

        c(SocialMediaService r1, com.yy.appbase.callback.b<SocialMediaInfo> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHomePageBarRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            m.d("SocialMediaService", "getHomeBanner onError reason: %s, code: %d", new Object[]{r5, Integer.valueOf(r6)});
            com.yy.appbase.callback.b<SocialMediaInfo> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHomePageBarRsp) r1, r2, r4);
        }

        public void x(@NotNull GetHomePageBarRsp r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, HiAnalyticsConstant.Direction.RESPONSE);
            Boolean r1 = r10.enable;
            Boolean r2 = r10.expose;
            String r3 = r10.text;
            String r4 = r10.icon_url;
            String r5 = r10.jump_url;
            String r6 = r10.launch_pkg;
            String r7 = r10.launch_uri;
            SocialMediaSource r12 = SocialMediaSource.HOME;
            SocialMediaInfo r14 = new SocialMediaInfo(r1, r2, r3, r4, r5, r6, r7, r12);
            SocialMediaService.c(this.g).put(r12, r14);
            m.l("SocialMediaService", "getHomeBanner onResponse info: %s", new Object[]{r14});
            SocialMediaService.e(this.g, r14.a());
            if (SocialMediaService.b(this.g) == true) goto L5;
            this.g.n(null);
        L5:
            com.yy.appbase.callback.b<SocialMediaInfo> r15 = this.h;
            if (r15 == null) goto L9;
            r15.O1(r14, new Object[0]);
            return;
        }
    }

    public static final class d extends k<SendOfficialIMRsp> {
        d() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendOfficialIMRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("SocialMediaService", "sendOfficialIM onError reason: %s, code: %d", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendOfficialIMRsp) r1, r2, r4);
        }

        public void x(@NotNull SendOfficialIMRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            m.l("SocialMediaService", "sendOfficialIM onResponse code: %d, msg: %s", new Object[]{Long.valueOf(r4), r6});
            d1.u("social_media_add_friend_tips" + com.yy.appbase.account.b.n(), false);
        }
    }

    public SocialMediaService() {
        this.c = kotlin.k.b(SocialMediaService$rpcService$2.INSTANCE);
        if (d1.e("social_media_start_time") == true) goto L5;
        d1.x("social_media_start_time", System.currentTimeMillis());
    L5:
        this.a = d1.g("coin_task_completed" + com.yy.appbase.account.b.n(), false);
        this.d = kotlin.k.b(SocialMediaService$socialMediaInfoCache$2.INSTANCE);
    }

    public static final /* synthetic */ boolean b(SocialMediaService r0) {
        return r0.a;
    }

    public static final /* synthetic */ Map c(SocialMediaService r0) {
        return r0.q();
    }

    public static final /* synthetic */ boolean d(SocialMediaService r0) {
        return r0.t();
    }

    public static final /* synthetic */ void e(SocialMediaService r0, boolean r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void f(SocialMediaService r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void h(SocialMediaService r0, boolean r1) {
        r0.v(r1);
    }

    private final boolean i() {
        boolean r0 = d1.g("social_media_close_click" + com.yy.appbase.account.b.n(), false);
        int r2 = d1.l("home_show_times" + com.yy.appbase.account.b.n(), 0);
        long r6 = d1.n("last_home_show_time" + com.yy.appbase.account.b.n(), -1);
        if (r6 != (-1)) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r0 == false) goto L11;
        return false;
    L11:
        if (this.a == false) goto L17;
        if (s() == false) goto L17;
        if (l.y() >= 2) goto L17;
        return false;
    L17:
        if (r2 >= 3) goto L23;
        if (r4 == false) goto L24;
        return true;
    L24:
        return false;
    L23:
        return false;
    L5:
        if (s1.r(r6, System.currentTimeMillis()) == false) goto L8;
        r4 = false;
        goto L9
    }

    private final net.ihago.omega.api.socialmedia.a p() {
        return (net.ihago.omega.api.socialmedia.a) this.c.getValue();
    }

    private final Map<SocialMediaSource, SocialMediaInfo> q() {
        return (Map) this.d.getValue();
    }

    private final boolean s() {
        return s1.r(com.yy.appbase.account.b.l(), System.currentTimeMillis());
    }

    private final boolean t() {
        if ((System.currentTimeMillis() - d1.n("social_media_start_time", 0)) < s1.a.a(1)) goto L6;
        return true;
    L6:
        return false;
    }

    private final void u(boolean r9) {
        long r4 = d1.n("last_home_show_time" + com.yy.appbase.account.b.n(), -1);
        if (r4 != (-1)) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r9 == false) goto L13;
        if (r2 == false) goto L14;
        d1.x("last_home_show_time" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        d1.w("home_show_times" + com.yy.appbase.account.b.n(), d1.l("home_show_times" + com.yy.appbase.account.b.n(), 0) + 1);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (s1.r(r4, System.currentTimeMillis()) == false) goto L8;
        r2 = false;
        goto L9
    }

    private final void v(boolean r4) {
        this.a = r4;
        d1.u("coin_task_completed" + com.yy.appbase.account.b.n(), r4);
    }

    @Override // com.yy.appbase.service.d0
    public boolean Tg() {
        return this.b;
    }

    @Override // com.yy.appbase.service.d0
    public void WE() {
        d1.u("social_media_close_click" + com.yy.appbase.account.b.n(), true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "close_btn_click"));
    }

    @Override // com.yy.appbase.service.d0
    public void Xo(@Nullable com.yy.appbase.callback.b<SocialMediaInfo> r6) {
        boolean r0 = i();
        m.l("SocialMediaService", "getHomeBanner canShow:" + r0 + ", runTimes=" + l.w() + ", todayOpenTimes=" + l.y(), new Object[0]);
        if (r0 == true) goto L7;
        if (r6 == null) goto L9;
        r6.W8(-1, "已经点击关闭", new Object[0]);
        return;
    L9:
        return;
    L7:
        r.o().H(new GetHomePageBarReq.Builder().launch_app_count(Integer.valueOf(l.w())).launch_app_count_per_day(Integer.valueOf(l.y())).build(), new c(this, r6));
    }

    public void l() {
        if (((g) ServiceManagerProxy.c().U(g.class)).CL().isGoldCountry == false) goto L6;
        AddSpecialTaskCoinReq r0 = new AddSpecialTaskCoinReq.Builder().task_id(ETaskID.kTaskOfficalInstagram).build();
        r.o().H(r0, new a(this));
        return;
    }

    public void n(@Nullable com.yy.appbase.callback.b<com.yy.appbase.socialmdeia.a> r4) {
        if (((g) ServiceManagerProxy.c().U(g.class)).CL().isGoldCountry == false) goto L5;
        GetSpecialTaskInfoReq r0 = new GetSpecialTaskInfoReq.Builder().task_id(ETaskID.kTaskOfficalInstagram).build();
        r.o().H(r0, new b(this, r4));
        return;
    L5:
        if (r4 == null) goto L9;
        r4.W8(-1, "it is not coin country", new Object[0]);
        return;
    }

    @Override // com.yy.appbase.service.d0
    public void ov() {
        boolean r0 = d1.g("social_media_add_friend_tips" + com.yy.appbase.account.b.n(), true);
        m.l("SocialMediaService", "sendOfficialIM hadAdd: %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == true) goto L5;
        return;
    L5:
        r.o().H(new SendOfficialIMReq.Builder().build(), new d());
    }

    @Override // com.yy.appbase.service.d0
    public void pm(@Nullable final com.yy.appbase.callback.b<SocialMediaInfo> r4) {
        GetPersonalCenterReq r0 = new GetPersonalCenterReq.Builder().build();
        net.ihago.omega.api.socialmedia.a r1 = p();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new SocialMediaService$getPersonCenter$1(this, r4)).a(new SocialMediaService$getPersonCenter$2(r4));
    }

    @Override // com.yy.appbase.service.d0
    public void q9(@NotNull SocialMediaInfo r10) {
        Intrinsics.checkNotNullParameter(r10, "info");
        String r4 = "2";
        if (TextUtils.isEmpty(r10.f()) == true) goto L15;
        if (TextUtils.isEmpty(r10.b()) == true) goto L15;
        boolean r1 = x.f(com.yy.base.g.b, r10.f(), r10.b());
        m.l("SocialMediaService", "onSocialClick scheme app suc: %b", new Object[]{Boolean.valueOf(r1)});
        if (r1 == true) goto L24;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L24;
        i0 r0 = (i0) r2.U(i0.class);
        if (r0 == null) goto L24;
        String r3 = r10.e();
    L22:
        r0.nO(r3);
    L24:
        if (r10.g() != SocialMediaSource.HOME) goto L27;
        d1.u("social_media_home_click" + com.yy.appbase.account.b.n(), true);
        l();
        return;
    L27:
        if (r10.g() != SocialMediaSource.PERSON) goto L31;
        d1.u("social_media_person_red_point" + com.yy.appbase.account.b.n(), false);
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "follow_but_click").p("follow_enter_type", "2");
    L29:
        i.O(r11);
        return;
    L31:
        if (r10.g() != SocialMediaSource.ADD_FRIEND) goto L34;
        d1.u("social_media_add_friend" + com.yy.appbase.account.b.n(), false);
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "follow_but_click").p("follow_enter_type", "1");
        goto L29
    L34:
        if (r10.g() == SocialMediaSource.OFFICIAL_MSG) goto L36;
        return;
    L36:
        if (s1.r(com.yy.appbase.account.b.l(), System.currentTimeMillis()) == false) goto L38;
        r4 = "1";
    L38:
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20044725").p("function_id", "hago_im_content_click").p("content_type", "1").p("user_type", r4);
    L15:
        if (r10.g() != SocialMediaSource.OFFICIAL_MSG) goto L17;
        r3 = t1.a(t1.a(r10.e(), "first_ent_type", "13"), "second_ent_type", "2");
    L18:
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L24;
        r0 = (i0) r5.U(i0.class);
        if (r0 == null) goto L24;
    L17:
        r3 = r10.e();
        goto L18
    }
}
