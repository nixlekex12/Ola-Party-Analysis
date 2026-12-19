package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements p {
    private boolean a;

    public q(boolean r1) {
        this.a = r1;
    }

    public final boolean a() {
        return this.a;
    }

    public final void b(boolean r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof q) == true) goto L9;
        return false;
    L9:
        if (this.a == ((q) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.a;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "VotePanelMultiSelector(isSelected=" + this.a + ')';
    }
}
