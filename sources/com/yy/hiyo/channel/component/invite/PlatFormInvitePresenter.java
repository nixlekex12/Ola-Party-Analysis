package com.yy.hiyo.channel.component.invite;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.eb;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.familygroup.familycall.FamilyCallPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class PlatFormInvitePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @SuppressLint({"StaticFieldLeak"})
    protected l h;
    private com.yy.hiyo.channel.component.invite.friend.b i;
    private com.yy.hiyo.channel.base.bean.invite.c j;
    private final com.yy.hiyo.share.base.dataprovider.e k;
    private final Runnable l;

    class a extends com.yy.hiyo.channel.base.bean.invite.a {
        final /* synthetic */ PlatFormInvitePresenter d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.PlatFormInvitePresenter$a$a, reason: collision with other inner class name */
        class C1292a implements y.e {
            final /* synthetic */ com.yy.appbase.common.e a;
            final /* synthetic */ a b;

            C1292a(a r1, com.yy.appbase.common.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void a(String r1, int r2, String r3, Exception r4) {
                m.d("FTVoiceRoomPlatFormInvitePresenter", "getInviteEnterToken error, code=%d, msg=%d", new Object[]{Integer.valueOf(r2), r3});
                this.a.onResult("");
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void onSuccess(String r1, String r2) {
                this.a.onResult(r2);
            }
        }

        a(PlatFormInvitePresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.a
        public void f(@NotNull com.yy.appbase.common.e<String> r3) {
            if (this.d.isDestroyed() == false) goto L6;
            r3.onResult("");
            return;
        L6:
            this.d.getChannel().x().H5(new C1292a(this, r3));
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ PlatFormInvitePresenter b;

        class a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ b a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.PlatFormInvitePresenter$b$a$a, reason: collision with other inner class name */
            class C1293a implements com.yy.hiyo.channel.component.invite.friend.b {
                final /* synthetic */ UploadObjectRequest a;
                final /* synthetic */ a b;

                C1293a(a r1, UploadObjectRequest r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void U(long r1) {
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void V() {
                    ((FamilyCallPresenter) this.b.a.b.getPresenter(FamilyCallPresenter.class)).uf(1);
                    i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_click"));
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void W(int r4) {
                    m.l("FTVoiceRoomPlatFormInvitePresenter", "showInvitePanel onPlatFormShareClick, channelId:%s", new Object[]{Integer.valueOf(r4)});
                    PlatFormInvitePresenter.pf(this.b.a.b, r4, this.a.mUrl);
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void X(long r1) {
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void c() {
                    if (this.b.a.b.h == null) goto L6;
                    m.l("FTVoiceRoomPlatFormInvitePresenter", "showInvitePanel onCloseClick", new Object[0]);
                    PlatFormInvitePresenter.qf(this.b.a.b).getPanelLayer().jc(this.b.a.b.h, true);
                    return;
                }

                @Override // com.yy.hiyo.channel.component.invite.friend.b
                public void p() {
                    PlatFormInvitePresenter r0 = this.b.a.b;
                    if (r0.h == null) goto L5;
                    PlatFormInvitePresenter.qf(r0).getPanelLayer().jc(this.b.a.b.h, true);
                L5:
                    m.l("FTVoiceRoomPlatFormInvitePresenter", "showInvitePanel onReportClick", new Object[0]);
                    new ChannelReportManager(this.b.a.b.getChannel()).E(((com.yy.hiyo.channel.cbase.context.c) this.b.a.b.getMvpContext()).getContext(), ((com.yy.hiyo.channel.cbase.context.c) this.b.a.b.getMvpContext()).getDialogLinkManager(), 10, this.b.a.b.Ze().baseInfo.ownerUid, this.b.a.b.Ze().baseInfo, "", 0, 0);
                }
            }

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(UploadObjectRequest r2, int r3, Exception r4) {
                m.l("FTVoiceRoomPlatFormInvitePresenter", "showInvitePanel onFailure, errorCode:%s, exception:%s", new Object[]{Integer.valueOf(r3), r4});
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [com.yy.hiyo.mvp.base.h] */
            @Override // com.yy.appbase.service.oos.b
            public void d(UploadObjectRequest r5) {
                u.X(PlatFormInvitePresenter.lf(this.a.b), 5000);
                com.yy.hiyo.channel.component.invite.e r0 = new com.yy.hiyo.channel.component.invite.e(((com.yy.hiyo.channel.cbase.context.c) this.a.b.getMvpContext()).getContext());
                r0.setFriendInviteBehavior(new com.yy.hiyo.channel.component.invite.friend.behavior.e(this.a.b.getMvpContext(), null));
                PlatFormInvitePresenter.nf(this.a.b, new C1293a(this, r5));
                r0.setListCallback(PlatFormInvitePresenter.mf(this.a.b));
                PlatFormInvitePresenter.qf(this.a.b).getPanelLayer().xc(r0, true);
                this.a.b.h = r0;
            }
        }

        b(PlatFormInvitePresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = w1.N(new File(this.a), 1000);     // Catch: IOException -> L4
        L7:
            if (TextUtils.isEmpty(r0) == false) goto L9;
            r0 = com.yy.appbase.account.b.n() + "_" + n0.g(this.a) + "_" + System.currentTimeMillis();
        L9:
            PlatFormInvitePresenter.kf(this.b).j(this.a);
            ((com.yy.appbase.service.y) ServiceManagerProxy.d().U(com.yy.appbase.service.y.class)).bf("share/image/" + r0 + ".jpg", this.a, new a(this));
            return;
        L4:
            e = move-exception;
            m.l("FTVoiceRoomPlatFormInvitePresenter", "showInvitePanel 错误:%s", new Object[]{e});
            r0 = "";
            goto L7
        }
    }

    class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.share.base.template.d b;
        final /* synthetic */ PlatFormInvitePresenter c;

        c(PlatFormInvitePresenter r1, int r2, com.yy.hiyo.share.base.template.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r2);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share onError, code:%s, msg:%s", new Object[]{Integer.valueOf(r3), r4});
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r3);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share success", new Object[0]);
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }
    }

    class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.share.base.template.d b;
        final /* synthetic */ PlatFormInvitePresenter c;

        d(PlatFormInvitePresenter r1, int r2, com.yy.hiyo.share.base.template.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r2);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share onError, code:%s, msg:%s", new Object[]{Integer.valueOf(r3), r4});
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r4);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share success", new Object[0]);
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }
    }

    class e implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.hiyo.share.base.template.d b;
        final /* synthetic */ PlatFormInvitePresenter c;

        e(PlatFormInvitePresenter r1, int r2, com.yy.hiyo.share.base.template.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r2);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share onError, code:%s, msg:%s", new Object[]{Integer.valueOf(r3), r4});
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            PlatFormInvitePresenter.kf(this.c).m(r3);
            m.l("FTVoiceRoomPlatFormInvitePresenter", "share success", new Object[0]);
            ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).Bl(this.a, PlatFormInvitePresenter.kf(this.c), this.b);
        }
    }

    class f implements Runnable {
        final /* synthetic */ PlatFormInvitePresenter a;

        f(PlatFormInvitePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlatFormInvitePresenter r0 = this.a;
            if (r0.h == null) goto L6;
            PlatFormInvitePresenter.qf(r0).getPanelLayer().jc(this.a.h, true);
            return;
        }
    }

    public PlatFormInvitePresenter() {
        this.k = new com.yy.hiyo.share.base.dataprovider.e();
        this.l = new f(this);
    }

    public static /* synthetic */ void jf(PlatFormInvitePresenter r0, StringBuilder r1, int r2, com.yy.hiyo.share.base.template.d r3, String r4) {
        r0.vf(r1, r2, r3, r4);
    }

    static /* synthetic */ com.yy.hiyo.share.base.dataprovider.e kf(PlatFormInvitePresenter r0) {
        return r0.k;
    }

    static /* synthetic */ Runnable lf(PlatFormInvitePresenter r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b mf(PlatFormInvitePresenter r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b nf(PlatFormInvitePresenter r0, com.yy.hiyo.channel.component.invite.friend.b r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void pf(PlatFormInvitePresenter r0, int r1, String r2) {
        r0.wf(r1, r2);
    }

    static /* synthetic */ DefaultWindow qf(PlatFormInvitePresenter r0) {
        return r0.uf();
    }

    private String rf(int r8) {
        if (r8 != 2) goto L6;
        String r9 = Ze().baseInfo.roomAvatar;
    L10:
        if (p1.E(r9) == false) goto L12;
    L13:
        long r0 = getChannel().getOwnerUid();
        if (Ze().baseInfo.showUid == 0) goto L16;
        r0 = Ze().baseInfo.showUid;
    L16:
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r0);
        if (r1 != null) goto L19;
        return r9;
    L19:
        if (r1.ver > 0) goto L21;
        return r9;
    L21:
        return r1.avatar;
    L12:
        if ("https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png".equals(r9) == true) goto L13;
        return r9;
    L6:
        if (r8 != 3) goto L8;
        r9 = Ze().baseInfo.avatar;
        goto L10
    L8:
        r9 = "";
        goto L10
    }

    private String sf() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.j;
        if (r0 != null) goto L5;
    L14:
        com.yy.appbase.envsetting.a.j().h();
        return UriProvider.g + "/a/channel-share/index.html?" + UriProvider.e();
    L5:
        if (r0.c() == null) goto L14;
        if (this.j.c().n == false) goto L14;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r1 instanceof q2) == false) goto L14;
        String r2 = ((q2) r1).a().H;
        if (p1.G(r2) == false) goto L14;
        return t1.a(r2, "useNativeDetail", "true");
    }

    private long tf() {
        return Ze().dynamicInfo.onlines;
    }

    private DefaultWindow uf() {
        return (DefaultWindow) ((h) ServiceManagerProxy.d().U(h.class)).mN().k2().f();
    }

    private /* synthetic */ void vf(StringBuilder r3, int r4, com.yy.hiyo.share.base.template.d r5, String r6) {
        if (r.e(r6) == true) goto L5;
        r3.append(p1.p("&roomToken=%s", new Object[]{r6}));
    L5:
        ShortUrlUtil.getShortUrl(r3.toString(), new d(this, r4, r5));
    }

    private void wf(final int r11, String r12) {
        String r0 = sf();
        final com.yy.hiyo.share.base.template.d r1 = new com.yy.hiyo.share.base.template.d();
        com.yy.hiyo.channel.base.bean.invite.c r2 = this.j;
        if (r2 != null) goto L5;
    L9:
        long r5 = com.yy.appbase.account.b.n();
        if (this.j.c().q == 3) goto L12;
        r5 = this.j.c().h;
    L12:
        UserInfoKS r3 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r5, null);
        if (r3 != null) goto L15;
    L17:
        ShortUrlUtil.getShortUrl(r0, new e(this, r11, r1));
        return;
    L15:
        if (this.j == null) goto L17;
        final StringBuilder r6 = new StringBuilder(r0);
        r6.append(p1.p("&appType=android&roomId=%s&roomTitle=%s&roomNum=%d&inviteUid=%d&userName=%s&userImg=%s&targetShare=%s&roomType=%s&secondRoomType=%s&ownerUid=%s&vid=%s", new Object[]{this.j.c().c, URLEncoder.encode(this.j.c().d), Long.valueOf(this.j.c().f), Long.valueOf(com.yy.appbase.account.b.n()), URLEncoder.encode(r3.nick), URLEncoder.encode(r12), Integer.valueOf(this.j.c().o), Integer.valueOf(this.j.c().q), Integer.valueOf(this.j.c().r), Long.valueOf(this.j.c().h), Long.valueOf(r3.vid)}));
        this.j.c().j.a(new com.yy.hiyo.channel.component.invite.f(this, r6, r11, r1));
        return;
    L5:
        if (r2.c() == null) goto L9;
        if (this.j.c().n == false) goto L9;
        ShortUrlUtil.getShortUrl(p1.o(r0, new Object[]{this.j.c().c}), new c(this, r11, r1));
    }

    private void yf(String r4) {
        this.j = new com.yy.hiyo.channel.base.bean.invite.c();
        InviteData r0 = new InviteData();
        r0.c = e();
        r0.d = af();
        r0.h = Ze().baseInfo.ownerUid;
        r0.g = com.yy.appbase.account.b.n();
        r0.a(B());
        if (getChannel() != null) goto L5;
    L7:
        r0.e = rf(r0.q);
        if (r0.q != 4) goto L10;
        r0.t = eb.b.a(cf());
    L10:
        r0.f = tf();
        r0.n = Ze().baseInfo.isFamily();
        r0.p = getChannel().E3();
        r0.j = new a(this);
        this.j.f(r0);
        u.q(new b(this, r4));
        return;
    L5:
        if (getChannel().R2().yf() == null) goto L7;
        r0.b(getChannel().R2().yf());
        goto L7
    }

    public void xf(String r4) {
        if (uf() != null) goto L7;
        m.d("FTVoiceRoomPlatFormInvitePresenter", "window is null", new Object[0]);
        return;
    L7:
        if (this.h == null) goto L10;
        uf().getPanelLayer().jc(this.h, true);
    L10:
        if (r.e(r4) == true) goto L13;
        yf(r4);
        return;
    }
}
