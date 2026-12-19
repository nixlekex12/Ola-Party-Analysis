package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.SuppressLint;
import android.content.Context;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class SetPasswordConfirmWindow extends BasePasswordWindow {

    @NotNull
    private final String b;

    public SetPasswordConfirmWindow(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "pwd");
        super("SetPasswordConfirm", null, null, null, 14, null);
        this.b = r9;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        PasswordPage r10 = new PasswordPage(r0, null, 2, null);
        r10.setTips(R.string.account_security_set_pwd_input_new_pwd_confirm);
        r10.setNext(new AnonymousClass1(this));
        getBaseLayer().addView(r10);
        com.joyy.hiyo.setting.a.b("securitypasswordset_passwordverify_pg_show", null, 2, null);
    }

    public static final /* synthetic */ String Cc(SetPasswordConfirmWindow r0) {
        return r0.b;
    }
}
