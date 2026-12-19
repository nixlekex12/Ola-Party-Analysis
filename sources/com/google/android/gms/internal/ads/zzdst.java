package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdst {
    private final zzfik zza;
    private final zzdsq zzb;

    zzdst(zzfik r1, zzdsq r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @VisibleForTesting
    final zzbrf zza() throws RemoteException {
        zzbrf r0 = this.zza.zzb();
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    public final zzbte zzb(String r3) throws RemoteException {
        zzbte r0 = zza().zzc(r3);
        this.zzb.zzd(r3, r0);
        return r0;
    }

    public final zzfim zzc(String r6, JSONObject r7) throws zzfhv {
    L28:
        th = move-exception;
        zzbeg r0 = zzbep.zzjr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L33;
        this.zzb.zzc(r6, null);
    L33:
        throw new zzfhv(th);
    L4:
        if ("com.google.ads.mediation.admob.AdMobAdapter".equals(r6) == false) goto L7;
        zzbri r8 = new zzbsg(new AdMobAdapter());     // Catch: Throwable -> L28
    L25:
        zzfim r1 = new zzfim(r8);     // Catch: Throwable -> L28
        this.zzb.zzc(r6, r1);
        return r1;
    L7:
        if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(r6) == false) goto L9;
        r8 = new zzbsg(new zzbtx());     // Catch: Throwable -> L28
        goto L25
    L9:
        zzbrf r2 = zza();     // Catch: Throwable -> L28
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(r6) == false) goto L13;
    L37:
        String r9 = r7.getString("class_name");     // Catch: JSONException -> L22 Throwable -> L28
        if (r2.zze(r9) == false) goto L18;
        r8 = r2.zzb("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");     // Catch: JSONException -> L22 Throwable -> L28
    L36:
    L18:
        if (r2.zzd(r9) == false) goto L20;
        r8 = r2.zzb(r9);     // Catch: JSONException -> L22 Throwable -> L28
        goto L36
    L20:
        r8 = r2.zzb("com.google.ads.mediation.customevent.CustomEventAdapter");     // Catch: JSONException -> L22 Throwable -> L28
    L22:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Invalid custom event.", e);     // Catch: Throwable -> L28
    L24:
        r8 = r2.zzb(r6);     // Catch: Throwable -> L28
        goto L25
    L13:
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(r6) == false) goto L24;
        goto L24
    }

    public final boolean zzd() {
        if (this.zza.zzb() == null) goto L6;
        return true;
    L6:
        return false;
    }
}
