package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefd extends zzefe {
    private static final SparseArray zzb = null;
    private final Context zzc;
    private final zzcyp zzd;
    private final TelephonyManager zze;
    private final zzeev zzf;
    private zzbdv.zzq zzg;

    static {
        SparseArray r0 = new SparseArray();
        zzb = r0;
        r0.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbdv.zzaf.zzd.zzc);
        int r1 = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzbdv.zzaf.zzd r2 = zzbdv.zzaf.zzd.zzb;
        r0.put(r1, r2);
        r0.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), r2);
        r0.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), r2);
        r0.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbdv.zzaf.zzd.zzd);
        int r3 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzbdv.zzaf.zzd r4 = zzbdv.zzaf.zzd.zze;
        r0.put(r3, r4);
        r0.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), r4);
        r0.put(NetworkInfo.DetailedState.FAILED.ordinal(), r4);
        r0.put(NetworkInfo.DetailedState.IDLE.ordinal(), r4);
        r0.put(NetworkInfo.DetailedState.SCANNING.ordinal(), r4);
        r0.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbdv.zzaf.zzd.zzf);
        r0.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), r2);
        r0.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), r2);
    }

    zzefd(Context r1, zzcyp r2, zzeev r3, zzeer r4, com.google.android.gms.ads.internal.util.zzg r5) {
        super(r4, r5);
        this.zzc = r1;
        this.zzd = r2;
        this.zzf = r3;
        this.zze = (TelephonyManager) r1.getSystemService("phone");
    }

    static /* bridge */ /* synthetic */ zzbdv.zzab zza(zzefd r4, Bundle r5) {
        zzbdv.zzab.zza r0 = zzbdv.zzab.zza();
        int r1 = r5.getInt("cnt", -2);
        int r6 = r5.getInt("gnt", 0);
        if (r1 != (-1)) goto L5;
        r4.zzg = zzbdv.zzq.zzb;
    L20:
        return r0.zzbn();
    L5:
        r4.zzg = zzbdv.zzq.zza;
        if (r1 != 0) goto L8;
        zzbdv.zzab.zzc r7 = zzbdv.zzab.zzc.zzb;
    L12:
        r0.zzd(r7);
        switch(r6) {
            case 1: goto L17;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L17;
            case 8: goto L16;
            case 9: goto L16;
            case 10: goto L16;
            case 11: goto L17;
            case 12: goto L16;
            case 13: goto L15;
            case 14: goto L16;
            case 15: goto L16;
            case 16: goto L17;
            case 17: goto L16;
            default: goto L14;
        };
    L14:
        zzbdv.zzab.zzb r8 = zzbdv.zzab.zzb.zza;
    L18:
        r0.zzc(r8);
        goto L20
    L15:
        r8 = zzbdv.zzab.zzb.zzd;
        goto L18
    L16:
        r8 = zzbdv.zzab.zzb.zzc;
        goto L18
    L17:
        r8 = zzbdv.zzab.zzb.zzb;
        goto L18
    L8:
        if (r1 == 1) goto L10;
        r7 = zzbdv.zzab.zzc.zza;
        goto L12
    L10:
        r7 = zzbdv.zzab.zzc.zzc;
        goto L12
    }

    static /* bridge */ /* synthetic */ zzbdv.zzaf.zzd zzb(zzefd r1, Bundle r2) {
        int r3 = zzfic.zza(zzfic.zza(r2, "device"), "network").getInt("active_network_state", -1);
        return (zzbdv.zzaf.zzd) zzb.get(r3, zzbdv.zzaf.zzd.zza);
    }

    static /* bridge */ /* synthetic */ zzeev zzc(zzefd r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ byte[] zze(zzefd r5, boolean r6, ArrayList r7, zzbdv.zzab r8, zzbdv.zzaf.zzd r9) {
        zzbdv.zzaf.zza.C0353zza r0 = zzbdv.zzaf.zza.zzn();
        r0.zzn(r7);
        boolean r2 = false;
        if (Settings.Global.getInt(r5.zzc.getContentResolver(), "airplane_mode_on", 0) == 0) goto L5;
        boolean r10 = true;
    L6:
        r0.zzD(zzg(r10));
        r0.zzE(com.google.android.gms.ads.internal.zzu.zzq().zzg(r5.zzc, r5.zze));
        r0.zzM(r5.zzf.zze());
        r0.zzL(r5.zzf.zzb());
        r0.zzG(r5.zzf.zza());
        r0.zzH(r9);
        r0.zzJ(r8);
        r0.zzK(r5.zzg);
        r0.zzN(zzg(r6));
        r0.zzP(r5.zzf.zzd());
        r0.zzO(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
        if (Settings.Global.getInt(r5.zzc.getContentResolver(), "wifi_on", 0) == 0) goto L9;
        r2 = true;
    L9:
        r0.zzQ(zzg(r2));
        return r0.zzbn().zzaV();
    L5:
        r10 = false;
        goto L6
    }

    private static final zzbdv.zzq zzg(boolean r0) {
        if (r0 == false) goto L5;
        return zzbdv.zzq.zzb;
    L5:
        return zzbdv.zzq.zza;
    }

    public final void zzd(boolean r3) {
        Bundle r0 = new Bundle();
        zzgft.zzr(this.zzd.zzb(r0), new zzefc(this, r3), zzcci.zzf);
    }
}
