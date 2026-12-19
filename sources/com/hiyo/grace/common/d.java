package com.hiyo.grace.common;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d {

    @NotNull
    private final BufferedSource a;

    @Nullable
    private final com.hiyo.grace.singlerequest.a b;

    public d(@NotNull BufferedSource r2, @Nullable com.hiyo.grace.singlerequest.a r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ d(BufferedSource r1, com.hiyo.grace.singlerequest.a r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final int a() throws IOException {
        return (int) Math.min(this.a.getBuffer().size(), 2147483647L);
    L5:
        e = move-exception;
        com.hiyo.grace.singlerequest.a r1 = this.b;
        if (r1 == null) goto L13;
        r1.b(e);
        return 0;
    L13:
        return 0;
    }

    public final void b() throws IOException {
        this.a.close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new IOException(e.getMessage(), e.getCause());
    }

    public final int c() throws IOException {
        return this.a.readInt();
    L4:
        e = move-exception;
        com.hiyo.grace.singlerequest.a r1 = this.b;
        if (r1 == null) goto L9;
        r1.b(e);
    L9:
        throw new IOException(e.getMessage(), e.getCause());
    }

    public final int d(@NotNull byte[] r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "b");
        int r0 = this.a.read(r6);     // Catch: Exception -> L13
        com.hiyo.grace.singlerequest.a r1 = this.b;     // Catch: Exception -> L13
        if (r1 == null) goto L12;
        int r2 = 0;
        if (r0 <= 0) goto L10;
        byte[] r3 = new byte[r0];     // Catch: Exception -> L13
    L8:
        if (r2 >= r0) goto L11;
        r3[r2] = r6[r2];     // Catch: Exception -> L13
        r2 = r2 + 1;     // Catch: Exception -> L13
    L11:
        r1.a(r3);     // Catch: Exception -> L13
        goto L12
    L10:
        r3 = new byte[0];     // Catch: Exception -> L13
    L12:
        return r0;
    L13:
        e = move-exception;
        com.hiyo.grace.singlerequest.a r4 = this.b;
        if (r4 == null) goto L18;
        r4.b(e);
    L18:
        throw new IOException(e.getMessage(), e.getCause());
    }

    public final int e(@NotNull byte[] r6, int r7, int r8) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "b");
        int r0 = this.a.read(r6, r7, r8);     // Catch: Exception -> L13
        com.hiyo.grace.singlerequest.a r1 = this.b;     // Catch: Exception -> L13
        if (r1 == null) goto L12;
        int r2 = 0;
        if (r0 <= 0) goto L10;
        byte[] r3 = new byte[r0];     // Catch: Exception -> L13
    L8:
        if (r2 >= r0) goto L11;
        r3[r2] = r6[r7 + r2];     // Catch: Exception -> L13
        r2 = r2 + 1;     // Catch: Exception -> L13
    L11:
        r1.c(r3, r7, r8, r0);     // Catch: Exception -> L13
        goto L12
    L10:
        r3 = new byte[0];     // Catch: Exception -> L13
    L12:
        return r0;
    L13:
        e = move-exception;
        com.hiyo.grace.singlerequest.a r9 = this.b;
        if (r9 == null) goto L18;
        r9.b(e);
    L18:
        throw new IOException(e.getMessage(), e.getCause());
    }
}
