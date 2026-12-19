package com.hiyo.hgimage.grace;

import com.hiyo.grace.Grace;
import com.hiyo.grace.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c {

    public interface a {
        int a();

        long b(@NotNull String r1);

        boolean isEnabled();
    }

    @Nullable
    a a();

    @NotNull
    Grace b();

    @Nullable
    v1 c();
}
