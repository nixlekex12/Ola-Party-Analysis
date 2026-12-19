package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.t1;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g {
    protected com.yy.framework.core.ui.dialog.frame.h a;
    protected UserInfoKS b;
    protected com.yy.appbase.service.c0 c;
    protected l d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;
    protected int i;
    protected int j;

    class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r1, int r2, Exception r3) {
            com.yy.base.logger.m.l("AbstractShareModel", "upload image onFailure", new Object[]{Integer.valueOf(r2)});
            g r4 = this.a;
            r4.f = "";
            r4.b();
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r2) {
            g r0 = this.a;
            r0.f = t1.p(r2.mUrl);
            this.a.b();
        }
    }

    class b implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            g r5 = this.a;
            r5.g = r5.j().replace(" ", "");
            com.yy.base.logger.m.l("AbstractShareModel", "get short url onFailure：" + this.a.g, new Object[0]);
            l r6 = this.a.d;
            if (r6 == null) goto L6;
            r6.qA(true);
            return;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            com.yy.base.logger.m.l("AbstractShareModel", "get short url success：" + r4, new Object[0]);
            g r5 = this.a;
            r5.g = r4;
            l r6 = r5.d;
            if (r6 == null) goto L6;
            r6.qA(true);
            return;
        }
    }

    public g(UserInfoKS r1, com.yy.appbase.service.c0 r2, com.yy.framework.core.ui.dialog.frame.h r3) {
        this.b = r1;
        this.c = r2;
        this.a = r3;
    }

    public void a() {
        this.d = null;
    }

    protected void b() {
        ShortUrlUtil.getShortUrl(j(), new b(this));
    }

    public String c() {
        Map<String, String> r0 = ((com.yy.hiyo.share.base.c) this.c.U(com.yy.hiyo.share.base.c.class)).Bz("play_with_friends");
        if (r0 == null) goto L5;
        String r1 = t1.p(r0.get("share_url"));
    L7:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L9;
    L10:
        r1 = t1.p("https://test.ihago.net/a/invitefriendlanding/index.html");
    L11:
        int r2 = this.i;
        String r3 = "https://go.onelink.me/7pHf?pid=H5%20Pages&c=PlayWithFriends&af_channel=kv1_blue&af_dp=yylitemobile%3A%2F%2Fdp_hago%2FhomePage&af_web_dp=https%3A%2F%2Fihago.net%2F";
        if (r2 == 0) goto L19;
        if (r2 == 1) goto L17;
        if (r2 != 2) goto L19;
        r3 = "https://go.onelink.me/7pHf?pid=H5%20Pages&c=PlayWithFriends&af_channel=single&af_dp=yylitemobile%3A%2F%2Fdp_hago%2FhomePage&af_web_dp=https%3A%2F%2Fihago.net%2F";
        goto L19
    L17:
        r3 = "https://go.onelink.me/7pHf?pid=H5%20Pages&c=PlayWithFriends&af_channel=1v1&af_dp=yylitemobile%3A%2F%2Fdp_hago%2FhomePage&af_web_dp=https%3A%2F%2Fihago.net%2F";
    L19:
        if (com.yy.base.utils.r.e(this.f) == false) goto L21;
        this.f = t1.p(d());
    L21:
        StringBuilder r4 = new StringBuilder();
        r4.append(r1);
        if (r1.contains("?") == false) goto L24;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L25:
        r4.append(String.format("uid=%d&h=%d&lang=%s&img=%s&jumpUrl=%s&title=%s&desc=%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Integer.valueOf(UriProvider.q0()), q(SystemUtils.g()), this.f, q(r3), i(true), h(true)}));
        return r4.toString();
    L24:
        r4.append("?");
        goto L25
    L9:
        if (com.yy.base.utils.r.e(r1) == false) goto L11;
    L5:
        r1 = "";
        goto L7
    }

    protected String d() {
        Map<String, String> r0 = ((com.yy.hiyo.share.base.c) this.c.U(com.yy.hiyo.share.base.c.class)).Bz("play_with_friends");
        if (r0 != null) goto L6;
        return "";
    L6:
        String r1 = r0.get("img_url_no_guide");
        if (TextUtils.isEmpty(r1) == false) goto L10;
        r1 = r0.get("img_url_new_user");
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L12;
        return r1;
    L12:
        return r0.get("img_url_limit_online");
    }

    protected String e() {
        return this.e;
    }

    protected String f() {
        return this.f;
    }

    protected String g() {
        return this.g;
    }

    protected abstract String h(boolean r1);

    protected abstract String i(boolean r1);

    protected abstract String j();

    public void k(int r1) {
        this.j = r1;
    }

    public void l(int r1) {
        this.i = r1;
    }

    public void m(String r1) {
        this.h = r1;
    }

    protected abstract void n(Context r1);

    public void o(Context r1, l r2) {
        this.d = r2;
        n(r1);
    }

    protected void p() {
        if (TextUtils.isEmpty(this.e) == false) goto L8;
        l r0 = this.d;
        if (r0 == null) goto L10;
        r0.qA(false);
        return;
    L10:
        return;
    L8:
        ((com.yy.appbase.service.y) this.c.U(com.yy.appbase.service.y.class)).bf(System.currentTimeMillis() + "profileshare.jpg", this.e, new a(this));
    }

    protected String q(String r2) {
        return URLEncoder.encode(r2, "UTF-8");
    L4:
        e = move-exception;
        e.printStackTrace();
        return r2;
    }
}
