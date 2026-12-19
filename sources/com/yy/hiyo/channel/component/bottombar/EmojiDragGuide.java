package com.yy.hiyo.channel.component.bottombar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.container.widget.EmotionBottomRecy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class EmojiDragGuide {

    @Nullable
    private ValueAnimator a;

    @Nullable
    private com.yy.hiyo.highlight.a b;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ SVGAImageView a;

        a(SVGAImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.A();
        }
    }

    public EmojiDragGuide() {
    }

    public static /* synthetic */ void a(View r0, ValueAnimator r1) {
        d(r0, r1);
    }

    private static final void d(View r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.setAlpha(((Float) r3).floatValue());
    }

    public final void b() {
        com.yy.hiyo.highlight.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        ValueAnimator r1 = this.a;
        if (r1 == null) goto L9;
        r1.end();
        return;
    }

    public final void c(@NotNull View r12, @NotNull com.yy.hiyo.emotion.base.c r13, @NotNull Context r14) {
        Intrinsics.checkNotNullParameter(r12, "mView");
        Intrinsics.checkNotNullParameter(r13, "expressPanel");
        Intrinsics.checkNotNullParameter(r14, "context");
        this.b = com.yy.hiyo.highlight.a.C1941a.d(com.yy.hiyo.highlight.a.b, (FrameLayout) r12, false, 2, null);
        ArrayList r15 = new ArrayList();
        EmotionBottomRecy r0 = r13.getEmoticonBottomBar();
        if (r0 == null) goto L7;
        YYRecyclerView r1 = r0.getBottomBarRecy();
        if (r1 == null) goto L7;
        RecyclerView.m r2 = r1.getLayoutManager();
    L8:
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r3 = ((LinearLayoutManager) r2).findViewByPosition(2);
        EmotionBottomRecy r16 = r13.getEmoticonBottomBar();
        if (r16 == null) goto L13;
        YYRecyclerView r17 = r16.getBottomBarRecy();
        if (r17 == null) goto L13;
        RecyclerView.m r18 = r17.getLayoutManager();
    L14:
        Intrinsics.f(r18, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r19 = ((LinearLayoutManager) r18).findViewByPosition(4);
        final View r110 = LayoutInflater.from(r14).inflate(R.layout.layout_emjio_tab_drag, null);
        ValueAnimator r4 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.a = r4;
        Intrinsics.e(r4);
        r4.setDuration(1000);
        ValueAnimator r5 = this.a;
        Intrinsics.e(r5);
        r5.addUpdateListener(new a0(r110));
        SVGAImageView r6 = (SVGAImageView) r110.findViewById(R.id.svga_view);
        DyResLoader r7 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r8 = x2.B;
        Intrinsics.checkNotNullExpressionValue(r8, "long_click_drag");
        r7.m(r6, r8, false);
        ValueAnimator r9 = this.a;
        Intrinsics.e(r9);
        r9.addListener(new a(r6));
        ValueAnimator r10 = this.a;
        Intrinsics.e(r10);
        r10.start();
        if (r3 == null) goto L17;
        com.yy.hiyo.highlight.parameter.b.a r11 = new com.yy.hiyo.highlight.parameter.b.a().e(r3);
        Intrinsics.checkNotNullExpressionValue(r110, "tipView");
        r15.add(r11.h(r110).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(kotlin.collections.r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.C1942a.a, com.yy.hiyo.highlight.parameter.a.f.a})).a());
    L17:
        if (r19 == null) goto L19;
        r15.add(new com.yy.hiyo.highlight.parameter.b.a().e(r19).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).a());
    L19:
        com.yy.hiyo.highlight.a r111 = this.b;
        Intrinsics.e(r111);
        r111.e(r15).b(true).f(EmojiDragGuide$showTabDragGuide$3.INSTANCE).g(EmojiDragGuide$showTabDragGuide$4.INSTANCE).h();
        return;
    L13:
        r18 = null;
    L7:
        r2 = null;
        goto L8
    }
}
