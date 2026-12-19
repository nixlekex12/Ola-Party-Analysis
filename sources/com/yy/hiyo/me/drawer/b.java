package com.yy.hiyo.me.drawer;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.service.l0;
import com.yy.appbase.service.t;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.plugins.family.base.s;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.me.drawer.wallet.WalletEntry;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import java.util.concurrent.TimeUnit;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.ELinkOpenType;
import net.ihago.money.api.privilegemall.GetEntranceConfigReq;
import net.ihago.money.api.privilegemall.GetEntranceConfigRes;
import net.ihago.money.api.usercard.ECardType;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.framework.core.k implements p, com.yy.hiyo.share.base.f {
    protected l a;
    i b;
    protected DrawerEntryHandler c;
    private WalletEntry d;

    class a extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.q> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        private void b(com.yy.hiyo.channel.plugins.family.base.q r4) {
            com.yy.base.logger.m.l("DrawerController", "toFamilyHomePage hadJoin: %b, new: %b", new Object[]{Boolean.valueOf(r4.b()), Boolean.valueOf(r4.c())});
            if (r4.c() == false) goto L5;
            s r0 = new s(r4.a().b());
            r0.f("5");
            ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).Gp(r0);
            return;
        L5:
            b.tO(this.a, r4.a().b());
        }

        private void c(com.yy.hiyo.channel.plugins.family.base.q r4) {
            com.yy.base.logger.m.l("DrawerController", "toFamilySquare hadJoin: %b, new: %b", new Object[]{Boolean.valueOf(r4.b()), Boolean.valueOf(r4.c())});
            if (r4.c() == false) goto L5;
            Message r5 = Message.obtain();
            r5.what = com.yy.hiyo.channel.b.H;
            v.r().v(r5);
            return;
        L5:
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.Q());
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, @Nullable Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.q) r1, r2);
        }

        public void a(com.yy.hiyo.channel.plugins.family.base.q r5, @Nullable Object... r6) {
            if (r5.b() == false) goto L5;
            b(r5);
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "personal_center_family_entry_click");
            String r8 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r7.p("is_family", r8));
            return;
        L5:
            c(r5);
            r7 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "personal_center_family_entry_click");
            r8 = "2";
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.me.drawer.b$b, reason: collision with other inner class name */
    class C2083b implements y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.l a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: com.yy.hiyo.me.drawer.b$b$a */
        class a implements d1.f {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ C2083b b;

            a(C2083b r1, ChannelDetailInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(String r1, int r2, String r3, Exception r4) {
                com.yy.base.logger.m.d("DrawerController", "getRoleService error=$errorCode, msg=$errorTips, cid=$channelId", new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(String r2, int r3) {
                Message r4 = Message.obtain();
                r4.what = com.yy.appbase.a.d.s;
                r4.obj = this.a;
                r4.arg1 = r3;
                v.r().v(r4);
            }
        }

        C2083b(b r1, com.yy.hiyo.channel.base.l r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r1, int r2, String r3, Exception r4) {
            com.yy.base.logger.m.d("DrawerController", "getChannelDetailInfo error=$errorCode, msg=$errorTips, cid=$channelId", new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r3, ChannelDetailInfo r4) {
            com.yy.base.logger.m.l("DrawerController", "getChannelDetailInfo: " + r4.toString(), new Object[0]);
            this.a.tm(this.b).t3().wd(new a(this, r4));
        }
    }

    class c implements com.yy.appbase.callback.b<com.yy.hiyo.coins.base.b> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.coins.base.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            this.a.xO().ad(((com.yy.hiyo.coins.base.g) this.a.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).CL());
        }

        public void a(com.yy.hiyo.coins.base.b r2, Object... r3) {
            this.a.xO().ad(((com.yy.hiyo.coins.base.g) this.a.getServiceManager().U(com.yy.hiyo.coins.base.g.class)).CL());
        }
    }

    class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.base.logger.m.l("DrawerController", "checkFamilyRedPoint onFail errCode %s, msg %s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(Boolean r9, Object... r10) {
            long r3 = com.yy.base.utils.d1.n("KEY_FAMILY_CREATE_PERMIT_RED_POINT" + com.yy.appbase.account.b.n(), 0);
            com.yy.base.logger.m.l("DrawerController", "checkFamilyRedPoint hasPermit %s, lastShowTime %s", new Object[]{r9, Long.valueOf(r3)});
            if (r9.booleanValue() == true) goto L5;
            return;
        L5:
            if (r3 > 0) goto L7;
        L8:
            this.a.a.setFamilyRedPoint(0);
            com.yy.base.utils.d1.x("KEY_FAMILY_CREATE_PERMIT_RED_POINT" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
            return;
        L7:
            if ((System.currentTimeMillis() - r3) <= TimeUnit.HOURS.toMillis(72)) goto L8;
        }
    }

    class e extends com.yy.hiyo.proto.callback.k<GetEntranceConfigRes> {
        final /* synthetic */ b g;

        e(b r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("DrawerController", "getPrivilegeMallEntranceConfigRes failed %s, %d", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        public void x(@NonNull GetEntranceConfigRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            l r3 = this.g.a;
            if (r3 == null) goto L6;
            r3.cd(r1.has_red_point.booleanValue());
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.sendMessage(com.yy.framework.core.d.MSG_SHOW_PROFILE_SHARE, 12, -1, "drawer");
        }
    }

    class g implements l0 {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.l0
        public void m(boolean r2, boolean r3) {
            l r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.gd(r3, r2);
            return;
        }
    }

    public b(com.yy.framework.core.m r2) {
        super(r2);
        z.i().p(a0.A, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.h, this);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(com.yy.appbase.notify.a.P0, this);
        this.b = new i();
        this.c = new DrawerEntryHandler();
        CO();
    }

    private void AO(String r3) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        C2083b r1 = new C2083b(this, r0, r3);
        r0.tm(r3).x().zb(r1);
    }

    private static void BO(String r2) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", r2));
    }

    private void CO() {
        if (com.yy.base.g.o == false) goto L6;
        ((com.yy.hiyo.me.base.a) ServiceManagerProxy.getService(com.yy.hiyo.me.base.a.class)).k().getTabStatus().getRedDotData().setRedDotCount(com.yy.hiyo.me.a.a.e());
        return;
    }

    private void EO(UserInfoKS r2) {
        l r0 = this.a;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.kd(r2);
        return;
    L8:
        return;
    }

    static /* synthetic */ void tO(b r0, String r1) {
        r0.AO(r1);
    }

    private void uO() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Us(new d(this));
    }

    @Nullable
    private String vO() {
        com.yy.hiyo.me.base.ola.a r0 = (com.yy.hiyo.me.base.ola.a) getServiceManager().U(com.yy.hiyo.me.base.ola.a.class);
        if (r0.k3().getData() == null) goto L5;
        ActivityBannerInfo r1 = r0.k3().getData().info;
    L7:
        if (r1 != null) goto L9;
        return "";
    L9:
        String r2 = r1.act_extra_infos.get("link_open_type");
        com.yy.base.logger.m.l("DrawerController", "getActivityBannerExtraUrl openType %s, linkUrl %s", new Object[]{r2, r1.link_url});
        if (p1.k(r2, "" + ELinkOpenType.ELinkOpenTypeNormalURL.getValue()) == true) goto L12;
    L19:
        return "";
    L12:
        if (com.yy.base.utils.r.e(r1.link_url) == true) goto L19;
        if (r1.link_url.contains("?") == false) goto L16;
        String r3 = "%s&%s";
    L18:
        return p1.p(r3, new Object[]{r1.link_url, UriProvider.e()});
    L16:
        r3 = "%s?%s";
        goto L18
    L5:
        r1 = null;
        goto L7
    }

    private void wO() {
        ((t) getServiceManager().U(t.class)).Ib();
    }

    private void yO() {
        ((g0) getServiceManager().U(g0.class)).VF(new g(this));
    }

    private void zO() {
        long r0 = com.yy.base.utils.d1.n("home_mine_privilege_mall_last_click_ts", 0);
        GetEntranceConfigReq r1 = new GetEntranceConfigReq.Builder().last_click_ts(Long.valueOf(r0)).build();
        com.yy.hiyo.proto.r.o().H(r1, new e(this));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public String A(int r3) {
        return ((t) getServiceManager().U(t.class)).JD(r3);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void C9() {
        sendMessage(com.yy.hiyo.game.a.a);
    }

    protected void DO(int r6) {
        if (com.yy.appbase.account.b.n() <= 0) goto L19;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        EO(r0);
        if (com.yy.appbase.account.b.r() == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r0.job) == true) goto L11;
        if (TextUtils.isEmpty(r0.hometown) == true) goto L11;
        return;
    L11:
        if (com.yy.base.utils.d1.g("update_profile_tip_show", true) == false) goto L22;
        l r2 = this.a;
        if (r2 == null) goto L15;
        r2.setUpdateProfileTipVisibility(0);
    L15:
        com.yy.base.utils.d1.u("update_profile_tip_show", true);
        if (r6 != 1) goto L23;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show").p("element_id", "10002 "));
        return;
    L23:
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Ea(r r5) {
        com.yy.base.utils.d1.x("home_mine_privilege_mall_last_click_ts", System.currentTimeMillis() / 1000);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r5.a();
        r0.enableTranslucent = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.n));
        BO("priviliege_shop_click");
    }

    protected void FO() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 == null) goto L13;
        com.yy.base.logger.m.l("DrawerController", "updateViewByLoginType loginType=%d", new Object[]{Integer.valueOf(r0.loginType)});
        if (r0.loginType != 10) goto L9;
        l r1 = this.a;
        if (r1 == null) goto L14;
        r1.pd(true);
        return;
    L14:
        return;
    L9:
        l r2 = this.a;
        if (r2 == null) goto L16;
        r2.pd(false);
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Hi() {
        com.yy.base.logger.m.l("DrawerController", "click to show setting window", new Object[0]);
        BO("settings_but_click");
        sendMessage(com.yy.framework.core.d.SHOW_WINDOW_SETTING);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void IG() {
        sendMessage(com.yy.framework.core.d.OPEN_QUICK_GAME);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void JK() {
        sendMessage(com.yy.hiyo.im.m.h);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "friend_click"));
        BO("friends_but_click");
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Lp() {
        String r0 = x0.k(R.string.short_tips_rules_and_policies);
        BO("rules_policies_click");
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.T0("myMenu"), r0);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Mn() {
        boolean r1 = true;
        boolean r0 = !com.yy.hiyo.coins.base.c.d();
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "wallet_click");
        if (r0 == false) goto L5;
        String r3 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("if_coin_tip", r3));
        String r4 = vO();
        com.yy.base.logger.m.l("DrawerController", "onRechargeClick jumpUrl %s", new Object[]{r4});
        if (p1.E(r4) == false) goto L13;
        Message r5 = Message.obtain();
        Bundle r6 = new Bundle();
        r6.putInt("fromType", 1);
        r5.setData(r6);
        r5.what = com.yy.appbase.a.f;
        if (com.yy.hiyo.coins.base.c.d() == true) goto L11;
        com.yy.hiyo.coins.base.c.i();
    L12:
        com.yy.hiyo.wallet.base.pay.bean.e r7 = new com.yy.hiyo.wallet.base.pay.bean.e();
        r7.b(r1);
        r5.obj = r7;
        sendMessage(r5);
        return;
    L11:
        r1 = false;
        goto L12
    L13:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r4);
        return;
    L5:
        r3 = "2";
        goto L6
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void NF(j r5) {
        if (r5.f() == false) goto L6;
        this.c.x(r5, 0);
        return;
    L6:
        if (r5.c() != ECardType.CARD_TYPE_PAY_LEVEL.getValue()) goto L10;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60070400");
        String r1 = "personal_center_pg_vip_click";
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("event", r1));
    L12:
        ((i0) getServiceManager().U(i0.class)).nO(r5.g());
        return;
    L10:
        if (r5.c() != ECardType.CARD_TYPE_NOBLE.getValue()) goto L12;
        r0 = com.yy.yylite.commonbase.hiido.a.o().d("60070400");
        r1 = "personal_center_pg_noble_click";
        goto L8
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void RC() {
        DO(1);
        wO();
        this.b.f(this.a);
        this.b.e(this.a);
        yO();
        com.yy.hiyo.coins.base.g r1 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        if (r1 == null) goto L6;
        r1.Q4(new c(this));
    L6:
        if (this.a == null) goto L8;
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).nu(3);
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).os(3, this.a.getAdContainer(), false);
    L8:
        this.c.w();
        if (this.d != null) goto L11;
        this.d = new WalletEntry(xO(), this);
    L11:
        this.d.q();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "coin_shop_show"));
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.m.getTest()) == false) goto L14;
        zO();
    L14:
        uO();
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Ue() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.r1();
        r0.isShowBackBtn = true;
        r0.isFullScreen = false;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        r0.title = x0.k(R.string.user_level_page_title);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 != null) goto L5;
        return;
    L5:
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 != null) goto L8;
        return;
    L8:
        BO("user_level_click");
        r2.loadUrl(r0);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Vm(j r3) {
        if (r3.f() == false) goto L5;
        this.c.x(r3, 1);
        return;
    L5:
        String r0 = r3.l();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        r0 = r3.g();
    L8:
        ((i0) getServiceManager().U(i0.class)).nO(r0);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void W4() {
        sendMessage(com.yy.framework.core.d.SHOW_ENV_SETTINGS_WINDOW);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void Xc() {
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).bB(3);
        WalletEntry r0 = this.d;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void am() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.z1();
        r0.enableTranslucent = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "earn_diamond_click").p("earn_diamond_status", this.c.r()));
        this.c.u();
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "profile_share";
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void dh() {
        sendMessage(com.yy.hiyo.mixmodule.base.b.g, -1, 3);
        if (TextUtils.isEmpty(com.yy.base.utils.d1.p("key_customer_service_url" + com.yy.appbase.account.b.n(), "")) == true) goto L5;
        int r0 = 1;
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "Help_Center_click").p("if_red_point", String.valueOf(r0)));
        return;
    L5:
        r0 = 2;
        goto L6
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void eg() {
        com.yy.base.logger.m.l("DrawerController", "open profile window:%s", new Object[]{String.valueOf(com.yy.appbase.account.b.n())});
        if (this.a.getUpdateProfileTipVisibility() != 0) goto L5;
        this.a.setUpdateProfileTipVisibility(8);
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(com.yy.appbase.account.b.n()));
        r0.setHadShowTip(Boolean.TRUE);
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.m()));
        r0.setSource(0);
        sendMessage(com.yy.hiyo.user.base.e.z, 0, -1, r0);
        com.yy.base.utils.d1.u("update_profile_tip_show", false);
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "head_click"));
        return;
    L5:
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setUid(Long.valueOf(com.yy.appbase.account.b.n()));
        r1.setHadShowTip(Boolean.FALSE);
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.m()));
        r1.setSource(0);
        sendMessage(com.yy.hiyo.user.base.e.z, 0, -1, r1);
        goto L6
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void h0() {
        sendMessage(com.yy.hiyo.mixmodule.base.b.g, -1, 3);
        BO("feedback_but_click");
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void kh(String r3) {
        ((i0) getServiceManager().U(i0.class)).nO(r3);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void ms() {
        u.X(new f(this), 250);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        super.notify(r5);
        int r0 = r5.a;
        if (r0 != a0.A) goto L6;
        DO(0);
        return;
    L6:
        if (r0 != com.yy.framework.core.e.s) goto L12;
        this.c.v();
        WalletEntry r6 = this.d;
        if (r6 == null) goto L10;
        r6.o();
    L10:
        ServiceManagerProxy.c().d(com.yy.hiyo.me.base.ola.a.class, new com.yy.hiyo.me.drawer.a());
        return;
    L12:
        if (r0 != com.yy.framework.core.e.q) goto L15;
        FO();
        this.b.g(this.a);
        return;
    L15:
        if (r0 != com.yy.framework.core.e.h) goto L20;
        CO();
        l r7 = this.a;
        if (r7 == null) goto L33;
        r7.dd();
        return;
    L33:
        return;
    L20:
        if (r0 != com.yy.framework.core.e.i) goto L23;
        this.c.G();
        return;
    L23:
        if (r0 != com.yy.appbase.notify.a.P0) goto L36;
        Object r8 = r5.b;
        if ((r8 instanceof Long) == true) goto L27;
        return;
    L27:
        if (((Long) r8).longValue() != 14) goto L38;
        this.b.d(this.a);
        return;
    L38:
        return;
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void oA() {
        ((com.yy.hiyo.wallet.base.g) HgRouter.g(com.yy.hiyo.wallet.base.g.class)).P8(2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "ad_remove_button_click"));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void ol() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.mixmodule.base.b.g;
        r0.arg1 = -1;
        r0.arg2 = 9;
        Bundle r1 = new Bundle();
        r1.putInt("reportBug", 1);
        r0.setData(r1);
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void uN() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.J0();
        r0.useYYJsInterface = true;
        r0.usePageTitle = true;
        r0.enableTranslucent = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "privilegepack_button_click"));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void us() {
        com.yy.base.logger.m.l("DrawerController", "SHOW_LOGIN_WINDOW", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_BASE_LOGIN_OPEN_WINDOW;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_source", 4);
        r0.setData(r1);
        sendMessage(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025097").p("function_id", "login"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "login_click"));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void vI() {
        com.yy.base.utils.d1.y("key_family_red_point_time" + com.yy.appbase.account.b.n(), "1");
        i r0 = this.b;
        if (r0 == null) goto L5;
        r0.h(this.a);
    L5:
        com.yy.hiyo.channel.plugins.family.base.n r1 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
        if (r1 != null) goto L8;
        return;
    L8:
        r1.YD(true, new a(this));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void vJ() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.h();
        r0.disablePullRefresh = true;
        r0.usePageTitle = true;
        r0.title = x0.k(R.string.title_drawer_fans_club);
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "personal_enter_click"));
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void w4() {
        sendMessage(com.yy.framework.core.d.MSG_SHARE_LIST);
        BO("Invite_friends_click");
    }

    @Override // com.yy.hiyo.me.drawer.p
    public void wB() {
        com.yy.hiyo.coins.base.f.b(getServiceManager(), "sidebar");
        this.b.i(this.a);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "coin_shop_click");
        if (this.a.getCoinsMallRedPointShow() == false) goto L5;
        int r1 = 1;
    L6:
        r0.p("if_red_point", String.valueOf(r1));
        com.yy.yylite.commonbase.hiido.i.O(r0);
        return;
    L5:
        r1 = 2;
        goto L6
    }

    public l xO() {
        if (this.a != null) goto L6;
        this.a = new l(this.mContext, this, this.c);
        DO(1);
        FO();
    L6:
        return this.a;
    }
}
