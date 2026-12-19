package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.widget.i0;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class d<DataT> implements n<Uri, DataT> {
    private final Context a;
    private final n<File, DataT> b;
    private final n<Uri, DataT> c;
    private final Class<DataT> d;

    private static abstract class a<DataT> implements o<Uri, DataT> {
        private final Context a;
        private final Class<DataT> b;

        a(Context r1, Class<DataT> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.model.o
        public final void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public final n<Uri, DataT> d(@NonNull r r6) {
            return new d(this.a, r6.d(File.class, this.b), r6.d(Uri.class, this.b), this.b);
        }
    }

    @RequiresApi
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context r2) {
            super(r2, ParcelFileDescriptor.class);
        }
    }

    @RequiresApi
    public static final class c extends a<InputStream> {
        public c(Context r2) {
            super(r2, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.stream.d$d, reason: collision with other inner class name */
    private static final class C0169d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        private static final String[] l = null;
        private final Context a;
        private final n<File, DataT> b;
        private final n<Uri, DataT> c;
        private final Uri d;
        private final int f;
        private final int g;
        private final com.bumptech.glide.load.f h;
        private final Class<DataT> i;
        private volatile boolean j;

        @Nullable
        private volatile com.bumptech.glide.load.data.d<DataT> k;

        static {
            l = new String[]{"_data"};
        }

        C0169d(Context r1, n<File, DataT> r2, n<Uri, DataT> r3, Uri r4, int r5, int r6, com.bumptech.glide.load.f r7, Class<DataT> r8) {
            this.a = r1.getApplicationContext();
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
        }

        @Nullable
        private n.a<DataT> d() throws FileNotFoundException {
            if (e.a() == false) goto L7;
            return this.b.a(g(this.d), this.f, this.g, this.h);
        L7:
            if (f() == false) goto L9;
            Uri r0 = f.a(this.d);
        L11:
            return this.c.a(r0, this.f, this.g, this.h);
        L9:
            r0 = this.d;
            goto L11
        }

        @Nullable
        private com.bumptech.glide.load.data.d<DataT> e() throws FileNotFoundException {
            n.a<DataT> r0 = d();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.c;
        }

        private boolean f() {
            if (i0.a(this.a, "android.permission.ACCESS_MEDIA_LOCATION") != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @NonNull
        private File g(Uri r9) throws FileNotFoundException {
            Cursor r0 = null;
            Cursor r1 = this.a.getContentResolver().query(r9, l, null, null, null);     // Catch: Throwable -> L16
            if (r1 == null) goto L15;
            if (r1.moveToFirst() == false) goto L15;
            String r2 = r1.getString(r1.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L16
            if (TextUtils.isEmpty(r2) == true) goto L13;
            File r10 = new File(r2);     // Catch: Throwable -> L16
            r1.close();
            return r10;
        L13:
            throw new FileNotFoundException("File path was empty in media store for: " + r9);     // Catch: Throwable -> L16
        L15:
            throw new FileNotFoundException("Failed to media store entry for: " + r9);     // Catch: Throwable -> L16
        L16:
            th = move-exception;
            if (0 == 0) goto L19;
            r0.close();
        L19:
            throw th;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<DataT> a() {
            return this.i;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> r0 = this.k;
            if (r0 == null) goto L6;
            r0.b();
            return;
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r3, @NonNull com.bumptech.glide.load.data.d.a<? super DataT> r4) {
            com.bumptech.glide.load.data.d<DataT> r0 = e();     // Catch: FileNotFoundException -> L11
            if (r0 != null) goto L6;
            r4.onLoadFailed(new IllegalArgumentException("Failed to build fetcher for: " + this.d));     // Catch: FileNotFoundException -> L11
            return;
        L6:
            this.k = r0;     // Catch: FileNotFoundException -> L11
            if (this.j == false) goto L9;
            cancel();     // Catch: FileNotFoundException -> L11
            return;
        L9:
            r0.c(r3, r4);     // Catch: FileNotFoundException -> L11
            return;
        L11:
            e = move-exception;
            r4.onLoadFailed(e);
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.j = true;
            com.bumptech.glide.load.data.d<DataT> r0 = this.k;
            if (r0 == null) goto L6;
            r0.cancel();
            return;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    d(Context r1, n<File, DataT> r2, n<Uri, DataT> r3, Class<DataT> r4) {
        this.a = r1.getApplicationContext();
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<DataT> c(@NonNull Uri r14, int r15, int r16, @NonNull com.bumptech.glide.load.f r17) {
        return new n.a(new com.bumptech.glide.signature.d(r14), new C0169d(this.a, this.b, this.c, r14, r15, r16, r17, this.d));
    }

    public boolean d(@NonNull Uri r3) {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
    L7:
        return false;
    L5:
        if (com.bumptech.glide.load.data.mediastore.b.b(r3) == false) goto L7;
        return true;
    }
}
