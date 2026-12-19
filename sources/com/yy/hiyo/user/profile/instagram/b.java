package com.yy.hiyo.user.profile.instagram;

import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import com.google.gson.annotations.SerializedName;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class b extends k implements com.yy.hiyo.user.profile.instagram.a {
    private InstagramAuthWindow a;
    private long b;
    private Runnable c;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((System.currentTimeMillis() - b.tO(this.a)) >= 1500) goto L5;
            return;
        L5:
            if (b.uO(this.a) == null) goto L7;
            b.uO(this.a).wc();
        L7:
            this.a.sendMessage(com.yy.hiyo.user.base.e.u);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.instagram.b$b, reason: collision with other inner class name */
    class RunnableC2407b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2407b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.uO(this.a) == null) goto L5;
            b.uO(this.a).wc();
        L5:
            this.a.sendMessage(com.yy.hiyo.user.base.e.u);
        }
    }

    class c implements INetRespOriginJsonParseCallback<g> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            m.l("InstagramAuthController", "Ins getAccessToken error：" + r3.toString(), new Object[0]);
            if (b.uO(this.a) == null) goto L5;
            b.uO(this.a).wc();
        L5:
            b.vO(this.a, r3);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<g> r4, int r5) {
            m.l("InstagramAuthController", "Ins getAccessToken Json：" + r3, new Object[0]);
            SocialUser r6 = new SocialUser();
            g r0 = r4.data;
            r6.accessToken = r0.a;
            r6.userId = r0.b.a;
            String r1 = r0.b.b;
            r6.username = r1;
            r6.fullName = r0.b.c;
            r6.pageLink = String.format("https://www.instagram.com/%1$s/", new Object[]{r1});
            r6.profilePictureUrl = r4.data.b.d;
            b.wO(this.a, r6);
        }
    }

    class d implements INetOriginRespStringCallback {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        d(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            m.l("InstagramAuthController", "Instagram bind err:" + r2.getMessage(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            m.l("InstagramAuthController", "Instagram bind resp:" + r1, new Object[0]);
            this.b.DO(this.a);
            z.i().l(y.b(a0.G, Boolean.TRUE));
            this.b.sendMessage(com.yy.hiyo.user.base.e.u);
        }
    }

    class e implements INetOriginRespStringCallback {
        final /* synthetic */ b a;

        class a implements INetRespCallback {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a() {
                b();
            }

            private static /* synthetic */ void b() {
                z.i().l(y.b(a0.H, Boolean.TRUE));
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ long getCacheEffectiveTime() {
                return com.yy.appbase.http.f.a(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ v1 getRetryStrategy() {
                return com.yy.appbase.http.f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ boolean needToken() {
                return com.yy.appbase.http.f.c(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                m.l("InstagramAuthController", "Ins getPhotos err：" + r2.toString(), new Object[0]);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r1, BaseResponseBean r2, int r3) {
                m.l("InstagramAuthController", "Ins getPhotos Json：" + r1, new Object[0]);
                u.W(new com.yy.hiyo.user.profile.instagram.c());
            }
        }

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            m.l("InstagramAuthController", "Ins getPhotos err：" + r2.toString(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<String> r4, int r5) {
            m.l("InstagramAuthController", "Ins getPhotos Json：" + r3, new Object[0]);
            InstagramMeidaBean r6 = (InstagramMeidaBean) new com.google.gson.e().l(r3, InstagramMeidaBean.class);     // Catch: Exception -> L5
        L7:
            if (r6 != null) goto L9;
        L13:
            m.l("InstagramAuthController", "Ins getPhotos data null!", new Object[0]);
            return;
        L9:
            if (r6.data == null) goto L13;
            m.l("InstagramAuthController", "Ins getPhotos 开始上传" + r6.data.size(), new Object[0]);
            ((g0) this.a.getServiceManager().U(g0.class)).Lc(r6.data, new a(this));
            return;
        L5:
            e = move-exception;
            m.d("InstagramAuthController", "getPhotosFromIns parse json error : " + Log.getStackTraceString(e), new Object[0]);
            r6 = null;
            goto L7
        }
    }

    class f implements INetRespCallback<String> {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            m.l("InstagramAuthController", "Instagram unbind err:" + r2.getMessage(), new Object[0]);
            u.W(b.xO(this.a));
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            m.l("InstagramAuthController", "Instagram unbind resp:" + r1, new Object[0]);
            ((g0) this.a.getServiceManager().U(g0.class)).io(com.yy.appbase.account.b.n());
            z.i().l(y.b(a0.G, Boolean.FALSE));
            u.W(b.xO(this.a));
        }
    }

    private static class g {

        @SerializedName("access_token")
        String a;

        @SerializedName("user")
        a b;

        static class a {

            @SerializedName("id")
            String a;

            @SerializedName("username")
            String b;

            @SerializedName("full_name")
            String c;

            @SerializedName("profile_picture")
            String d;
        }

        private g() {
        }
    }

    public b(com.yy.framework.core.m r1) {
        super(r1);
        this.c = new a(this);
    }

    private void EO(Throwable r1) {
        sendMessage(com.yy.hiyo.user.base.e.u);
    }

    private void FO(SocialUser r2) {
        yO(r2.accessToken, r2.username);
    }

    private void GO() {
        HttpUtil.httpReq(UriProvider.s0() + "/ualbum/ins_album/unbind", null, 2, new f(this));
    }

    static /* synthetic */ long tO(b r2) {
        return r2.b;
    }

    static /* synthetic */ InstagramAuthWindow uO(b r0) {
        return r0.a;
    }

    static /* synthetic */ void vO(b r0, Throwable r1) {
        r0.EO(r1);
    }

    static /* synthetic */ void wO(b r0, SocialUser r1) {
        r0.FO(r1);
    }

    static /* synthetic */ Runnable xO(b r0) {
        return r0.c;
    }

    private void yO(String r4, String r5) {
        String r0 = UriProvider.s0() + "/ualbum/ins_album/bind";
        com.google.gson.m r1 = new com.google.gson.m();
        r1.o("token", r4);
        r1.o("nick", r5);
        HttpUtil.httpReqPostString(r0, r1.toString(), null, new d(this, r4));
    }

    private void zO() {
        CookieManager.getInstance().removeAllCookies(null);
    }

    public void AO() {
        zO();
        GO();
    }

    public void BO(String r4) {
        HashMap r0 = new HashMap();
        r0.put("client_id", "6b702ad016ea429dbb6739b15c67946d");
        r0.put("client_secret", "34b6caf005154052adcab8740ef5d07e");
        r0.put("grant_type", "authorization_code");
        r0.put("redirect_uri", "https://www.kaixindou.net/");
        r0.put("code", r4);
        HttpUtil.httpReq("https://api.instagram.com/oauth/access_token", r0, 2, new c(this));
    }

    public String CO() {
        return String.format("https://api.instagram.com/oauth/authorize/?client_id=%1$s&redirect_uri=%2$s&response_type=code&scope=%3$s", new Object[]{"6b702ad016ea429dbb6739b15c67946d", "https://www.kaixindou.net/", TextUtils.join("+", Arrays.asList(new String[]{"public_content"}))});
    }

    public void DO(String r4) {
        m.l("InstagramAuthController", "Ins getPhotos  start to get photos from ins", new Object[0]);
        HttpUtil.httpReq("https://api.instagram.com/v1/users/self/media/recent/?access_token=" + r4 + "&count+50", null, 1, new e(this));
    }

    @Override // com.yy.hiyo.user.profile.instagram.a
    public void Po() {
        sendMessage(com.yy.hiyo.user.base.e.u);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.user.base.e.t) goto L9;
        InstagramAuthWindow r6 = this.a;
        if (r6 == null) goto L7;
        this.mWindowMgr.p(false, r6);
    L7:
        zO();
        InstagramAuthWindow r7 = new InstagramAuthWindow(this.mContext, this);
        this.a = r7;
        r7.xc(CO());
        this.mWindowMgr.r(this.a, true);
        return;
    L9:
        if (r0 != com.yy.hiyo.user.base.e.v) goto L15;
        InstagramAuthWindow r8 = this.a;
        if (r8 == null) goto L13;
        this.mWindowMgr.p(false, r8);
    L13:
        InstagramAuthWindow r9 = new InstagramAuthWindow(this.mContext, this);
        this.a = r9;
        r9.Ac();
        this.b = System.currentTimeMillis();
        AO();
        this.mWindowMgr.r(this.a, true);
        u.X(new RunnableC2407b(this), 1500);
        return;
    L15:
        if (r0 != com.yy.hiyo.user.base.e.u) goto L18;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    L18:
        if (r0 != com.yy.hiyo.user.base.e.w) goto L26;
        Object r10 = r5.obj;
        if ((r10 instanceof String) == false) goto L27;
        DO((String) r10);
        return;
    L27:
        return;
    }

    @Override // com.yy.hiyo.user.profile.instagram.a
    public void onBack() {
        sendMessage(com.yy.hiyo.user.base.e.u);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.user.profile.instagram.a
    public void pw(Uri r2) {
        String r0 = r2.getQueryParameter("code");
        if (r0 == null) goto L6;
        BO(r0);
        return;
    L6:
        if (r2.getQueryParameter("error") == null) goto L10;
        EO(new Throwable(r2.getQueryParameter("error_description")));
        return;
    }

    @Override // com.yy.hiyo.user.profile.instagram.a
    public String w5() {
        return "https://www.kaixindou.net/";
    }
}
