package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
final class zac implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;

    @Nullable
    private final Bitmap zac;
    private final CountDownLatch zad;

    public zac(ImageManager r1, @Nullable Uri r2, Bitmap r3, boolean r4, CountDownLatch r5) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
        this.zad = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("OnBitmapLoadedRunnable must be executed in the main thread");
        Bitmap r0 = this.zac;
        ImageManager.ImageReceiver r1 = (ImageManager.ImageReceiver) ImageManager.zah(this.zaa).remove(this.zab);
        if (r1 == null) goto L15;
        ArrayList r2 = ImageManager.ImageReceiver.zaa(r1);
        int r3 = r2.size();
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L15;
        zag r5 = (zag) r2.get(r4);
        Bitmap r6 = this.zac;
        if (r6 == null) goto L10;
        if (r0 == null) goto L10;
        r5.zac(ImageManager.zaa(this.zaa), r6, false);
    L12:
        if ((r5 instanceof zaf) == true) goto L14;
        ImageManager.zag(this.zaa).remove(r5);
    L14:
        r4 = r4 + 1;
    L10:
        ImageManager.zaf(this.zaa).put(this.zab, Long.valueOf(SystemClock.elapsedRealtime()));
        ImageManager r7 = this.zaa;
        r5.zab(ImageManager.zaa(r7), ImageManager.zac(r7), false);
    L15:
        this.zad.countDown();
        Object r8 = ImageManager.zad();
        monitor-enter(r8);
        ImageManager.zae().remove(this.zab);     // Catch: Throwable -> L20
        monitor-exit(r8);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
