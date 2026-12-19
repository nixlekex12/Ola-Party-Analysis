package com.yy.hiyo.plugintools.calculator;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.callback.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.plugintools.base.a;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CalculatorPresenterProxy extends AbsPlayToolsPresenter {
    public CalculatorPresenterProxy() {
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable b<String> r2) {
        if (((a) ServiceManagerProxy.getService(a.class)).Ph(RoomPluginType.RPT_THROWTHUNDER.getValue()) == false) goto L6;
        ToastUtils.n(g.b, x0.k(R.string.tips_calculator_click_error));
        return;
    L6:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Jf();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        ((CalculatorSelectPresenter) getPresenter(CalculatorSelectPresenter.class)).qf();
    }
}
