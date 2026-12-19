package com.hiyo.grace;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class x extends d {

    @NotNull
    private final File b;
    private final long c;

    @Nullable
    private final k0 d;

    public x(@NotNull File r2, long r3, @Nullable k0 r5) {
        Intrinsics.checkNotNullParameter(r2, "file");
        this.b = r2;
        this.c = r3;
        this.d = r5;
    }

    @Override // com.hiyo.grace.d
    public long a() throws IOException {
        long r0 = this.c;
        long r1 = this.b.length();
        if (r0 > 0) goto L5;
        return r1;
    L5:
        return r1 - this.c;
    }

    @Override // com.hiyo.grace.d
    @Nullable
    public k0 b() {
        return this.d;
    }

    @Override // com.hiyo.grace.d
    public void d(@NotNull BufferedSink r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "sink");
        Unit r0 = null;
        FileInputStream r1 = new FileInputStream(this.b);     // Catch: Throwable -> L25
        long r2 = this.c;     // Catch: Throwable -> L23
        if (r2 <= 0) goto L7;
        r1.skip(r2);     // Catch: Throwable -> L23
    L7:
        Source r3 = Okio.source(r1);     // Catch: Throwable -> L23
        r8.writeAll(r3);     // Catch: Throwable -> L21
        Result.a r9 = Result.Companion;     // Catch: Throwable -> L11
        r1.close();     // Catch: Throwable -> L11
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L11
    L13:
        if (r3 != null) goto L51;
    L17:
        Result.m826constructorimpl(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        Result.a r4 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
        return;
    L51:
        r3.close();     // Catch: Throwable -> L15
        r0 = Unit.a;     // Catch: Throwable -> L15
    L11:
        th = move-exception;
        Result.a r5 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    L21:
        th = th;
    L45:
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L33
        if (r1 == null) goto L30;
        r1.close();     // Catch: Throwable -> L33
        Unit r7 = Unit.a;     // Catch: Throwable -> L33
    L31:
        Result.m826constructorimpl(r7);     // Catch: Throwable -> L33
    L35:
        if (r3 != null) goto L47;
    L39:
        Result.m826constructorimpl(r0);     // Catch: Throwable -> L37
        throw th;
    L37:
        th = move-exception;
        Result.a r10 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
        throw th;
    L47:
        r3.close();     // Catch: Throwable -> L37
        r0 = Unit.a;     // Catch: Throwable -> L37
        goto L39
    L30:
        r7 = null;
    L33:
        th = move-exception;
        Result.a r11 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    L23:
        th = th;
        r3 = null;
    L25:
        th = th;
        r1 = null;
        r3 = null;
        goto L45
    }

    @NotNull
    public final File e() {
        return this.b;
    }

    public final long f() {
        return this.c;
    }
}
