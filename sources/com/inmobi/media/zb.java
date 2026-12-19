package com.inmobi.media;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zb {
    public final int a;

    public zb(int r1) {
        this.a = r1;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zb) == true) goto L9;
        return false;
    L9:
        if (this.a == ((zb) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "RenderViewTelemetryData(maxTemplateEvents=" + this.a + ')';
    }
}
