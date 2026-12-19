package com.yy.hiyo.mvp.base;

import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class r extends com.yy.framework.core.k {
    private h a;

    public r(com.yy.framework.core.m r1) {
        super(r1);
        wO();
    }

    public FragmentActivity getContext() {
        return getActivity();
    }

    @Override // com.yy.framework.core.k, com.yy.framework.core.b
    public /* bridge */ /* synthetic */ com.yy.base.bridge.c getDialogLinkManager() {
        return getDialogLinkManager();
    }

    @Override // com.yy.framework.core.k, com.yy.framework.core.b
    public com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return this.mDialogLinkManager;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        if (tO() == false) goto L6;
        uO();
        wO();
        return;
    }

    protected boolean tO() {
        return true;
    }

    protected void uO() {
        com.yy.base.logger.m.l("MvpController", "destroyMvpContext %s", new Object[]{this.a});
        this.a = null;
    }

    protected h vO() {
        return this.a;
    }

    protected void wO() {
        com.yy.base.logger.m.l("MvpController", "newMvpContextInstance %s", new Object[]{this.a});
        if (com.yy.base.g.f == false) goto L11;
        h r0 = this.a;
        if (r0 == null) goto L11;
        if (r0.isDestroy() == true) goto L11;
        com.yy.base.logger.m.e("MvpController", new IllegalStateException("newMvpContextInstance 上一个IMvpContext没有正确销毁"));
        throw new IllegalStateException("newMvpContextInstance 上一个IMvpContext没有正确销毁");
    L11:
        this.a = PageMvpContext.k.a(getContext());
    }
}
