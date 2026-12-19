package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.annotation.SuppressLint;
import android.content.Context;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class SetPasswordWindow extends BasePasswordWindow {
    public SetPasswordWindow() {
        super("SetPassword", null, null, null, 14, null);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        PasswordPage r0 = new PasswordPage(r1, null, 2, null);
        r0.setTips(R.string.account_security_set_pwd_input_new_pwd_first_set);
        r0.setNext(new AnonymousClass1(this));
        getBaseLayer().addView(r0);
        com.joyy.hiyo.setting.a.b("securitypassword_set_pg_show", null, 2, null);
    }
}
