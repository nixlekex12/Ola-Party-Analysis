package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {
    private final InterfaceC0166b<Data> a;

    public static class a implements o<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.b$a$a, reason: collision with other inner class name */
        class C0165a implements InterfaceC0166b<ByteBuffer> {
            final /* synthetic */ a a;

            C0165a(a r1) {
                this.a = r1;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0166b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0166b
            public /* bridge */ /* synthetic */ ByteBuffer b(byte[] r1) {
                return c(r1);
            }

            public ByteBuffer c(byte[] r1) {
                return ByteBuffer.wrap(r1);
            }
        }

        public a() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<byte[], ByteBuffer> d(@NonNull r r2) {
            return new b(new C0165a(this));
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.b$b, reason: collision with other inner class name */
    public interface InterfaceC0166b<Data> {
        Class<Data> a();

        Data b(byte[] r1);
    }

    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final byte[] a;
        private final InterfaceC0166b<Data> b;

        c(byte[] r1, InterfaceC0166b<Data> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r2, @NonNull com.bumptech.glide.load.data.d.a<? super Data> r3) {
            r3.d(this.b.b(this.a));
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

    public static class d implements o<byte[], InputStream> {

        class a implements InterfaceC0166b<InputStream> {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0166b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0166b
            public /* bridge */ /* synthetic */ InputStream b(byte[] r1) {
                return c(r1);
            }

            public InputStream c(byte[] r2) {
                return new ByteArrayInputStream(r2);
            }
        }

        public d() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<byte[], InputStream> d(@NonNull r r2) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC0166b<Data> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull byte[] r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull byte[] r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull byte[] r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        return new n.a(new com.bumptech.glide.signature.d(r2), new c(r2, this.a));
    }

    public boolean d(@NonNull byte[] r1) {
        return true;
    }
}
