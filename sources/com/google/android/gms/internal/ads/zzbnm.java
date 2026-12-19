package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbnm implements zzaqx {
    private volatile zzbmz zza;
    private final Context zzb;

    public zzbnm(Context r1) {
        this.zzb = r1;
    }

    static /* bridge */ /* synthetic */ zzbmz zzb(zzbnm r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzc(zzbnm r1) {
        if (r1.zza != null) goto L5;
        return;
    L5:
        r1.zza.disconnect();
        Binder.flushPendingCommands();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaqx
    @Nullable
    public final zzara zza(zzare r14) throws zzarn {
        Parcelable.Creator<zzbna> r2 = zzbna.CREATOR;
        Map r3 = r14.zzl();
        int r4 = r3.size();
        String[] r5 = new String[r4];
        String[] r6 = new String[r4];
        Iterator r7 = r3.entrySet().iterator();
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r10 = (Map.Entry) r7.next();
        r5[r9] = (String) r10.getKey();
        r6[r9] = (String) r10.getValue();
        r9 = r9 + 1;
        goto L4
    L6:
        zzbna r11 = new zzbna(r14.zzk(), r5, r6);
        long r12 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        zzccn r13 = new zzccn();     // Catch: Throwable -> L24 Throwable -> L27
        this.zza = new zzbmz(this.zzb, com.google.android.gms.ads.internal.zzu.zzt().zzb(), new zzbnk(this, r13), new zzbnl(this, r13));     // Catch: Throwable -> L24 Throwable -> L27
        this.zza.checkAvailabilityAndConnect();     // Catch: Throwable -> L24 Throwable -> L27
        zzbni r15 = new zzbni(this, r11);     // Catch: Throwable -> L24 Throwable -> L27
        zzgge r16 = zzcci.zza;     // Catch: Throwable -> L24 Throwable -> L27
        com.google.common.util.concurrent.m r17 = zzgft.zzo(zzgft.zzn(r13, r15, r16), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzey)).intValue(), TimeUnit.MILLISECONDS, zzcci.zzd);     // Catch: Throwable -> L24 Throwable -> L27
        r17.addListener(new zzbnj(this), r16);     // Catch: Throwable -> L24 Throwable -> L27
        ParcelFileDescriptor r18 = (ParcelFileDescriptor) r17.get();     // Catch: Throwable -> L24 Throwable -> L27
        com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r12) + "ms");
        zzbnc r0 = (zzbnc) new zzbxs(r18).zza(zzbnc.CREATOR);
        if (r0 != null) goto L12;
        return null;
    L12:
        if (r0.zza == true) goto L23;
        if (r0.zze.length != r0.zzf.length) goto L33;
        HashMap r19 = new HashMap();
    L17:
        String[] r110 = r0.zze;
        if (r8 >= r110.length) goto L21;
        r19.put(r110[r8], r0.zzf[r8]);
        r8 = r8 + 1;
        goto L17
    L21:
        return new zzara(r0.zzc, r0.zzd, r19, r0.zzg, r0.zzh);
    L33:
        return null;
    L23:
        throw new zzarn(r0.zzb);
    L27:
        com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r12) + "ms");
        return null;
    L24:
        th = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r12) + "ms");
        throw th;
    }
}
