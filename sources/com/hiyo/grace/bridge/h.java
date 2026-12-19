package com.hiyo.grace.bridge;

import java.io.File;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class h {

    @NotNull
    private final g a;

    @NotNull
    private final String b;

    @NotNull
    private final File c;

    @NotNull
    private final RandomAccessFile d;

    public h(@NotNull g r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "file");
        Intrinsics.checkNotNullParameter(r3, "mode");
        this.a = r2;
        this.b = r3;
        File r0 = new File(r2.d());
        this.c = r0;
        this.d = new RandomAccessFile(r0, r3);
    }

    public final void a() {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        this.d.close();     // Catch: Throwable -> L4
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    public final void b(@NotNull byte[] r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "b");
        this.d.write(r2, r3, r4);
    }
}
