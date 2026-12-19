package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class w extends s1 {

    @NotNull
    private final s1 c;

    @NotNull
    private final BufferedSource d;

    @Nullable
    private IOException f;

    @Metadata
    public static final class a extends ForwardingSource {
        final /* synthetic */ w a;

        a(w r1, BufferedSource r2) {
            this.a = r1;
            super(r2);
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            com.hiyo.grace.common.a.d(delegate());
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(@NotNull Buffer r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "sink");
            return super.read(r2, r3);
        L5:
            e = move-exception;
            w.j(this.a, e);
            throw e;
        }
    }

    public w(@NotNull s1 r2) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this.c = r2;
        BufferedSource r3 = r2.i();
        Intrinsics.e(r3);
        this.d = Okio.buffer(new a(this, r3));
    }

    public static final /* synthetic */ void j(w r0, IOException r1) {
        r0.f = r1;
    }

    @Override // com.hiyo.grace.s1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.hiyo.grace.common.a.d(this.c);
    }

    @Override // com.hiyo.grace.s1
    public long d() {
        return this.c.d();
    }

    @Override // com.hiyo.grace.s1
    @Nullable
    public k0 e() {
        return this.c.e();
    }

    @Override // com.hiyo.grace.s1
    @NotNull
    public BufferedSource i() {
        return this.d;
    }
}
