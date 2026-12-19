package com.joyy.hiyo.setting.security.password.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordPage;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ModifyNewPwdWindow extends BasePasswordWindow {
    public ModifyNewPwdWindow() {
        super("ModifyNewPwd", null, null, null, 14, null);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        PasswordPage r0 = new PasswordPage(r1, null, 2, null);
        r0.setTips(R.string.account_security_set_pwd_input_new_pwd);
        r0.setNext(new AnonymousClass1(this));
        getBaseLayer().addView(r0);
    }
}
