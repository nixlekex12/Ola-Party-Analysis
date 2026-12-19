package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PkContributionBottomView extends BasePkContributionBottomView {
    private final YYTextView n;
    private final YYTextView o;
    private final YYTextView p;
    private final ScanAnimLayout q;
    private final ThemeImageView r;
    private final ThemeImageView s;

    public PkContributionBottomView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        YYTextView r6 = (YYTextView) findViewById(R.id.pk_contribution_owner_join_score_tv);
        this.n = r6;
        YYTextView r7 = (YYTextView) findViewById(R.id.pk_contribution_other_join_score_tv);
        this.o = r7;
        YYTextView r0 = (YYTextView) findViewById(R.id.pk_contribution_join_tv);
        this.p = r0;
        this.q = (ScanAnimLayout) findViewById(R.id.joinBtnAnimLayout);
        this.r = (ThemeImageView) findViewById(R.id.pk_contribution_owner_join_score_tv_bg);
        this.s = (ThemeImageView) findViewById(R.id.pk_contribution_other_join_score_tv_bg);
        FontUtils.FontType r1 = FontUtils.FontType.HagoNumber;
        r6.setTypeface(FontUtils.b(r1));
        r7.setTypeface(FontUtils.b(r1));
        Intrinsics.checkNotNullExpressionValue(r0, "pkContributionJoinTv");
        com.yy.weight.extensions.k.O(r0, 0.0f, 1, null);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void B(boolean r1, boolean r2, int r3) {
        if (r2 == false) goto L8;
        YYTextView r4 = this.p;
        if (r1 == false) goto L6;
        int r5 = R.drawable.audio_pk_join_btn_warn_bg_big;
    L7:
        r4.setBackgroundResource(r5);
        U(r1);
        return;
    L6:
        r5 = R.drawable.audio_pk_join_btn_warn_bg;
        goto L7
    L8:
        F();
        if (r3 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L15;
        if (r1 == false) goto L12;
        YYTextView r6 = this.p;
        int r7 = R.drawable.audio_pk_join_btn_ice_bg_big;
    L13:
        r6.setBackgroundResource(r7);
        return;
    L12:
        r6 = this.p;
        r7 = R.drawable.audio_pk_join_btn_normal;
        goto L13
    L15:
        if (r3 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L21;
        if (r1 == false) goto L18;
        r6 = this.p;
        r7 = R.drawable.audio_pk_join_btn_fire_bg_big;
        goto L13
    L18:
        r6 = this.p;
        r7 = R.drawable.audio_pk_join_btn_fire_normal;
        goto L13
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void F() {
        this.q.g0();
    }

    public final void U(boolean r2) {
        if (r2 == false) goto L4;
        this.q.setScanMaskHeight(w0.d(38.0f));
        ScanAnimLayout r3 = this.q;
        int r0 = R.drawable.audio_pk_icon_gift_scan;
    L5:
        r3.setScanMaskDrawable(r0);
        this.q.f0();
        return;
    L4:
        this.q.setScanMaskHeight(w0.d(28.0f));
        r3 = this.q;
        r0 = R.drawable.icon_top_video_scan;
        goto L5
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void f(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.r.setThemeBuilder(r2);
        this.s.setThemeBuilder(r3);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    @NotNull
    public YYTextView getJoinButtonTV() {
        YYTextView r0 = this.p;
        Intrinsics.checkNotNullExpressionValue(r0, "pkContributionJoinTv");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView
    public int getLayoutId() {
        return R.layout.layout_audio_pk_contribution_bottom;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void setOtherJoinScore(long r3) {
        NumberFormat r0 = p1.y(2);
        r0.setRoundingMode(RoundingMode.DOWN);
        this.o.setText(p1.u(r3, r0));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void setOwnJoinScore(long r3) {
        NumberFormat r0 = p1.y(2);
        r0.setRoundingMode(RoundingMode.DOWN);
        this.n.setText(p1.u(r3, r0));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.BasePkContributionBottomView, com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void w(int r4) {
        if (r4 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L5;
        this.n.setTextColor(x0.b(R.color.color_41E2FF));
        YYTextView r5 = this.o;
        int r0 = x0.b(R.color.color_FF9E9E);
    L6:
        r5.setTextColor(r0);
        return;
    L5:
        this.n.setTextColor(x0.b(R.color.color_FF9E9E));
        r5 = this.o;
        r0 = x0.b(R.color.color_41E2FF);
        goto L6
    }
}
