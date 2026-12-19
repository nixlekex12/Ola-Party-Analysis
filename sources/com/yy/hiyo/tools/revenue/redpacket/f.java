package com.yy.hiyo.tools.revenue.redpacket;

import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.net.URLEncoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class f extends ShareDataProvider {
    private com.yy.hiyo.channel.base.bean.invite.c g;
    private String h;

    class a implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ f b;

        a(f r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(String r2) {
            this.a.a(null);
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    class b implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ f b;

        b(f r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.a(r1);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ f b;

        c(f r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.a(r1);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ f b;

        d(f r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.a(r1);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    public f() {
    }

    public static /* synthetic */ void O(f r0, StringBuilder r1, com.yy.hiyo.share.base.dataprovider.a r2, String r3) {
        r0.Q(r1, r2, r3);
    }

    private String P() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.g;
        if (r0 != null) goto L5;
    L14:
        com.yy.appbase.envsetting.a.j().h();
        return UriProvider.g + "/a/voice-share/index.html?" + UriProvider.e();
    L5:
        if (r0.c() == null) goto L14;
        if (this.g.c().n == false) goto L14;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r1 instanceof q2) == false) goto L14;
        String r2 = ((q2) r1).a().H;
        if (p1.G(r2) == false) goto L14;
        return t1.a(r2, "useNativeDetail", "true");
    }

    private /* synthetic */ void Q(StringBuilder r3, com.yy.hiyo.share.base.dataprovider.a r4, String r5) {
        if (r.e(r5) == true) goto L5;
        r3.append(p1.p("&roomToken=%s", new Object[]{r5}));
    L5:
        ShortUrlUtil.getShortUrl(r3.toString(), new c(this, r4));
    }

    public void R(String r1) {
        this.h = r1;
    }

    public void S(@NotNull com.yy.hiyo.channel.base.bean.invite.c r1) {
        this.g = r1;
        M();
        L();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_SHARE);
        String r0 = this.h;
        if (r.e(r0) == false) goto L5;
        r0 = "https://o-in.ihago.net/ikxd/72cd71a1d5416c6fb8d0f4f70457d5cc/red_packet_bg.png";
    L5:
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).Md(r0, new a(this, r4));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r5) {
        r5.a(p1.o("%s %s", new Object[]{C().e(), C().f()}));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void w(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()) == null) goto L5;
        String r0 = x0.k(R.string.short_tips_channel_share_red_packet);
    L6:
        r4.a(r0);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void x(final com.yy.hiyo.share.base.dataprovider.a<String> r9) {
        String r0 = P();
        com.yy.hiyo.channel.base.bean.invite.c r1 = this.g;
        if (r1 != null) goto L5;
    L9:
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r2 != null) goto L12;
    L14:
        ShortUrlUtil.IGetShortUrl r3 = new d(this, r9);
    L15:
        ShortUrlUtil.getShortUrl(r0, r3);
        return;
    L12:
        if (this.g == null) goto L14;
        final StringBuilder r4 = new StringBuilder();
        r4.append(r0);
        r4.append(p1.p("&appType=android&roomId=%s&roomTitle=%s&roomNum=%d&inviteUid=%d&userName=%s&userImg=%s", new Object[]{this.g.c().c, URLEncoder.encode(this.g.c().d), Long.valueOf(this.g.c().f), Long.valueOf(r2.uid), URLEncoder.encode(r2.nick), URLEncoder.encode(r2.avatar)}));
        this.g.c().j.a(new e(this, r4, r9));
        goto L14
    L5:
        if (r1.c() == null) goto L9;
        if (this.g.c().n == false) goto L9;
        r0 = p1.o(r0, new Object[]{this.g.c().c});
        r3 = new b(this, r9);
        goto L15
    }
}
