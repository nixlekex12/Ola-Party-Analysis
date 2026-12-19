package com.yy.hiyo.channel.plugins.teamup.screenlive.top;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenTopPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private View h;

    public ScreenTopPresenter() {
    }

    public static /* synthetic */ void jf(ScreenTopPresenter r0, View r1) {
        kf(r0, r1);
    }

    private static final void kf(ScreenTopPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((TopPresenter) r0.getPresenter(TopPresenter.class)).Ef();
    }

    public final void hide() {
        View r0 = this.h;
        if (r0 == null) goto L5;
        k.E(r0);
    L5:
        ((ScreenTopPanelPresenter) getPresenter(ScreenTopPanelPresenter.class)).Hg();
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).lf(((SeatPresenter) getPresenter(SeatPresenter.class)).Mf());
    }

    public final void show() {
        View r0 = this.h;
        if (r0 == null) goto L5;
        k.Y(r0);
    L5:
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).lf(((ScreenTopSeatPresenter) getPresenter(ScreenTopSeatPresenter.class)).Mf());
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L14;
        YYPlaceHolderView r5 = (YYPlaceHolderView) r4;
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_teamup_sreen_live_top_view, null);
        this.h = r0;
        Intrinsics.checkNotNullExpressionValue(r0, "view");
        r5.c(r0);
        StatusBarManager r6 = StatusBarManager.INSTANCE;
        Context r1 = r0.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r6.offsetView((Activity) r1, r0);
        View r7 = r0.findViewById(R.id.seat_holder);
        if ((r7 instanceof YYPlaceHolderView) == false) goto L7;
        ((ScreenTopSeatPresenter) getPresenter(ScreenTopSeatPresenter.class)).ta(r7);
    L7:
        View r8 = bf().o().findViewById(R.id.topPanelHolder);
        if (r8 == null) goto L10;
        ((ScreenTopPanelPresenter) getPresenter(ScreenTopPanelPresenter.class)).ta(r8);
    L10:
        View r9 = r0.findViewById(R.id.backIv);
        if (r9 == null) goto L15;
        r9.setOnClickListener(new e(this));
        return;
    L15:
        return;
    }
}
