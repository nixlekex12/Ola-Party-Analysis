package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class x5 extends v1 {

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    public x5(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        Intrinsics.checkNotNullParameter(r3, "componentType");
        Intrinsics.checkNotNullParameter(r4, "eventType");
        super(r4, r5);
        this.e = r2;
        this.f = r3;
    }

    public /* synthetic */ x5(String r2, String r3, String r4, String r5, int r6) {
        if ((r6 & 1) == 0) goto L5;
        String r7 = zd.a.a();
    L7:
        if ((r6 & 8) == 0) goto L9;
        r5 = null;
    L9:
        this(r7, r3, r4, r5);
        return;
    L5:
        r7 = null;
        goto L7
    }

    @NotNull
    public String toString() {
        return this.a + '@' + this.f + ' ';
    }
}
