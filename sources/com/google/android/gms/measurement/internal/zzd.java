package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd extends zze {
    private final Map zza;
    private final Map zzb;
    private long zzc;

    public zzd(zzgi r1) {
        super(r1);
        this.zzb = new a();
        this.zza = new a();
    }

    static /* synthetic */ void zza(zzd r3, String r4, long r5) {
        r3.zzg();
        Preconditions.checkNotEmpty(r4);
        if (r3.zzb.isEmpty() == false) goto L5;
        r3.zzc = r5;
    L5:
        Integer r0 = (Integer) r3.zzb.get(r4);
        if (r0 == null) goto L10;
        r3.zzb.put(r4, Integer.valueOf(r0.intValue() + 1));
        return;
    L10:
        if (r3.zzb.size() < 100) goto L13;
        r3.zzs.zzaz().zzk().zza("Too many ads visible");
        return;
    L13:
        r3.zzb.put(r4, 1);
        r3.zza.put(r4, Long.valueOf(r5));
    }

    static /* synthetic */ void zzb(zzd r6, String r7, long r8) {
        r6.zzg();
        Preconditions.checkNotEmpty(r7);
        Integer r0 = (Integer) r6.zzb.get(r7);
        if (r0 == null) goto L20;
        zziu r1 = r6.zzs.zzs().zzj(false);
        int r2 = r0.intValue() - 1;
        if (r2 != 0) goto L18;
        r6.zzb.remove(r7);
        Long r3 = (Long) r6.zza.get(r7);
        if (r3 != null) goto L9;
        r6.zzs.zzaz().zzd().zza("First ad unit exposure time was never set");
    L11:
        if (r6.zzb.isEmpty() == false) goto L22;
        long r4 = r6.zzc;
        if (r4 != 0) goto L16;
        r6.zzs.zzaz().zzd().zza("First ad exposure time was never set");
        return;
    L16:
        r6.zzh(r8 - r4, r1);
        r6.zzc = 0;
        return;
    L22:
        return;
    L9:
        long r5 = r3.longValue();
        r6.zza.remove(r7);
        r6.zzi(r7, r8 - r5, r1);
        goto L11
    L18:
        r6.zzb.put(r7, Integer.valueOf(r2));
        return;
    L20:
        r6.zzs.zzaz().zzd().zzb("Call to endAdUnitExposure for unknown ad unit id", r7);
    }

    static /* bridge */ /* synthetic */ void zzc(zzd r0, long r1) {
        r0.zzj(r1);
    }

    @WorkerThread
    private final void zzh(long r4, zziu r6) {
        if (r6 != null) goto L6;
        this.zzs.zzaz().zzj().zza("Not logging ad exposure. No active activity");
        return;
    L6:
        if (r4 >= 1000) goto L9;
        this.zzs.zzaz().zzj().zzb("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(r4));
        return;
    L9:
        Bundle r0 = new Bundle();
        r0.putLong("_xt", r4);
        zzlp.zzK(r6, r0, true);
        this.zzs.zzq().zzH("am", "_xa", r0);
    }

    @WorkerThread
    private final void zzi(String r4, long r5, zziu r7) {
        if (r7 != null) goto L6;
        this.zzs.zzaz().zzj().zza("Not logging ad unit exposure. No active activity");
        return;
    L6:
        if (r5 >= 1000) goto L9;
        this.zzs.zzaz().zzj().zzb("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(r5));
        return;
    L9:
        Bundle r0 = new Bundle();
        r0.putString("_ai", r4);
        r0.putLong("_xt", r5);
        zzlp.zzK(r7, r0, true);
        this.zzs.zzq().zzH("am", "_xu", r0);
    }

    @WorkerThread
    private final void zzj(long r5) {
        Iterator r0 = this.zza.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        String r1 = (String) r0.next();
        this.zza.put(r1, Long.valueOf(r5));
        goto L4
    L7:
        if (this.zza.isEmpty() == true) goto L11;
        this.zzc = r5;
        return;
    }

    public final void zzd(String r3, long r4) {
        if (r3 != null) goto L4;
    L8:
        this.zzs.zzaz().zzd().zza("Ad unit id must be a non-empty string");
        return;
    L4:
        if (r3.length() == 0) goto L8;
        this.zzs.zzaA().zzp(new zza(this, r3, r4));
    }

    public final void zze(String r3, long r4) {
        if (r3 != null) goto L4;
    L8:
        this.zzs.zzaz().zzd().zza("Ad unit id must be a non-empty string");
        return;
    L4:
        if (r3.length() == 0) goto L8;
        this.zzs.zzaA().zzp(new zzb(this, r3, r4));
    }

    @WorkerThread
    public final void zzf(long r6) {
        zziu r0 = this.zzs.zzs().zzj(false);
        Iterator r1 = this.zza.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        String r2 = (String) r1.next();
        zzi(r2, r6 - ((Long) this.zza.get(r2)).longValue(), r0);
        goto L4
    L7:
        if (this.zza.isEmpty() == true) goto L9;
        zzh(r6 - this.zzc, r0);
    L9:
        zzj(r6);
    }
}
