package com.yy.hiyo.channel.plugins.party3d.topbar;

import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.plugins.party3d.setting.Party3dSettingPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class Party3dTopPresenter$handlePromotingSceneInner$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Party3dTopPresenter this$0;

    Party3dTopPresenter$handlePromotingSceneInner$1(Party3dTopPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(Party3dTopPresenter r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(final Party3dTopPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        if (Party3dTopPresenter.Hg(r3) == null) goto L9;
        g r0 = Party3dTopPresenter.Hg(r3);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        if (((b) r0).getVisibility() == 0) goto L9;
        return;
    L9:
        Party3dSettingPresenter r1 = (Party3dSettingPresenter) r3.getPresenter(Party3dSettingPresenter.class);
        g r2 = Party3dTopPresenter.Hg(r3);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        YYFrameLayout r4 = ((b) r2).getBinding().m;
        Intrinsics.checkNotNullExpressionValue(r4, "mView as Party3dTopView).binding.settingIv");
        r1.Af(r4, new Party3dTopPresenter$handlePromotingSceneInner$1$1$1(r3));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (this.this$0.getChannel().M2().a().getLoadGameCompleted() == false) goto L26;
        List<VirtualSceneListItemInfo> r0 = ((d) ServiceManagerProxy.getService(d.class)).qu().getListInfo();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (((VirtualSceneListItemInfo) r3).isNewScene() == false) goto L6;
        r1.add(r3);
        goto L6
    L11:
        if ((Party3dTopPresenter.Hg(this.this$0) instanceof b) == false) goto L18;
        g r4 = Party3dTopPresenter.Hg(this.this$0);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        YYView r5 = ((b) r4).getBinding().j;
        if ((!r1.isEmpty()) == false) goto L15;
        int r6 = 0;
    L16:
        r5.setVisibility(r6);
        goto L18
    L15:
        r6 = 8;
    L18:
        if (Party3dTopPresenter.Ng(this.this$0) == false) goto L27;
        final Party3dTopPresenter r7 = this.this$0;
        u.X(new a(r7), 3000);
        return;
    L27:
        return;
    }
}
