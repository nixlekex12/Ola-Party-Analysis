package com.hiyo.grace;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d0 {

    @Metadata
    public static final class a extends InputStream {
        final /* synthetic */ com.hiyo.grace.common.d a;

        a(com.hiyo.grace.common.d r1) {
            this.a = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.a.a();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.b();
        }

        @Override // java.io.InputStream
        public int read() {
            return this.a.c();
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "b");
            return this.a.d(r2);
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "b");
            return this.a.e(r2, r3, r4);
        }

        @NotNull
        public String toString() {
            return this.a + ".javaInputStream";
        }
    }

    @NotNull
    public static final InputStream a(@NotNull com.hiyo.grace.common.d r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }
}
