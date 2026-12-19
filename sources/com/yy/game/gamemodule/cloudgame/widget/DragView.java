package com.yy.game.gamemodule.cloudgame.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DragView extends ConstraintLayout {

    @NotNull
    public static final a h = null;

    @Nullable
    private com.yy.game.gamemodule.cloudgame.b a;
    private float b;
    private float c;
    private boolean d;
    private boolean f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public DragView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public DragView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = !e0.i();
        this.g = !e0.i();
    }

    public static /* synthetic */ void p3(DragView r0, int r1) {
        s3(r0, r1);
    }

    public static /* synthetic */ void r3(DragView r0, int r1) {
        u3(r0, r1);
    }

    private static final void s3(DragView r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.d = false;
        r3.t3(r4);
        com.yy.game.gamemodule.cloudgame.b r0 = r3.a;
        if (r0 == null) goto L5;
        r0.v5(2, r3.g);
    L5:
        r3.t3(r4);
    }

    private final void t3(final int r2) {
        post(new c(this, r2));
    }

    private static final void u3(DragView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        float r1 = 0.0f;
        if (r2.g == false) goto L5;
        float r4 = 0.0f;
    L6:
        r2.setTranslationX(r4);
        boolean r5 = r2.f;
        boolean r0 = r2.g;
        if (r5 == r0) goto L12;
        if (r0 == true) goto L11;
        r1 = 180.0f;
    L11:
        r2.setRotationY(r1);
    L12:
        r2.f = r2.g;
        return;
    L5:
        r4 = r3 - r2.getWidth();
        goto L6
    }

    @Nullable
    public final com.yy.game.gamemodule.cloudgame.b getCallback() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r7) {
        if (r7 == null) goto L4;
        Integer r0 = Integer.valueOf(r7.getAction());
    L5:
        if (r0 == null) goto L11;
        if (r0.intValue() != 0) goto L11;
        this.b = r7.getRawX();
        this.c = r7.getRawY();
    L21:
        return super.onInterceptTouchEvent(r7);
    L11:
        if (r0 == null) goto L21;
        if (r0.intValue() != 2) goto L21;
        if (((int) Math.sqrt(Math.pow(r7.getRawX() - this.b, 2.0d) + Math.pow(r7.getRawY() - this.c, 2.0d))) <= w0.d(6.0f)) goto L18;
        return true;
    L18:
        return false;
    L4:
        r0 = null;
        goto L5
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r11) {
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        final int r1 = ((ViewGroup) r0).getWidth();
        ViewParent r2 = getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        int r3 = ((ViewGroup) r2).getHeight();
        if (r11 == null) goto L5;
        Integer r4 = Integer.valueOf(r11.getAction());
    L7:
        if (r4 != null) goto L10;
    L12:
        boolean r5 = false;
        if (r4 != null) goto L16;
    L36:
        if (r4 == null) goto L42;
        if (r4.intValue() != 1) goto L42;
    L40:
        r5 = true;
    L47:
        if (r5 == false) goto L49;
        post(new b(this, r1));
    L49:
        return true;
    L42:
        if (r4 == null) goto L47;
        if (r4.intValue() != 3) goto L47;
    L16:
        if (r4.intValue() != 2) goto L36;
        if (this.d == true) goto L22;
        this.d = true;
        com.yy.game.gamemodule.cloudgame.b r6 = this.a;
        if (r6 == null) goto L22;
        r6.v5(1, this.g);
    L22:
        float r7 = getX() + (r11.getRawX() - this.b);
        float r8 = getY() + (r11.getRawY() - this.c);
        com.yy.base.logger.m.l("DragView", "rawX=" + r11.getRawX() + ",mOriginX=" + this.b, new Object[0]);
        if (r8 < 0.0f) goto L28;
        if (getBottom() > r3) goto L28;
        setTranslationY(r8);
    L28:
        if (r7 < 0.0f) goto L33;
        if (getRight() > r1) goto L33;
        setTranslationX(r7);
    L33:
        if ((getTranslationX() + (getWidth() / 2)) >= (r1 / 2)) goto L35;
        r5 = true;
    L35:
        this.g = r5;
    L11:
        this.b = r11.getRawX();
        this.c = r11.getRawY();
        goto L49
    L10:
        if (r4.intValue() != 0) goto L12;
    L5:
        r4 = null;
        goto L7
    }

    public final void setCallback(@Nullable com.yy.game.gamemodule.cloudgame.b r1) {
        this.a = r1;
    }
}
