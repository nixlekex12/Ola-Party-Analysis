package com.yy.hiyo.pk.video.business.level;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.pk.databinding.b0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkLevelResExtraView extends YYConstraintLayout {

    @NotNull
    private final b0 d;

    @JvmOverloads
    public PkLevelResExtraView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        b0 r7 = b0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…xtraInfoBinding::inflate)");
        this.d = r7;
        r7.f.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
        YYTextView r8 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.pkLevelExtraScoreTv");
        k.H(r8);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = b0.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ PkLevelResExtraView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setPowerScore(long r6) {
        if (r6 <= 0) goto L5;
        YYLinearLayout r2 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.pkLevelExtraScoreLy");
        k.Y(r2);
        YYImageView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkLevelExtraScoreIv");
        k.Y(r1);
        YYTextView r0 = this.d.d;
        StringBuilder r3 = new StringBuilder();
        r3.append('+');
        r3.append(r6);
        r0.setText(r3.toString());
        k.Y(this);
        return;
    L5:
        YYLinearLayout r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.pkLevelExtraScoreLy");
        k.E(r7);
        YYImageView r8 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.pkLevelExtraScoreIv");
        k.E(r8);
    }

    public final void setWinNumber(long r6) {
        if (r6 <= 1) goto L5;
        this.d.f.setText(p1.o(x0.k(R.string.short_summary_streak_win_share), new Object[]{String.valueOf(r6)}));
        YYTextView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.userWinNumber");
        k.Y(r7);
        k.Y(this);
        return;
    L5:
        YYTextView r8 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.userWinNumber");
        k.E(r8);
    }
}
