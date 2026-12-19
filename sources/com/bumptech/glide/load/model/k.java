package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n<Uri, File> {
    private final Context a;

    public static final class a implements o<Uri, File> {
        private final Context a;

        public a(Context r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, File> d(r r2) {
            return new k(this.a);
        }
    }

    private static class b implements com.bumptech.glide.load.data.d<File> {
        private static final String[] c = null;
        private final Context a;
        private final Uri b;

        static {
            c = new String[]{"_data"};
        }

        b(Context r1, Uri r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r7, @NonNull com.bumptech.glide.load.data.d.a<? super File> r8) {
            Cursor r9 = this.a.getContentResolver().query(this.b, c, null, null, null);
            String r0 = null;
            if (r9 == null) goto L12;
        L8:
            th = move-exception;
            r9.close();
            throw th;
        L5:
            if (r9.moveToFirst() == false) goto L7;
            r0 = r9.getString(r9.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L8
        L7:
            r9.close();
        L12:
            if (TextUtils.isEmpty(r0) == false) goto L14;
            r8.onLoadFailed(new FileNotFoundException("Failed to find file path for: " + this.b));
            return;
        L14:
            r8.d(new File(r0));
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

    public k(Context r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<File> a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<File> c(@NonNull Uri r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        return new n.a(new com.bumptech.glide.signature.d(r2), new b(this.a, r2));
    }

    public boolean d(@NonNull Uri r1) {
        return com.bumptech.glide.load.data.mediastore.b.b(r1);
    }
}
