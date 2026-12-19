package com.yy.hiyo.channel.component.act.scrollact;

import android.content.Context;
import android.view.MotionEvent;
import com.yy.hiyo.channel.base.widget.BaseScrollView;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class g extends BaseScrollView<RoomActivityAction> {
    private long j;
    private boolean k;

    @Nullable
    private c l;

    public g(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        super(r8, null, null, 6, null);
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public void b1(int r2, int r3) {
        c r0 = this.l;
        if (r0 == null) goto L6;
        r0.b1(r2, r3);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r1) {
        super.dispatchTouchEvent(r1);
        return true;
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerHeight() {
        c r0 = this.l;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getContainerHeight());
    L7:
        return com.yy.base.extensions.b.b(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerLeft() {
        c r0 = this.l;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getContainerLeft());
    L7:
        return com.yy.base.extensions.b.b(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerTop() {
        c r0 = this.l;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getContainerTop());
    L7:
        return com.yy.base.extensions.b.b(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerWidth() {
        c r0 = this.l;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getContainerWidth());
    L7:
        return com.yy.base.extensions.b.b(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Nullable
    public final c getScrollCallback() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r8) {
        boolean r1 = true;
        getParent().requestDisallowInterceptTouchEvent(true);
        if (r8 == null) goto L5;
        int r0 = r8.getAction() & 255;
        if (r0 != 0) goto L9;
        this.k = false;
        setMLastX((int) r8.getRawX());
        setMLastY((int) r8.getRawY());
        this.j = System.currentTimeMillis();
    L25:
        return this.k;
    L9:
        if (r0 != 1) goto L11;
        this.j = 0;
        this.k = false;
        goto L25
    L11:
        if (r0 != 2) goto L25;
        if (this.k == true) goto L25;
        if (this.j > 0) goto L18;
    L20:
        r1 = false;
    L21:
        this.k = r1;
        goto L25
    L18:
        if ((System.currentTimeMillis() - this.j) <= 500) goto L20;
    L5:
        return super.onInterceptTouchEvent(r8);
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r3) {
        if (r3 == null) goto L4;
        boolean r0 = super.onTouchEvent(r3);
        if ((r3.getAction() & 255) == 1) goto L8;
    L12:
        return r0;
    L8:
        if (getMIsMotionMove() == false) goto L12;
        c r4 = this.l;
        if (r4 == null) goto L12;
        r4.g1();
        goto L12
    L4:
        return super.onTouchEvent(r3);
    }

    public final void setScrollCallback(@Nullable c r1) {
        this.l = r1;
    }
}
