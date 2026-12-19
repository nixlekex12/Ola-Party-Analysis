package com.yy.hiyo.channel.plugins.innerpk.pk.contribution;

import android.content.Context;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.b;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends m {
    public a(@NotNull Context r2, @NotNull b r3, @NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "pkCallback");
        Intrinsics.checkNotNullParameter(r4, "onItemListener");
        super(r2, r3, r4);
    }

    public final void f2(boolean r3, boolean r4, int r5) {
        if ((getPkContributionBottom() instanceof InnerPkContributionBottomView) == false) goto L6;
        com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a r0 = getPkContributionBottom();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.innerpk.pk.contribution.InnerPkContributionBottomView");
        ((InnerPkContributionBottomView) r0).V(r3, r4, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m
    public int getLayoutId() {
        return R.layout.layout_inner_pk_contribution;
    }

    @Nullable
    public final YYTextView getLeftSupportBtn() {
        if ((getPkContributionBottom() instanceof InnerPkContributionBottomView) == false) goto L6;
        com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a r0 = getPkContributionBottom();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.innerpk.pk.contribution.InnerPkContributionBottomView");
        return ((InnerPkContributionBottomView) r0).getLeftSupportBtn();
    L6:
        return null;
    }

    @Nullable
    public final YYTextView getRightSupportBtn() {
        if ((getPkContributionBottom() instanceof InnerPkContributionBottomView) == false) goto L6;
        com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a r0 = getPkContributionBottom();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.innerpk.pk.contribution.InnerPkContributionBottomView");
        return ((InnerPkContributionBottomView) r0).getRightSupportBtn();
    L6:
        return null;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m
    public void z0() {
        setRightHeadSvga(com.yy.hiyo.pk.base.a.r);
        setLeftHeadSvga(com.yy.hiyo.pk.base.a.t);
        setLeftNormalHeadSvga(com.yy.hiyo.channel.plugins.audiopk.b.F);
        setRightNormalHeadSvga(com.yy.hiyo.channel.plugins.audiopk.b.G);
        super.z0();
    }
}
