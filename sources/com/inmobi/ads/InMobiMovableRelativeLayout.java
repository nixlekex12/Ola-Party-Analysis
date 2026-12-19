package com.inmobi.ads;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiMovableRelativeLayout extends RelativeLayout {

    @NotNull
    public static final a Companion = null;

    @NotNull
    public WeakReference<ViewGroup> a;

    @Nullable
    public ViewGroup.LayoutParams b;
    public boolean c;
    public float d;
    public float e;

    public static final class a {
        public a() {
        }
    }

    static {
        Companion = new a();
    }

    public InMobiMovableRelativeLayout(@Nullable Context r2) {
        super(r2);
        this.a = new WeakReference(null);
        this.c = true;
        a();
    }

    public InMobiMovableRelativeLayout(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.a = new WeakReference(null);
        this.c = true;
        a();
    }

    public InMobiMovableRelativeLayout(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new WeakReference(null);
        this.c = true;
        a();
    }

    private final void setParentView(ViewGroup r2) {
        this.a = new WeakReference(r2);
    }

    public final void a() {
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent r0 = getParent();
        if (r0 == null) goto L9;
        setParentView((ViewGroup) r0);
        if (this.b != null) goto L10;
        this.b = getLayoutParams();
        return;
    L10:
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setParentView(null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r10) {
        Intrinsics.checkNotNullParameter(r10, "ev");
        if (this.c == false) goto L15;
        float r0 = r10.getRawX();
        float r1 = r10.getRawY();
        int r2 = r10.getAction();
        if (r2 != 0) goto L7;
    L13:
        this.d = r0;
        this.e = r1;
        goto L15
    L7:
        if (r2 != 2) goto L15;
        ViewGroup r3 = this.a.get();
        if (r3 == null) goto L15;
        float r4 = r0 - this.d;
        float r5 = r1 - this.e;
        int r6 = (int) (getLeft() + r4);
        int r7 = (int) (getTop() + r5);
        int r8 = r3.getPaddingLeft();
        int r9 = r3.getPaddingTop();
        int r11 = r3.getWidth() - r3.getPaddingRight();
        int r12 = r3.getHeight() - r3.getPaddingBottom();
        int r13 = Math.max(r8, Math.min(r6, r11 - getWidth()));
        int r14 = Math.max(r9, Math.min(r7, r12 - getHeight()));
        layout(r13, r14, getWidth() + r13, getHeight() + r14);
    L15:
        return super.onInterceptTouchEvent(r10);
    }

    public final void resetPosition() {
        setLayoutParams(this.b);
    }

    public final void setIsMovable(boolean r1) {
        this.c = r1;
    }
}
