package com.yy.hiyo.login.tiktok;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.j1;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.g;
import com.yy.hiyo.login.request.LoginRequestManager;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.loginrequest.i;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.LoginErrorResult;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class TikTokController extends com.yy.hiyo.login.b {

    @NotNull
    private final j h;

    public static final class a implements s {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.s
        public void a(int r3, @Nullable Exception r4) {
            g r5 = this.a;
            if (r5 == null) goto L6;
            r5.onError("" + r3, "");
            return;
        }

        @Override // com.yy.socialplatformbase.callback.s
        public void b(@NotNull com.yy.socialplatformbase.d r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            g r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(new UserInfo.Builder().avatar(r4.a()).nick(r4.b()));
            return;
        }
    }

    public static final class b implements i {
        final /* synthetic */ TikTokController a;

        b(TikTokController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(@Nullable n r5) {
            m.l("FTLoginTikTok.TikTokController", "handleLoginResult onSuccess " + r5, new Object[0]);
            AccountInfo r0 = AccountInfo.obtain(r5);
            r0.loginType = 13;
            String r1 = null;
            if (r5 == null) goto L5;
            String r2 = r5.h;
        L6:
            String r3 = "";
            if (r2 != null) goto L9;
            r2 = "";
        L9:
            r0.userName = r2;
            if (r5 == null) goto L12;
            r1 = r5.i;
        L12:
            if (r1 == null) goto L15;
            r3 = r1;
        L15:
            r0.iconUrl = r3;
            TikTokController.IO(this.a).mg(this.a, r0);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            m.d("FTLoginTikTok.TikTokController", "handleLoginResult onError " + r3 + ", " + r4 + ',' + r5, new Object[0]);
            TikTokController.IO(this.a).al(this.a, r3, r4);
            this.a.sendMessage(s0.h);
            if (Intrinsics.c("170507", r3) == true) goto L5;
            return;
        L5:
            if (com.yy.base.utils.g.e() == false) goto L9;
            com.yy.hiyo.login.utils.c.a("" + r4, TikTokController.HO(this.a));
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ Application b;
        final /* synthetic */ d c;

        public c(Ref$BooleanRef r1, Application r2, d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("FTLoginTikTok.TikTokController", "monitorAuthActivity isWebAuth " + this.a.element, new Object[0]);
            this.b.unregisterActivityLifecycleCallbacks(this.c);
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "tiktok_click_result");
            if (this.a.element == false) goto L5;
            String r1 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("tiktok_click_result_type", r1));
            return;
        L5:
            r1 = "2";
            goto L6
        }
    }

    public static final class d implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ Ref$BooleanRef a;

        d(Ref$BooleanRef r1) {
            this.a = r1;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity r5, @Nullable Bundle r6) {
            Intrinsics.checkNotNullParameter(r5, "activity");
            Ref$BooleanRef r7 = this.a;
            String r8 = r5.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(r8, "activity.javaClass.name");
            r7.element = h.U(r8, "TikTokWebAuthorizeActivity", false, 2, null);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            Intrinsics.checkNotNullParameter(r3, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }
    }

    public static final class e implements com.yy.socialplatformbase.callback.i {
        final /* synthetic */ TikTokController a;

        e(TikTokController r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            com.yy.base.featurelog.d.b("FTLoginTikTok", "authorization error: %s", new Object[]{r4});
            this.a.uO().al(this.a, String.valueOf(r4.a), r4.c);
            this.a.sendMessage(s0.h);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            com.yy.base.featurelog.d.b("FTLoginTikTok", "authorization success", new Object[0]);
            TikTokController.KO(this.a, r4);
            this.a.uO().NA(this.a);
            TikTokController.JO(this.a, r4);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            com.yy.base.featurelog.d.b("FTLoginTikTok", "authorization cancel", new Object[0]);
            this.a.uO().al(this.a, "116", "");
            this.a.sendMessage(s0.h);
        }
    }

    public TikTokController(@NotNull com.yy.framework.core.m r2, @NotNull com.yy.hiyo.login.e r3, @NotNull JLoginTypeInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        Intrinsics.checkNotNullParameter(r4, "loginTypeInfo");
        super(r2, r3, r4, 13);
        this.h = k.b(TikTokController$adapter$2.INSTANCE);
    }

    public static final /* synthetic */ Context HO(TikTokController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.hiyo.login.e IO(TikTokController r0) {
        return r0.a;
    }

    public static final /* synthetic */ void JO(TikTokController r0, com.yy.socialplatformbase.data.c r1) {
        r0.MO(r1);
    }

    public static final /* synthetic */ void KO(TikTokController r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
    }

    private final com.yy.socialplatformbase.a LO() {
        return (com.yy.socialplatformbase.a) this.h.getValue();
    }

    private final void MO(com.yy.socialplatformbase.data.c r9) {
        LoginRequestManager r1 = uO().IL();
        int r2 = LO().e();
        com.yy.socialplatformbase.data.b r10 = r9.a;
        r1.s(r2, r10.c, r10.b, r10.a, "", new b(this));
    }

    private final void NO() {
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        d r1 = new d(r0);
        Context r2 = getEnvironment().getContext().getApplicationContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Application");
        Application r3 = (Application) r2;
        r3.registerActivityLifecycleCallbacks(r1);
        u.X(new c(r0, r3, r1), 2000);
    }

    @Override // com.yy.hiyo.login.b
    public void AO(@Nullable AccountInfo r2, @Nullable g r3) {
        LO().j(new a(r3));
    }

    @Override // com.yy.hiyo.login.b
    public void CO(@Nullable Intent r2) {
        super.CO(r2);
        LO().u(r2);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        com.yy.base.featurelog.d.b("FTLoginTikTok", "start login", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        com.yy.base.featurelog.d.b("FTLoginGoogle", "start tiktok login network unavailable", new Object[0]);
        return;
    L6:
        NO();
        LO().p(new e(this));
    }
}
