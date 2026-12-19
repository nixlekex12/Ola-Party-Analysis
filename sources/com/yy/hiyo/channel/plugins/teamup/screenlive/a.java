package com.yy.hiyo.channel.plugins.teamup.screenlive;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.teamup.startgame.StartGamePresenter;
import com.yy.hiyo.channel.plugins.teamup.screenlive.view.AnchorPanelView;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.hiyo.screenlive.base.d, AnchorPanelView.a {

    @NotNull
    private final BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> a;
    private AnchorPanelView b;

    public a(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.view.AnchorPanelView.a
    public void A() {
        ((StartGamePresenter) this.a.getPresenter(StartGamePresenter.class)).A();
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.view.AnchorPanelView.a
    public void B() {
        ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.getPresenter(ScreenLiveDataPresenter.class);
        if (r0 == null) goto L6;
        r0.tf(null);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.view.AnchorPanelView.a
    public void C() {
        ScreenLiveDataPresenter r0 = (ScreenLiveDataPresenter) this.a.getPresenter(ScreenLiveDataPresenter.class);
        if (r0 == null) goto L6;
        r0.Jf(null);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.view.AnchorPanelView.a
    public void D() {
        ((ScreenLivePresenter) this.a.getPresenter(ScreenLivePresenter.class)).nf();
        e.a.b(this.a.e());
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void K0() {
        m.l("AnchorPresenter", "onPageAttach", new Object[0]);
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void b(@NotNull j r7, @NotNull View r8) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        Intrinsics.checkNotNullParameter(r8, "holder");
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "holder.context");
        AnchorPanelView r9 = new AnchorPanelView(r1, null, 0, 6, null);
        this.b = r9;
        if ((r8 instanceof ViewGroup) == false) goto L5;
        ((ViewGroup) r8).addView(r9, new ViewGroup.LayoutParams(-1, -1));
    L5:
        AnchorPanelView r10 = this.b;
        if (r10 != null) goto L8;
        Intrinsics.x("view");
        r10 = null;
    L8:
        r10.setClickListener(this);
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void c(int r4) {
        m.l("AnchorPresenter", "onLiveStatusChange status = " + r4, new Object[0]);
        AnchorPanelView r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("view");
        r0 = null;
    L5:
        r0.y3(r4);
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void f() {
        m.l("AnchorPresenter", "onPageDetach", new Object[0]);
    }

    @Override // com.yy.hiyo.screenlive.base.d
    public void onDestroy() {
        m.l("AnchorPresenter", "onDestroy", new Object[0]);
    }
}
