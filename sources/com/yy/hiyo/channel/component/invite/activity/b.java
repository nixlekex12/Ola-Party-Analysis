package com.yy.hiyo.channel.component.invite.activity;

import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class b extends ShareDataProvider {
    protected com.yy.hiyo.channel.base.bean.invite.c g;

    class a implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.share.base.dataprovider.a r2) {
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

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.activity.b$b, reason: collision with other inner class name */
    class C1294b implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ b b;

        C1294b(b r1, com.yy.hiyo.share.base.dataprovider.a r2) {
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

    public b() {
    }

    @NotNull
    private String O() {
        String r0 = this.g.c().e;
        if (r.e(r0) == false) goto L6;
        return "https://o-id.ihago.net/ikxd/ea959b76fdad64905838abb04a3e07c0/voiceroom_invite_share.png";
    L6:
        return r0;
    }

    public void P(@NotNull com.yy.hiyo.channel.base.bean.invite.c r1) {
        this.g = r1;
        M();
        L();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        String r0 = O();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).Md(r0, new a(this, r4));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r5) {
        r5.a(p1.o("%s %s", new Object[]{C().e(), C().f()}));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void w(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        r4.a(x0.l(R.string.short_tips_share_invite_join_activity, new Object[]{((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).nick}));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void x(com.yy.hiyo.share.base.dataprovider.a<String> r7) {
        if (UriProvider.M1() == false) goto L5;
        String r0 = "https://www.olaparty.com";
    L6:
        String r1 = r0 + "/a/topic-activity/landing.html";
        com.yy.hiyo.channel.base.bean.invite.c r2 = this.g;
        if (r2 != null) goto L9;
        return;
    L9:
        if (r2.c() == null) goto L13;
        HashMap r3 = new HashMap();
        r3.put("actId", this.g.c().C.a());
        r3.put("title", this.g.c().C.d());
        r3.put("img", this.g.c().C.b());
        r3.put("cuid", "" + this.g.c().C.c());
        r3.put("suid", "" + com.yy.appbase.account.b.n());
        r3.put("stype", "" + this.g.c().o);
        ShortUrlUtil.getShortUrl(t1.b(r1, r3), new C1294b(this, r7));
        return;
    L13:
        return;
    L5:
        r0 = "https://test.olaparty.com";
        goto L6
    }
}
