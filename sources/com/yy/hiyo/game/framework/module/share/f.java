package com.yy.hiyo.game.framework.module.share;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements t {

    @NotNull
    private final String a;

    @Nullable
    private IComGameCallAppCallBack b;

    @Nullable
    private g c;
    private boolean d;

    public static final class a implements com.yy.hiyo.share.base.g {
        final /* synthetic */ f a;
        final /* synthetic */ g b;

        a(f r1, g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            f.d(this.a, r4.a(), r4.b(), this.a.e());
            CEventReportService r5 = CEventReportService.a;
            g r0 = f.c(this.a);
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

    public f() {
        this.a = "CommonShareEvent";
        z.i().p(com.yy.framework.core.e.e, this);
    }

    public static /* synthetic */ void a(f r0, IComGameCallAppCallBack r1, String r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void b(f r0, g r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ g c(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ void d(f r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.j(r1, r2, r3);
    }

    private static final void g(f r1, IComGameCallAppCallBack r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "$reqJson");
        r1.b = r2;
        r1.h(r3, r2);
    }

    private final void h(String r5, IComGameCallAppCallBack r6) {
        final g r7 = (g) com.yy.base.utils.json.a.j(r5, g.class);     // Catch: Exception -> L18
        if (r7 != null) goto L7;
        m.d(this.a, "handleShare param is null", new Object[0]);
        j(0, "sparse reqJson fail with null param, please check param!", r6);
        return;
    L7:
        this.c = r7;
        if (TextUtils.isEmpty(r7.f()) == true) goto L12;
        if (kotlin.text.h.P(r7.f(), "http", false, 2, null) == true) goto L12;
    L16:
        u.W(new e(this, r7));
        return;
    L12:
        if (TextUtils.isEmpty(r7.e()) == true) goto L16;
        String r8 = com.yy.base.utils.e.b(r7.e(), "webShareImage");
        if (TextUtils.isEmpty(r8) == true) goto L16;
        Intrinsics.checkNotNullExpressionValue(r8, "imagePath");
        r7.m(r8);
    L18:
        e = move-exception;
        m.c(this.a, "handleShare Exception", e, new Object[0]);
        j(0, "sparse reqJson exception, please check param!", r6);
    }

    private static final void i(f r4, g r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.d = true;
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

    private final void j(int r5, String r6, IComGameCallAppCallBack r7) {
        if (this.d == true) goto L5;
        return;
    L5:
        int r0 = 0;
        this.d = false;
        com.yy.appbase.data.f r1 = com.yy.appbase.data.f.e();
        g r2 = this.c;
        String r3 = "";
        if (r2 != null) goto L8;
        String r4 = "";
    L9:
        if (r4 == null) goto L12;
        r3 = r4;
    L12:
        com.yy.appbase.data.f r8 = r1.f("gameId", r3);
        g r9 = this.c;
        if (r9 == null) goto L16;
        Intrinsics.e(r9);
        r0 = r9.g();
    L16:
        com.yy.appbase.data.f r10 = r8.f("shareType", Integer.valueOf(r0)).f("shareCode", Integer.valueOf(r5)).f("shareMsg", r6);
        if (r7 == null) goto L20;
        r7.callGame(r10.a());
        return;
    L20:
        return;
    L8:
        Intrinsics.e(r2);
        r4 = r2.c();
        goto L9
    }

    @Nullable
    public final IComGameCallAppCallBack e() {
        return this.b;
    }

    public final void f(@NotNull final String r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        u.q(new d(this, r3, r2));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.framework.core.e.e) goto L8;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r4).booleanValue() == false) goto L9;
        j(1, "share success!", this.b);
        return;
    L9:
        return;
    }
}
