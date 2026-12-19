package com.yy.hiyo.teamup.follow;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.teamup.list.databinding.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FollowFloatView extends YYFrameLayout {

    @Nullable
    private Runnable a;
    private long b;

    @Nullable
    private Animation c;
    private boolean d;
    private boolean f;

    @NotNull
    private String g;

    @NotNull
    private final c h;

    public FollowFloatView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public FollowFloatView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.b = 2500;
        this.d = true;
        this.g = "";
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        c r8 = c.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…lowFloatBinding::inflate)");
        this.h = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = c.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void gc(View r0, FollowFloatView r1) {
        qc(r0, r1);
    }

    private final void hc(int r4) {
        if (this.c != null) goto L22;
        if (r4 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r4 = -r4;
    L9:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r4, 0.0f, 0.0f);
        this.c = r0;
        r0.setDuration(700);
        Animation r5 = this.c;
        if (r5 == null) goto L13;
        r5.setFillAfter(false);
    L13:
        Animation r6 = this.c;
        if (r6 == null) goto L17;
        r6.setRepeatCount(-1);
    L17:
        Animation r7 = this.c;
        if (r7 == null) goto L23;
        r7.setStartOffset(1400);
        return;
    L23:
        return;
    }

    private final void jc() {
        u.Y(this.a);
    }

    private final void lc() {
        if (mc() == true) goto L6;
        return;
    L6:
        if (getVisibility() != 0) goto L9;
        pc(this);
    L9:
        if (getVisibility() == 0) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(this.g) == true) goto L15;
        u.X(this.a, this.b);
        return;
    }

    private final boolean mc() {
        if (this.f == true) goto L5;
    L7:
        return false;
    L5:
        if (this.d == false) goto L7;
        return true;
    }

    private final void pc(final View r2) {
        u.W(new a(r2, this));
    }

    private static final void qc(View r4, FollowFloatView r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 == null) goto L13;
        RecycleImageView r0 = r5.h.b;
        if (r0 == null) goto L16;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        r2.setMarginEnd((r4.getMeasuredWidth() - (w0.d(30.0f) * 2)) - w0.d(10.0f));
        r5.h.b.setLayoutParams(r2);
        r5.hc(r4.getMeasuredWidth() + r5.h.b.getMeasuredWidth());
        if (r5.c == null) goto L14;
        RecycleImageView r6 = r5.h.b;
        if (r6 == null) goto L15;
        r6.setVisibility(0);
        AnimationSet r7 = new AnimationSet(true);
        r7.addAnimation(r5.c);
        AlphaAnimation r3 = new AlphaAnimation(0.0f, 1.0f);
        r3.setDuration(700);
        r3.setFillAfter(false);
        r3.setRepeatCount(-1);
        r3.setStartOffset(1400);
        r7.addAnimation(r3);
        r5.h.b.setAnimation(r7);
        r7.start();
        return;
    L15:
        return;
    L14:
        return;
    L16:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        lc();
        m.l("TeamUpFollowFloatView", "onAttachedToWindow!", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
        jc();
        m.l("TeamUpFollowFloatView", "onDetachedFromWindow!", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        this.d = false;
        jc();
        m.l("TeamUpFollowFloatView", "onWindowInvisble!", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        this.d = true;
        lc();
        m.l("TeamUpFollowFloatView", "onWindowRealVisible!", new Object[0]);
    }
}
