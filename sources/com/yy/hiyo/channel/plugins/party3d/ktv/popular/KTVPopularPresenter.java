package com.yy.hiyo.channel.plugins.party3d.ktv.popular;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTVPopularPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private KTVPopularView h;

    public KTVPopularPresenter() {
    }

    public final void setVisible(boolean r2) {
        KTVPopularView r0 = this.h;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L8;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        AttributeSet r3 = null;
        KTVPopularView r0 = new KTVPopularView(r1, r3, 2, 0 == true ? 1 : 0);
        this.h = r0;
        Intrinsics.e(r0);
        r6.c(r0);
        com.yy.hiyo.ktvtool.base.service.b r7 = ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).kf();
        if (r7 == null) goto L9;
        KTVPopularView r2 = this.h;
        Intrinsics.e(r2);
        r2.uc(r7.e());
        return;
    L9:
        return;
    }
}
