package com.yy.hiyo.game.base;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ComboVisibleBean {
    private boolean show;

    public ComboVisibleBean(boolean r1) {
        this.show = r1;
    }

    public static /* synthetic */ ComboVisibleBean copy$default(ComboVisibleBean r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.show;
    L6:
        return r0.copy(r1);
    }

    public final boolean component1() {
        return this.show;
    }

    @NotNull
    public final ComboVisibleBean copy(boolean r2) {
        return new ComboVisibleBean(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ComboVisibleBean) == true) goto L9;
        return false;
    L9:
        if (this.show == ((ComboVisibleBean) r4).show) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        boolean r0 = this.show;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    public final void setShow(boolean r1) {
        this.show = r1;
    }

    @NotNull
    public String toString() {
        return "ComboVisibleBean(show=" + this.show + ')';
    }
}
