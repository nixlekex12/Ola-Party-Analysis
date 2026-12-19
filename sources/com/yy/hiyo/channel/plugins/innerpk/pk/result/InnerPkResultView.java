package com.yy.hiyo.channel.plugins.innerpk.pk.result;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.b;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.hiyo.channel.plugins.innerpk.a;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InnerPkResultView extends PkResultView {

    @NotNull
    private final j s;

    public InnerPkResultView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.s = k.b(new InnerPkResultView$tvWinTeam$2(this));
    }

    public /* synthetic */ InnerPkResultView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final YYTextView getTvWinTeam() {
        return (YYTextView) this.s.getValue();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView
    public int getLayout() {
        return R.layout.channel_inner_pk_result;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView
    public void setBg(@NotNull PkResultViewModel r5) {
        Intrinsics.checkNotNullParameter(r5, "vm");
        if ((r5.uf().f() instanceof com.yy.hiyo.channel.plugins.audiopk.pk.result.j) == false) goto L13;
        getTvWinTeam().setVisibility(0);
        b r6 = r5.uf().f();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.result.PkWin");
        if (((com.yy.hiyo.channel.plugins.audiopk.pk.result.j) r6).b() == false) goto L7;
        getTvWinTeam().setText(x0.k(R.string.short_inner_pk_blue_win));
        DyResLoader r7 = DyResLoader.a;
        ThemeImageView r0 = getResultBg();
        d r2 = a.a;
        String r3 = "icon_inner_pk_blue_win";
    L8:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r7.f(r0, r2);
        ThemeImageView r8 = getResultBg();
        ViewGroup.LayoutParams r1 = r8.getLayoutParams();
        if (r1 == null) goto L12;
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) r1;
        r4.B = "1";
        r8.setLayoutParams(r4);
        return;
    L12:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L7:
        getTvWinTeam().setText(x0.k(R.string.short_inner_pk_red_win));
        r7 = DyResLoader.a;
        r0 = getResultBg();
        r2 = a.b;
        r3 = "icon_inner_pk_red_win_bg";
        goto L8
    L13:
        getTvWinTeam().setVisibility(8);
        ThemeImageView r9 = getResultBg();
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if (r10 == null) goto L18;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r10;
        r11.B = "1.26";
        r9.setLayoutParams(r11);
        DyResLoader r12 = DyResLoader.a;
        ThemeImageView r13 = getResultBg();
        d r14 = com.yy.hiyo.channel.plugins.audiopk.b.q;
        Intrinsics.checkNotNullExpressionValue(r14, "audio_pk_result_bg_v2");
        r12.f(r13, r14);
        return;
    L18:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView
    public void w3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "resultType");
    }
}
