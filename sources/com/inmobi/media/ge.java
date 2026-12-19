package com.inmobi.media;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ge {

    @Nullable
    public String a;
    public boolean b;

    public ge(@Nullable String r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ ge(String r1, boolean r2, int r3) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(null, r2);
    }
}
