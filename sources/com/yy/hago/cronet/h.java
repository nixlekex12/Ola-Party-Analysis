package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes5.dex */
public class h extends o {
    private final File a;
    private final long b;
    private final k c;

    public h(File r1, long r2, @Nullable k r4) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
    }

    @Override // com.yy.hago.cronet.o
    public long b() throws IOException {
        long r0 = this.b;
        long r1 = this.a.length();
        if (r0 > 0) goto L5;
        return r1;
    L5:
        return r1 - this.b;
    }

    @Override // com.yy.hago.cronet.o
    @Nullable
    public k c() {
        return this.c;
    }

    @Override // com.yy.hago.cronet.o
    public void f(BufferedSink r9) throws IOException {
        FileInputStream r0 = null;
        Source r1 = null;
        FileInputStream r2 = new FileInputStream(this.a);     // Catch: Throwable -> L12
        long r3 = this.b;     // Catch: Throwable -> L10
        if (r3 <= 0) goto L7;
        r2.skip(r3);     // Catch: Throwable -> L10
    L7:
        r1 = Okio.source(r2);     // Catch: Throwable -> L10
        r9.writeAll(r1);     // Catch: Throwable -> L10
        t.b(r2);
        t.b(r1);
        return;
    L10:
        th = th;
        Source r4 = r1;
        r0 = r2;
    L14:
        t.b(r0);
        t.b(r4);
        throw th;
    L12:
        th = th;
        r4 = null;
        goto L14
    }

    public File g() {
        return this.a;
    }

    public long h() {
        return this.b;
    }
}
