package com.joyy.hiyo.setting.security.password.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.joyy.hido.setting.databinding.v;
import com.joyy.hiyo.setting.security.SecurityCenterWindow;
import com.live.party.R;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SecurityPasswordMainWindow extends EmptyWindow {

    @NotNull
    private final v b;

    public SecurityPasswordMainWindow() {
        super("SecurityPasswordMain", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        v r0 = v.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…wordMainBinding::inflate)");
        this.b = r0;
        YYTextView r4 = r0.b.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.itemChangePassword.rightTips");
        k.Y(r4);
        r0.b.c.setText(x0.k(R.string.setting_security_setted_pwd));
        r0.b.b.setText(x0.k(R.string.account_security_security_change_security_code));
        YYTextView r7 = r0.c.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.itemChangeQuestion.rightTips");
        k.E(r7);
        r0.c.b.setText(x0.k(R.string.account_security_security_change_security_question));
        r0.b.b().setOnClickListener(new f());
        r0.c.b().setOnClickListener(new g());
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r8 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = v.c(r8, r1, r3);
        goto L15
    }

    public static /* synthetic */ void Cc(View r0) {
        Fc(r0);
    }

    public static /* synthetic */ void Ec(View r0) {
        Ic(r0);
    }

    private static final void Fc(View r2) {
        ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).Rq();
        com.joyy.hiyo.setting.a.b("securitypassword_change_click", null, 2, null);
    }

    private static final void Ic(View r2) {
        ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).Jr();
        com.joyy.hiyo.setting.a.b("securityquestion_change_click", null, 2, null);
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.joyy.hiyo.setting.a.b("securitypassword_management_show", null, 2, null);
    }

    @Override // com.yy.appbase.service.EmptyWindow
    public boolean wc() {
        if ((getEnv().k2().h(this) instanceof SecurityCenterWindow) == true) goto L6;
        ((com.yy.hiyo.login.security.setting.g) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.g.class)).hD(false);
    L6:
        return super.wc();
    }
}
