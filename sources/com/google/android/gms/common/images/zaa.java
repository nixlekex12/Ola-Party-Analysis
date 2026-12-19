package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
final class zaa implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;

    @Nullable
    private final ParcelFileDescriptor zac;

    public zaa(ImageManager r1, @Nullable Uri r2, ParcelFileDescriptor r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkNotMainThread("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        ParcelFileDescriptor r0 = this.zac;
        boolean r2 = false;
        Bitmap r3 = null;
        if (r0 != null) goto L21;
        Bitmap r9 = null;
        boolean r10 = false;
    L14:
        CountDownLatch r1 = new CountDownLatch(1);
        ImageManager r7 = this.zaa;
        ImageManager.zab(r7).post(new zac(r7, this.zab, r9, r10, r1));
        r1.await();     // Catch: InterruptedException -> L17
        return;
    L17:
        Log.w("ImageManager", "Latch interrupted while posting ".concat(String.valueOf(this.zab)));
        return;
    L21:
        r3 = BitmapFactory.decodeFileDescriptor(r0.getFileDescriptor());     // Catch: OutOfMemoryError -> L6
    L23:
        this.zac.close();     // Catch: IOException -> L10
    L12:
        r10 = r2;
        r9 = r3;
    L10:
        e = move-exception;
        Log.e("ImageManager", "closed failed", e);
    L6:
        e = move-exception;
        Log.e("ImageManager", "OOM while loading bitmap for uri: ".concat(String.valueOf(this.zab)), e);
        r2 = true;
        goto L23
    }
}
