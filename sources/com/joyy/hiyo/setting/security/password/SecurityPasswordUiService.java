package com.joyy.hiyo.setting.security.password;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.joyy.hiyo.setting.security.password.question.ModifyQuestionWindow;
import com.joyy.hiyo.setting.security.password.ui.FindPasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.ModifyPasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.SecurityPasswordMainWindow;
import com.joyy.hiyo.setting.security.password.ui.VerifyPasswordWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SecurityPasswordUiService implements com.joyy.hiyo.setting.security.password.b {

    @NotNull
    private WeakReference<SecurityPasswordMainWindow> a;

    @NotNull
    private final kotlin.j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ SecurityPasswordMainWindow a;
        final /* synthetic */ SecurityPasswordUiService b;

        public a(SecurityPasswordMainWindow r1, SecurityPasswordUiService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SecurityPasswordMainWindow r0 = this.a;
            if (ViewCompat.a0(r0) == false) goto L5;
            SecurityPasswordUiService.b(this.b, new WeakReference(this.a));
        L6:
            SecurityPasswordMainWindow r1 = this.a;
            if (ViewCompat.a0(r1) == true) goto L9;
            SecurityPasswordUiService.b(this.b, new WeakReference(null));
            return;
        L9:
            r1.addOnAttachStateChangeListener(new c(r1, this.b));
            return;
        L5:
            r0.addOnAttachStateChangeListener(new b(r0, this.b, this.a));
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ SecurityPasswordUiService b;
        final /* synthetic */ SecurityPasswordMainWindow c;

        public b(View r1, SecurityPasswordUiService r2, SecurityPasswordMainWindow r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            SecurityPasswordUiService.b(this.b, new WeakReference(this.c));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }
    }

    @SourceDebugExtension
    public static final class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ SecurityPasswordUiService b;

        public c(View r1, SecurityPasswordUiService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            SecurityPasswordUiService.b(this.b, new WeakReference(null));
        }
    }

    public SecurityPasswordUiService() {
        this.a = new WeakReference(null);
        this.b = kotlin.k.b(SecurityPasswordUiService$firstSetPasswordFlow$2.INSTANCE);
    }

    public static final /* synthetic */ void b(SecurityPasswordUiService r0, WeakReference r1) {
        r0.a = r1;
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void Cs() {
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openFindPasswordPage", new Object[0]);
        o0.c(this, new FindPasswordWindow(), false, 2, null);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void Ex(int r6, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "next");
        SecurityPasswordData r0 = ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).M();
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "runAfterSetPassword hasPassword " + r0.getHasPassword(), new Object[0]);
        if (r0.getHasPassword() == true) goto L5;
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "runAfterSetPassword hasPassword false", new Object[0]);
        d(r6);
        return;
    L5:
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "runAfterSetPassword run next", new Object[0]);
        r7.invoke();
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void Jr() {
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openModifyQuestionPage", new Object[0]);
        o0.c(this, new ModifyQuestionWindow(), false, 2, null);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void Re() {
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openHelpCenter", new Object[0]);
        v.r().c(com.yy.hiyo.mixmodule.base.b.g, -1, 14);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void Rq() {
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openModifyPasswordPage", new Object[0]);
        o0.c(this, new ModifyPasswordWindow(), false, 2, null);
    }

    @NotNull
    public FirstSetPasswordFlow c() {
        return (FirstSetPasswordFlow) this.b.getValue();
    }

    public void d(int r1) {
        com.joyy.hiyo.setting.security.password.b.a.b(this, r1);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public /* bridge */ /* synthetic */ com.joyy.hiyo.setting.security.password.a ef() {
        return c();
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return com.joyy.hiyo.setting.security.password.b.a.a(this);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void ha() {
        boolean r1 = false;
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openMainPage " + this.a.get(), new Object[0]);
        if (this.a.get() != null) goto L5;
        r1 = true;
    L5:
        SecurityPasswordMainWindow r0 = this.a.get();
        if (r0 != null) goto L8;
        r0 = new SecurityPasswordMainWindow();
    L8:
        u.X(new a(r0, this), 200);
        o0.b(this, r0, r1);
    }

    @Override // com.joyy.hiyo.setting.security.password.b
    public void k5(@NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onNext");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openVerifyPasswordPage", new Object[0]);
        o0.c(this, new VerifyPasswordWindow(r5), false, 2, null);
    }
}
