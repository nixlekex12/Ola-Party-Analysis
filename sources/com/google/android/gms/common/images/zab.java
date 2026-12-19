package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;

/* JADX INFO: loaded from: classes2.dex */
final class zab implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final zag zab;

    public zab(ImageManager r1, zag r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver r0 = (ImageManager.ImageReceiver) ImageManager.zag(this.zaa).get(this.zab);
        if (r0 == null) goto L5;
        ImageManager.zag(this.zaa).remove(this.zab);
        r0.zac(this.zab);
    L5:
        zag r1 = this.zab;
        zad r2 = r1.zaa;
        Uri r3 = r2.zaa;
        if (r3 == null) goto L12;
        Long r4 = (Long) ImageManager.zaf(this.zaa).get(r3);
        if (r4 != null) goto L10;
    L15:
        this.zab.zaa(null, false, true, false);
        ImageManager.ImageReceiver r5 = (ImageManager.ImageReceiver) ImageManager.zah(this.zaa).get(r2.zaa);
        if (r5 != null) goto L18;
        r5 = new ImageManager.ImageReceiver(this.zaa, r2.zaa);
        ImageManager.zah(this.zaa).put(r2.zaa, r5);
    L18:
        r5.zab(this.zab);
        zag r6 = this.zab;
        if ((r6 instanceof zaf) == true) goto L21;
        ImageManager.zag(this.zaa).put(r6, r5);
    L21:
        Object r7 = ImageManager.zad();
        monitor-enter(r7);
    L28:
        th = move-exception;
        throw th;
    L24:
        if (ImageManager.zae().contains(r2.zaa) == true) goto L26;
        ImageManager.zae().add(r2.zaa);     // Catch: Throwable -> L28
        r5.zad();     // Catch: Throwable -> L28
    L26:
        monitor-exit(r7);     // Catch: Throwable -> L28
        return;
    L10:
        if ((SystemClock.elapsedRealtime() - r4.longValue()) >= 3600000) goto L14;
        r1 = this.zab;
        goto L12
    L14:
        ImageManager.zaf(this.zaa).remove(r2.zaa);
    L12:
        ImageManager r8 = this.zaa;
        r1.zab(ImageManager.zaa(r8), ImageManager.zac(r8), true);
    }
}
