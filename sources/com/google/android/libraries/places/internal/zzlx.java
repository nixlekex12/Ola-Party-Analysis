package com.google.android.libraries.places.internal;

import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzlx extends zzlr {
    private static final AtomicReference zza = null;
    private static final AtomicLong zzb = null;
    private static final ConcurrentLinkedQueue zzc = null;
    private volatile zzky zzd;

    static {
        zza = new AtomicReference();
        zzb = new AtomicLong();
        zzc = new ConcurrentLinkedQueue();
    }

    private zzlx(String r6) {
        super(r6);
        String r7 = Build.FINGERPRINT;
        boolean r1 = true;
        if (r7 != null) goto L5;
    L8:
        boolean r8 = true;
    L9:
        String r2 = Build.HARDWARE;
        if ("goldfish".equals(r2) == false) goto L12;
    L15:
        boolean r3 = true;
    L16:
        String r4 = Build.TYPE;
        if ("eng".equals(r4) == false) goto L19;
    L22:
        if (r8 == true) goto L30;
        if (r3 == true) goto L30;
        if (r1 == false) goto L29;
        zzky r9 = new zzlz().zzb(false).zza(zza());
    L27:
        this.zzd = r9;
        return;
    L29:
        r9 = null;
    L30:
        r9 = new zzls().zza(zza());
        goto L27
    L19:
        if ("userdebug".equals(r4) == true) goto L22;
        r1 = false;
        goto L22
    L12:
        if ("ranchu".equals(r2) == true) goto L15;
        r3 = false;
        goto L16
    L5:
        if ("robolectric".equals(r7) == true) goto L8;
        r8 = false;
        goto L9
    }

    public static zzky zzb(String r4) {
        AtomicReference r0 = zza;
        if (r0.get() != null) goto L5;
        zzlx r1 = new zzlx(r4.replace('$', '.'));
        zzlv.zza.offer(r1);
        if (r0.get() == null) goto L16;
    L8:
        zzlx r5 = (zzlx) zzlv.zza.poll();
        if (r5 == null) goto L12;
        r5.zzd = ((zzlt) zza.get()).zza(r5.zza());
        goto L8
    L12:
        if (((zzlw) zzc.poll()) == null) goto L16;
        zzb.getAndDecrement();
        throw null;
    L16:
        return r1;
    L5:
        return ((zzlt) r0.get()).zza(r4);
    }
}
