package com.yy.appbase.ui.animator;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.ads.AdError;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RippleBackGround extends YYFrameLayout implements t {

    @NotNull
    public static final a f = null;
    private int a;
    private boolean b;
    private AnimatorSet c;

    @NotNull
    private final ArrayList<Animator> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    @JvmOverloads
    public RippleBackGround(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RippleBackGround(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.d = new ArrayList(3);
    }

    public /* synthetic */ RippleBackGround(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void hc(RippleBackGround r0, int r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = AdError.SERVER_ERROR_CODE;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 8.0f;
    L8:
        r0.gc(r1, r2);
    }

    public final void gc(int r19, float r20) {
        z.i().p(e.e, this);
        this.a = r19 / getChildCount();
        AnimatorSet r2 = f.a();
        Intrinsics.checkNotNullExpressionValue(r2, "obtainAnimatorSet()");
        this.c = r2;
        String r4 = "animatorSet";
        if (r2 != null) goto L5;
        Intrinsics.x("animatorSet");
        r2 = null;
    L5:
        com.yy.base.ani.a.c(r2, this, "");
        AnimatorSet r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("animatorSet");
        r3 = null;
    L8:
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        int r5 = getChildCount();
        char r6 = 0;
        int r7 = 0;
    L9:
        if (r7 >= r5) goto L11;
        View r8 = getChildAt(r7);
        float[] r9 = new float[2];
        r9[r6] = 1.0f;
        r9[1] = r20;
        ObjectAnimator r10 = g.b(r8, "ScaleX", r9);
        r10.setRepeatCount(-1);
        r10.setRepeatMode(1);
        long r13 = r7;
        r10.setStartDelay(((long) this.a) * r13);
        long r11 = r19;
        r10.setDuration(r11);
        this.d.add(r10);
        float[] r12 = new float[2];
        r12[r6] = 1.0f;
        r12[1] = r20;
        ObjectAnimator r14 = g.b(r8, "ScaleY", r12);
        r14.setRepeatCount(-1);
        r14.setRepeatMode(1);
        r14.setStartDelay(((long) this.a) * r13);
        r14.setDuration(r11);
        this.d.add(r14);
        ObjectAnimator r15 = g.b(r8, "Alpha", new float[]{1.0f, 0.0f});
        r15.setRepeatCount(-1);
        r15.setRepeatMode(1);
        r15.setStartDelay(r13 * ((long) this.a));
        r15.setDuration(r11);
        this.d.add(r15);
        r7 = r7 + 1;
        r4 = r4;
        r6 = 0;
        goto L9
    L11:
        String r16 = r4;
        AnimatorSet r1 = this.c;
        if (r1 != null) goto L14;
        Intrinsics.x(r16);
        AnimatorSet r17 = null;
    L15:
        r17.playTogether(this.d);
        return;
    L14:
        r17 = r1;
        goto L15
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        if (this.b == true) goto L9;
        setVisibility(0);
        AnimatorSet r0 = this.c;
        if (r0 != null) goto L7;
        Intrinsics.x("animatorSet");
        r0 = null;
    L7:
        r0.start();
        this.b = true;
        return;
    }

    public final void lc() {
        if (this.b == false) goto L9;
        AnimatorSet r0 = this.c;
        if (r0 != null) goto L7;
        Intrinsics.x("animatorSet");
        r0 = null;
    L7:
        r0.end();
        this.b = false;
        setVisibility(8);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L13;
        Object r5 = r4.b;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r5).booleanValue() == false) goto L11;
        jc();
        return;
    L11:
        lc();
        return;
    L13:
        return;
    L5:
        if (r4.a != e.e) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc();
    }
}
