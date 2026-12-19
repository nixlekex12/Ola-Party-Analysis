package com.joyy.hiyo.setting;

import androidx.annotation.Keep;
import com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityService;
import com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityUiService;
import com.joyy.hiyo.setting.security.delaccount.service.DelAccountService;
import com.joyy.hiyo.setting.security.device.service.DeviceManagerService;
import com.joyy.hiyo.setting.security.device.service.SecurityCenterUiService;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordUiService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class SettingModuleLoader extends com.yy.appbase.core.a {

    @NotNull
    private final c module;

    public SettingModuleLoader() {
        this.module = new c();
    }

    private static final com.yy.hiyo.login.security.setting.c afterEnvInit$lambda$8$lambda$0(SettingModuleLoader r0, m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return new AccountSecurityService(r0.module.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final com.yy.hiyo.login.security.setting.d afterEnvInit$lambda$8$lambda$1(m r2, c0 r3) {
        Intrinsics.checkNotNullExpressionValue(r2, "env");
        return new AccountSecurityUiService(r2, null, 2, 0 == true ? 1 : 0);
    }

    private static final com.yy.hiyo.login.security.setting.g afterEnvInit$lambda$8$lambda$2(m r0, c0 r1) {
        return new SecurityCenterUiService();
    }

    private static final com.yy.hiyo.login.security.setting.f afterEnvInit$lambda$8$lambda$3(m r0, c0 r1) {
        return new com.joyy.hiyo.setting.security.device.service.c();
    }

    private static final com.yy.hiyo.login.security.setting.e afterEnvInit$lambda$8$lambda$4(m r0, c0 r1) {
        return new DeviceManagerService();
    }

    private static final ISecurityPasswordService afterEnvInit$lambda$8$lambda$5(m r0, c0 r1) {
        return new SecurityPasswordService();
    }

    private static final com.joyy.hiyo.setting.security.password.b afterEnvInit$lambda$8$lambda$6(m r0, c0 r1) {
        return new SecurityPasswordUiService();
    }

    private static final com.joyy.hiyo.setting.security.delaccount.service.a afterEnvInit$lambda$8$lambda$7(m r0, c0 r1) {
        return new DelAccountService();
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.e g(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$4(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.d h(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.joyy.hiyo.setting.security.password.b i(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$6(r0, r1);
    }

    public static /* synthetic */ ISecurityPasswordService j(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$5(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.g k(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$2(r0, r1);
    }

    public static /* synthetic */ com.joyy.hiyo.setting.security.delaccount.service.a l(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.c m(SettingModuleLoader r0, m r1, c0 r2) {
        return afterEnvInit$lambda$8$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.hiyo.login.security.setting.f n(m r0, c0 r1) {
        return afterEnvInit$lambda$8$lambda$3(r0, r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        c0 r0 = ServiceManagerProxy.c();
        r0.a(com.yy.hiyo.login.security.setting.c.class, new d(this));
        r0.a(com.yy.hiyo.login.security.setting.d.class, new e());
        r0.a(com.yy.hiyo.login.security.setting.g.class, new f());
        r0.a(com.yy.hiyo.login.security.setting.f.class, new g());
        r0.a(com.yy.hiyo.login.security.setting.e.class, new h());
        r0.a(ISecurityPasswordService.class, new i());
        r0.a(com.joyy.hiyo.setting.security.password.b.class, new j());
        r0.a(com.joyy.hiyo.setting.security.delaccount.service.a.class, new k());
    }
}
