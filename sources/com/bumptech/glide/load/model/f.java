package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class f<Data> implements n<File, Data> {
    private final d<Data> a;

    public static class a<Data> implements o<File, Data> {
        private final d<Data> a;

        public a(d<Data> r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public final void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public final n<File, Data> d(@NonNull r r2) {
            return new f(this.a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            @Override // com.bumptech.glide.load.model.f.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.bumptech.glide.load.model.f.d
            public /* bridge */ /* synthetic */ void b(ParcelFileDescriptor r1) throws IOException {
                d(r1);
            }

            @Override // com.bumptech.glide.load.model.f.d
            public /* bridge */ /* synthetic */ ParcelFileDescriptor c(File r1) throws FileNotFoundException {
                return e(r1);
            }

            public void d(ParcelFileDescriptor r1) throws IOException {
                r1.close();
            }

            public ParcelFileDescriptor e(File r2) throws FileNotFoundException {
                return ParcelFileDescriptor.open(r2, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {
        private final File a;
        private final d<Data> b;
        private Data c;

        c(File r1, d<Data> r2) {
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
            Data r0 = this.c;
            if (r0 == null) goto L9;
            this.b.b(r0);     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r3, @NonNull com.bumptech.glide.load.data.d.a<? super Data> r4) {
            Data r5 = this.b.c(this.a);     // Catch: FileNotFoundException -> L4
            this.c = r5;     // Catch: FileNotFoundException -> L4
            r4.d(r5);     // Catch: FileNotFoundException -> L4
            return;
        L4:
            e = move-exception;
            com.bumptech.glide.util.m.u("FileLoader", 3);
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

    public interface d<Data> {
        Class<Data> a();

        void b(Data r1) throws IOException;

        Data c(File r1) throws FileNotFoundException;
    }

    public static class e extends a<InputStream> {

        class a implements d<InputStream> {
            a() {
            }

            @Override // com.bumptech.glide.load.model.f.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.f.d
            public /* bridge */ /* synthetic */ void b(InputStream r1) throws IOException {
                d(r1);
            }

            @Override // com.bumptech.glide.load.model.f.d
            public /* bridge */ /* synthetic */ InputStream c(File r1) throws FileNotFoundException {
                return e(r1);
            }

            public void d(InputStream r1) throws IOException {
                r1.close();
            }

            public InputStream e(File r2) throws FileNotFoundException {
                return new FileInputStream(r2);
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull File r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull File r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull File r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        return new n.a(new com.bumptech.glide.signature.d(r2), new c(r2, this.a));
    }

    public boolean d(@NonNull File r1) {
        return true;
    }
}
