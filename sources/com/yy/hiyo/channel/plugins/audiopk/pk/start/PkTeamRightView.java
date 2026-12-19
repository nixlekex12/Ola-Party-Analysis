package com.yy.hiyo.channel.plugins.audiopk.pk.start;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkTeamRightView extends PkTeamLeftView {
    @JvmOverloads
    public PkTeamRightView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkTeamRightView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ PkTeamRightView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView
    @Nullable
    protected com.yy.hiyo.pk.base.audio.bean.m U(@NotNull PkStartAnimPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "vm");
        return r2.jf().getOtherTeam();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView
    @NotNull
    protected com.yy.hiyo.channel.plugins.audiopk.widget.theme.e V(@NotNull PkStartAnimPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "vm");
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r0 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r1 = r0.t();
        com.yy.hiyo.pk.base.audio.bean.m r4 = r3.jf().getOtherTeam();
        if (r4 == null) goto L5;
        int r5 = r4.d();
    L7:
        return r0.y(r1, r5);
    L5:
        r5 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView
    @NotNull
    protected Drawable W(@NotNull PkStartAnimPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "vm");
        com.yy.hiyo.pk.base.audio.bean.m r6 = U(r5);
        if (r6 == null) goto L5;
        Integer r7 = Integer.valueOf(r6.d());
    L6:
        int r0 = TeamTheme.TEAM_THEME_ICE.getValue();
        if (r7 != null) goto L10;
    L12:
        int r1 = TeamTheme.TEAM_THEME_FIRE.getValue();
        if (r7 != null) goto L16;
    L18:
        Drawable r2 = x0.e(R.drawable.audio_pk_start_anim_ice_tag);
        Intrinsics.checkNotNullExpressionValue(r2, "getDrawable(R.drawable.a…io_pk_start_anim_ice_tag)");
        return new com.yy.weight.drawable.c(r2);
    L16:
        if (r7.intValue() != r1) goto L18;
        Drawable r8 = x0.e(R.drawable.audio_pk_start_anim_fire_tag);
        Intrinsics.checkNotNullExpressionValue(r8, "{\n                Resour…m_fire_tag)\n            }");
        return r8;
    L10:
        if (r7.intValue() != r0) goto L12;
        Drawable r3 = x0.e(R.drawable.audio_pk_start_anim_ice_tag);
        Intrinsics.checkNotNullExpressionValue(r3, "getDrawable(R.drawable.a…io_pk_start_anim_ice_tag)");
        return new com.yy.weight.drawable.c(r3);
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView
    protected int getLayoutId() {
        return R.layout.layout_channel_audio_pk_start_anim_team_right;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
