package com.yy.hiyo.me.drawer;

import com.yy.hiyo.home.base.widget.DrawerOptionView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private DrawerOptionView a;
    private int b;

    public e(@NotNull DrawerOptionView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final DrawerOptionView a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "DrawerItemDate(itemView=" + this.a + ", index=" + this.b + ')';
    }
}
