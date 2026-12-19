package com.yy.hiyo.channel.plugins.audiopk.pk.warning;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class PkWarningView extends YYImageView {

    @NotNull
    private final j d;

    @JvmOverloads
    public PkWarningView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkWarningView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.d = k.b(new PkWarningView$warningAnimator$2(this));
        setImageResource(R.drawable.audio_pk_full_warning);
        setScaleType(ImageView.ScaleType.FIT_XY);
        com.yy.weight.extensions.k.E(this);
    }

    public /* synthetic */ PkWarningView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final ValueAnimator h() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-warningAnimator>(...)");
        return (ValueAnimator) r0;
    }

    public final void i() {
        com.yy.weight.extensions.k.Y(this);
        if (h().isRunning() == true) goto L6;
        h().start();
        return;
    }

    public final void j() {
        h().cancel();
        com.yy.weight.extensions.k.E(this);
    }
}
