package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeob extends zzbtg {
    private final String zza;
    private final zzbte zzb;
    private final zzccn zzc;
    private final JSONObject zzd;
    private final long zze;
    private boolean zzf;

    public zzeob(String r3, zzbte r4, zzccn r5, long r6) {
        JSONObject r0 = new JSONObject();
        this.zzd = r0;
        this.zzf = false;
        this.zzc = r5;
        this.zza = r3;
        this.zzb = r4;
        this.zze = r6;
        r0.put("adapter_version", r4.zzf().toString());     // Catch: Throwable -> L5
        r0.put(HianalyticsBaseData.SDK_VERSION, r4.zzg().toString());     // Catch: Throwable -> L5
        r0.put("name", r3);     // Catch: Throwable -> L5
        return;
    }

    public static synchronized void zzb(String r3, zzccn r4) {
        monitor-enter(zzeob.class);
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L13
        r1.put("name", r3);     // Catch: JSONException -> L11 Throwable -> L13
        r1.put("signal_error", "Adapter failed to instantiate");     // Catch: JSONException -> L11 Throwable -> L13
        zzbeg r5 = zzbep.zzbB;     // Catch: JSONException -> L11 Throwable -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L8;
        r1.put("signal_error_code", 1);     // Catch: JSONException -> L11 Throwable -> L13
    L8:
        r4.zzc(r1);     // Catch: JSONException -> L11 Throwable -> L13
        monitor-exit(zzeob.class);
        return;
    L12:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzh(String r6, int r7) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf == false) goto L22;
        monitor-exit(this);
        return;
    L22:
        this.zzd.put("signal_error", r6);     // Catch: JSONException -> L19 Throwable -> L16
        zzbeg r8 = zzbep.zzbC;     // Catch: JSONException -> L19 Throwable -> L16
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L10;
        this.zzd.put("latency", com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zze);     // Catch: JSONException -> L19 Throwable -> L16
    L10:
        zzbeg r9 = zzbep.zzbB;     // Catch: JSONException -> L19 Throwable -> L16
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == false) goto L13;
        this.zzd.put("signal_error_code", r7);     // Catch: JSONException -> L19 Throwable -> L16
    L13:
        this.zzc.zzc(this.zzd);     // Catch: Throwable -> L16
        this.zzf = true;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        zzh("Signal collection timeout.", 3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf == false) goto L17;
        monitor-exit(this);
        return;
    L17:
        zzbeg r0 = zzbep.zzbB;     // Catch: JSONException -> L16 Throwable -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        this.zzd.put("signal_error_code", 0);     // Catch: JSONException -> L16 Throwable -> L13
    L10:
        this.zzc.zzc(this.zzd);     // Catch: Throwable -> L13
        this.zzf = true;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final synchronized void zze(String r6) throws RemoteException {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        if (r6 != null) goto L25;
        zzf("Adapter returned null signals");     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L25:
        this.zzd.put("signals", r6);     // Catch: JSONException -> L23 Throwable -> L20
        zzbeg r7 = zzbep.zzbC;     // Catch: JSONException -> L23 Throwable -> L20
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L14;
        this.zzd.put("latency", com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zze);     // Catch: JSONException -> L23 Throwable -> L20
    L14:
        zzbeg r8 = zzbep.zzbB;     // Catch: JSONException -> L23 Throwable -> L20
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L17;
        this.zzd.put("signal_error_code", 0);     // Catch: JSONException -> L23 Throwable -> L20
    L17:
        this.zzc.zzc(this.zzd);     // Catch: Throwable -> L20
        this.zzf = true;     // Catch: Throwable -> L20
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final synchronized void zzf(String r2) throws RemoteException {
        monitor-enter(this);
        zzh(r2, 2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final synchronized void zzg(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        monitor-enter(this);
        zzh(r2.zzb, 2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
