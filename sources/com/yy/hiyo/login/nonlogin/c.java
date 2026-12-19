package com.yy.hiyo.login.nonlogin;

import androidx.lifecycle.u;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.SimpleNetRespCallback;
import com.yy.appbase.http.tags.IgnorePCIDTag;
import com.yy.base.logger.m;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private final t a;

    @NotNull
    private final u<DeepLinkBundle> b;

    public static final class a implements t {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0) {
            b(r0);
        }

        private static final void b(a r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            z.i().t(e.q, r2);
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable y r5) {
            boolean r0 = false;
            m.l("NonLoginReport", "notify login success", new Object[0]);
            if (r5 != null) goto L5;
        L7:
            if (r0 == false) goto L10;
            c r6 = this.a;
            c.c(r6, c.b(r6));
            com.yy.base.taskexecutor.u.W(new com.yy.hiyo.login.nonlogin.b(this));
            return;
        L10:
            return;
        L5:
            if (r5.a != e.q) goto L7;
            r0 = true;
            goto L7
        }
    }

    public static final class b extends SimpleNetRespCallback<String> {
        b() {
            super("NonLoginReport");
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.nonlogin.c$c, reason: collision with other inner class name */
    public static final class C2058c extends SimpleNetRespCallback<String> {
        C2058c() {
            super("NonLoginReport");
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }
    }

    public static final class d implements IgnorePCIDTag {
        d() {
        }
    }

    public c() {
        a r0 = new a(this);
        this.a = r0;
        u<DeepLinkBundle> r1 = new com.yy.hiyo.login.nonlogin.a(this);
        this.b = r1;
        m.l("NonLoginReport", "init, LoginedBeforeType: %d", new Object[]{Integer.valueOf(com.yy.hiyo.login.account.m.w())});
        z.i().p(e.q, r0);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        h("");
    L5:
        DeepLinkService.a.C(r1);
    }

    public static /* synthetic */ void a(c r0, DeepLinkBundle r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ String b(c r0) {
        return r0.e();
    }

    public static final /* synthetic */ void c(c r0, String r1) {
        r0.g(r1);
    }

    private static final void d(c r5, DeepLinkBundle r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L9;
        r5.h(r6.getUri().toString());
        return;
    }

    private final String e() {
        String r0 = DeepLinkService.a.q();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        m.l("NonLoginReport", "getDeepLinkUri %s", new Object[]{r0});
        return r0;
    }

    private final String f() {
        String r0 = UriProvider.E0();
        Intrinsics.checkNotNullExpressionValue(r0, "getNonLoginReportUrl()");
        return r0;
    }

    private final void g(String r5) {
        String r1 = l.a();
        Intrinsics.checkNotNullExpressionValue(r1, "getHdid()");
        com.yy.hiyo.login.nonlogin.d r0 = new com.yy.hiyo.login.nonlogin.d(r1, r5, Long.valueOf(com.yy.appbase.account.b.n()));
        HttpUtil.httpReq(f(), r0.a(), 1, new b());
        m.l("NonLoginReport", "reportLoginSuccess %s", new Object[]{r0});
    }

    private final void h(String r6) {
        String r1 = l.a();
        Intrinsics.checkNotNullExpressionValue(r1, "getHdid()");
        com.yy.hiyo.login.nonlogin.d r0 = new com.yy.hiyo.login.nonlogin.d(r1, r6, null);
        HttpUtil.httpReq(f(), r0.a(), 1, new C2058c(), new d());
        m.l("NonLoginReport", "reportNonLogin %s", new Object[]{r0});
    }
}
