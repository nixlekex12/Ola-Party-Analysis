package com.yy.hiyo.login.privacy;

import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.login.LoginTypeSelectWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class AppPolicyService_NewInstallKt {

    @Nullable
    private static com.yy.hiyo.login.privacy.a a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ Function0 b;

        public a(Ref$BooleanRef r1, Function0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ref$BooleanRef r0 = this.a;
            if (r0.element == true) goto L6;
            AppPolicyService_NewInstallKt.b(r0, this.b, "observeABTest, time out");
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements DefaultWindow.a {
        final /* synthetic */ Ref$BooleanRef a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ b a;

            public a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DefaultWindow.removeGlobalMonitor(this.a);
            }
        }

        b(Ref$BooleanRef r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void e(DefaultWindow r1) {
            q.i(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@Nullable DefaultWindow r3) {
            q.d(this, r3);
            if ((r3 instanceof LoginTypeSelectWindow) == false) goto L9;
            m.w("AppPolicyService.NewInstall", "observeABTest, onDetach LoginTypeSelectWindow", new Object[0]);
            this.a.element = true;
            com.yy.hiyo.login.privacy.a r4 = AppPolicyService_NewInstallKt.a();
            if (r4 == null) goto L7;
            r4.a();
        L7:
            AppPolicyService_NewInstallKt.c(null);
            u.X(new a(this), 0);
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    static {
    }

    public static final /* synthetic */ com.yy.hiyo.login.privacy.a a() {
        return a;
    }

    public static final /* synthetic */ void b(Ref$BooleanRef r0, Function0 r1, String r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void c(com.yy.hiyo.login.privacy.a r0) {
        a = r0;
    }

    private static final void d(AppPolicyService r3, final Function0<Unit> r4) {
        m.l("AppPolicyService.NewInstall", "observeABTest", new Object[0]);
        final Ref$BooleanRef r5 = new Ref$BooleanRef();
        DefaultWindow.addGlobalMonitor(new b(r5));
        ABConfig<i> r1 = d.l.z();
        Intrinsics.checkNotNullExpressionValue(r1, "NewABDefine.NEW_INSTALL_UNCHECK_POLICY");
        a = new com.yy.hiyo.login.privacy.a(r1, new AppPolicyService_NewInstallKt$observeABTest$2(r5, r4));
        u.X(new a(r5, r4), 2000);
    }

    private static final void e(Ref$BooleanRef r2, Function0<Unit> r3, String r4) {
        m.l("AppPolicyService.NewInstall", "observeABTest, callNext, " + r4, new Object[0]);
        r2.element = true;
        com.yy.hiyo.login.privacy.a r5 = a;
        if (r5 == null) goto L5;
        r5.a();
    L5:
        a = null;
        r3.invoke();
    }

    public static final void f(@NotNull final AppPolicyService r5, @NotNull final Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "next");
        StringBuilder r0 = new StringBuilder();
        r0.append("updateNewInstallCheckStatus, isNewInstalled ");
        r0.append(l.G());
        r0.append(", NEW_INSTALL_UNCHECK_POLICY: ");
        d r1 = d.l;
        r0.append(r1.z().getTest());
        r0.append(",matchB: ");
        r0.append(r1.z().matchB());
        m.l("AppPolicyService.NewInstall", r0.toString(), new Object[0]);
        if (l.G() == true) goto L7;
        r6.invoke();
        return;
    L7:
        if (d1.e("key_login_user_select_privacy_policy") == false) goto L11;
        m.l("AppPolicyService.NewInstall", "updateNewInstallCheckStatus, already check", new Object[0]);
        r6.invoke();
        return;
    L11:
        if (r1.z().matchB() == false) goto L14;
        m.l("AppPolicyService.NewInstall", "updateNewInstallCheckStatus, setCheckStatus false", new Object[0]);
        r5.WG(false);
        r6.invoke();
        return;
    L14:
        if (r1.z().getTest() != null) goto L18;
        d(r5, new AppPolicyService_NewInstallKt$updateNewInstallCheckStatus$1(r5, r6));
        return;
    }
}
