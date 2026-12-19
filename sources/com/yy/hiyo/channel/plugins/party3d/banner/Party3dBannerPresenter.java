package com.yy.hiyo.channel.plugins.party3d.banner;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dFurnitureBannerView;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dSceneUpgradePresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dBannerPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @Nullable
    private a h;

    public Party3dBannerPresenter() {
    }

    private final void jf() {
        a r0 = this.h;
        if (r0 == null) goto L5;
        Party3dFurnitureBannerView r1 = r0.getFurnitureBanner();
    L6:
        if (r1 == null) goto L10;
        r1.setPresenter((Party3dSceneUpgradePresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(Party3dSceneUpgradePresenter.class));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void setVisible(boolean r3) {
        a r0 = this.h;
        if (r0 == null) goto L12;
        if (r3 == false) goto L9;
        if (r0.getVisibility() == 0) goto L13;
        r0.setVisibility(0);
        return;
    L13:
        return;
    L9:
        if (r0.getVisibility() == 8) goto L15;
        r0.setVisibility(8);
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        a r0 = new a(r1);
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        jf();
    }
}
