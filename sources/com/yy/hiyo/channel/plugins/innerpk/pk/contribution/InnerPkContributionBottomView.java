package com.yy.hiyo.channel.plugins.innerpk.pk.contribution;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkContributionBottomView extends BasePkContributionBottomView {
    private final YYTextView n;
    private final YYTextView o;

    public InnerPkContributionBottomView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.n = (YYTextView) findViewById(R.id.pk_left_contribution_join_tv);
        this.o = (YYTextView) findViewById(R.id.pk_right_contribution_join_tv);
    }

    private final void U(int r2, boolean r3, YYTextView r4) {
        if (r2 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L9;
        if (r3 == false) goto L6;
        int r5 = R.drawable.audio_pk_join_btn_ice_bg_big;
    L7:
        r4.setBackgroundResource(r5);
        return;
    L6:
        r5 = R.drawable.audio_pk_join_btn_normal;
        goto L7
    L9:
        if (r2 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L14;
        if (r3 == false) goto L12;
        r5 = R.drawable.audio_pk_join_btn_fire_bg_big;
        goto L7
    L12:
        r5 = R.drawable.audio_pk_join_btn_fire_normal;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void F() {
    }

    public final void V(boolean r2, boolean r3, int r4) {
        U(r4, r2, getLeftSupportBtn());
        TeamTheme r5 = TeamTheme.TEAM_THEME_ICE;
        if (r4 != r5.getValue()) goto L5;
        r5 = TeamTheme.TEAM_THEME_FIRE;
    L5:
        U(r5.getValue(), r3, getRightSupportBtn());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    @Nullable
    public YYTextView getJoinButtonTV() {
        return null;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView
    public int getLayoutId() {
        return R.layout.layout_inner_pk_contribution_bottom;
    }

    @NotNull
    public final YYTextView getLeftSupportBtn() {
        YYTextView r0 = this.n;
        Intrinsics.checkNotNullExpressionValue(r0, "tvPkLeftContributionJoin");
        return r0;
    }

    @NotNull
    public final YYTextView getRightSupportBtn() {
        YYTextView r0 = this.o;
        Intrinsics.checkNotNullExpressionValue(r0, "tvPkRightContributionJoin");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
