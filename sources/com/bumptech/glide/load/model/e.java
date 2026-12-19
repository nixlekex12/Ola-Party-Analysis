package com.bumptech.glide.load.model;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {
    private final a<Data> a;

    public interface a<Data> {
        Class<Data> a();

        void b(Data r1) throws IOException;

        Data decode(String r1) throws IllegalArgumentException;
    }

    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final String a;
        private final a<Data> b;
        private Data c;

        b(String r1, a<Data> r2) {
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
            this.b.b(this.c);     // Catch: IOException -> L4
            return;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r2, @NonNull com.bumptech.glide.load.data.d.a<? super Data> r3) {
            Data r4 = this.b.decode(this.a);     // Catch: IllegalArgumentException -> L4
            this.c = r4;     // Catch: IllegalArgumentException -> L4
            r3.d(r4);     // Catch: IllegalArgumentException -> L4
            return;
        L4:
            e = move-exception;
            r3.onLoadFailed(e);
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

    public static final class c<Model> implements o<Model, InputStream> {
        private final a<InputStream> a;

        class a implements a<InputStream> {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.bumptech.glide.load.model.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.e.a
            public /* bridge */ /* synthetic */ void b(InputStream r1) throws IOException {
                c(r1);
            }

            public void c(InputStream r1) throws IOException {
                r1.close();
            }

            public InputStream d(String r5) {
                if (r5.startsWith("data:image") == false) goto L15;
                int r0 = r5.indexOf(44);
                if (r0 == (-1)) goto L13;
                if (r5.substring(0, r0).endsWith(";base64") == false) goto L11;
                return new ByteArrayInputStream(Base64.decode(r5.substring(r0 + 1), 0));
            L11:
                throw new IllegalArgumentException("Not a base64 image data URL.");
            L13:
                throw new IllegalArgumentException("Missing comma in data URL.");
            L15:
                throw new IllegalArgumentException("Not a valid image data URL.");
            }

            @Override // com.bumptech.glide.load.model.e.a
            public /* bridge */ /* synthetic */ InputStream decode(String r1) throws IllegalArgumentException {
                return d(r1);
            }
        }

        public c() {
            this.a = new a(this);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Model, InputStream> d(@NonNull r r2) {
            return new e(this.a);
        }
    }

    public e(a<Data> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public n.a<Data> a(@NonNull Model r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        return new n.a(new com.bumptech.glide.signature.d(r2), new b(r2.toString(), this.a));
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@NonNull Model r2) {
        return r2.toString().startsWith("data:image");
    }
}
