package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdm {
    private final zzbdu zza;
    private final zzbdv.zzt.zza zzb;
    private final boolean zzc;

    private zzbdm() {
        this.zzb = zzbdv.zzt.zzj();
        this.zzc = false;
        this.zza = new zzbdu();
    }

    public zzbdm(zzbdu r2) {
        this.zzb = zzbdv.zzt.zzj();
        this.zza = r2;
        zzbeg r3 = zzbep.zzeT;
        this.zzc = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue();
    }

    public static zzbdm zza() {
        return new zzbdm();
    }

    private final synchronized String zzd(zzbdo r5) {
        monitor-enter(this);
        String r6 = String.format("id=%s,timestamp=%s,event=%s,data=%s\n", new Object[]{this.zzb.zzah(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime()), Integer.valueOf(r5.zza()), Base64.encodeToString(this.zzb.zzbn().zzaV(), 3)});     // Catch: Throwable -> L7
        monitor-exit(this);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    private final synchronized void zze(zzbdo r5) {
        monitor-enter(this);
        File r0 = Environment.getExternalStorageDirectory();     // Catch: Throwable -> L32
        if (r0 != null) goto L38;
        monitor-exit(this);
        return;
    L38:
        FileOutputStream r1 = new FileOutputStream(new File(zzftv.zza(zzftu.zza(), r0, "clearcut_events.txt")), true);     // Catch: FileNotFoundException -> L29 Throwable -> L32
        r1.write(zzd(r5).getBytes());     // Catch: Throwable -> L16 IOException -> L18
    L42:
        r1.close();     // Catch: IOException -> L13 Throwable -> L32
        monitor-exit(this);
        return;
    L13:
        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");     // Catch: FileNotFoundException -> L29 Throwable -> L32
        return;
    L18:
        com.google.android.gms.ads.internal.util.zze.zza("Could not write Clearcut to file.");     // Catch: Throwable -> L16
        r1.close();     // Catch: IOException -> L22 Throwable -> L32
        return;
    L22:
        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");     // Catch: FileNotFoundException -> L29 Throwable -> L32
        return;
    L16:
        th = move-exception;
        r1.close();     // Catch: IOException -> L27 Throwable -> L32
    L28:
        throw th;     // Catch: FileNotFoundException -> L29 Throwable -> L32
    L27:
        com.google.android.gms.ads.internal.util.zze.zza("Could not close Clearcut output stream.");     // Catch: FileNotFoundException -> L29 Throwable -> L32
    L29:
        com.google.android.gms.ads.internal.util.zze.zza("Could not find file for Clearcut");     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzf(zzbdo r5) {
        monitor-enter(this);
        zzbdv.zzt.zza r0 = this.zzb;     // Catch: Throwable -> L6
        r0.zzq();     // Catch: Throwable -> L6
        r0.zzj(com.google.android.gms.ads.internal.util.zzt.zzd());     // Catch: Throwable -> L6
        byte[] r1 = this.zzb.zzbn().zzaV();     // Catch: Throwable -> L6
        zzbdt r2 = new zzbdt(this.zza, r1, null);     // Catch: Throwable -> L6
        r2.zza(r5.zza());     // Catch: Throwable -> L6
        r2.zzc();     // Catch: Throwable -> L6
        com.google.android.gms.ads.internal.util.zze.zza("Logging Event with event code : ".concat(String.valueOf(Integer.toString(r5.zza(), 10))));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(zzbdo r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzbeg r0 = zzbep.zzeU;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zze(r3);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L12:
        zzf(r3);     // Catch: Throwable -> L15
        monitor-exit(this);
    }

    public final synchronized void zzc(zzbdl r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == true) goto L17;
        monitor-exit(this);
        return;
    L17:
        r3.zza(this.zzb);     // Catch: NullPointerException -> L8 Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdMobClearcutLogger.modify");     // Catch: Throwable -> L14
    }
}
