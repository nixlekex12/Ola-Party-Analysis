package com.yy.hiyo.channel.component.profile.profilecard.base;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.component.profile.profilecard.widget.HorFunctionListView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l implements p0, j1, com.yy.framework.core.t {
    protected Context a;
    protected v b;

    @Nullable
    protected j0 c;
    private p d;
    protected n0 f;
    protected q g;
    protected com.yy.framework.core.ui.dialog.frame.h h;
    protected Boolean i;
    private Boolean j;
    protected final u k;
    protected UserInfoKS l;
    protected FollowView m;
    protected ProfileCardOperationView n;
    protected com.yy.hiyo.channel.component.profile.profilecard.widget.b o;
    protected com.yy.hiyo.channel.component.profile.profilecard.widget.b p;
    protected ProfileCardOperationView q;
    protected ProfileCardOperationView r;
    private boolean s;

    class a implements o {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void L0() {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).L0();
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void N0(String r2) {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).N0(r2);
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void S() {
            if (l.B(this.a) == null) goto L9;
            l.B(this.a).U(this.a.b.b);
            if (l.C(this.a) == false) goto L7;
            l.D(this.a, false);
            com.yy.base.logger.m.l("AbsProfileCardManager", "onAvatarClick shake", new Object[0]);
            long r0 = com.yy.appbase.account.b.n();
            v r2 = this.a.b;
            com.yy.hiyo.channel.base.hiido.b.e(r0, r2.b, r2.c);
            d1.w("AVATAR_SHAKE_TIMES", 2);
        L7:
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void S0(com.yy.hiyo.channel.component.profile.fanslv.b r2) {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).S0(r2);
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void T() {
            this.a.H();
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void U0(long r2) {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).U0(r2);
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void V0() {
            l.D(this.a, true);
            int r3 = d1.l("AVATAR_SHAKE_TIMES", 0) + 1;
            com.yy.base.logger.m.l("AbsProfileCardManager", "onAvatarGuideShow() count = " + r3, new Object[0]);
            d1.w("AVATAR_SHAKE_TIMES", r3);
            long r0 = com.yy.appbase.account.b.n();
            v r2 = this.a.b;
            com.yy.hiyo.channel.base.hiido.b.f(r0, r2.b, r2.c);
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void W0(boolean r17, int r18, long r19) {
            this.a.H();
            com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenAssetsShow, this.a.b.b, "ProfileCard");
            HashMap r2 = new HashMap();
            r2.put("source", 2);
            if (r17 == false) goto L5;
            r2.put("category", Integer.valueOf(r18));
            r2.put("dressId", Long.valueOf(r19));
            r1.y(true);
        L5:
            r1.w(r2);
            r1.u(r19);
            r1.s(SoloShowEntrance.ProfileCard_2D);
            ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).Rm(r1);
            String r6 = "2";
            if (this.a.b.d != 19) goto L8;
            r1.s(SoloShowEntrance.ProfileCard_3D);
            String r3 = "2";
        L10:
            if (com.yy.appbase.account.b.n() != this.a.b.b) goto L13;
            r6 = "1";
        L13:
            com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r4 == null) goto L20;
            com.yy.hiyo.channel.base.service.j r5 = r4.tm(this.a.b.c);
            if (r5 == null) goto L20;
            ChannelPluginData r7 = r5.R2().yf();
            if (r7 == null) goto L20;
            String r8 = r7.getPluginId();
        L21:
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mini_pic_space_click").p("room_id", this.a.b.c).p("game_id", r8).p("if_soloshow", "1").p("subject_object", r6).p("soloshow_page_source", r3).p("soloshow_id", String.valueOf(r19));
            String r15 = r3;
            com.yy.yylite.commonbase.hiido.a r10 = r9.p("mini_profile__uid", String.valueOf(this.a.b.b));
            l r11 = this.a;
            com.yy.yylite.commonbase.hiido.i.O(r10.p("mini_profile_show_source", l.E(r11, r11.b.a)));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click").p("room_id", this.a.b.c).p("game_id", r8).p("other_uid", String.valueOf(this.a.b.b)).p("if_soloshow", "1").p("subject_object", r6).p("soloshow_page_source", r15).p("soloshow_id", String.valueOf(r19)));
            if (r17 == false) goto L25;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.L4();
            return;
        L25:
            return;
        L20:
            r8 = "";
            goto L21
        L8:
            r3 = "9";
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void X0() {
            if (l.B(this.a) != null) goto L5;
            return;
        L5:
            if (this.a.b == null) goto L17;
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L13;
            com.yy.hiyo.channel.base.service.j r1 = r0.tm(this.a.b.c);
            if (r1 == null) goto L13;
            ChannelPluginData r2 = r1.R2().yf();
            if (r2 == null) goto L13;
            String r3 = r2.getPluginId();
        L14:
            p r4 = l.B(this.a);
            v r5 = this.a.b;
            r4.F6(r5.b, r5.c, r3);
            return;
        L13:
            r3 = "";
            goto L14
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void Y0() {
            this.a.h.a();
            com.yy.framework.core.v.r().a(com.yy.hiyo.user.base.e.f);
            com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.i();
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void Z0() {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).J6(this.a.l);
            this.a.H();
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o
        public void a1(String r4) {
            if (l.B(this.a) == null) goto L6;
            l.B(this.a).Be(this.a.b.b, r4);
            this.a.H();
            return;
        }
    }

    class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NonNull String r1, long r2) {
            com.yy.base.logger.m.d("AbsProfileCardManager", "fetchData getUserInfo error", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r3) {
            if (com.yy.base.utils.r.f(r3) == false) goto L6;
            com.yy.base.logger.m.d("AbsProfileCardManager", "fetchUserInfo getUserInfo error, null data", new Object[0]);
            return;
        L6:
            this.a.F0(r3.get(0));
        }
    }

    class c implements com.yy.appbase.service.j0 {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r3) {
            if (com.yy.base.utils.r.f(r3) == true) goto L6;
            this.a.C0(r3.get(0).intValue());
            return;
        }
    }

    class d implements com.yy.appbase.callback.b<com.yy.hiyo.cp.base.bean.g> {
        final /* synthetic */ l a;

        d(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.cp.base.bean.g r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.cp.base.bean.g r7, Object... r8) {
            if (this.a.c != null) goto L5;
            return;
        L5:
            if (r7.j() == false) goto L7;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.s1();
        L7:
            l r9 = this.a;
            j0 r0 = r9.c;
            v r10 = r9.b;
            r0.n0(r7, r10.c, r10.d, r10.b);
        }
    }

    class e implements com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.z> {
        final /* synthetic */ ChannelInfo a;
        final /* synthetic */ l b;

        e(l r1, ChannelInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.base.bean.z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            j0 r4 = this.b.c;
            if (r4 == null) goto L6;
            r4.z();
            return;
        }

        public void a(com.yy.hiyo.channel.base.bean.z r2, Object... r3) {
            if (com.yy.base.utils.r.e(r2.h()) == false) goto L7;
            j0 r4 = this.b.c;
            if (r4 == null) goto L11;
            r4.z();
            return;
        L11:
            return;
        L7:
            j0 r5 = this.b.c;
            if (r5 == null) goto L13;
            r5.o0(this.a, r2);
            return;
        }
    }

    class f implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ l c;

        class a implements o0 {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.profile.profilecard.base.o0
            public void a(String r9) {
                WebEnvSettings r0 = new WebEnvSettings();
                boolean r1 = true;
                r0.hideMinimizedRoomPanel = true;
                r0.hideTitleBar = true;
                if (com.yy.appbase.account.b.n() != this.a.a) goto L6;
                r1 = false;
            L6:
                r0.url = UriProvider.n1(r9, Boolean.valueOf(r1), Long.valueOf(this.a.a), false);
                ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
                f r10 = this.a;
                l.F(r10.c, r10.b);
                this.a.c.H();
            }
        }

        f(l r1, long r2, com.yy.hiyo.channel.base.service.j r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Boolean r3, Object... r4) {
            if (r3.booleanValue() == true) goto L5;
            return;
        L5:
            if (this.c.c == null) goto L11;
            List<TeamUpGameInfoBean> r5 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoMap().get(Long.valueOf(this.a));
            if (r5 == null) goto L12;
            this.c.c.z0(r5, new a(this));
            l.G(this.c, this.b);
            return;
        L12:
            return;
        }
    }

    class g implements com.yy.hiyo.channel.base.service.n {
        final /* synthetic */ String a;
        final /* synthetic */ l b;

        g(l r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void a(@NotNull ChannelUser r4) {
            if (this.b.c == null) goto L13;
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L11;
            com.yy.hiyo.channel.base.service.j r1 = r0.tm(this.a);
            if (r1 == null) goto L11;
            if (r1.x().a1() == null) goto L11;
            r4.isShowChannelNick = r1.x().a1().baseInfo.isShowChannelNick;
        L11:
            com.yy.base.logger.m.l("AbsProfileCardManager", "requestChannelMemberInfo cid:%s, channelUser:%s", new Object[]{this.a, r4});
            this.b.c.m0(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void b(long r1, @Nullable String r3) {
            j0 r2 = this.b.c;
            if (r2 == null) goto L6;
            r2.m0(null);
            return;
        }
    }

    public l(@NonNull Context r4, @NonNull v r5) {
        u r0 = new u();
        this.k = r0;
        this.a = r4;
        this.b = r5;
        r0.f(r5.k);
        this.h = new com.yy.framework.core.ui.dialog.frame.h(r4);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
    }

    public static /* synthetic */ void A(l r0, View r1) {
        r0.d0(r1);
    }

    static /* synthetic */ p B(l r0) {
        return r0.d;
    }

    static /* synthetic */ boolean C(l r0) {
        return r0.s;
    }

    static /* synthetic */ boolean D(l r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ String E(l r0, OpenProfileFrom r1) {
        return r0.U(r1);
    }

    static /* synthetic */ void F(l r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.n0(r1);
    }

    static /* synthetic */ void G(l r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.o0(r1);
    }

    private String U(OpenProfileFrom r2) {
        if (r2 != OpenProfileFrom.FROM_SEAT) goto L7;
        return "1";
    L7:
        if (r2 != OpenProfileFrom.FROM_ONLINE) goto L11;
        return "2";
    L11:
        if (r2 != OpenProfileFrom.FROM_PUBLICSCREEN) goto L14;
        return "3";
    L14:
        return "4";
    }

    private String V() {
        HashMap<String, Object> r0 = this.b.p;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get("post_id") != null) goto L7;
        return "";
    L7:
        return this.b.p.get("post_id").toString();
    }

    private String W() {
        HashMap<String, Object> r0 = this.b.p;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get("post_page_source") != null) goto L7;
        return "";
    L7:
        return this.b.p.get("post_page_source").toString();
    }

    private String X() {
        HashMap<String, Object> r0 = this.b.p;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get("post_token") != null) goto L7;
        return "";
    L7:
        return this.b.p.get("post_token").toString();
    }

    private Long Y() {
        HashMap<String, Object> r0 = this.b.p;
        if (r0 == null) goto L11;
        if (r0.containsKey("post_creator_id") == false) goto L11;
        Object r1 = this.b.p.get("post_creator_id");
        if ((r1 instanceof Long) == false) goto L11;
        return (Long) r1;
    L11:
        return 0L;
    }

    private /* synthetic */ void Z(View r5) {
        if (this.b.b == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        if (this.d != null) goto L7;
        return;
    L7:
        if (com.yy.hiyo.channel.base.e0.i(this.k.a()) == false) goto L12;
        H();
        this.d.v5(this.b.b);
        return;
    }

    private /* synthetic */ void a0(View r8) {
        p r0 = this.d;
        if (r0 == null) goto L6;
        v r9 = this.b;
        r0.R9(r9.b, r9.e, r9.f, r9.q);
        H();
        return;
    }

    private /* synthetic */ void b0(View r7) {
        p r0 = this.d;
        if (r0 == null) goto L6;
        v r8 = this.b;
        r0.A1(r8.b, r8.e, r8.f);
        H();
        return;
    }

    private /* synthetic */ void c0(View r3) {
        if (this.d == null) goto L6;
        H();
        this.d.Y4(this.b.b);
        return;
    }

    private /* synthetic */ void d0(View r3) {
        if (this.d == null) goto L6;
        H();
        this.d.Ga(this.b.b);
        return;
    }

    private /* synthetic */ void e0(View r7) {
        long r0 = this.b.b;
        long r2 = com.yy.appbase.account.b.n();
        boolean r1 = this.k.c();
        if (r0 != r2) goto L9;
        if (r1 == false) goto L7;
        H();
        ToastUtils.q(this.a, x0.k(R.string.tips_open_room_mic_forbid), 0);
        return;
    L7:
        if (this.k.b() == true) goto L10;
    L11:
        this.d.Nc(this.b.b, false);
        return;
    L10:
        this.d.Nc(this.b.b, true);
        return;
    L9:
        if (r1 == false) goto L11;
        goto L10
    }

    private /* synthetic */ void f0(View r7) {
        long r0 = this.b.b;
        long r2 = com.yy.appbase.account.b.n();
        boolean r1 = this.k.e();
        if (r0 != r2) goto L9;
        if (r1 == false) goto L7;
        H();
        ToastUtils.q(this.a, x0.k(R.string.tips_open_video_forbid), 0);
    L12:
        H();
        return;
    L7:
        if (this.k.d() == true) goto L10;
    L11:
        this.d.l8(this.b.b, false);
    L10:
        this.d.l8(this.b.b, true);
        goto L12
    L9:
        if (r1 == false) goto L11;
        goto L10
    }

    private /* synthetic */ void g0(Long r6) {
        boolean r0 = com.yy.appbase.extensions.f.h(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.b.b));
        if (r6.longValue() == 0) goto L7;
        if (r0 == false) goto L8;
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ht(this.b.b, new com.yy.hiyo.channel.component.profile.profilecard.base.b(this));
        return;
    L8:
        return;
    }

    private /* synthetic */ void h0(com.duowan.hiyo.dress.base.bean.j r14) {
        if (r14 != null) goto L4;
        return;
    L4:
        if (this.c != null) goto L6;
        return;
    L6:
        if (r14.a().size() <= 0) goto L27;
        com.duowan.hiyo.dress.base.bean.a r0 = r14.a().get(0);
        int r8 = r0.a().getIdKey().a();
        long r11 = r0.a().getIdKey().b();
        String r3 = r0.a().getCommodityName();
        if (com.yy.appbase.account.b.n() != this.b.b) goto L15;
        long r1 = s1.f.c(r0.b()) - s1.k();
        long r4 = s1.a.a(r14.b());
        if (r4 == 0) goto L15;
        if (r1 > r4) goto L15;
        long r5 = r1;
    L16:
        this.c.h0(r3, r5, r0.a().getIcon(), T(), r8, r11);
        String r2 = "2";
        if (this.b.d != 19) goto L19;
        String r15 = "2";
    L20:
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_expose").p("other_uid", String.valueOf(this.b.b)).p("if_soloshow", "1").p("room_id", this.b.c).p("soloshow_page_source", r15);
        if (com.yy.appbase.account.b.n() != this.b.b) goto L23;
        r2 = "1";
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("subject_object", r2).p("soloshow_id", String.valueOf(r11)));
        return;
    L19:
        r15 = "9";
    L15:
        r5 = 0;
        goto L16
    }

    private /* synthetic */ Unit i0() {
        p0();
        return Unit.a;
    }

    private /* synthetic */ Unit j0() {
        FollowView r0 = this.m;
        if (r0 == null) goto L5;
        r0.wc();
    L5:
        q0();
        return Unit.a;
    }

    private void n0(com.yy.hiyo.channel.base.service.j r4) {
        if (r4 == null) goto L16;
        String r1 = "";
        if (r4.R2() != null) goto L6;
    L10:
        String r0 = "";
    L12:
        if (r4.t3() == null) goto L14;
        r1 = String.valueOf(r4.t3().d4());
    L14:
        com.yy.hiyo.channel.base.hiido.b.j(r4.e(), r0, r1);
        return;
    L6:
        if (r4.R2().yf() == null) goto L10;
        if (r4.R2().yf().getPluginId() == null) goto L10;
        r0 = r4.R2().yf().getPluginId();
        goto L12
    }

    private void o0(com.yy.hiyo.channel.base.service.j r4) {
        if (r4 == null) goto L16;
        String r1 = "";
        if (r4.R2() != null) goto L6;
    L10:
        String r0 = "";
    L12:
        if (r4.t3() == null) goto L14;
        r1 = String.valueOf(r4.t3().d4());
    L14:
        com.yy.hiyo.channel.base.hiido.b.k(r4.e(), r0, r1);
        return;
    L6:
        if (r4.R2().yf() == null) goto L10;
        if (r4.R2().yf().getPluginId() == null) goto L10;
        r0 = r4.R2().yf().getPluginId();
        goto L12
    }

    private void p0() {
        v r0 = this.b;
        if (r0 == null) goto L15;
        int r1 = 1;
        if (r0.l != 30) goto L13;
        HashMap<String, Object> r2 = r0.p;
        if (r2 == null) goto L13;
        if (r2.containsKey("home_search_result_uid") == false) goto L13;
        if (((Long) this.b.p.get("home_search_result_uid")).longValue() != this.b.b) goto L13;
        r1 = 6;
    L13:
        v r3 = this.b;
        com.yy.hiyo.channel.base.hiido.b.m(r3.b, r3.c, r1);
        return;
    }

    public static /* synthetic */ void q(l r0, com.duowan.hiyo.dress.base.bean.j r1) {
        r0.h0(r1);
    }

    private void q0() {
        v r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.l != 30) goto L13;
        HashMap<String, Object> r1 = r0.p;
        if (r1 == null) goto L13;
        if (r1.containsKey("home_search_result_uid") == false) goto L13;
        if (((Long) this.b.p.get("home_search_result_uid")).longValue() != this.b.b) goto L13;
        int r5 = 6;
    L14:
        String r6 = X();
        v r2 = this.b;
        com.yy.hiyo.channel.base.hiido.b.o(r2.b, r2.c, r5, r6, "");
        return;
    L13:
        r5 = 1;
        goto L14
    }

    public static /* synthetic */ void r(l r0, View r1) {
        r0.f0(r1);
    }

    public static /* synthetic */ void s(l r0, View r1) {
        r0.a0(r1);
    }

    public static /* synthetic */ Unit t(l r0) {
        return r0.j0();
    }

    private void t0() {
        v r0 = this.b;
        int r2 = 1;
        if (r0 != null) goto L5;
    L25:
        FollowView r1 = this.m;
        if (r1 == null) goto L29;
        r1.xc(com.yy.hiyo.relation.base.follow.c.a.b(r2 + ""));
        return;
    L29:
        return;
    L5:
        if (r0.l != 30) goto L13;
        HashMap<String, Object> r3 = r0.p;
        if (r3 == null) goto L13;
        if (r3.containsKey("home_search_result_uid") == false) goto L13;
        if (((Long) this.b.p.get("home_search_result_uid")).longValue() != this.b.b) goto L13;
        r2 = 6;
    L13:
        LinkedHashMap r4 = new LinkedHashMap();
        Object r5 = null;
        HashMap<String, Object> r6 = this.b.p;
        if (r6 == null) goto L17;
        r5 = r6.get("from_recommend_info");
    L17:
        if ((r5 instanceof h1) == false) goto L19;
        r4.put("token", ((h1) r5).a());
    L24:
        r4.put("mini_profile_card_source", this.b.a.getValue() + "");
        v r7 = this.b;
        com.yy.hiyo.channel.base.hiido.b.h(r7.b, r7.c, r2, r4);
        goto L25
    L19:
        String r8 = V();
        if (com.yy.base.utils.r.e(r8) == true) goto L24;
        if (this.b.b != Y().longValue()) goto L24;
        r4.put("token", X());
        r4.put("post_id", r8);
        r4.put("send_post_uid", Y().toString());
        r4.put("post_pg_source", W());
        goto L24
    }

    public static /* synthetic */ void u(l r0, View r1) {
        r0.b0(r1);
    }

    public static /* synthetic */ void v(l r0, Long r1) {
        r0.g0(r1);
    }

    private void v0() {
        if (this.b == null) goto L6;
        String r5 = X();
        v r0 = this.b;
        com.yy.hiyo.channel.base.hiido.b.n(r0.b, r0.c, 1, r5, "");
    L6:
        if (this.l != null) goto L9;
        return;
    L9:
        if (this.m.getMIsNewUi() == false) goto L14;
        FollowView r1 = this.m;
        if (r1 == null) goto L13;
        r1.Ac();
    L13:
        q0();
        return;
    L14:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).yi(this.l.uid, "", "", "", new i(this), new j(this));
        com.yy.hiyo.channel.base.hiido.b.p();
    }

    public static /* synthetic */ void w(l r0, View r1) {
        r0.Z(r1);
    }

    public static /* synthetic */ Unit x(l r0) {
        return r0.i0();
    }

    public static /* synthetic */ void y(l r0, View r1) {
        r0.e0(r1);
    }

    public static /* synthetic */ void z(l r0, View r1) {
        r0.c0(r1);
    }

    protected void A0(boolean r2) {
        ProfileCardOperationView r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = R.drawable.icon_profile_card_flip_disable;
    L8:
        r0.s(r3);
        this.r.u(R.string.btn_bottom_add_flip);
        return;
    L7:
        r3 = R.drawable.icon_profile_card_flip;
        goto L8
    }

    protected void B0() {
        if (com.yy.hiyo.channel.base.e0.h(this.k.a()) == false) goto L5;
        boolean r0 = true;
    L6:
        A0(r0);
        return;
    L5:
        r0 = com.yy.hiyo.channel.base.e0.g(this.k.a());
        goto L6
    }

    protected void C0(int r3) {
        String r4 = ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).JD(r3);
        if (com.yy.base.utils.r.e(r4) == true) goto L8;
        j0 r0 = this.c;
        if (r0 == null) goto L9;
        r0.u0(r4);
        return;
    L9:
        return;
    }

    protected void D0(boolean r2) {
        ProfileCardOperationView r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        r0.s(R.drawable.icon_profile_card_turn_on_mic);
        ProfileCardOperationView r3 = this.n;
        int r1 = R.string.btn_profile_card_bottom_mic_open;
    L8:
        r3.u(r1);
        return;
    L7:
        r0.s(R.drawable.icon_profile_card_turn_off_mic);
        r3 = this.n;
        r1 = R.string.btn_profile_card_bottom_mic_close;
        goto L8
    }

    protected void E0() {
        long r0 = this.b.b;
        long r2 = com.yy.appbase.account.b.n();
        u r1 = this.k;
        if (r0 != r2) goto L5;
        boolean r3 = r1.b();
    L6:
        Boolean r4 = this.i;
        if (r4 != null) goto L9;
    L10:
        D0(r3);
        this.i = Boolean.valueOf(r3);
        return;
    L9:
        if (r4.booleanValue() != r3) goto L10;
        return;
    L5:
        r3 = r1.c();
        goto L6
    }

    protected void F0(UserInfoKS r1) {
        this.l = r1;
    }

    protected void G0(boolean r2) {
        ProfileCardOperationView r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        r0.s(R.drawable.icon_profile_card_video_off);
        ProfileCardOperationView r3 = this.q;
        int r1 = R.string.title_video_off;
    L8:
        r3.u(r1);
        return;
    L7:
        r0.s(R.drawable.icon_profile_card_video_on);
        r3 = this.q;
        r1 = R.string.title_video_on;
        goto L8
    }

    public void H() {
        if (this.c == null) goto L5;
        this.h.g();
    L5:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.C0));
        this.c = null;
    }

    protected void H0() {
        if (com.yy.hiyo.channel.base.e0.h(this.k.a()) == false) goto L5;
        boolean r0 = true;
    L6:
        Boolean r1 = this.j;
        if (r1 != null) goto L9;
    L10:
        G0(r0);
        this.j = Boolean.valueOf(r0);
        return;
    L9:
        if (r1.booleanValue() != r0) goto L10;
        return;
    L5:
        r0 = com.yy.hiyo.channel.base.e0.g(this.k.a());
        goto L6
    }

    protected HorFunctionListView.b I() {
        this.r = new ProfileCardOperationView(this.a);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, x0.d(R.dimen.profile_card_operation_view_height));
        HorFunctionListView.b r1 = HorFunctionListView.b.b(this.a).c(this.r, r0).a();
        r1.d().setOnClickListener(new h(this));
        B0();
        return r1;
    }

    protected HorFunctionListView.b J() {
        if (this.n != null) goto L6;
        this.n = new ProfileCardOperationView(this.a);
    L6:
        if (this.n.getParent() != null) goto L8;
    L13:
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, x0.d(R.dimen.profile_card_operation_view_height));
        HorFunctionListView.b r1 = HorFunctionListView.b.b(this.a).c(this.n, r0).a();
        r1.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.base.a(this));
        E0();
        return r1;
    L8:
        if ((this.n.getParent() instanceof ViewGroup) == false) goto L13;
        ((ViewGroup) this.n.getParent()).removeView(this.n);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        goto L13
    }

    protected HorFunctionListView.b K(@DrawableRes int r3, @StringRes int r4, View.OnClickListener r5) {
        ProfileCardOperationView r0 = new ProfileCardOperationView(this.a);
        r0.s(r3);
        r0.u(r4);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, x0.d(R.dimen.profile_card_operation_view_height));
        HorFunctionListView.b r7 = HorFunctionListView.b.b(this.a).c(r0, r6).a();
        r7.d().setOnClickListener(r5);
        return r7;
    }

    protected HorFunctionListView.b L() {
        this.q = new ProfileCardOperationView(this.a);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, x0.d(R.dimen.profile_card_operation_view_height));
        HorFunctionListView.b r1 = HorFunctionListView.b.b(this.a).c(this.q, r0).a();
        r1.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.base.g(this));
        H0();
        return r1;
    }

    protected void M(RelationInfo r2) {
        if (com.yy.base.utils.network.g.N(this.a) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L7:
        if (r2.isFollow() == true) goto L9;
        t0();
        return;
    L9:
        v0();
    }

    protected void N() {
        com.yy.hiyo.cp.base.a r0 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class);
        v r1 = this.b;
        r0.uz(r1.b, r1.d, new d(this));
    }

    protected void O() {
    }

    protected void P() {
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(this.b.b, new k(this));
    }

    public void Q() {
        if (this.g != null) goto L5;
        return;
    L5:
        ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).at(this.b.b, new c(this));
    }

    public void R() {
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.b.b);
        if (r1.ver <= 0) goto L5;
        F0(r1);
        return;
    L5:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(this.b.b, new b(this));
    }

    protected com.yy.hiyo.channel.base.service.j S() {
        return null;
    }

    protected int T() {
        return 10;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public void a() {
        l0();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public void c() {
        O();
        k0();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean d() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public t i() {
        t r0 = new t();
        if (this.b.b != com.yy.appbase.account.b.n()) goto L6;
        r0.a = false;
    L22:
        return r0;
    L6:
        if (com.yy.base.utils.r.e(this.b.e) == true) goto L10;
        v r1 = this.b;
        if (r1.e.equals(r1.c) == true) goto L10;
    L20:
        r0.a = true;
        r0.b = R.drawable.ic_report;
        View.OnClickListener r2 = new com.yy.hiyo.channel.component.profile.profilecard.base.d(this);
    L21:
        r0.f = r2;
    L10:
        if (this.b.j.getRole() >= 10) goto L12;
    L13:
        v r3 = this.b;
        if (r3.n == false) goto L20;
        if (r3.h.getRole() > 5) goto L18;
    L19:
        r0.a = true;
        r0.b = R.drawable.icon_profile_setting;
        r2 = new com.yy.hiyo.channel.component.profile.profilecard.base.c(this);
        goto L21
    L18:
        if (this.b.j.getRole() <= this.b.h.getRole()) goto L20;
    L12:
        if (this.b.j.getRole() > this.b.h.getRole()) goto L19;
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public v k() {
        return this.b;
    }

    protected void k0() {
        n0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a(this);
        this.f.d();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean l() {
        if (this.b.b == com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    protected void l0() {
        n0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    public void m0() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.B0));
        this.h.x(this.c);
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        if (r2.a == com.yy.framework.core.e.r) goto L5;
        return;
    L5:
        if (this.c == null) goto L9;
        this.h.a();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<com.yy.hiyo.channel.base.bean.m1> r7) {
        if (r7 == null) goto L9;
        Iterator<com.yy.hiyo.channel.base.bean.m1> r8 = r7.iterator();
    L5:
        if (r8.hasNext() == false) goto L9;
        com.yy.hiyo.channel.base.bean.m1 r0 = r8.next();
        if (r0.b != this.b.b) goto L5;
    L10:
        u r9 = this.k;
        if (r0 == null) goto L13;
        long r1 = r0.c;
    L14:
        r9.f(r1);
        E0();
        H0();
        B0();
        return;
    L13:
        r1 = 0;
    L9:
        r0 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> p() {
        ArrayList r0 = new ArrayList(2);
        if (this.b.b != com.yy.appbase.account.b.n()) goto L5;
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r1 = new com.yy.hiyo.channel.component.profile.profilecard.widget.b(this.a);
        this.p = r1;
        r1.s(R.string.title_profile_card_fans);
        HorFunctionListView.b r2 = HorFunctionListView.b.b(this.a).b(this.p, -1, -2).a();
        r2.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.base.e(this));
        r0.add(r2);
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r3 = new com.yy.hiyo.channel.component.profile.profilecard.widget.b(this.a);
        this.o = r3;
        r3.s(R.string.title_profile_card_followers);
        HorFunctionListView.b r4 = HorFunctionListView.b.b(this.a).b(this.o, -1, -2).a();
        r4.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.base.f(this));
        r0.add(r4);
    L5:
        return r0;
    }

    protected void r0(String r2, long r3, com.yy.hiyo.channel.base.service.j r5) {
        r5.r3().z5(r2, r3, new g(this, r2));
    }

    protected void s0(long r3, ChannelInfo r5) {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r5.getChannelId()).E3().t6(r3, new e(this, r5));
    }

    protected void u0(long r3, com.yy.hiyo.channel.base.service.j r5) {
        if (r5.s3() == null) goto L6;
        ((m1) ServiceManagerProxy.getService(m1.class)).qg(r3, new f(this, r3, r5));
        return;
    }

    public void w0(p r1) {
        this.d = r1;
    }

    public void x0(q r1) {
        this.g = r1;
    }

    public void y0(n0 r1) {
        this.f = r1;
    }

    public void z0() {
        Context r0 = this.a;
        if ((r0 instanceof Activity) == true) goto L5;
    L12:
        com.yy.base.logger.m.d("AbsProfileCardManager", "show illegal context: %s", new Object[]{this.a});
        return;
    L5:
        if (((Activity) r0).isFinishing() == true) goto L12;
        if (this.c == null) goto L10;
        H();
    L10:
        this.c = new j0(this.a, this, new a(this));
        m0();
    }
}
