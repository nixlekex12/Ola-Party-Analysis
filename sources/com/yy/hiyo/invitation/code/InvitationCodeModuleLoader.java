package com.yy.hiyo.invitation.code;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class InvitationCodeModuleLoader extends com.yy.appbase.core.a {
    public InvitationCodeModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.invitation.code.base.service.a g(m r0, c0 r1) {
        return initInvitationCodeService$lambda$0(r0, r1);
    }

    private final void initInvitationCodeService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.invitation.code.base.service.a.class, new a());
        return;
    }

    private static final com.yy.hiyo.invitation.code.base.service.a initInvitationCodeService$lambda$0(m r0, c0 r1) {
        return new com.yy.hiyo.invitation.code.servic.a();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        initInvitationCodeService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }
}
