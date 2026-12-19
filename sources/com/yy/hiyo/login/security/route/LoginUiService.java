package com.yy.hiyo.login.security.route;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o0;
import com.yy.base.logger.m;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.p;
import com.yy.hiyo.login.basicprofile.SetPwdWindow;
import com.yy.hiyo.login.changebind.x;
import com.yy.hiyo.login.relogin.OneTapLoginWindow;
import com.yy.hiyo.login.s0;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LoginUiService implements a {

    @NotNull
    private final j a;

    public LoginUiService() {
        this.a = k.b(LoginUiService$isNewPasswordUi$2.INSTANCE);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public boolean Gh() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void Kg() {
        ((x) ServiceManagerProxy.getService(x.class)).LE();
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void Qb() {
        Message r0 = Message.obtain();
        r0.what = d.SHOW_HELP_CENTER_WINDOW;
        Bundle r1 = new Bundle();
        r1.putString("jump_url", UriProvider.w0());
        r0.setData(r1);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void cM() {
        o0.c(this, new OneTapLoginWindow(), false, 2, null);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void ge() {
        StringBuilder r0 = new StringBuilder();
        r0.append("checkOpenSetPwd ");
        ABConfig<i> r1 = com.yy.appbase.abtest.newab.d.h0;
        r0.append(r1);
        m.l("LoginUiService", r0.toString(), new Object[0]);
        if (r1.matchB() == true) goto L5;
        return;
    L5:
        AccountInfo r2 = com.yy.hiyo.login.account.m.q().n();
        if (r2.loginType == 2) goto L8;
        return;
    L8:
        p r3 = com.yy.hiyo.login.account.m.q().r(r2.uuid);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getPhoneRecord(info.uuid)");
        m.l("LoginUiService", "checkOpenSetPwd isNewRegister " + r2.isNewRegister() + ",hasPhonePwd " + r2.hasPhonePwd + ", record.hadPwd: " + r3.d(), new Object[0]);
        if (r2.hasPhonePwd == false) goto L11;
        return;
    L11:
        if (r3.d() == false) goto L13;
        return;
    L13:
        if (r2.loginType != 2) goto L18;
        p3(LoginUiService$checkOpenSetPwd$1.INSTANCE);
        return;
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return a.C2066a.a(this);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void oE(int r1, int r2) {
        a.C2066a.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void p3(@NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onFinish");
        m.l("LoginUiService", "openSetPwdProfile", new Object[0]);
        o0.c(this, new SetPwdWindow(r5), false, 2, null);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void qE(@NotNull final String r2, @NotNull final Function1<? super String, Unit> r3, @NotNull final Function2<? super String, ? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "verifyJson");
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onFail");
        com.yy.weight.extensions.k.w(this, new LoginUiService$openRiskVerify$1(r2, this, r3, r4));
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void qk(int r3) {
        v.r().b(s0.n, r3);
    }

    @Override // com.yy.hiyo.login.security.route.a
    public void qs(@NotNull final String r2, @NotNull final Function1<? super String, Unit> r3, @NotNull final Function2<? super String, ? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "riskEncodedJson");
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onFail");
        com.yy.weight.extensions.k.w(this, new LoginUiService$openRiskVerifyByEncodedJson$1(r2, this, r3, r4));
    }
}
