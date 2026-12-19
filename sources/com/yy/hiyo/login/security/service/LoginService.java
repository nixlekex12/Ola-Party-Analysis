package com.yy.hiyo.login.security.service;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.i7;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.service.LoginModuleData;
import com.yy.hiyo.loginrequest.i;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LoginService implements com.yy.hiyo.login.service.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final LoginModuleData c = null;

    @NotNull
    private final LoginModuleData a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final LoginModuleData a() {
            return LoginService.e();
        }
    }

    public static final class b implements i {
        final /* synthetic */ Function1<n, Unit> a;
        final /* synthetic */ Function1<Integer, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super n, Unit> r1, Function1<? super Integer, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(@NotNull n r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Function1<n, Unit> r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke(r2);
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            m.d("LoginService", "fastLogin onError " + r3 + ", " + r4 + ", " + r5, new Object[0]);
            Function1<Integer, Unit> r6 = this.b;
            if (r6 == null) goto L6;
            r6.invoke(Integer.valueOf(p1.W(r3, -1)));
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ LoginService a;

        public c(LoginService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LoginService.d(this.a);
        }
    }

    static {
        b = new a(null);
        c = new LoginModuleData();
    }

    public LoginService() {
        this.a = c;
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this), 0, r0.a());
    }

    public static /* synthetic */ void b(long r0) {
        i(r0);
    }

    public static /* synthetic */ void c(LoginService r0, i7 r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void d(LoginService r0) {
        r0.f();
    }

    public static final /* synthetic */ LoginModuleData e() {
        return c;
    }

    private final void f() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        BssCode r1 = BssCode.LOGIN_BG;
        com.yy.appbase.unifyconfig.config.a r2 = r0.getConfigData(r1);
        if ((r2 instanceof i7) == false) goto L5;
        i7 r3 = (i7) r2;
    L6:
        if (r3 == null) goto L9;
        JSONObject r4 = r3.f();
        if (r4 == null) goto L9;
    L10:
        n(r4);
        r0.fetchConfigData(r1, new com.yy.hiyo.login.security.service.a(this));
        return;
    L9:
        r4 = new JSONObject();
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void h(LoginService r1, i7 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        JSONObject r3 = r2.f();
        if (r3 == null) goto L6;
    L7:
        r1.n(r3);
        return;
    L6:
        r3 = new JSONObject();
        goto L7
    }

    private static final void i(long r6) {
        if (g.f == false) goto L5;
        long r0 = System.currentTimeMillis();
    L6:
        long r1 = r0 / ((long) 1000);
        long r7 = (r6 - r1) / ((long) 86400);
        m.l("LoginService", "checkRevoke currentTime= " + r1 + ",  deltaDays " + r7, new Object[0]);
        final e0 r2 = new e0();
        r2.f();
        r2.u(false);
        r2.p(false);
        r2.v(true);
        r2.x(true);
        if (r7 != 0) goto L9;
        String r8 = x0.k(R.string.tips_revoke_dialog_content_other);
        String r9 = "getString(R.string.tips_…oke_dialog_content_other)";
    L10:
        Intrinsics.checkNotNullExpressionValue(r8, r9);
        r2.q(r8);
        String r10 = x0.k(R.string.tips_revoke_dialog_confirm);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_revoke_dialog_confirm)");
        r2.s(r10);
        r2.n(new LoginService$checkRevoke$1$1(r2));
        new h(com.yy.base.startup.a.g().c()).x(r2);
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "cancel_confirm_show");
        Intrinsics.checkNotNullExpressionValue(r11, "obtain()\n               …\", \"cancel_confirm_show\")");
        com.yy.appbase.extensions.e.b(r11);
        return;
    L9:
        r8 = x0.l(R.string.tips_revoke_dialog_content, new Object[]{Long.valueOf(r7)});
        r9 = "getString(R.string.tips_…dialog_content,deltaDays)";
        goto L10
    L5:
        r0 = s1.l();
        goto L6
    }

    private final void n(JSONObject r5) {
        String r0 = com.yy.base.utils.a.d(g.b);
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r5.optString(r0);
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        boolean r3 = false;
        m.l("LoginService", "updateBgUrl channelId = " + r0 + ", url " + r1 + ", json " + r5, new Object[0]);
        if (r1.length() <= 0) goto L12;
        r3 = true;
    L12:
        if (r3 == false) goto L15;
        l().setMainBgUrl(r1);
        return;
    }

    @Override // com.yy.hiyo.login.service.a
    public void Dt(final long r4) {
        m.l("LoginService", "checkRevoke activatedTimestamp " + r4, new Object[0]);
        if (r4 > 0) goto L5;
        return;
    L5:
        u.W(new com.yy.hiyo.login.security.service.b(r4));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return l();
    }

    @Override // com.yy.hiyo.login.service.a
    public void gj(@NotNull AccountInfo r4, int r5, @Nullable Function1<? super n, Unit> r6, @Nullable Function1<? super Integer, Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "info");
        Message r0 = Message.obtain();
        r0.what = s0.y;
        r0.obj = j0.k(new Pair[]{o.a("account_info", r4), o.a("stat_index", Integer.valueOf(r5)), o.a("callback", new b(r6, r7))});
        v.r().v(r0);
    }

    @NotNull
    public LoginModuleData l() {
        return this.a;
    }
}
