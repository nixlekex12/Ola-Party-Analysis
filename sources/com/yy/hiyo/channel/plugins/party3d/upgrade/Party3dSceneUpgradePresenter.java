package com.yy.hiyo.channel.plugins.party3d.upgrade;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.switchscene.Party3dSceneSwitchPresenter;
import com.yy.hiyo.channel.plugins.party3d.switchscene.ScenePanelType;
import com.yy.hiyo.mvp.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dSceneUpgradePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private String h;

    @Nullable
    private Party3dFurnitureBannerView i;

    @NotNull
    private final j j;

    public Party3dSceneUpgradePresenter() {
        this.h = "";
        this.j = k.b(new Party3dSceneUpgradePresenter$pluginChangedCallBack$2(this));
    }

    public static final /* synthetic */ String jf(Party3dSceneUpgradePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void kf(Party3dSceneUpgradePresenter r0, String r1) {
        r0.h = r1;
    }

    private final Party3dSceneUpgradePresenter$pluginChangedCallBack$2.a mf() {
        return (Party3dSceneUpgradePresenter$pluginChangedCallBack$2.a) this.j.getValue();
    }

    private final void nf() {
        String r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel.plugi…ce.curPluginData.pluginId");
        com.duowan.hiyo.furniture.base.model.bean.b r0 = new com.duowan.hiyo.furniture.base.model.bean.b(r1);
        r0.c(2);
        v.r().e(com.duowan.hiyo.furniture.base.a.a.c(), r0);
        com.duowan.hiyo.furniture.base.common.a.a.k();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        String r3 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.curPluginData.pluginId");
        this.h = r3;
        getChannel().R2().Y2(mf());
    }

    @Nullable
    public final Party3dFurnitureBannerView lf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class)).M().clear();
        getChannel().R2().k1(mf());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void pf(boolean r2) {
        if (r2 == false) goto L4;
        nf();
        return;
    L4:
        ((Party3dSceneSwitchPresenter) getPresenter(Party3dSceneSwitchPresenter.class)).kf(ScenePanelType.UPGRADE);
    }

    public final void qf(@Nullable Party3dFurnitureBannerView r1) {
        this.i = r1;
    }
}
