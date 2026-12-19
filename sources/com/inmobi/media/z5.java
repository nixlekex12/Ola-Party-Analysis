package com.inmobi.media;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@s6
public final class z5 {
    private final boolean GPID;

    public z5() {
        this(false, 1, null);
    }

    public z5(boolean r1) {
        this.GPID = r1;
    }

    public /* synthetic */ z5(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public final boolean a() {
        return this.GPID;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof z5) == true) goto L9;
        return false;
    L9:
        if (this.GPID == ((z5) r4).GPID) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.GPID;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "IncludeIdParams(GPID=" + this.GPID + ')';
    }
}
