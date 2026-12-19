package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.login.changebind.ChangeBindService;
import com.yy.hiyo.login.internal.ThirdPartyProfileUploadService;
import com.yy.hiyo.login.security.route.LoginUiService;
import com.yy.hiyo.login.security.service.LoginService;
import com.yy.hiyo.login.security.service.PhoneLoginService;

/* JADX INFO: loaded from: classes3.dex */
public class u2 implements com.hgrouter.service.e {

    private static class a {
        static final u2 a = null;

        static {
            a = new u2();
        }
    }

    public u2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.e0.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.login.tiktok.b();
    L6:
        if (com.yy.hiyo.login.security.setting.h.class.equals(r2) == false) goto L9;
        return (T) new ThirdPartyProfileUploadService();
    L9:
        if (com.yy.hiyo.login.security.route.a.class.equals(r2) == false) goto L12;
        return (T) new LoginUiService();
    L12:
        if (com.yy.hiyo.login.service.b.class.equals(r2) == false) goto L15;
        return (T) new PhoneLoginService();
    L15:
        if (com.yy.hiyo.login.service.a.class.equals(r2) == false) goto L18;
        return (T) new LoginService();
    L18:
        if (com.yy.hiyo.login.changebind.w.class.equals(r2) == false) goto L21;
        return (T) new ChangeBindService();
    L21:
        if (com.yy.hiyo.login.changebind.x.class.equals(r2) == true) goto L31;
        return null;
    L31:
        return (T) new com.yy.hiyo.login.changebind.v();
    }
}
