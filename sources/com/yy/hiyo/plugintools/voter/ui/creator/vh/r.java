package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements p {
    private int a;

    public r(int r1) {
        this.a = r1;
    }

    public final int a() {
        return this.a;
    }

    public final void b(int r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof r) == true) goto L9;
        return false;
    L9:
        if (this.a == ((r) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "VotePanelPeopleSelector(num=" + this.a + ')';
    }
}
