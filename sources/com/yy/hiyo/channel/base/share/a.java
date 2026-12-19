package com.yy.hiyo.channel.base.share;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.c;
import com.yy.hiyo.channel.base.bean.invite.e;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.net.URLEncoder;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class a extends ShareDataProvider {
    protected c g;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.share.a$a, reason: collision with other inner class name */
    class C1219a implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ a b;

        C1219a(a r1, com.yy.hiyo.share.base.dataprovider.a r2) {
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

    class b implements a0 {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.share.a$b$a, reason: collision with other inner class name */
        class C1220a implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
            final /* synthetic */ b b;

            C1220a(b r1, com.yy.hiyo.share.base.dataprovider.a r2) {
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

        b(a r1, String r2, com.yy.hiyo.share.base.dataprovider.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(b r0, StringBuilder r1, com.yy.hiyo.share.base.dataprovider.a r2, String r3) {
            r0.e(r1, r2, r3);
        }

        private void d(String r2, com.yy.hiyo.share.base.dataprovider.a<String> r3) {
            ShortUrlUtil.getShortUrl(r2, new C1220a(this, r3));
        }

        private /* synthetic */ void e(StringBuilder r3, com.yy.hiyo.share.base.dataprovider.a r4, String r5) {
            if (r.e(r5) == true) goto L5;
            r3.append(p1.p("&roomToken=%s", new Object[]{r5}));
        L5:
            d(r3.toString(), r4);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            d(this.a, this.b);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            UserInfoKS r7 = r6.get(0);
            final StringBuilder r0 = new StringBuilder(this.a);
            r0.append(p1.p("&appType=android&roomId=%s&roomTitle=%s&roomNum=%d&inviteUid=%d&userName=%s&userImg=%s&targetShare=%s&roomType=%s&secondRoomType=%s&ownerUid=%s&vid=%s", new Object[]{this.c.g.c().c, URLEncoder.encode(this.c.g.c().d), Long.valueOf(this.c.g.c().f), Long.valueOf(com.yy.appbase.account.b.n()), URLEncoder.encode(r7.nick), URLEncoder.encode(a.O(this.c)), Integer.valueOf(this.c.g.c().o), Integer.valueOf(this.c.g.c().q), Integer.valueOf(this.c.g.c().r), Long.valueOf(this.c.g.c().h), Long.valueOf(r7.vid)}));
            String r8 = this.c.T();
            if (p1.G(r8) == false) goto L5;
            r0.append("&titleName=");
            r0.append(r8);
        L5:
            String r9 = this.c.S();
            if (p1.G(r9) == false) goto L8;
            r0.append("&subtitle=");
            r0.append(r9);
        L8:
            String r10 = this.c.R();
            if (p1.G(r10) == false) goto L11;
            r0.append("&coverUrl=");
            r0.append(r10);
        L11:
            e r11 = this.c.g.c().j;
            if (r11 == null) goto L14;
            final com.yy.hiyo.share.base.dataprovider.a r12 = this.b;
            r11.a(new com.yy.hiyo.channel.base.share.b(this, r0, r12));
            return;
        L14:
            d(r0.toString(), this.b);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public a() {
    }

    static /* synthetic */ String O(a r0) {
        return r0.Q();
    }

    private String P() {
        StringBuilder r0 = new StringBuilder();
        c r1 = this.g;
        if (r1 != null) goto L5;
    L9:
        String r2 = "/a/channel-share/index.html";
    L10:
        r0.append(UriProvider.g);
        r0.append(r2);
        r0.append("?");
        r0.append(UriProvider.e());
        return r0.toString();
    L5:
        if (r1.c() == null) goto L9;
        if (this.g.c().n == false) goto L9;
        r2 = "/a/family/landing.html";
        goto L10
    }

    @NotNull
    private String Q() {
        String r0 = this.g.c().e;
        int r1 = this.g.c().o;
        if (this.g.c().q != 4) goto L10;
        if (r1 != 2) goto L7;
    L8:
        r0 = this.g.c().t;
        goto L10
    L7:
        if (r1 == 5) goto L8;
    L10:
        if (r.e(r0) == false) goto L13;
        return "https://o-id.ihago.net/ikxd/ea959b76fdad64905838abb04a3e07c0/voiceroom_invite_share.png";
    L13:
        return r0;
    }

    private void U(a0 r5) {
        long r0 = com.yy.appbase.account.b.n();
        if (this.g.c().q == 3) goto L5;
        r0 = this.g.c().h;
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r0, r5);
    }

    @Nullable
    protected String R() {
        return "";
    }

    @Nullable
    protected String S() {
        return "";
    }

    @Nullable
    protected String T() {
        return "";
    }

    public void V(@NotNull c r1) {
        this.g = r1;
        M();
        L();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        String r0 = Q();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).Md(r0, new C1219a(this, r4));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r5) {
        r5.a(p1.o("%s %s", new Object[]{C().e(), C().f()}));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void w(com.yy.hiyo.share.base.dataprovider.a<String> r7) {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 == null) goto L14;
        int r1 = this.g.c().q;
        if (r1 != 1) goto L8;
        String r2 = x0.l(R.string.short_tips_share_invite_join_party, new Object[]{r0.nick});
    L15:
        r7.a(r2);
        return;
    L8:
        if (r1 != 2) goto L11;
        r2 = x0.l(R.string.short_tips_share_invite_join_live, new Object[]{r0.nick});
        goto L15
    L11:
        if (r1 != 4) goto L13;
        r2 = x0.l(R.string.short_tips_share_invite_join_team_up, new Object[]{r0.nick});
        goto L15
    L13:
        r2 = x0.l(R.string.short_tips_share_invite_join_group, new Object[]{r0.nick, this.g.c().d});
        goto L15
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void x(com.yy.hiyo.share.base.dataprovider.a<String> r3) {
        U(new b(this, P(), r3));
    }
}
