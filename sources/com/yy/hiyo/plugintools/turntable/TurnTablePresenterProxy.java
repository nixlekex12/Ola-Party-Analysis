package com.yy.hiyo.plugintools.turntable;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.callback.b;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class TurnTablePresenterProxy extends AbsPlayToolsPresenter {
    public TurnTablePresenterProxy() {
    }

    private final void mf() {
        RoomTrack.INSTANCE.reportRouBtnClick(getChannel().e());
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable b<String> r1) {
        mf();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        mf();
    }
}
