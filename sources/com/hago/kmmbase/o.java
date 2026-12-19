package com.hago.kmmbase;

import android.os.SystemClock;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class o {

    @NotNull
    public static final o a = null;

    static {
        a = new o();
    }

    private o() {
    }

    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    public final long b() {
        return SystemClock.uptimeMillis();
    }
}
