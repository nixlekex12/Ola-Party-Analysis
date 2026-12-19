package com.joyy.hiyo.setting.security.device.service;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.joyy.hiyo.setting.security.SecurityCenterEntryView;
import com.joyy.hiyo.setting.security.SecurityCenterWindow;
import com.joyy.hiyo.setting.security.loginhistory.LoginHistoryWindow;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SecurityCenterUiService implements com.yy.hiyo.login.security.setting.g {

    @Nullable
    private WeakReference<SecurityCenterWindow> a;

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ SecurityCenterUiService b;

        public a(View r1, SecurityCenterUiService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            SecurityCenterUiService.b(this.b, null);
        }
    }

    public SecurityCenterUiService() {
    }

    public static final /* synthetic */ void b(SecurityCenterUiService r0, WeakReference r1) {
        r0.a = r1;
    }

    private final void c(boolean r4) {
        WeakReference<SecurityCenterWindow> r0 = this.a;
        if (r0 == null) goto L5;
        SecurityCenterWindow r1 = r0.get();
    L6:
        if (r1 == null) goto L8;
        getEnv().k2().r(r1, r4);
        return;
    L8:
        SecurityCenterWindow r2 = new SecurityCenterWindow();
        this.a = new WeakReference(r2);
        o0.b(this, r2, r4);
        if (ViewCompat.a0(r2) == true) goto L11;
        b(this, null);
        return;
    L11:
        r2.addOnAttachStateChangeListener(new a(r2, this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    static /* synthetic */ void d(SecurityCenterUiService r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.c(r1);
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return com.yy.hiyo.login.security.setting.g.a.a(this);
    }

    @Override // com.yy.hiyo.login.security.setting.g
    public void hD(boolean r2) {
        if (((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).M().getHasPassword() == false) goto L6;
        if (r2 == false) goto L6;
        ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).k5(new SecurityCenterUiService$openSecurityCenter$1(this));
        return;
    L6:
        c(r2);
    }

    @Override // com.yy.hiyo.login.security.setting.g
    public void rC() {
        o0.c(this, new LoginHistoryWindow(), false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.login.security.setting.g
    @NotNull
    public View wy() {
        Context r1 = getEnv().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        return new SecurityCenterEntryView(r1, null, 2, 0 == true ? 1 : 0);
    }
}
