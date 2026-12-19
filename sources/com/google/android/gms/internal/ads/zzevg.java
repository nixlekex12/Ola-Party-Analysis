package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevg implements zzexv {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;

    public zzevg(String r1, boolean r2, boolean r3, boolean r4, boolean r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (this.zza.isEmpty() == true) goto L5;
        r4.putString("inspector_extras", this.zza);
    L5:
        r4.putInt("test_mode", this.zzb ? 1 : 0);
        r4.putInt("linked_device", this.zzc ? 1 : 0);
        if (this.zzb == false) goto L8;
    L9:
        zzbeg r0 = zzbep.zzjk;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        r4.putInt("risd", !this.zzd ? 1 : 0);
    L12:
        zzbeg r1 = zzbep.zzjo;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L17;
        r4.putBoolean("collect_response_logs", this.zze);
        return;
    L17:
        return;
    L8:
        if (this.zzc == true) goto L9;
    }
}
