package com.joyy.hiyo.setting.security.delaccount.service;

import com.yy.appbase.unifyconfig.config.DeleteAccountConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class DelAccountService implements a {
    public DelAccountService() {
    }

    @Override // com.joyy.hiyo.setting.security.delaccount.service.a
    public void A5() {
        com.joyy.hiyo.setting.security.internal.a.a(6, DelAccountService$openDelAccountPage$1.INSTANCE);
    }

    @Override // com.joyy.hiyo.setting.security.delaccount.service.a
    public boolean nm() {
        DeleteAccountConfig.a r0 = DeleteAccountConfig.Companion;
        if (r0.b() == true) goto L5;
    L7:
        return false;
    L5:
        if (r0.a() != DeleteAccountConfig.EntryPage.PERSONAL_SECURITY_SETTING) goto L7;
        return true;
    }

    @Override // com.joyy.hiyo.setting.security.delaccount.service.a
    public boolean sH() {
        DeleteAccountConfig.a r0 = DeleteAccountConfig.Companion;
        if (r0.b() == true) goto L5;
    L7:
        return false;
    L5:
        if (r0.a() != DeleteAccountConfig.EntryPage.SECURITY_CENTER) goto L7;
        return true;
    }
}
