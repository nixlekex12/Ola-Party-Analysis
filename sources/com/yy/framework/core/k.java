package com.yy.framework.core;

import androidx.fragment.app.FragmentActivity;
import com.yy.base.bridge.FrameworkBridge;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k extends b {
    private final com.yy.appbase.service.c mCompatServiceManager;
    protected com.yy.framework.core.ui.dialog.frame.h mDialogLinkManager;
    protected com.yy.appbase.service.c0 mServiceManager;

    public k(m r3) {
        super(r3);
        com.yy.appbase.service.c r4 = new com.yy.appbase.service.c();
        this.mCompatServiceManager = r4;
        this.mDialogLinkManager = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
        com.yy.appbase.service.c0 r5 = r4;
        if (com.yy.base.g.a == false) goto L5;
        r5 = FrameworkBridge.INSTANCE.getServiceManager();
    L5:
        this.mServiceManager = r5;
    }

    public FragmentActivity getActivity() {
        return getEnvironment().getActivity();
    }

    @Override // com.yy.framework.core.b
    public /* bridge */ /* synthetic */ com.yy.base.bridge.c getDialogLinkManager() {
        return getDialogLinkManager();
    }

    @Override // com.yy.framework.core.b
    public com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return this.mDialogLinkManager;
    }

    public com.yy.appbase.service.c0 getServiceManager() {
        if (com.yy.base.g.a == false) goto L7;
        return FrameworkBridge.INSTANCE.getServiceManager();
    L7:
        return this.mCompatServiceManager;
    }
}
