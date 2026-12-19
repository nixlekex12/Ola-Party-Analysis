package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class InstantItemSwitch extends YYRelativeLayout {
    private long a;
    private float b;
    private float c;
    private boolean d;
    private float f;

    @Nullable
    private ViewGroup g;

    public InstantItemSwitch(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.f = 8 * r2.getResources().getDisplayMetrics().density;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "ev");
        if (this.d == false) goto L9;
        if (r2.getActionMasked() != 0) goto L7;
        this.d = false;
    L7:
        return false;
    L9:
        return super.dispatchTouchEvent(r2);
    }

    @Nullable
    public final ViewGroup getParentView() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        if (this.d == false) goto L5;
        return false;
    L5:
        int r0 = r6.getActionMasked();
        if (r0 == 0) goto L34;
        if (r0 != 1) goto L9;
        float r1 = this.b - r6.getX();
        float r2 = this.c - r6.getY();
        if (Math.abs(r1) < 100.0f) goto L30;
    L35:
        return true;
    L30:
        if (Math.abs(r2) >= 100.0f) goto L35;
        if ((System.currentTimeMillis() - this.a) >= 150) goto L35;
        performClick();
        goto L35
    L9:
        if (r0 != 2) goto L35;
        if (this.d == false) goto L14;
        return false;
    L14:
        float r3 = this.b - r6.getX();
        float r4 = this.c - r6.getY();
        if (Math.abs(r3) > this.f) goto L19;
        if (Math.abs(r4) <= this.f) goto L35;
    L19:
        if (this.d == true) goto L23;
        r6.setAction(0);
        r6.setLocation(r6.getRawX(), r6.getY());
        ViewGroup r5 = this.g;
        if (r5 == null) goto L23;
        r5.dispatchTouchEvent(r6);
    L23:
        this.d = true;
        ViewGroup r7 = this.g;
        if (r7 == null) goto L26;
        r7.dispatchTouchEvent(r6);
    L26:
        return false;
    L34:
        this.b = r6.getX();
        this.c = r6.getY();
        this.a = System.currentTimeMillis();
        goto L35
    }

    public final void setParentView(@Nullable ViewGroup r1) {
        this.g = r1;
    }
}
