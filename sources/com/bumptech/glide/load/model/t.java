package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class t implements com.bumptech.glide.load.a<InputStream> {
    private final com.bumptech.glide.load.engine.bitmap_recycle.b a;

    public t(com.bumptech.glide.load.engine.bitmap_recycle.b r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(@NonNull InputStream r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        return c(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public boolean c(@NonNull InputStream r4, @NonNull File r5, @NonNull com.bumptech.glide.load.f r6) {
        byte[] r7 = (byte[]) this.a.d(65536, byte[].class);
        boolean r0 = false;
        ?? r1 = 0;
        r1 = 0;
        FileOutputStream r2 = new FileOutputStream(r5);     // Catch: Throwable -> L14 IOException -> L27
    L37:
        int r8 = r4.read(r7);     // Catch: Throwable -> L11 IOException -> L13
        r1 = -1;
        if (r8 == (-1)) goto L7;
        r2.write(r7, 0, r8);     // Catch: Throwable -> L11 IOException -> L13
        goto L37
    L7:
        r2.close();     // Catch: Throwable -> L11 IOException -> L13
        r0 = true;
        r2.close();     // Catch: IOException -> L25
    L28:
    L33:
        goto L19
    L13:
        r1 = r2;
    L11:
        th = th;
        r1 = r2;
    L21:
        if (r1 != 0) goto L31;
    L23:
        this.a.put(r7);
        throw th;
    L31:
        r1.close();     // Catch: IOException -> L26
    L19:
        this.a.put(r7);
        return r0;
    L16:
        com.bumptech.glide.util.m.u("StreamEncoder", 3);     // Catch: Throwable -> L14
        if (r1 == 0) goto L33;
        r1.close();     // Catch: IOException -> L25
        r1 = r1;
    L14:
        th = th;
        goto L21
    }
}
