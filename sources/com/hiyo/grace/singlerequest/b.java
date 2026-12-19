package com.hiyo.grace.singlerequest;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements Source, f.c {
    private boolean a;
    private int b;

    @NotNull
    private final d c;

    @Nullable
    private IOException d;

    @Nullable
    private com.hiyo.grace.common.d f;

    public b(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "readInfo");
        this.c = r2;
        this.b = 0;
    }

    @Override // com.hiyo.grace.singlerequest.f.c
    public void a(@Nullable IOException r1) {
        this.d = r1;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.a == true) goto L10;
        com.hiyo.grace.common.d r0 = this.f;
        if (r0 == null) goto L8;
        if (r0 == null) goto L8;
        r0.b();
    L8:
        this.a = true;
        return;
    }

    @Override // com.hiyo.grace.singlerequest.f.c
    public void onFinish() {
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r4, long r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "sink");
        if (this.d == null) goto L5;
        close();
        IOException r6 = this.d;
        Intrinsics.e(r6);
        throw r6;
    L5:
        if (this.f != null) goto L7;
        this.f = this.c.getInputStream();
    L7:
        int r7 = (int) r5;
        byte[] r8 = new byte[r7];
        int r0 = -1;
        com.hiyo.grace.common.d r1 = this.f;     // Catch: Exception -> L18
        Intrinsics.e(r1);     // Catch: Exception -> L18
        int r9 = r1.e(r8, 0, r7);     // Catch: Exception -> L18
        if (r9 == (-1)) goto L15;
        r4.write(r8, 0, r9);     // Catch: Exception -> L12
        this.b += r9;     // Catch: Exception -> L12
    L12:
        r0 = r9;
    L15:
        return r9;
    L13:
        close();
        r9 = r0;
        goto L15
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return Timeout.NONE;
    }
}
