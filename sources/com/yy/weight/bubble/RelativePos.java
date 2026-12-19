package com.yy.weight.bubble;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
public class RelativePos {
    private int a;
    private int b;
    private BubbleStyle.ArrowPosPolicy c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RelativeH {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RelativeV {
    }

    public RelativePos(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    private boolean e() {
        int r0 = this.a;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    private boolean f() {
        int r0 = this.b;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public BubbleStyle.ArrowDirection a() {
        if (e() == false) goto L14;
        if (f() == true) goto L14;
        int r0 = this.a;
        if (r0 == 2) goto L9;
        if (r0 != 1) goto L14;
        return BubbleStyle.ArrowDirection.Right;
    L9:
        return BubbleStyle.ArrowDirection.Left;
    L14:
        if (e() == true) goto L25;
        if (f() == false) goto L25;
        int r1 = this.b;
        if (r1 == 2) goto L20;
        if (r1 != 1) goto L25;
        return BubbleStyle.ArrowDirection.Down;
    L20:
        return BubbleStyle.ArrowDirection.Up;
    L25:
        return BubbleStyle.ArrowDirection.None;
    }

    public BubbleStyle.ArrowPosPolicy b() {
        BubbleStyle.ArrowPosPolicy r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = c();
        if (r1 == 0) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return BubbleStyle.ArrowPosPolicy.TargetCenter;
    L14:
        return BubbleStyle.ArrowPosPolicy.SelfEnd;
    L16:
        return BubbleStyle.ArrowPosPolicy.SelfBegin;
    L18:
        return BubbleStyle.ArrowPosPolicy.TargetCenter;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public void g(int r1) {
        this.a = r1;
    }

    public void h(BubbleStyle.ArrowPosPolicy r1) {
        this.c = r1;
    }

    public void i(int r1) {
        this.b = r1;
    }
}
