package com.joyy.hiyo.setting.security.password.ui;

import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordPage;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ModifyPasswordWindow extends BasePasswordWindow {
    public ModifyPasswordWindow() {
        super("ModifyPassword", null, null, null, 14, null);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        final PasswordPage r0 = new PasswordPage(r1, null, 2, null);
        r0.setTips(R.string.account_security_input_pwd_modify);
        r0.setFindPwdVisible(true);
        r0.setNext(new AnonymousClass1(this, r0));
        getBaseLayer().addView(r0);
    }

    public static final /* synthetic */ void Cc(ModifyPasswordWindow r0, String r1, PasswordPage r2) {
        r0.Ec(r1, r2);
    }

    private final void Ec(String r4, final PasswordPage r5) {
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).z9(r4, new ModifyPasswordWindow$verifyPwd$1(this), new ModifyPasswordWindow$verifyPwd$2(r5));
    }
}
