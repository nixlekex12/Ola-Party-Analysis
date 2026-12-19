package com.yy.hiyo.tools.revenue.giftmenuv2.guide;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.k;
import com.yy.weight.bubble.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Context a;

    @Nullable
    private YYSvgaImageView b;

    @Nullable
    private Runnable c;

    @Nullable
    private k d;
    private final int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements l {
        final /* synthetic */ c a;
        final /* synthetic */ l b;

        b(c r1, l r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            YYSvgaImageView r0 = c.c(this.a);
            if (r0 == null) goto L5;
            r0.I();
        L5:
            YYSvgaImageView r1 = c.c(this.a);
            if (r1 != null) goto L8;
        L18:
            c.d(this.a, null);
            c.e(this.a, null);
            l r2 = this.b;
            if (r2 == null) goto L24;
            r2.onDismiss();
            return;
        L24:
            return;
        L8:
            if (r1.getParent() == null) goto L18;
            if ((r1.getParent() instanceof ViewGroup) == false) goto L18;
            ViewParent r3 = r1.getParent();     // Catch: Exception -> L13
            Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
            ((ViewGroup) r3).removeView(r1);     // Catch: Exception -> L13
        L13:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.e = com.yy.hiyo.highlight.util.a.c(70);
    }

    public static /* synthetic */ void a(View r0) {
        i(r0);
    }

    public static /* synthetic */ void b(c r0, ViewGroup r1, BubbleStyle.ArrowDirection r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ YYSvgaImageView c(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(c r0, k r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void e(c r0, YYSvgaImageView r1) {
        r0.b = r1;
    }

    public static /* synthetic */ void h(c r9, FacePoint r10, ViewGroup r11, BubbleStyle.ArrowDirection r12, l r13, String r14, boolean r15, boolean r16, int r17, Object r18) {
        if ((r17 & 8) == 0) goto L5;
        l r5 = null;
    L7:
        if ((r17 & 16) == 0) goto L9;
        String r6 = "";
    L11:
        if ((r17 & 32) == 0) goto L13;
        boolean r7 = true;
    L15:
        if ((r17 & 64) == 0) goto L17;
        boolean r8 = true;
    L18:
        r9.g(r10, r11, r12, r5, r6, r7, r8);
        return;
    L17:
        r8 = r16;
        goto L18
    L13:
        r7 = r15;
        goto L15
    L9:
        r6 = r14;
        goto L11
    L5:
        r5 = r13;
        goto L7
    }

    private static final void i(View r0) {
    }

    private static final void j(c r1, ViewGroup r2, BubbleStyle.ArrowDirection r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$parentView");
        Intrinsics.checkNotNullParameter(r3, "$arrow");
        YYSvgaImageView r0 = r1.b;
        if (r0 == null) goto L5;
        r0.A();
    L5:
        YYSvgaImageView r4 = r1.b;
        if (r4 == null) goto L11;
        k r5 = r1.d;
        if (r5 == null) goto L12;
        r5.Ac(r4, r2, r3);
        return;
    L12:
        return;
    }

    public final void f() {
        k r0 = this.d;
        if (r0 == null) goto L6;
        r0.lc();
        return;
    }

    public final void g(@NotNull FacePoint r6, @NotNull final ViewGroup r7, @NotNull final BubbleStyle.ArrowDirection r8, @Nullable l r9, @NotNull String r10, boolean r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r6, "facePoint");
        Intrinsics.checkNotNullParameter(r7, "parentView");
        Intrinsics.checkNotNullParameter(r8, "arrow");
        Intrinsics.checkNotNullParameter(r10, "tips");
        if (this.d == null) goto L5;
        return;
    L5:
        if (this.b != null) goto L7;
        this.b = new YYSvgaImageView(this.a);
        int r1 = this.e;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r1, r1);
        r7.addView(this.b, r0);
    L7:
        YYSvgaImageView r2 = this.b;
        if (r2 == null) goto L18;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 == null) goto L17;
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r3;
        int r5 = this.e;
        r4.width = r5;
        r4.height = r5;
        if (e0.i() == false) goto L14;
        int r13 = -((Point) r6).x;
    L15:
        r4.setMarginStart(r13 - (this.e / 2));
        r4.topMargin = ((Point) r6).y - (this.e / 2);
        r2.setLayoutParams(r4);
        goto L18
    L14:
        r13 = ((Point) r6).x;
        goto L15
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L18:
        View r14 = View.inflate(this.a, R.layout.layout_long_click_guide_view, null);
        View r15 = r14.findViewById(R.id.seat_bubble);
        Intrinsics.checkNotNullExpressionValue(r15, "contentView.findViewById(R.id.seat_bubble)");
        BubbleLinearLayout r16 = (BubbleLinearLayout) r15;
        YYTextView r17 = (YYTextView) r14.findViewById(R.id.item_container_tips_tv);
        r16.setFillColor(x0.b(R.color.white));
        boolean r18 = true;
        i.m(this.b, "home_play_finger_guide.svga", true);
        if (r10.length() == 0) goto L22;
        r18 = false;
    L22:
        if (r18 == false) goto L24;
        r10 = x0.k(R.string.tips_long_click_send_gift_guide);
    L24:
        r17.setText(r10);
        Intrinsics.checkNotNullExpressionValue(r14, "contentView");
        k r19 = new k(r14, r16);
        this.d = r19;
        r19.setCancelOnTouch(r12);
        k r20 = this.d;
        if (r20 == null) goto L27;
        r20.setCancelOnTouchOutside(r11);
    L27:
        k r21 = this.d;
        if (r21 == null) goto L30;
        r21.setOnDismissListener(new b(this, r9));
    L30:
        k r22 = this.d;
        if (r22 == null) goto L33;
        r22.setOnClickListener(new com.yy.hiyo.tools.revenue.giftmenuv2.guide.a());
    L33:
        u.Z(this.c);
        Runnable r23 = new com.yy.hiyo.tools.revenue.giftmenuv2.guide.b(this, r7, r8);
        this.c = r23;
        u.X(r23, 500);
    }
}
