package com.yy.hiyo.game.framework.module.share;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements t {

    @NotNull
    private final com.yy.hiyo.game.service.c a;

    @NotNull
    private final String b;

    @Nullable
    private String c;
    private long d;

    @Nullable
    private g f;
    private boolean g;

    public static final class a implements com.yy.hiyo.share.base.g {
        final /* synthetic */ c a;
        final /* synthetic */ g b;

        a(c r1, g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            c.d(this.a, r4.a(), r4.b());
            CEventReportService r5 = CEventReportService.a;
            g r0 = c.c(this.a);
            if (r0 == null) goto L5;
            String r1 = r0.c();
        L6:
            r5.l(false, r1, ShareChannelIdDef.c(this.b.g()));
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public c(@NotNull com.yy.hiyo.game.service.c r2) {
        Intrinsics.checkNotNullParameter(r2, "iCocosProxyService");
        this.a = r2;
        this.b = "CommonShareEvent";
        z.i().p(com.yy.framework.core.e.e, this);
    }

    public static /* synthetic */ void a(c r0, String r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(c r0, g r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ g c(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ void d(c r0, int r1, String r2) {
        r0.i(r1, r2);
    }

    private static final void f(c r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$reqJson");
        r1.g(r2);
    }

    private final void g(String r6) {
        final g r7 = (g) com.yy.base.utils.json.a.j(r6, g.class);     // Catch: Exception -> L18
        if (r7 != null) goto L7;
        m.d(this.b, "handleShare param is null", new Object[0]);
        i(0, "sparse reqJson fail with null param, please check param!");
        return;
    L7:
        this.f = r7;
        if (TextUtils.isEmpty(r7.f()) == true) goto L12;
        if (kotlin.text.h.P(r7.f(), "http", false, 2, null) == true) goto L12;
    L16:
        u.W(new b(this, r7));
        return;
    L12:
        if (TextUtils.isEmpty(r7.e()) == true) goto L16;
        String r0 = com.yy.base.utils.e.b(r7.e(), "webShareImage");
        if (TextUtils.isEmpty(r0) == true) goto L16;
        Intrinsics.checkNotNullExpressionValue(r0, "imagePath");
        r7.m(r0);
    L18:
        e = move-exception;
        m.c(this.b, "handleShare Exception", e, new Object[0]);
        i(0, "sparse reqJson exception, please check param!");
    }

    private static final void h(c r4, g r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.g = true;
        ShareData.b r0 = ShareData.builder();
        r0.k(r5.j());
        r0.j(r5.i());
        r0.h(r5.b());
        r0.c(r5.k());
        r0.i(r5.h());
        if (TextUtils.isEmpty(r5.f()) == false) goto L5;
        String r1 = r5.d();
    L6:
        r0.e(r1);
        r0.g(r5.l());
        r0.l(r5.a());
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L12;
        com.yy.hiyo.share.base.c r3 = (com.yy.hiyo.share.base.c) r2.U(com.yy.hiyo.share.base.c.class);
        if (r3 == null) goto L13;
        r3.IJ(r5.g(), r0.b(), new a(r4, r5));
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = r5.f();
        goto L6
    }

    private final void i(int r7, String r8) {
        if (this.g == true) goto L5;
        return;
    L5:
        int r0 = 0;
        this.g = false;
        com.yy.appbase.data.f r1 = com.yy.appbase.data.f.e();
        g r2 = this.f;
        String r3 = "";
        if (r2 != null) goto L8;
        String r4 = "";
    L9:
        if (r4 == null) goto L12;
        r3 = r4;
    L12:
        com.yy.appbase.data.f r5 = r1.f("gameId", r3);
        g r6 = this.f;
        if (r6 == null) goto L16;
        Intrinsics.e(r6);
        r0 = r6.g();
    L16:
        com.yy.appbase.data.f r9 = r5.f("shareType", Integer.valueOf(r0)).f("shareCode", Integer.valueOf(r7)).f("shareMsg", r8);
        this.a.y8(this.c, this.d, CocosProxyType.commonShareCallback, r9.a());
        return;
    L8:
        Intrinsics.e(r2);
        r4 = r2.c();
        goto L9
    }

    public final void e(@NotNull String r5, long r6, @NotNull final String r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r8, "reqJson");
        m.l(this.b, "onEvent context: %s, seqId: %d, reqJson: %s", new Object[]{r5, Long.valueOf(r6), r8});
        this.c = r5;
        this.d = r6;
        u.q(new com.yy.hiyo.game.framework.module.share.a(this, r8));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.framework.core.e.e) goto L8;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r4).booleanValue() == false) goto L9;
        i(1, "share success!");
        return;
    L9:
        return;
    }
}
