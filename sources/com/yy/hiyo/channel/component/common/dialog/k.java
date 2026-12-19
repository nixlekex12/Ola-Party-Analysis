package com.yy.hiyo.channel.component.common.dialog;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class k {

    @NotNull
    private final Rect a;
    private final boolean b;

    @NotNull
    private Rect c;

    public k(@NotNull Rect r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "rect");
        this.a = r2;
        this.b = r3;
        this.c = new Rect(r2);
    }

    public final boolean a(@NotNull Rect r5, @NotNull Rect r6) {
        Intrinsics.checkNotNullParameter(r5, "bound");
        Intrinsics.checkNotNullParameter(r6, "anchorRect");
        Rect r7 = new Rect(this.a);
        if (r5.contains(r7) == false) goto L7;
        this.c = r7;
        return true;
    L7:
        if (this.b == false) goto L14;
        int r0 = r7.left;
        int r3 = r5.left;
        if (r0 >= r3) goto L11;
        r7.offset(r3 - r0, 0);
    L11:
        int r1 = r7.right;
        int r4 = r5.right;
        if (r1 <= r4) goto L21;
        r7.offset(r4 - r1, 0);
    L21:
        if (r5.contains(r7) == false) goto L24;
        this.c = r7;
        return true;
    L24:
        return false;
    L14:
        int r2 = r7.top;
        int r8 = r5.top;
        if (r2 >= r8) goto L17;
        r7.offset(0, r8 - r2);
    L17:
        int r9 = r7.bottom;
        int r10 = r5.bottom;
        if (r9 <= r10) goto L21;
        r7.offset(0, r10 - r9);
        goto L21
    }

    @NotNull
    public final Rect b() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "{rect: " + this.a + ", validRect: " + this.c + '}';
    }
}
