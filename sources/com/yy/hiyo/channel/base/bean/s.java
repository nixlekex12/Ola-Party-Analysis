package com.yy.hiyo.channel.base.bean;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    @NotNull
    private final Bundle a;

    public s() {
        this.a = new Bundle();
    }

    @NotNull
    public final Bundle a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Bundle r0 = this.a.getBundle(r3);
        if (r0 != null) goto L6;
        Bundle r1 = new Bundle();
        this.a.putBundle(r3, r1);
        return r1;
    L6:
        return r0;
    }
}
