package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ff extends x5 {

    @NotNull
    public final StackTraceElement[] g;

    public ff(@NotNull StackTraceElement[] r11) {
        Intrinsics.checkNotNullParameter(r11, "stackTrace");
        super(null, "ANRWatchDog", "ANRWatchDogEvent", me.a("Blocked", "MainThreadBlocked", r11, null, 8), 1);
        this.g = r11;
    }
}
