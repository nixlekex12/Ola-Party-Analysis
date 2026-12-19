package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d implements n<File, ByteBuffer> {

    private static final class a implements com.bumptech.glide.load.data.d<ByteBuffer> {
        private final File a;

        a(File r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r3, @NonNull com.bumptech.glide.load.data.d.a<? super ByteBuffer> r4) {
            r4.d(com.bumptech.glide.util.a.a(this.a));     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            com.bumptech.glide.util.m.u("ByteBufferFileLoader", 3);
            r4.onLoadFailed(e);
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static class b implements o<File, ByteBuffer> {
        public b() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<File, ByteBuffer> d(@NonNull r r1) {
            return new d();
        }
    }

    public d() {
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<ByteBuffer> a(@NonNull File r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull File r1) {
        return d(r1);
    }

    public n.a<ByteBuffer> c(@NonNull File r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return new n.a(new com.bumptech.glide.signature.d(r1), new a(r1));
    }

    public boolean d(@NonNull File r1) {
        return true;
    }
}
