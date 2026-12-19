package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbfe {
    private final List zza;
    private final Map zzb;
    private final Object zzc;

    public zzbfe(boolean r2, String r3, String r4) {
        this.zza = new LinkedList();
        LinkedHashMap r5 = new LinkedHashMap();
        this.zzb = r5;
        this.zzc = new Object();
        r5.put("action", "make_wv");
        r5.put("ad_format", r4);
    }

    public static final zzbfb zzf() {
        return new zzbfb(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime(), null, null);
    }

    public final zzbfd zza() {
        boolean r0 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue();
        StringBuilder r1 = new StringBuilder();
        HashMap r2 = new HashMap();
        Object r3 = this.zzc;
        monitor-enter(r3);
        Iterator r4 = this.zza.iterator();     // Catch: Throwable -> L36
    L6:
        if (r4.hasNext() == false) goto L17;
        zzbfb r5 = (zzbfb) r4.next();     // Catch: Throwable -> L36
        long r8 = r5.zza();     // Catch: Throwable -> L36
        String r10 = r5.zzc();     // Catch: Throwable -> L36
        zzbfb r6 = r5.zzb();     // Catch: Throwable -> L36
        if (r6 == null) goto L6;
        if (r8 <= 0) goto L6;
        long r9 = r8 - r6.zza();     // Catch: Throwable -> L36
        r1.append(r10);     // Catch: Throwable -> L36
        r1.append('.');     // Catch: Throwable -> L36
        r1.append(r9);     // Catch: Throwable -> L36
        r1.append(',');     // Catch: Throwable -> L36
        if (r0 == false) goto L6;
        if (r2.containsKey(Long.valueOf(r6.zza())) == false) goto L15;
        StringBuilder r7 = (StringBuilder) r2.get(Long.valueOf(r6.zza()));     // Catch: Throwable -> L36
        r7.append('+');     // Catch: Throwable -> L36
        r7.append(r10);     // Catch: Throwable -> L36
        goto L6
    L15:
        r2.put(Long.valueOf(r6.zza()), new StringBuilder(r10));     // Catch: Throwable -> L36
        goto L6
    L17:
        this.zza.clear();     // Catch: Throwable -> L36
        String r11 = null;
        if (TextUtils.isEmpty(null) == true) goto L21;
        r1.append(null);     // Catch: Throwable -> L36
    L23:
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L36
        if (r0 == false) goto L33;
        Iterator r13 = r2.entrySet().iterator();     // Catch: Throwable -> L36
    L27:
        if (r13.hasNext() == false) goto L30;
        Map.Entry r14 = (Map.Entry) r13.next();     // Catch: Throwable -> L36
        r12.append((CharSequence) r14.getValue());     // Catch: Throwable -> L36
        r12.append('.');     // Catch: Throwable -> L36
        r12.append(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() + (((Long) r14.getKey()).longValue() - com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime()));     // Catch: Throwable -> L36
        r12.append(',');     // Catch: Throwable -> L36
        goto L27
    L30:
        if (r12.length() <= 0) goto L32;
        r12.setLength(r12.length() - 1);     // Catch: Throwable -> L36
    L32:
        r11 = r12.toString();     // Catch: Throwable -> L36
    L33:
        zzbfd r15 = new zzbfd(r1.toString(), r11);     // Catch: Throwable -> L36
        monitor-exit(r3);     // Catch: Throwable -> L36
        return r15;
    L21:
        if (r1.length() <= 0) goto L23;
        r1.setLength(r1.length() - 1);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public final Map zzb() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.zzu.zzo().zzg();     // Catch: Throwable -> L7
        Map r1 = this.zzb;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzc(@Nullable zzbfe r2) {
        Object r3 = this.zzc;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzd(String r5, String r6) {
        if (TextUtils.isEmpty(r6) == true) goto L18;
        zzbeu r0 = com.google.android.gms.ads.internal.zzu.zzo().zzg();
        if (r0 == null) goto L15;
        Object r1 = this.zzc;
        monitor-enter(r1);
        zzbfa r2 = r0.zza(r5);     // Catch: Throwable -> L12
        Map r3 = this.zzb;     // Catch: Throwable -> L12
        r3.put(r5, r2.zza((String) r3.get(r5), r6));     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        return;
    }

    public final boolean zze(zzbfb r3, long r4, String... r6) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        zzbfb r1 = new zzbfb(r4, r6[0], r3);     // Catch: Throwable -> L9
        this.zza.add(r1);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return true;
    L9:
        th = move-exception;
        throw th;
    }
}
