package com.yy.hiyo.channel.plugins.audiopk.pk.start;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PkTeamLeftView extends YYRelativeLayout {

    @NotNull
    private final ThemeImageView a;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final CircleImageView c;

    @NotNull
    private final YYTextView d;

    @JvmOverloads
    public PkTeamLeftView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkTeamLeftView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, getLayoutId(), this);
        View r5 = findViewById(R.id.teamBg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.teamBg)");
        this.a = (ThemeImageView) r5;
        View r6 = findViewById(R.id.roomName);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.roomName)");
        this.b = (YYTextView) r6;
        View r7 = findViewById(R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.avatar)");
        this.c = (CircleImageView) r7;
        View r8 = findViewById(R.id.teamTitle);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.teamTitle)");
        this.d = (YYTextView) r8;
    }

    public /* synthetic */ PkTeamLeftView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void S(PkTeamLeftView r0, PkStartAnimPresenter r1, d r2) {
        Y(r0, r1, r2);
    }

    private static final void Y(PkTeamLeftView r7, PkStartAnimPresenter r8, d r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$vm");
        r7.a.setThemeBuilder(r7.V(r8));
        r7.b.setText(r9.b());
        r7.c.setBorderColor(r7.T(r8));
        com.yy.weight.extensions.k.t(r7.c, CommonExtensionsKt.C(r9.a(), 0, 0, false, 7, null), R.mipmap.ic_launcher);
        YYTextView r10 = r7.d;
        if (e0.f() == false) goto L5;
        Drawable r11 = r7.W(r8);
    L6:
        r10.setBackground(r11);
        return;
    L5:
        r11 = new com.yy.weight.drawable.c(r7.W(r8));
        goto L6
    }

    protected int T(@NotNull PkStartAnimPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        com.yy.hiyo.pk.base.audio.bean.m r5 = U(r4);
        if (r5 == null) goto L5;
        Integer r6 = Integer.valueOf(r5.d());
    L6:
        int r0 = TeamTheme.TEAM_THEME_ICE.getValue();
        if (r6 != null) goto L10;
    L13:
        int r1 = TeamTheme.TEAM_THEME_FIRE.getValue();
        if (r6 != null) goto L17;
        return 0;
    L17:
        if (r6.intValue() != r1) goto L20;
        String r7 = "#FF8173";
    L19:
        return com.yy.base.utils.i.f(r7, 0);
    L20:
        return 0;
    L10:
        if (r6.intValue() != r0) goto L13;
        r7 = "#31F4FF";
        goto L19
    L5:
        r6 = null;
        goto L6
    }

    @Nullable
    protected com.yy.hiyo.pk.base.audio.bean.m U(@NotNull PkStartAnimPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "vm");
        return r2.jf().getOwnTeam();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.audiopk.widget.theme.e V(@NotNull PkStartAnimPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "vm");
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r0 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r1 = r0.s();
        com.yy.hiyo.pk.base.audio.bean.m r4 = r3.jf().getOwnTeam();
        if (r4 == null) goto L5;
        int r5 = r4.d();
    L7:
        return r0.B(r1, r5);
    L5:
        r5 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L7
    }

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
    L11:
        Drawable r8 = x0.e(R.drawable.audio_pk_start_anim_ice_tag);
        Intrinsics.checkNotNullExpressionValue(r8, "{\n                Resour…im_ice_tag)\n            }");
        return r8;
    L16:
        if (r7.intValue() != r1) goto L11;
        Drawable r2 = x0.e(R.drawable.audio_pk_start_anim_fire_tag);
        Intrinsics.checkNotNullExpressionValue(r2, "getDrawable(R.drawable.a…o_pk_start_anim_fire_tag)");
        return new com.yy.weight.drawable.c(r2);
    L10:
        if (r7.intValue() != r0) goto L12;
    L5:
        r7 = null;
        goto L6
    }

    public final void X(@NotNull final PkStartAnimPresenter r3, @NotNull LiveData<d> r4) {
        Intrinsics.checkNotNullParameter(r3, "vm");
        Intrinsics.checkNotNullParameter(r4, "info");
        r4.j(r3.mo770getLifeCycleOwner(), new o(this, r3));
    }

    protected int getLayoutId() {
        return R.layout.layout_channel_audio_pk_start_anim_team_left;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
