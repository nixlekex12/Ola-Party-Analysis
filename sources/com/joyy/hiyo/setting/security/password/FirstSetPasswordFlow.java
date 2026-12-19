package com.joyy.hiyo.setting.security.password;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hiyo.setting.security.other.OtherAuth;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SetPasswordVerifyAccountWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SetPasswordVerifyPhoneWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SetPasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SetSecurityQuestionWindow;
import com.yy.appbase.service.n0;
import com.yy.appbase.service.o0;
import com.yy.hiyo.login.security.setting.BindItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class FirstSetPasswordFlow implements a, n0 {
    private int a;

    public FirstSetPasswordFlow() {
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void b(@NotNull String r5, @NotNull List<Question> r6) {
        Intrinsics.checkNotNullParameter(r5, "password");
        Intrinsics.checkNotNullParameter(r6, "questions");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openVerifyAccountPage", new Object[0]);
        o0.c(this, new SetPasswordVerifyAccountWindow(r5, r6), false, 2, null);
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void c(@NotNull String r5, @NotNull List<Question> r6, @NotNull BindItem r7, @NotNull Function1<? super Boolean, Unit> r8) {
        Intrinsics.checkNotNullParameter(r5, "password");
        Intrinsics.checkNotNullParameter(r6, "questions");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r8, "callback");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openVerifyPhone", new Object[0]);
        SetPasswordVerifyPhoneWindow r1 = new SetPasswordVerifyPhoneWindow(r5, r6, r8);
        r1.ad(r7.getCountryCode(), r7.getPhoneNum());
        o0.c(this, r1, false, 2, null);
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void d(int r1) {
        a.C0584a.a(this, r1);
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void e(int r5) {
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openSetPasswordPage, source " + r5, new Object[0]);
        i(r5);
        o0.c(this, new SetPasswordWindow(), false, 2, null);
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void f(@NotNull final String r10, @NotNull final List<Question> r11, @NotNull final BindItem r12, @NotNull final Function1<? super Boolean, Unit> r13) {
        Intrinsics.checkNotNullParameter(r10, "password");
        Intrinsics.checkNotNullParameter(r11, "questions");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r13, "callback");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openVerifyThirdParty " + r12, new Object[0]);
        final OtherAuth r0 = new OtherAuth(r12.getType());
        r0.b(new FirstSetPasswordFlow$openVerifyThirdParty$1(r12, r10, r11, r13, r0), new FirstSetPasswordFlow$openVerifyThirdParty$2(r13));
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return n0.a.a(this);
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public int getSource() {
        return this.a;
    }

    @Override // com.joyy.hiyo.setting.security.password.a
    public void h(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "password");
        com.yy.base.logger.m.l("AccountSecurity.SecurityPasswordUiService", "openSetSecurityQuestionPage", new Object[0]);
        o0.c(this, new SetSecurityQuestionWindow(r5), false, 2, null);
    }

    public void i(int r1) {
        this.a = r1;
    }
}
