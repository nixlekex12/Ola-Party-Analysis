package com.yy.hiyo.channel.component.contribution;

import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.contribrank.ContribNotify;
import net.ihago.money.api.contribrank.DayContribNotify;
import net.ihago.money.api.contribrank.TopUsersUpdatedNotify;
import net.ihago.money.api.contribrank.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class GiftContributionPresenter extends BaseChannelPresenter implements i, com.yy.hiyo.mvp.base.j.a, com.yy.hiyo.channel.cbase.context.e {
    private com.yy.hiyo.channel.component.contribution.b h;
    private com.yy.hiyo.channel.component.contribution.c i;
    private g j;
    private GiftContributionView k;
    private String l;
    private boolean m;
    private Long n;
    private com.yy.hiyo.channel.component.contribution.rolling.e o;
    private com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.contribution.a> p;
    private com.yy.appbase.degrade.c<com.yy.hiyo.channel.component.contribution.a> q;
    private j r;

    class a extends com.yy.appbase.degrade.d<com.yy.hiyo.channel.component.contribution.a> {
        final /* synthetic */ GiftContributionPresenter a;

        a(GiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((com.yy.hiyo.channel.component.contribution.a) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.channel.component.contribution.a> d(@NotNull List<? extends com.yy.hiyo.channel.component.contribution.a> r1, float r2, int r3, int r4) {
            return null;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((com.yy.hiyo.channel.component.contribution.a) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((com.yy.hiyo.channel.component.contribution.a) r1);
        }

        public boolean h(com.yy.hiyo.channel.component.contribution.a r1) {
            return false;
        }

        public void i(com.yy.hiyo.channel.component.contribution.a r2) {
            GiftContributionPresenter.lf(this.a, r2);
        }

        @NotNull
        public DiscardResult j(com.yy.hiyo.channel.component.contribution.a r1, float r2, int r3, int r4) {
            return DiscardResult.NONE;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ GiftContributionPresenter a;

        b(GiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            GiftContributionPresenter.mf(this.a, UriProvider.D());
        }
    }

    class c implements a0 {
        List<Long> a;
        final /* synthetic */ List b;
        final /* synthetic */ GiftContributionPresenter c;

        c(GiftContributionPresenter r1, List r2) {
            this.c = r1;
            this.b = r2;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r9, List<UserInfoKS> r10) {
            if (this.c.isDestroyed() == false) goto L5;
            return;
        L5:
            if (r10 != null) goto L7;
            return;
        L7:
            if (this.a == null) goto L30;
            ArrayList r11 = new ArrayList();
            Iterator<Long> r0 = this.a.iterator();
        L10:
            if (r0.hasNext() == false) goto L18;
            long r1 = r0.next().longValue();
            Iterator<UserInfoKS> r3 = r10.iterator();
        L13:
            if (r3.hasNext() == false) goto L10;
            UserInfoKS r4 = r3.next();
            if (r4.uid != r1) goto L13;
            r11.add(r4.avatar);
            goto L13
        L18:
            if (GiftContributionPresenter.nf(this.c) != null) goto L20;
            return;
        L20:
            if (GiftContributionPresenter.pf(this.c) == true) goto L32;
            GiftContributionPresenter.nf(this.c).setTopAvatar(r11);
            return;
        L32:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class d implements j {
        final /* synthetic */ GiftContributionPresenter a;

        d(GiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.contribution.j
        public void b(long r1, String r3) {
        }

        @Override // com.yy.hiyo.channel.component.contribution.j
        public void c(long r2, List<Long> r4) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            GiftContributionPresenter.qf(this.a, r2);
            GiftContributionPresenter.rf(this.a, r4);
        }
    }

    class e implements h {
        final /* synthetic */ GiftContributionPresenter a;

        e(GiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.contribution.h
        public void onError(int r1, String r2) {
        }

        @Override // com.yy.hiyo.channel.component.contribution.h
        public void u1(long r6) {
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r6 != 0) goto L10;
            m.l("GiftContributionPresenter", "getWeekContributions num 0", new Object[0]);
            if (GiftContributionPresenter.nf(this.a) == null) goto L16;
            GiftContributionPresenter.nf(this.a).setVisibility(8);
            return;
        L16:
            return;
        L10:
            m.l("GiftContributionPresenter", "getWeekContributions num:" + r6, new Object[0]);
            if (GiftContributionPresenter.nf(this.a) != null) goto L13;
            return;
        L13:
            if (GiftContributionPresenter.pf(this.a) == true) goto L19;
            GiftContributionPresenter.nf(this.a).setVisibility(0);
            return;
        }
    }

    public GiftContributionPresenter() {
        this.n = -1L;
        this.p = null;
        this.q = new a(this);
        this.r = new d(this);
    }

    private /* synthetic */ void Af(com.yy.hiyo.channel.cbase.context.c r1) {
        yf(r1);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    private void Bf() {
        new com.yy.appbase.ui.webview.a(getMvpContext().getContext());
        int r0 = a1.f().e() / 4;
        Cf(UriProvider.E() + "&roomId=" + this.l);
    }

    private void Cf(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = x0.b(R.color.transparent);
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r0);
    }

    private void Ef(long r6) {
        if (this.n.longValue() != (-1)) goto L5;
        com.yy.hiyo.channel.component.contribution.a r0 = new com.yy.hiyo.channel.component.contribution.a(r6, r6);
    L6:
        com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.contribution.a> r1 = vf();
        com.yy.hiyo.channel.component.contribution.rolling.e r2 = this.o;
        if (r2 == null) goto L9;
        int r3 = r2.o();
    L10:
        r1.a(r0, r3);
        this.n = Long.valueOf(r6);
        return;
    L9:
        r3 = 0;
        goto L10
    L5:
        r0 = new com.yy.hiyo.channel.component.contribution.a(this.n.longValue(), r6);
        goto L6
    }

    private void Ff(com.yy.hiyo.channel.component.contribution.a r7) {
        if (this.k != null) goto L5;
        return;
    L5:
        if (this.m == true) goto L23;
        m.l("GiftContributionPresenter", "收到贡献值广播 step4 " + r7.a(), new Object[0]);
        if (r7.a().longValue() <= 0) goto L12;
        if (this.k.getVisibility() == 0) goto L12;
        this.k.setVisibility(0);
    L12:
        if (r7.b().longValue() != 0) goto L14;
    L19:
        this.o.j(uf(r7.a()));
    L20:
        this.k.setGiftContributeNum(uf(r7.a()));
        this.k.E();
        return;
    L14:
        if (r7.b().equals(r7.a()) == true) goto L19;
        if (uf(r7.b()).equals(uf(r7.a())) == true) goto L20;
        this.o.i(r7.b().longValue(), r7.a().longValue());
        goto L20
    }

    private void Gf(List<Long> r3) {
        if (r3 != null) goto L4;
    L8:
        GiftContributionView r4 = this.k;
        if (r4 != null) goto L11;
        return;
    L11:
        if (this.m == true) goto L15;
        r4.setTopAvatar(null);
        return;
    L15:
        return;
    L4:
        if (r3.size() == 0) goto L8;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r3, new c(this, r3));
    }

    public static /* synthetic */ void jf(GiftContributionPresenter r0, com.yy.hiyo.channel.cbase.context.c r1) {
        r0.Af(r1);
    }

    public static /* synthetic */ void kf(GiftContributionPresenter r0) {
        r0.zf();
    }

    static /* synthetic */ void lf(GiftContributionPresenter r0, com.yy.hiyo.channel.component.contribution.a r1) {
        r0.Ff(r1);
    }

    static /* synthetic */ void mf(GiftContributionPresenter r0, String r1) {
        r0.Cf(r1);
    }

    static /* synthetic */ GiftContributionView nf(GiftContributionPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ boolean pf(GiftContributionPresenter r0) {
        return r0.m;
    }

    static /* synthetic */ void qf(GiftContributionPresenter r0, long r1) {
        r0.Ef(r1);
    }

    static /* synthetic */ void rf(GiftContributionPresenter r0, List r1) {
        r0.Gf(r1);
    }

    private void sf(@Nullable View r2) {
        if (ff() == true) goto L5;
        return;
    L5:
        if (r2 != null) goto L8;
        r2 = bf().m(R.id.giftContributeHolder);
    L8:
        if (this.k == null) goto L10;
        return;
    L10:
        if ((r2 instanceof GiftContributionView) == false) goto L14;
        com.yy.hiyo.channel.cbase.utils.a.a(r2.getClass());
        GiftContributionView r3 = (GiftContributionView) r2;
        this.k = r3;
        r3.setRoomId(this.l);
        this.k.setPresenter(this);
        return;
    }

    private String uf(Long r10) {
        if (r10.longValue() >= 1000) goto L5;
    L7:
        long r0 = r10.longValue();
        long r1 = r10.longValue();
        if (r0 < 1000000) goto L12;
        double r2 = new BigDecimal(r1 / 1000000.0d).setScale(1, 4).doubleValue();
        StringBuilder r11 = new StringBuilder();
        r11.append(String.valueOf(r2));
        int r3 = R.string.tips_contribution_m;
    L10:
        r11.append(x0.k(r3));
        return r11.toString();
    L12:
        if (r1 != 0) goto L15;
        return "";
    L15:
        return String.valueOf(r10);
    L5:
        if (r10.longValue() >= 1000000) goto L7;
        double r4 = new BigDecimal(r10.longValue() / 1000.0d).setScale(1, 4).doubleValue();
        r11 = new StringBuilder();
        r11.append(String.valueOf(r4));
        r3 = R.string.tips_contribution_k;
        goto L10
    }

    private com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.contribution.a> vf() {
        if (this.p != null) goto L6;
        this.p = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("contribution", this.q);
    L6:
        return this.p;
    }

    private void xf(String r3) {
        this.h.b(r3, new e(this));
    }

    private void yf(com.yy.hiyo.channel.cbase.context.c r8) {
        sf(null);
        if (this.k != null) goto L5;
        GiftContributionView r0 = new GiftContributionView(r8.getContext());
        this.k = r0;
        r0.setPresenter(this);
    L5:
        this.k.setRoomId(this.l);
        GiftContributionView r9 = this.k;
        if (r9 == null) goto L9;
        this.o = new com.yy.hiyo.channel.component.contribution.rolling.e(r9.getGiftRollingTv(), this.k.getGiftUnitTv(), this.k.getGiftContributeTv(), this.k.getBigTv(), new com.yy.hiyo.channel.component.contribution.e(this));
        return;
    }

    private /* synthetic */ void zf() {
        GiftContributionView r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.m == true) goto L9;
        r0.D();
        return;
    }

    public void Df(boolean r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.channel.component.contribution.i
    public void Ne() {
        new b(this);
        Bf();
        RoomTrack.INSTANCE.giftContributionClick(this.l);
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public void h0(Object r8) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if ((r8 instanceof ContribNotify) == false) goto L42;
        int r0 = 0;
        m.l("GiftContributionPresenter", "收到贡献值广播 step1", new Object[0]);
        ContribNotify r9 = (ContribNotify) r8;
        Uri r1 = r9.uri;
        DayContribNotify r3 = r9.day_notify;
        if (r1 != Uri.UriDayContribNotify) goto L14;
        if (r3 == null) goto L14;
        m.l("GiftContributionPresenter", "收到贡献值广播 step2", new Object[0]);
        long r4 = r3.contributions.longValue();
        if (this.i == null) goto L43;
        m.l("GiftContributionPresenter", "收到贡献值广播 step3", new Object[0]);
        Ef(r4);
        return;
    L43:
        return;
    L14:
        if (r1 != Uri.UriTopUsersUpdatedNotify) goto L27;
        TopUsersUpdatedNotify r10 = r9.top_updated_notify;
        if (r10 == null) goto L45;
        ContributionDataManager.Instance.clear();
        List<Long> r2 = r10.top_day_uids;
        m.l("GiftContributionPresenter", "收到贡献榜用户变化:" + r2, new Object[0]);
        List<Long> r11 = r10.top_week_uids;
        Gf(r2);
        if (r2 == null) goto L22;
        int r5 = r2.size();
        int r6 = 0;
    L20:
        if (r6 >= r5) goto L22;
        ContributionDataManager.Instance.addDayTopUser(r2.get(r6).longValue(), r6);
        r6 = r6 + 1;
    L22:
        if (r11 == null) goto L46;
        int r7 = r11.size();
    L24:
        if (r0 >= r7) goto L51;
        ContributionDataManager.Instance.addWeekTopUser(r11.get(r0).longValue(), r0);
        r0 = r0 + 1;
        goto L24
    L51:
        return;
    L46:
        return;
    L45:
        return;
    L27:
        if (r1 == Uri.UriWeekContribNotify) goto L29;
        return;
    L29:
        if (r9.week_notify.contributions.longValue() == 0) goto L35;
        GiftContributionView r12 = this.k;
        if (r12 != null) goto L33;
        return;
    L33:
        if (this.m == true) goto L49;
    L38:
        r12.setVisibility(r0);
        return;
    L49:
        return;
    L35:
        r12 = this.k;
        if (r12 == null) goto L50;
        r0 = 8;
        goto L38
    L50:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(final com.yy.hiyo.channel.cbase.context.c r3) {
        super.mo751if(r3);
        this.h = new com.yy.hiyo.channel.component.contribution.b(this);
        if (getChannel() != null) goto L5;
    L7:
        u.W(new com.yy.hiyo.channel.component.contribution.d(this, r3));
        this.i = new com.yy.hiyo.channel.component.contribution.c();
        this.j = new g();
        this.i.a(this);
        this.j.a(this);
        m.l("GiftContributionPresenter", "enterRoom:channelId: " + this.l, new Object[0]);
        if (TextUtils.isEmpty(this.l) == true) goto L11;
        this.i.k(this.l);
        this.j.k(this.l);
        xf(this.l);
        ContributionDataManager r4 = ContributionDataManager.Instance;
        r4.clear();
        r4.requestData();
        r.o().B(this.i);
        r.o().B(this.j);
        tf(this.l);
        return;
    L11:
        return;
    L5:
        if (TextUtils.isEmpty(getChannel().e()) == true) goto L7;
        this.l = getChannel().e();
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        m.l("GiftContributionPresenter", "onDestroy", new Object[0]);
        com.yy.hiyo.channel.component.contribution.rolling.e r0 = this.o;
        if (r0 == null) goto L5;
        r0.s();
    L5:
        vf().destroy();
        r.o().S(this.i);
        r.o().S(this.j);
        this.i.k("");
        this.i.b(this);
        this.j.k("");
        this.j.b(this);
        if (ff() == false) goto L10;
        GiftContributionView r1 = this.k;
        if (r1 == null) goto L10;
        r1.ec();
    L10:
        this.k = null;
        this.n = -1L;
        super.onDestroy();
    }

    protected void tf(String r3) {
        this.h.a(r3, this.r);
    }

    public GiftContributionView wf() {
        return this.k;
    }
}
