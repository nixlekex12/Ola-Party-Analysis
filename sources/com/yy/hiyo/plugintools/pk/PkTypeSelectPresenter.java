package com.yy.hiyo.plugintools.pk;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PkTypeSelectPresenter extends AbsPlayToolsPresenter implements a {

    @NotNull
    private final j h;

    public PkTypeSelectPresenter() {
        this.h = k.b(new PkTypeSelectPresenter$panel$2(this));
    }

    public static final /* synthetic */ PkTypeSelectPanel mf(PkTypeSelectPresenter r0) {
        return r0.nf();
    }

    private final PkTypeSelectPanel nf() {
        return (PkTypeSelectPanel) this.h.getValue();
    }

    private final void pf() {
        ((IAudioInnerPkModulePresenter) getPresenter(IAudioInnerPkModulePresenter.class)).jf(e(), new PkTypeSelectPresenter$showPanel$1(this));
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 == null) goto L5;
        boolean r1 = r0.d();
    L6:
        nf().setIsShowPkIncome(r1);
        nf().a0(ef());
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.pk.a
    public void D2() {
        ((IAudioInnerPkModulePresenter) getPresenter(IAudioInnerPkModulePresenter.class)).showInvitePanel();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable com.yy.appbase.callback.b<String> r3) {
        if (r3 == null) goto L4;
        r3.O1("", new Object[0]);
    L4:
        pf();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        pf();
    }

    @Override // com.yy.hiyo.plugintools.pk.a
    public void sd() {
        ((IAudioPkModulePresenter) getPresenter(IAudioPkModulePresenter.class)).jf();
    }
}
