package com.yy.hiyo.login;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.login.changebind.ChangeBindService;
import com.yy.hiyo.login.internal.ThirdPartyProfileUploadService;
import com.yy.hiyo.login.privacy.AppPolicyService;
import com.yy.hiyo.login.security.route.LoginUiService;
import com.yy.hiyo.login.security.service.LoginService;
import com.yy.hiyo.login.security.service.PhoneLoginService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class r0 extends com.yy.appbase.core.a {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.service.c0 a;

        public a(com.yy.appbase.service.c0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.service.apppolicy.a r0 = (com.yy.appbase.service.apppolicy.a) this.a.U(com.yy.appbase.service.apppolicy.a.class);
            if (r0 == null) goto L6;
            r0.A9();
            return;
        }
    }

    public r0() {
    }

    private final void A() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHOW_LOGIN_GUIDE_DIALOG}, null, com.yy.hiyo.login.guest.d.class, new i0());
    }

    private static final com.yy.hiyo.login.guest.d B(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.login.guest.d(r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.guest.d g(com.yy.framework.core.m r0) {
        return B(r0);
    }

    public static /* synthetic */ com.yy.appbase.service.e0 h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return q(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.changebind.x i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return w(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.service.b j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return u(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.route.a k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return s(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.changebind.w l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return x(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.language.f m(com.yy.framework.core.m r0) {
        return z(r0);
    }

    public static /* synthetic */ com.yy.hiyo.login.service.a n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return t(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.apppolicy.a o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return r(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.h p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return v(r0, r1);
    }

    private static final com.yy.appbase.service.e0 q(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.login.tiktok.b();
    }

    private static final com.yy.appbase.service.apppolicy.a r(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new AppPolicyService(r1);
    }

    private static final com.yy.hiyo.login.security.route.a s(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new LoginUiService();
    }

    private static final com.yy.hiyo.login.service.a t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new LoginService();
    }

    private static final com.yy.hiyo.login.service.b u(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new PhoneLoginService();
    }

    private static final com.yy.hiyo.login.security.setting.h v(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ThirdPartyProfileUploadService();
    }

    private static final com.yy.hiyo.login.changebind.x w(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.login.changebind.v();
    }

    private static final com.yy.hiyo.login.changebind.w x(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChangeBindService();
    }

    private final void y() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG, com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG_DEBUG}, null, com.yy.hiyo.login.language.f.class, new h0());
    }

    private static final com.yy.hiyo.login.language.f z(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.login.language.f(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L6;
        r2.a(com.yy.appbase.service.e0.class, new j0());
        r2.a(com.yy.appbase.service.apppolicy.a.class, new k0());
        com.yy.base.taskexecutor.u.X(new a(r2), 0);
        r2.a(com.yy.hiyo.login.security.route.a.class, new l0());
        r2.a(com.yy.hiyo.login.service.a.class, new m0());
        r2.a(com.yy.hiyo.login.service.b.class, new n0());
        r2.a(com.yy.hiyo.login.security.setting.h.class, new o0());
        r2.a(com.yy.hiyo.login.changebind.x.class, new p0());
        r2.a(com.yy.hiyo.login.changebind.w.class, new q0());
        r2.U(com.yy.hiyo.login.service.a.class);
        r2.U(com.yy.hiyo.login.security.route.a.class);
        return;
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        A();
        y();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        com.yy.hiyo.login.basicprofile.a.JO(ServiceManagerProxy.d());
    }
}
