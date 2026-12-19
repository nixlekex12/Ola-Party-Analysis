package com.yy.hiyo.channel.plugins.party3d.soloshow;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SoloShowSettingPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @Nullable
    private Party3dSoloShowSettingPanel h;

    public SoloShowSettingPresenter() {
    }

    public final void jf() {
        if (this.h != null) goto L5;
        this.h = new Party3dSoloShowSettingPanel(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        Party3dSoloShowSettingPanel r0 = this.h;
        if (r0 == null) goto L9;
        r0.Z(ef(), (com.yy.hiyo.channel.cbase.context.c) getMvpContext());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
    }
}
