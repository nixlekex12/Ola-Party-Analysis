package com.hiyo.grace;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class e extends Reader {

    @NotNull
    private final BufferedSource a;

    @NotNull
    private final com.hiyo.grace.bridge.a b;
    private boolean c;

    @Nullable
    private Reader d;

    public e(@NotNull BufferedSource r2, @NotNull com.hiyo.grace.bridge.a r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "charset");
        this.a = r2;
        this.b = r3;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c = true;
        Reader r0 = this.d;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.close();
        return;
    L5:
        this.a.close();
    }

    @Override // java.io.Reader
    public int read(@NotNull char[] r4, int r5, int r6) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "cbuf");
        if (this.c == true) goto L10;
        Reader r0 = this.d;
        if (r0 != null) goto L7;
        com.hiyo.grace.bridge.a r1 = com.hiyo.grace.common.a.a(this.a, this.b);
        Intrinsics.e(r1);
        Charset r2 = r1.b();
        InputStreamReader r3 = new InputStreamReader(this.a.inputStream(), r2);
        this.d = r3;
        r0 = r3;
    L7:
        Intrinsics.e(r0);
        return r0.read(r4, r5, r6);
    L10:
        throw new IOException("Stream closed");
    }
}
