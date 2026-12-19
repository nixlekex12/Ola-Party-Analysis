package com.joyy.hiyo.setting.security.password.ui;

import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordPage;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class VerifyPasswordWindow extends BasePasswordWindow {

    @NotNull
    private final Function1<Boolean, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public VerifyPasswordWindow(@NotNull Function1<? super Boolean, Unit> r9) {
        Intrinsics.checkNotNullParameter(r9, "onNext");
        super("VerifyPassword", null, null, null, 14, null);
        this.b = r9;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        final PasswordPage r10 = new PasswordPage(r0, null, 2, null);
        r10.setTips(R.string.account_security_input_pwd);
        r10.setFindPwdVisible(true);
        r10.setNext(new AnonymousClass1(this, r10));
        getBaseLayer().addView(r10);
    }

    public static final /* synthetic */ Function1 Cc(VerifyPasswordWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ void Ec(VerifyPasswordWindow r0, String r1, PasswordPage r2) {
        r0.Fc(r1, r2);
    }

    private final void Fc(String r4, final PasswordPage r5) {
        o0.e(this, null, 1, null);
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).z9(r4, new VerifyPasswordWindow$verifyPwd$1(this), new VerifyPasswordWindow$verifyPwd$2(this, r5));
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.joyy.hiyo.setting.a.b("securitypassword_verify_pg_show", null, 2, null);
    }
}
