package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;

/* JADX INFO: loaded from: classes8.dex */
class z0 implements JsEvent, com.yy.framework.core.t {
    private final com.yy.appbase.web.b a;
    private IWebBusinessHandler b;
    private IJsEventCallback c;
    private boolean d;
    private f f;
    private WebBusinessHandlerCallback g;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ z0 c;

        a(z0 r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            z0.a(this.c, this.a, this.b);
        }
    }

    class b extends WebBusinessHandlerCallback {
        final /* synthetic */ z0 a;

        b(z0 r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            super.onWebViewDestroy();
            if (z0.b(this.a) == null) goto L5;
            z0.b(this.a).addWebViewListener(null);
        L5:
            z0.c(this.a, null);
            z0.d(this.a, null);
            z0.e(this.a, false);
            z0.f(this.a, null);
        }
    }

    class c implements Runnable {
        final /* synthetic */ f a;
        final /* synthetic */ z0 b;

        c(z0 r1, f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            z0.e(this.b, true);
            com.yy.hiyo.share.base.c r1 = (com.yy.hiyo.share.base.c) z0.g(this.b).getService().U(com.yy.hiyo.share.base.c.class);
            f r0 = this.a;
            r1.eD(r0.c, r0.f, r0.k, r0.g, r0.j);
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;
        final /* synthetic */ z0 b;

        class a implements com.yy.hiyo.share.base.g {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.share.base.g
            public void a(@NonNull com.yy.hiyo.share.base.g.a r2) {
                z0.h(this.a.b, r2);
            }
        }

        d(z0 r1, f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            z0.e(this.b, true);
            ShareData.b r0 = ShareData.builder();
            r0.k(this.a.d);
            r0.j(this.a.e);
            r0.h(this.a.k);
            r0.c(this.a.j);
            r0.i(this.a.f);
            if (TextUtils.isEmpty(this.a.m) == false) goto L5;
            String r1 = this.a.g;
        L6:
            r0.e(r1);
            r0.g(this.a.l);
            ((com.yy.hiyo.share.base.c) z0.g(this.b).getService().U(com.yy.hiyo.share.base.c.class)).IJ(this.a.c, r0.b(), new a(this));
            return;
        L5:
            r1 = this.a.m;
            goto L6
        }
    }

    class e implements com.yy.socialplatformbase.callback.k {
        final /* synthetic */ z0 a;

        e(z0 r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void a(ShareData r4) {
            z0.h(this.a, new com.yy.hiyo.share.base.g.a(1, ""));
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void b(ShareData r3, Exception r4) {
            z0.h(this.a, new com.yy.hiyo.share.base.g.a(0, ""));
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void c(ShareData r4) {
            z0.h(this.a, new com.yy.hiyo.share.base.g.a(2, ""));
        }
    }

    static class f {

        @SerializedName("oldMethod")
        String a;

        @SerializedName("activityId")
        String b;

        @SerializedName("shareType")
        int c;

        @SerializedName("type")
        int d;

        @SerializedName(RemoteMessageConst.TO)
        int e;

        @SerializedName("title")
        String f;

        @SerializedName("image")
        String g;

        @SerializedName("imageBase64")
        String h;

        @SerializedName("audioPath")
        String i;

        @SerializedName("webUrl")
        String j;

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        String k;

        @SerializedName("isSystemShare")
        boolean l;

        @SerializedName("imagePath")
        String m;

        f() {
            this.b = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            this.m = "";
        }
    }

    static class g {

        @SerializedName("shareType")
        int a;

        @SerializedName("gameId")
        String b;

        @SerializedName("score")
        int c;

        @SerializedName("bestScore")
        int d;

        g() {
        }
    }

    z0(@NonNull com.yy.appbase.web.b r2) {
        this.g = new b(this);
        this.a = r2;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
    }

    static /* synthetic */ void a(z0 r0, String r1, IJsEventCallback r2) {
        r0.j(r1, r2);
    }

    static /* synthetic */ IWebBusinessHandler b(z0 r0) {
        return r0.b;
    }

    static /* synthetic */ IWebBusinessHandler c(z0 r0, IWebBusinessHandler r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ IJsEventCallback d(z0 r0, IJsEventCallback r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ boolean e(z0 r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ f f(z0 r0, f r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ com.yy.appbase.web.b g(z0 r0) {
        return r0.a;
    }

    static /* synthetic */ void h(z0 r0, com.yy.hiyo.share.base.g.a r1) {
        r0.k(r1);
    }

    private void i(String r14) {
        g r15 = (g) com.yy.base.utils.json.a.j(r14, g.class);
        int r0 = r15.a;
        if (r0 == 1) goto L8;
        if (r0 == 2) goto L11;
        if (r0 != 3) goto L7;
        int r4 = 5;
    L12:
        GameInfo r1 = ((com.yy.hiyo.game.service.i) this.a.getService().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r15.b);
        if (r1 != null) goto L15;
        return;
    L15:
        if (this.d == true) goto L19;
        this.d = true;
        ((com.yy.hiyo.game.service.r) this.a.getService().U(com.yy.hiyo.game.service.r.class)).Cf(r4, r1.getGid(), r1.getGname(), r1.getSingleGameShareBgUrl(), r15.c, false, true, new e(this), false);
        return;
    L19:
        return;
    L7:
        if (r0 != 4) goto L8;
        r4 = 1;
        goto L12
    L11:
        r4 = 3;
    L8:
        r4 = 2;
        goto L12
    }

    private void j(@NonNull String r3, @Nullable IJsEventCallback r4) {
        f r1 = (f) com.yy.base.utils.json.a.j(r3, f.class);     // Catch: Exception -> L26
        this.f = r1;
        if (r1 != null) goto L7;
        if (r4 == null) goto L33;
        r4.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L33:
        return;
    L7:
        if ("nativeShareSingleGame".equals(r1.a) == false) goto L10;
        i(r3);
        return;
    L10:
        if ("activityShare".equals(r1.a) == false) goto L14;
        Runnable r5 = new c(this, r1);
    L12:
        com.yy.base.taskexecutor.u.W(r5);
        return;
    L14:
        if (TextUtils.isEmpty(r1.m) == true) goto L18;
        if (r1.m.startsWith("http") == true) goto L18;
    L22:
        r5 = new d(this, r1);
    L18:
        if (TextUtils.isEmpty(r1.h) == true) goto L22;
        String r6 = com.yy.base.utils.e.b(r1.h, "webShareImage");
        if (TextUtils.isEmpty(r6) == true) goto L22;
        r1.m = r6;
    L26:
        e = move-exception;
        com.yy.base.logger.m.l("ShareJsEvent", "shareAsync Exception=%s", new Object[]{e});
    }

    private void k(com.yy.hiyo.share.base.g.a r5) {
        if (this.d == true) goto L5;
        return;
    L5:
        this.d = false;
        if (this.c == null) goto L12;
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("shareCode", Integer.valueOf(r5.a())).put("shareMsg", r5.b());
        r0.put("toUid", Long.valueOf(r5.d()));
        r0.put("toChannelId", r5.c());
        f r6 = this.f;
        if (r6 == null) goto L10;
        r0.put("activityId", r6.b);
        r0.put("shareType", Integer.valueOf(this.f.c));
    L10:
        this.c.callJs(r0.build());
        return;
    L12:
        if (r5.a() != 1) goto L18;
        IWebBusinessHandler r7 = this.b;
        if (r7 == null) goto L19;
        r7.loadPureJs("callWebviewMethod('onShareSuccess')");
        this.b.loadNotifyJs(com.yy.appbase.web.h.g.notifyName(), "");
        return;
    L19:
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("ShareJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        this.c = r5;
        this.b = r3;
        r3.addWebViewListener(this.g);
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.l;
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        if (r3.a == com.yy.framework.core.e.e) goto L5;
        return;
    L5:
        if (((Boolean) r3.b).booleanValue() == false) goto L9;
        k(new com.yy.hiyo.share.base.g.a(1, ""));
        return;
    }
}
