package com.yy.hiyo.im.session.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.appbase.ui.widget.h;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w0;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class SessionOperateGuideView extends YYFrameLayout {

    @Nullable
    private b a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @JvmOverloads
    public SessionOperateGuideView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SessionOperateGuideView(@NotNull final Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        LazyThreadSafetyMode r5 = LazyThreadSafetyMode.NONE;
        this.b = k.a(r5, new SessionOperateGuideView$fingerGuideCallback$2(this));
        this.c = k.a(r5, new SessionOperateGuideView$fingerGuideView$2(r2, this));
        this.d = k.a(r5, new SessionOperateGuideView$bubbleView$2(r2));
    }

    public /* synthetic */ SessionOperateGuideView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(SessionOperateGuideView r0, View r1) {
        lc(r0, r1);
    }

    private final View getBubbleView() {
        return (View) this.d.getValue();
    }

    private final SessionOperateGuideView$fingerGuideCallback$2.a getFingerGuideCallback() {
        return (SessionOperateGuideView$fingerGuideCallback$2.a) this.b.getValue();
    }

    private final h getFingerGuideView() {
        return (h) this.c.getValue();
    }

    public static final /* synthetic */ SessionOperateGuideView$fingerGuideCallback$2.a hc(SessionOperateGuideView r0) {
        return r0.getFingerGuideCallback();
    }

    private final void jc(final View r3) {
        getBubbleView().post(new c(this, r3));
    }

    private static final void lc(SessionOperateGuideView r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$targetView");
        ViewGroup.LayoutParams r0 = r5.getBubbleView().getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        r1.gravity = 8388613;
        r1.rightMargin = w0.d(90.0f);
        int r2 = r6.getHeight();
        int r3 = r5.getBubbleView().getHeight();
        int[] r4 = new int[2];
        r6.getLocationInWindow(r4);
        r1.topMargin = ((r4[1] + (r2 / 2)) - (r3 / 2)) - SystemUtils.m(r5.getContext());
        r5.getBubbleView().setLayoutParams(r1);
    }

    @Nullable
    public final b getOnGuideCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void mc(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "targetView");
        if (getFingerGuideView().getParent() != null) goto L6;
        addView(getFingerGuideView());
    L6:
        if (getBubbleView().getParent() != null) goto L8;
        addView(getBubbleView(), new FrameLayout.LayoutParams(-2, -2));
        jc(r4);
    L8:
        getFingerGuideView().i0(r4);
    }

    public final void setOnGuideCallback(@Nullable b r1) {
        this.a = r1;
    }
}
