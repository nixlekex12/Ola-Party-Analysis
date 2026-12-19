package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbju;
import com.google.android.gms.internal.ads.zzbjv;
import com.google.android.gms.internal.ads.zzbvd;
import com.google.android.gms.internal.ads.zzbzm;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zzay {
    private static final zzay zza = null;
    private final com.google.android.gms.ads.internal.util.client.zzf zzb;
    private final zzaw zzc;
    private final String zzd;
    private final VersionInfoParcel zze;
    private final Random zzf;

    static {
        zza = new zzay();
    }

    protected zzay() {
        com.google.android.gms.ads.internal.util.client.zzf r0 = new com.google.android.gms.ads.internal.util.client.zzf();
        zzaw r9 = new zzaw(new zzk(), new zzi(), new zzeq(), new zzbju(), new zzbzm(), new zzbvd(), new zzbjv());
        String r1 = com.google.android.gms.ads.internal.util.client.zzf.zze();
        VersionInfoParcel r2 = new VersionInfoParcel(0, 241806000, true);
        Random r3 = new Random();
        this.zzb = r0;
        this.zzc = r9;
        this.zzd = r1;
        this.zze = r2;
        this.zzf = r3;
    }

    public static zzaw zza() {
        return zza.zzc;
    }

    public static com.google.android.gms.ads.internal.util.client.zzf zzb() {
        return zza.zzb;
    }

    public static VersionInfoParcel zzc() {
        return zza.zze;
    }

    public static String zzd() {
        return zza.zzd;
    }

    public static Random zze() {
        return zza.zzf;
    }
}
