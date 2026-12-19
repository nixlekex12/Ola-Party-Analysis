package com.hiyo.grace.bridge;

import android.content.Context;
import com.hago.kmmbase.LocalStorage;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class i {

    @NotNull
    public static final i a = null;

    @Nullable
    private static volatile LocalStorage b;

    static {
        a = new i();
    }

    private i() {
    }

    @Nullable
    public final LocalStorage a() {
        if (b != null) goto L5;
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (b != null) goto L12;
        Context r0 = com.hiyo.grace.b.a.a();     // Catch: Throwable -> L16
        if (r0 == null) goto L12;
        b = new LocalStorage("Grace_Settings", r0);     // Catch: Throwable -> L16
    L12:
        Unit r1 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        return b;
    L5:
        return b;
    }
}
