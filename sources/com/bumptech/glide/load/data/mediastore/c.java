package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.g;
import com.bumptech.glide.util.m;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.data.d<InputStream> {
    private final Uri a;
    private final e b;
    private InputStream c;

    static class a implements d {
        private static final String[] b = null;
        private final ContentResolver a;

        static {
            b = new String[]{"_data"};
        }

        a(ContentResolver r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.mediastore.d
        public Cursor a(Uri r7) {
            String r8 = r7.getLastPathSegment();
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{r8}, null);
        }
    }

    static class b implements d {
        private static final String[] b = null;
        private final ContentResolver a;

        static {
            b = new String[]{"_data"};
        }

        b(ContentResolver r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.mediastore.d
        public Cursor a(Uri r7) {
            String r8 = r7.getLastPathSegment();
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{r8}, null);
        }
    }

    @VisibleForTesting
    c(Uri r1, e r2) {
        this.a = r1;
        this.b = r2;
    }

    private static c d(Context r3, Uri r4, d r5) {
        com.bumptech.glide.load.engine.bitmap_recycle.b r0 = com.bumptech.glide.c.d(r3).f();
        return new c(r4, new e(com.bumptech.glide.c.d(r3).m().g(), r5, r0, r3.getContentResolver()));
    }

    public static c e(Context r2, Uri r3) {
        return d(r2, r3, new a(r2.getContentResolver()));
    }

    public static c f(Context r2, Uri r3) {
        return d(r2, r3, new b(r2.getContentResolver()));
    }

    private InputStream g() throws FileNotFoundException {
        InputStream r0 = this.b.d(this.a);
        if (r0 == null) goto L5;
        int r2 = this.b.a(this.a);
    L6:
        if (r2 != (-1)) goto L8;
        return r0;
    L8:
        return new g(r0, r2);
    L5:
        r2 = -1;
        goto L6
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream r0 = this.c;
        if (r0 == null) goto L9;
        r0.close();     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(@NonNull Priority r3, @NonNull com.bumptech.glide.load.data.d.a<? super InputStream> r4) {
        InputStream r5 = g();     // Catch: FileNotFoundException -> L4
        this.c = r5;     // Catch: FileNotFoundException -> L4
        r4.d(r5);     // Catch: FileNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        m.u("MediaStoreThumbFetcher", 3);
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
