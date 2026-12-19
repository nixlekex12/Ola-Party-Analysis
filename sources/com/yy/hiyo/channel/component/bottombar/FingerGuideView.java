package com.yy.hiyo.channel.component.bottombar;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.bubble.BubbleTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FingerGuideView {

    @NotNull
    private final Context a;

    public FingerGuideView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public static /* synthetic */ void a(com.yy.hiyo.highlight.a r0) {
        c(r0);
    }

    private final void b(com.yy.hiyo.dyres.inner.d r18, View r19, long r20, boolean r22) {
        View r3 = LayoutInflater.from(this.a).inflate(R.layout.layout_finger_svga_guide_view, null);
        SVGAImageView r4 = (YYSvgaImageView) r3.findViewById(R.id.fingerSvga);
        BubbleTextView r5 = (BubbleTextView) r3.findViewById(R.id.prop_guide_text_tv);
        r5.setFillColor(-1);
        if (r22 == false) goto L14;
        Intrinsics.checkNotNullExpressionValue(r5, "tipTextRootView");
        ViewGroup.LayoutParams r11 = r5.getLayoutParams();
        if (r11 == null) goto L13;
        ConstraintLayout.LayoutParams r12 = (ConstraintLayout.LayoutParams) r11;
        r12.s = 0;
        r5.setLayoutParams(r12);
        Intrinsics.checkNotNullExpressionValue(r4, "tipSvgaView");
        ViewGroup.LayoutParams r6 = r4.getLayoutParams();
        if (r6 == null) goto L11;
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        r7.s = 0;
        r7.q = -1;
    L9:
        r4.setLayoutParams(r7);
        DyResLoader.a.m(r4, r18, true);
        com.yy.hiyo.highlight.a.C1941a r8 = com.yy.hiyo.highlight.a.b;
        Context r9 = this.a;
        Intrinsics.f(r9, "null cannot be cast to non-null type android.app.Activity");
        final com.yy.hiyo.highlight.a r10 = r8.a((Activity) r9, true);
        com.yy.hiyo.highlight.parameter.c r13 = new com.yy.hiyo.highlight.parameter.c(0, com.yy.base.utils.w0.d(10), 0, 0);
        ArrayList r14 = new ArrayList();
        com.yy.hiyo.highlight.parameter.b.a r15 = new com.yy.hiyo.highlight.parameter.b.a().e(r19);
        Intrinsics.checkNotNullExpressionValue(r3, "tipsView");
        com.yy.hiyo.highlight.parameter.b.a r16 = r15.h(r3).c(new com.yy.hiyo.highlight.shape.c(com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), 0.0f, 4, null));
        com.yy.hiyo.highlight.parameter.a[] r17 = new com.yy.hiyo.highlight.parameter.a[2];
        if (r22 == false) goto L24;
        r17[0] = com.yy.hiyo.highlight.parameter.a.c.a;
        r17[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        List<? extends com.yy.hiyo.highlight.parameter.a> r21 = kotlin.collections.r.p(r17);
    L25:
        r14.add(r16.b(r21).f(r13).g(new FingerGuideView$showFingerSvga$targetParameter$1(r10)).a());
        r10.e(r14);
        r10.b(true).c(Color.parseColor("#99000000")).f(FingerGuideView$showFingerSvga$4.INSTANCE).g(FingerGuideView$showFingerSvga$5.INSTANCE).h();
        if (r20 <= 0) goto L31;
        com.yy.base.taskexecutor.u.X(new b0(r10), r20);
        return;
    L31:
        return;
    L24:
        r17[0] = com.yy.hiyo.highlight.parameter.a.f.a;
        r17[1] = com.yy.hiyo.highlight.parameter.a.C1942a.a;
        r21 = kotlin.collections.r.p(r17);
        goto L25
    L11:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L13:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L14:
        Intrinsics.checkNotNullExpressionValue(r4, "tipSvgaView");
        ViewGroup.LayoutParams r23 = r4.getLayoutParams();
        if (r23 == null) goto L30;
        r7 = (ConstraintLayout.LayoutParams) r23;
        int r24 = r19.getMeasuredWidth();
        ViewGroup.LayoutParams r25 = r19.getLayoutParams();
        if ((r25 instanceof ViewGroup.MarginLayoutParams) == false) goto L19;
        int r26 = androidx.core.view.u.b((ViewGroup.MarginLayoutParams) r25);
    L20:
        r7.setMarginStart((r24 + r26) - com.yy.base.utils.w0.d(10));
        goto L9
    L19:
        r26 = 0;
        goto L20
    L30:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private static final void c(com.yy.hiyo.highlight.a r1) {
        Intrinsics.checkNotNullParameter(r1, "$mHighlightPro");
        r1.a();
    }

    public final void d(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "sendView");
        if (com.yy.base.utils.e0.f() == false) goto L5;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.wallet.base.a.d;
    L6:
        com.yy.hiyo.dyres.inner.d r2 = r0;
        Intrinsics.checkNotNullExpressionValue(r2, "fingerResource");
        b(r2, r8, -1, false);
        return;
    L5:
        r0 = com.yy.hiyo.wallet.base.a.c;
        goto L6
    }
}
