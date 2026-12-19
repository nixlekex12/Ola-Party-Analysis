package com.duowan.hiyo.virtualscene.module.furniture;

import com.duowan.hiyo.furniture.base.b;
import com.duowan.hiyo.furniture.base.c;
import com.duowan.hiyo.furniture.base.model.bean.a;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.module.GameMessagePresent;
import com.duowan.hiyo.virtualscene.module.SceneContainerPresent;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import com.yy.hiyo.mvp.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class FurnitureGamePresenter extends BaseVirtualScenePresent implements b {

    @Nullable
    private IComGameCallAppCallBack c;

    @Nullable
    private com.duowan.hiyo.furniture.base.model.bean.b d;

    @NotNull
    private final j f;

    public FurnitureGamePresenter() {
        this.f = k.b(FurnitureGamePresenter$service$2.INSTANCE);
    }

    private final c af() {
        return (c) this.f.getValue();
    }

    @Override // com.duowan.hiyo.furniture.base.b
    public void D9(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        String r4 = com.yy.base.utils.json.a.o(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "toJson(notify)");
        r0.bf(r4, AppNotifyGameDefine.NotifyFurnitureChanged);
    }

    public void bf(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        this.d = new com.duowan.hiyo.furniture.base.model.bean.b(Xe().c());
        cf();
    }

    public void cf() {
        af().sk(Xe().c(), this);
    }

    public void df(@NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (getMvpContext().isDestroy() == false) goto L5;
        return;
    L5:
        this.c = r2;
        e0 r3 = ((SceneContainerPresent) getMvpContext().getPresenter(SceneContainerPresent.class)).af();
        if (r3 == null) goto L9;
        af().j4(r3);
        return;
    }

    public void ef() {
        af().Vz(Xe().c());
    }

    @Override // com.duowan.hiyo.furniture.base.b
    public void f6() {
        IComGameCallAppCallBack r0 = this.c;
        if (r0 == null) goto L5;
        r0.callGame(JsonParam.Companion.c(""));
    L5:
        v.r().a(com.yy.appbase.a.d.W0);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ef();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        bf((VirtualSceneMvpContext) r1);
    }

    @Override // com.duowan.hiyo.furniture.base.b
    public void xa() {
        ((GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.NotifyOpenFurnitureUpgradePage);
    }
}
