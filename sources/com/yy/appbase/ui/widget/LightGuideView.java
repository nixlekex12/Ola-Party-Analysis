package com.yy.appbase.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LightGuideView extends YYFrameLayout {
    private final long a;
    private final long b;

    public LightGuideView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = 200;
        this.b = 500;
        setBackgroundResource(R.drawable.bg_ludo_game_guide);
        View.inflate(getContext(), R.layout.layout_light_guide, this);
    }

    public LightGuideView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = 200;
        this.b = 500;
        setBackgroundResource(R.drawable.bg_ludo_game_guide);
        View.inflate(getContext(), R.layout.layout_light_guide, this);
    }

    public LightGuideView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = 200;
        this.b = 500;
        setBackgroundResource(R.drawable.bg_ludo_game_guide);
        View.inflate(getContext(), R.layout.layout_light_guide, this);
    }

    public final void gc(@Nullable View r10) {
        setAlpha(0.0f);
        ObjectAnimator r0 = com.yy.base.ani.g.b(this, View.ALPHA.getName(), new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.a(this, View.TRANSLATION_Y, new float[]{w0.d(30.0f), w0.d(10.0f)});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r3.playTogether(new Animator[]{r0, r2});
        r3.setDuration(this.a);
        r3.setStartDelay(this.b);
        r3.start();
        if (r10 == null) goto L6;
        ObjectAnimator r1 = com.yy.base.ani.g.b(r10, View.SCALE_X.getName(), new float[]{1.0f, 1.1f, 1.0f});
        ObjectAnimator r11 = com.yy.base.ani.g.b(r10, View.SCALE_Y.getName(), new float[]{1.0f, 1.1f, 1.0f});
        AnimatorSet r4 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r4, this, "");
        r4.playTogether(new Animator[]{r1, r11});
        r4.setDuration(this.b);
        r4.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
