package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.util.m;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class e {
    private static final a f = null;
    private final a a;
    private final d b;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b c;
    private final ContentResolver d;
    private final List<ImageHeaderParser> e;

    static {
        f = new a();
    }

    e(List<ImageHeaderParser> r1, a r2, d r3, com.bumptech.glide.load.engine.bitmap_recycle.b r4, ContentResolver r5) {
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r1;
    }

    e(List<ImageHeaderParser> r7, d r8, com.bumptech.glide.load.engine.bitmap_recycle.b r9, ContentResolver r10) {
        this(r7, f, r8, r9, r10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.database.Cursor] */
    @Nullable
    private String b(@NonNull Uri r5) {
        Cursor r6 = this.b.a(r5);     // Catch: Throwable -> L13 SecurityException -> L15
        if (r6 != null) goto L26;
    L10:
        if (r6 == null) goto L12;
        r6.close();
    L12:
        return null;
    L26:
        if (r6.moveToFirst() == false) goto L10;
        String r0 = r6.getString(0);     // Catch: SecurityException -> L24 Throwable -> L20
        r6.close();
        return r0;
    L16:
        m.u("ThumbStreamOpener", 3);     // Catch: Throwable -> L20
        if (r6 == null) goto L19;
        r6.close();
    L19:
        return null;
    L20:
        Throwable th = th;
    L21:
        if (r5 == 0) goto L23;
        r5.close();
    L23:
        throw th;
    L15:
        r6 = null;
    L13:
        th = move-exception;
        th = th;
        r5 = 0;
        goto L21
    }

    private boolean c(File r5) {
        if (this.a.a(r5) == true) goto L5;
    L7:
        return false;
    L5:
        if (0 >= this.a.c(r5)) goto L7;
        return true;
    }

    int a(Uri r3) {
        InputStream r0 = null;
        r0 = this.d.openInputStream(r3);     // Catch: Throwable -> L7 Throwable -> L9
        int r4 = com.bumptech.glide.load.b.b(this.e, r0, this.c);     // Catch: Throwable -> L7 Throwable -> L9
        if (r0 != null) goto L25;
    L6:
        return r4;
    L25:
        r0.close();     // Catch: IOException -> L17
        goto L6
    L9:
        m.u("ThumbStreamOpener", 3);     // Catch: Throwable -> L7
        if (r0 == null) goto L29;
        r0.close();     // Catch: IOException -> L19
        return -1;
    L30:
        return -1;
    L29:
        return -1;
    L7:
        th = move-exception;
        if (r0 != null) goto L20;
    L16:
        throw th;
    L20:
        r0.close();     // Catch: IOException -> L18
        goto L16
    }

    public InputStream d(Uri r6) throws FileNotFoundException {
        String r0 = b(r6);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return null;
    L5:
        File r1 = this.a.b(r0);
        if (c(r1) == true) goto L8;
        return null;
    L8:
        Uri r2 = Uri.fromFile(r1);
        return this.d.openInputStream(r2);
    L11:
        e = move-exception;
        throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + r6 + " -> " + r2).initCause(e));
    }
}
