package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.joyy.hiyo.setting.security.delaccount.service.DelAccountService;
import com.joyy.hiyo.setting.security.device.service.DeviceManagerService;
import com.joyy.hiyo.setting.security.device.service.SecurityCenterUiService;
import com.joyy.hiyo.setting.security.password.FirstSetPasswordFlow;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordUiService;

/* JADX INFO: loaded from: classes3.dex */
public class q3 implements com.hgrouter.service.e {

    private static class a {
        static final q3 a = null;

        static {
            a = new q3();
        }
    }

    public q3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.login.security.setting.f.class.equals(r2) == false) goto L6;
        return (T) new com.joyy.hiyo.setting.security.device.service.c();
    L6:
        if (com.yy.hiyo.login.security.setting.g.class.equals(r2) == false) goto L9;
        return (T) new SecurityCenterUiService();
    L9:
        if (com.yy.hiyo.login.security.setting.e.class.equals(r2) == false) goto L12;
        return (T) new DeviceManagerService();
    L12:
        if (com.joyy.hiyo.setting.security.delaccount.service.a.class.equals(r2) == false) goto L15;
        return (T) new DelAccountService();
    L15:
        if (com.yy.appbase.service.n0.class.equals(r2) == false) goto L18;
        return (T) new FirstSetPasswordFlow();
    L18:
        if (ISecurityPasswordService.class.equals(r2) == false) goto L21;
        return (T) new SecurityPasswordService();
    L21:
        if (com.joyy.hiyo.setting.security.password.b.class.equals(r2) == true) goto L31;
        return null;
    L31:
        return (T) new SecurityPasswordUiService();
    }
}
