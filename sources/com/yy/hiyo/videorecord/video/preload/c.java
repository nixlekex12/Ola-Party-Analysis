package com.yy.hiyo.videorecord.video.preload;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {
    private final int a;

    public c(int r1) {
        this.a = r1;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L9;
        return false;
    L9:
        if (this.a == ((c) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "PreLoadLevel(level=" + this.a + ')';
    }
}
