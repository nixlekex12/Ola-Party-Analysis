package com.yy.hiyo.channel.component.common.dialog;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.w0;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class i implements b {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.component.common.dialog.a a;
    private boolean b;

    @Nullable
    private RelativeLayout c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull com.yy.hiyo.channel.component.common.dialog.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            return new i(r3, null);
        }
    }

    static {
        d = new a(null);
    }

    private i(com.yy.hiyo.channel.component.common.dialog.a r1) {
        this.a = r1;
    }

    public /* synthetic */ i(com.yy.hiyo.channel.component.common.dialog.a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void a(i r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(BubbleFrameLayout r0, View r1, i r2, BubbleFrameLayout r3) {
        d(r0, r1, r2, r3);
    }

    private final void c(final BubbleFrameLayout r2, final View r3) {
        r2.setVisibility(4);
        r2.requestLayout();
        r2.post(new h(r2, r3, this, r2));
    }

    private static final void d(BubbleFrameLayout r1, View r2, i r3, BubbleFrameLayout r4) {
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        Intrinsics.checkNotNullParameter(r2, "$anchor");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$bubbleLayout");
        r1.setArrowPosPolicy(BubbleStyle.ArrowPosPolicy.TargetCenter);
        r1.setArrowTo(r2);
        r3.e(r4, r2);
    }

    private final void e(BubbleFrameLayout r17, View r18) {
        int[] r3 = new int[2];
        r18.getLocationOnScreen(r3);
        Rect r5 = new Rect();
        int r7 = r3[0];
        r5.left = r7;
        r5.top = r3[1];
        r5.right = r7 + r18.getMeasuredWidth();
        r5.bottom = r5.top + r18.getMeasuredHeight();
        int r4 = (r18.getMeasuredWidth() - r17.getMeasuredWidth()) / 2;
        int r6 = (r18.getMeasuredHeight() - r17.getMeasuredHeight()) / 2;
        Rect r8 = new Rect();
        int r10 = CommonExtensionsKt.d(4).intValue();
        r8.left = r10;
        r8.top = r10;
        int r11 = r10 * 2;
        r8.right = w0.i() - r11;
        r8.bottom = w0.f() - r11;
        Rect r12 = new Rect();
        int r13 = r5.left - r17.getMeasuredWidth();
        r12.left = r13;
        r12.top = r5.top - r6;
        r12.right = r13 + r17.getMeasuredWidth();
        r12.bottom = r12.top + r17.getMeasuredHeight();
        k r14 = new k(r12, false);
        Rect r15 = new Rect();
        r15.left = r5.left + r4;
        r15.top = r5.top - r17.getMeasuredHeight();
        r15.right = r15.left + r17.getMeasuredWidth();
        r15.bottom = r15.top + r17.getMeasuredHeight();
        k r16 = new k(r15, true);
        Rect r19 = new Rect();
        int r110 = r5.right;
        r19.left = r110;
        r19.top = r5.top - r6;
        r19.right = r110 + r17.getMeasuredWidth();
        r19.bottom = r19.top + r17.getMeasuredHeight();
        k r9 = new k(r19, false);
        Rect r111 = new Rect();
        int r112 = r5.left + r4;
        r111.left = r112;
        r111.top = r5.bottom;
        r111.right = r112 + r17.getMeasuredWidth();
        r111.bottom = r111.top + r17.getMeasuredHeight();
        k r20 = new k(r111, true);
        Map r21 = j0.k(new Pair[]{o.a(Direction.LEFT, r14), o.a(Direction.TOP, r16), o.a(Direction.RIGHT, r9), o.a(Direction.BOTTOM, r20)});
        Direction[] r113 = this.a.f();
        int r114 = r113.length;
        int r115 = 0;
    L3:
        if (r115 >= r114) goto L8;
        Object r116 = r21.get(r113[r115]);
        Intrinsics.f(r116, "null cannot be cast to non-null type com.yy.hiyo.channel.component.common.dialog.RectEx");
        k r117 = (k) r116;
        if (r117.a(r8, r5) == true) goto L10;
        r115 = r115 + 1;
    L10:
        if (Intrinsics.c(r117, r14) == false) goto L14;
        BubbleStyle.ArrowDirection r22 = BubbleStyle.ArrowDirection.Right;
    L12:
        r17.setArrowDirection(r22);
    L22:
        int[] r2 = new int[2];
        r17.getLocationOnScreen(r2);
        ViewGroup.LayoutParams r23 = r17.getLayoutParams();
        Intrinsics.f(r23, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r24 = (ViewGroup.MarginLayoutParams) r23;
        r24.setMarginStart((r117.b().left - r2[0]) + this.a.g().a());
        r24.leftMargin = r24.getMarginStart();
        r24.topMargin = (r117.b().top - r2[1]) + this.a.g().b();
        r17.requestLayout();
        r17.setVisibility(0);
        return;
    L14:
        if (Intrinsics.c(r117, r16) == false) goto L17;
        r22 = BubbleStyle.ArrowDirection.Down;
        goto L12
    L17:
        if (Intrinsics.c(r117, r9) == false) goto L20;
        r22 = BubbleStyle.ArrowDirection.Left;
        goto L12
    L20:
        if (Intrinsics.c(r117, r20) == false) goto L22;
        r22 = BubbleStyle.ArrowDirection.Up;
        goto L12
    L8:
        r117 = r20;
        goto L10
    }

    private final void f(View r4) {
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        if ((r0 instanceof RelativeLayout.LayoutParams) == false) goto L6;
        ((RelativeLayout.LayoutParams) r0).addRule(13);
    L14:
        r4.requestLayout();
        return;
    L6:
        if ((r0 instanceof LinearLayout.LayoutParams) == false) goto L9;
        ((LinearLayout.LayoutParams) r0).gravity = 17;
        goto L14
    L9:
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L12;
        ((FrameLayout.LayoutParams) r0).gravity = 17;
        goto L14
    L12:
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L14;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        r1.h = 0;
        r1.k = 0;
        goto L14
    }

    private static final void g(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.a.i();
        if (r2 == null) goto L6;
        r2.invoke();
    L6:
        if (r0.a.a() == false) goto L9;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.component.common.dialog.b
    public void dismiss() {
        RelativeLayout r0 = this.c;
        if (r0 != null) goto L5;
    L15:
        this.c = null;
        if (this.b == true) goto L23;
        this.b = true;
        Function0<Unit> r1 = this.a.h();
        if (r1 == null) goto L24;
        r1.invoke();
        return;
    L24:
        return;
    L23:
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r2 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r2).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    @Override // com.yy.hiyo.channel.component.common.dialog.b
    public void show() {
        com.yy.hiyo.channel.component.common.dialog.a r0 = this.a;
        YYRelativeLayout r1 = new YYRelativeLayout(r0.d().getContext());
        r0.d().addView(r1, -1, -1);
        r1.addView(r0.e());
        r1.setOnClickListener(new g(this));
        this.c = r1;
        if (r0.j() == false) goto L6;
        BubbleFrameLayout r2 = this.a.c();
        Intrinsics.e(r2);
        View r3 = this.a.b();
        Intrinsics.e(r3);
        c(r2, r3);
        return;
    L6:
        if (r0.k() == false) goto L10;
        f(r0.e());
        return;
    }
}
