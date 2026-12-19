package com.yy.hiyo.channel.plugins.teamup.screenlive.top;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenTopPanelPresenter extends AssistGameTopPresenter {
    public ScreenTopPanelPresenter() {
    }

    public static /* synthetic */ void Dg(ScreenTopPanelPresenter r0, View r1) {
        Kg(r0, r1);
    }

    public static /* synthetic */ void Eg(ScreenTopPanelPresenter r0, View r1) {
        Ng(r0, r1);
    }

    public static /* synthetic */ void Fg(ScreenTopPanelPresenter r0, View r1) {
        Mg(r0, r1);
    }

    public static /* synthetic */ void Gg(ScreenTopPanelPresenter r0, View r1) {
        Lg(r0, r1);
    }

    private final void Ig() {
        View r0 = bf().o().findViewById(R.id.topPanelLayout);
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        View r1 = bf().o().findViewById(R.id.topPanelEmptyView);
        if (r1 == null) goto L11;
        r1.setVisibility(0);
        return;
    }

    private final void Jg() {
        bf().o().findViewById(R.id.topExpandIv).setOnClickListener(new c(this));
        bf().o().findViewById(R.id.topPanelEmptyView).setOnClickListener(new d(this));
        Og();
    }

    private static final void Kg(ScreenTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ig();
    }

    private static final void Lg(ScreenTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Hg();
    }

    private static final void Mg(ScreenTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Hg();
    }

    private static final void Ng(ScreenTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((TopPresenter) r0.getPresenter(TopPresenter.class)).Ef();
    }

    private final void Og() {
        int r0 = com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.e.a();
        View r1 = bf().o().findViewById(R.id.topExpandIv);
        if (r1 == null) goto L8;
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L9;
        r2.height = r0;
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter
    public void Ag() {
        Cg();
        g r0 = yf();
        ScreenTopView r2 = null;
        if ((r0 instanceof ScreenTopView) == false) goto L5;
        ScreenTopView r1 = (ScreenTopView) r0;
    L6:
        if (r1 == null) goto L10;
        View r3 = r1.findViewById(R.id.assistGameCollapseIv);
        if (r3 == null) goto L10;
        r3.setOnClickListener(new a(this));
    L10:
        g r4 = yf();
        if ((r4 instanceof ScreenTopView) == false) goto L13;
        r2 = (ScreenTopView) r4;
    L13:
        if (r2 == null) goto L18;
        View r5 = r2.findViewById(R.id.iv_back);
        if (r5 == null) goto L19;
        r5.setOnClickListener(new b(this));
        return;
    L19:
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter
    @NotNull
    protected g Cf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new ScreenTopView(r1, null, 0, 6, null);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void Hf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).rf().z7(r2);
    }

    public final void Hg() {
        View r0 = bf().o().findViewById(R.id.topPanelLayout);
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        View r1 = bf().o().findViewById(R.id.topPanelEmptyView);
        if (r1 == null) goto L11;
        r1.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        Jg();
    }
}
