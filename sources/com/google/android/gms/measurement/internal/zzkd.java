package com.google.android.gms.measurement.internal;

import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.measurement.zzne;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkd extends zzkw {
    public final zzfj zza;
    public final zzfj zzb;
    public final zzfj zzc;
    public final zzfj zzd;
    public final zzfj zze;
    private final Map zzg;
    private String zzh;
    private boolean zzi;
    private long zzj;

    zzkd(zzli r5) {
        super(r5);
        this.zzg = new HashMap();
        zzfn r0 = this.zzs.zzm();
        r0.getClass();
        this.zza = new zzfj(r0, "last_delete_stale", 0);
        zzfn r1 = this.zzs.zzm();
        r1.getClass();
        this.zzb = new zzfj(r1, "backoff", 0);
        zzfn r2 = this.zzs.zzm();
        r2.getClass();
        this.zzc = new zzfj(r2, "last_upload", 0);
        zzfn r3 = this.zzs.zzm();
        r3.getClass();
        this.zzd = new zzfj(r3, "last_upload_attempt", 0);
        zzfn r4 = this.zzs.zzm();
        r4.getClass();
        this.zze = new zzfj(r4, "midnight_offset", 0);
    }

    @WorkerThread
    @Deprecated
    final Pair zza(String r11) {
        zzg();
        long r0 = this.zzs.zzaw().elapsedRealtime();
        zzne.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzar) == false) goto L25;
        zzkc r2 = (zzkc) this.zzg.get(r11);
        if (r2 != null) goto L7;
    L11:
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long r1 = r0 + this.zzs.zzf().zzi(r11, zzel.zza);
        AdvertisingIdClient.Info r3 = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzav());     // Catch: Exception -> L21
        if (r3 == null) goto L15;
        String r4 = r3.getId();     // Catch: Exception -> L21
        if (r4 == null) goto L19;
        zzkc r7 = new zzkc(r4, r3.isLimitAdTrackingEnabled(), r1);     // Catch: Exception -> L21
    L23:
        this.zzg.put(r11, r7);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(r7.zza, Boolean.valueOf(r7.zzb));
    L19:
        r7 = new zzkc("", r3.isLimitAdTrackingEnabled(), r1);     // Catch: Exception -> L21
        goto L23
    L15:
        return new Pair("", Boolean.FALSE);
    L21:
        e = move-exception;
        this.zzs.zzaz().zzc().zzb("Unable to get advertising id", e);
        r7 = new zzkc("", false, r1);
        goto L23
    L7:
        if (r0 >= r2.zzc) goto L11;
        return new Pair(r2.zza, Boolean.valueOf(r2.zzb));
    L25:
        String r5 = this.zzh;
        if (r5 != null) goto L28;
    L32:
        this.zzj = r0 + this.zzs.zzf().zzi(r11, zzel.zza);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        AdvertisingIdClient.Info r12 = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzav());     // Catch: Exception -> L42
        if (r12 == null) goto L36;
        this.zzh = "";     // Catch: Exception -> L42
        String r6 = r12.getId();     // Catch: Exception -> L42
        if (r6 == null) goto L40;
        this.zzh = r6;     // Catch: Exception -> L42
    L40:
        this.zzi = r12.isLimitAdTrackingEnabled();     // Catch: Exception -> L42
    L44:
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.zzh, Boolean.valueOf(this.zzi));
    L36:
        return new Pair("", Boolean.FALSE);
    L42:
        e = move-exception;
        this.zzs.zzaz().zzc().zzb("Unable to get advertising id", e);
        this.zzh = "";
        goto L44
    L28:
        if (r0 >= this.zzj) goto L32;
        return new Pair(r5, Boolean.valueOf(this.zzi));
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }

    @WorkerThread
    final Pair zzd(String r2, zzah r3) {
        if (r3.zzi(zzag.zza) == false) goto L7;
        return zza(r2);
    L7:
        return new Pair("", Boolean.FALSE);
    }

    @WorkerThread
    @Deprecated
    final String zzf(String r6) {
        zzg();
        String r7 = (String) zza(r6).first;
        MessageDigest r0 = zzlp.zzF();
        if (r0 != null) goto L7;
        return null;
    L7:
        return String.format(Locale.US, "%032X", new Object[]{new BigInteger(1, r0.digest(r7.getBytes()))});
    }
}
