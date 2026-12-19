package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface a {
    @Nullable
    String a(@NotNull Context r1);

    void b(@NotNull Context r1, @NotNull String r2, @NotNull e0 r3);

    @NotNull
    String getSdkVersion();

    boolean isInitialized();
}
