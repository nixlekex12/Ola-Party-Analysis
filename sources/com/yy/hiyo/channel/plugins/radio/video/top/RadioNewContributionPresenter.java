package com.yy.hiyo.channel.plugins.radio.video.top;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.contributionnew.NewContributionView;
import com.yy.hiyo.channel.plugins.radio.paidlive.OnPaidLiveChangedListener;
import com.yy.hiyo.channel.plugins.radio.w;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.partylive.EntranceInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioNewContributionPresenter extends NewContributionPresenter {
    public RadioNewContributionPresenter() {
    }

    public static final /* synthetic */ void pf(RadioNewContributionPresenter r0, boolean r1) {
        r0.qf(r1);
    }

    private final void qf(boolean r4) {
        m.l("RadioNewContributionPresenter", "updateTopEntryVisible isPaidLive " + r4, new Object[0]);
        if (r4 == false) goto L9;
        com.yy.hiyo.channel.component.contributionnew.a r5 = kf();
        if (r5 == null) goto L15;
        View r6 = r5.getView();
        if (r6 == null) goto L16;
        k.E(r6);
        return;
    L16:
        return;
    L15:
        return;
    L9:
        com.yy.hiyo.channel.component.contributionnew.a r7 = kf();
        if (r7 == null) goto L18;
        View r8 = r7.getView();
        if (r8 == null) goto L19;
        k.Y(r8);
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter
    protected void nf(@NotNull EntranceInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        boolean r0 = getChannel().R2().yf().isPaidLive();
        m.l("RadioNewContributionPresenter", "setEntryData isPaidLive " + r0, new Object[0]);
        if (r0 == true) goto L5;
        super.nf(r5);
        return;
    L5:
        com.yy.hiyo.channel.component.contributionnew.a r6 = kf();
        if (r6 == null) goto L12;
        View r7 = r6.getView();
        if (r7 == null) goto L13;
        k.E(r7);
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == false) goto L8;
        YYPlaceHolderView r0 = (YYPlaceHolderView) r6;
        if (r0.f() == true) goto L8;
        FragmentActivity r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.context");
        mf(new NewContributionView(r4, null, 2, null));
        com.yy.hiyo.channel.component.contributionnew.a r7 = kf();
        Intrinsics.e(r7);
        r0.c(r7.getView());
    L14:
        jf(getChannel().R2().yf().isVideoMode());
        new OnPaidLiveChangedListener((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), new RadioNewContributionPresenter$setContainer$1(this));
        return;
    L8:
        if (kf() != null) goto L14;
        if ((r6 instanceof NewContributionView) == false) goto L14;
        if (ff() == false) goto L14;
        FragmentActivity r5 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.context");
        mf(new NewContributionView(r5, null, 2, null));
        w r1 = w.a;
        com.yy.hiyo.channel.component.contributionnew.a r2 = kf();
        Intrinsics.e(r2);
        r1.b(r6, r2.getView());
        goto L14
    }
}
