package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxd implements zzdcg, zzdhu {
    private zzbxo zza;
    private final AtomicBoolean zzb;
    private final Context zzc;
    private final zzfmq zzd;
    private final VersionInfoParcel zze;
    private final Executor zzf;
    private boolean zzg;
    private boolean zzh;

    zzcxd(Context r2, zzfmq r3, VersionInfoParcel r4, Executor r5) {
        this.zzb = new AtomicBoolean();
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
    }

    final /* synthetic */ void zzc() {
        zzbdz.zze(this.zzc);
        this.zzh = true;
    }

    public final void zzd() {
        if (this.zzb.getAndSet(true) == true) goto L28;
        int r2 = 3;
        if (((Boolean) zzbgk.zzk.zze()).booleanValue() == false) goto L9;
    L7:
        r2 = 2;
    L20:
        int r3 = r2 - 1;
        if (r3 == 1) goto L25;
        if (r3 != 2) goto L28;
        zzbqh r0 = com.google.android.gms.ads.internal.zzu.zzf().zzb(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
    L26:
        zzbqb r4 = zzbqe.zza;
        this.zza = new zzbxq(this.zzc, r0.zza("google.afma.sdkConstants.getSdkConstants", r4, r4), this.zze);
        this.zzg = true;
        goto L28
    L25:
        r0 = com.google.android.gms.ads.internal.zzu.zzf().zza(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
        goto L26
    L9:
        if (((Boolean) zzbgk.zzl.zze()).booleanValue() == true) goto L20;
        if (((Boolean) zzbgk.zzj.zze()).booleanValue() == true) goto L40;
    L13:
        r2 = 1;
        goto L20
    L40:
        String r1 = new JSONObject(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc()).optString("local_flag_write");     // Catch: JSONException -> L39
        if (TextUtils.equals(r1, "client") == true) goto L7;
        if (TextUtils.equals(r1, "service") == false) goto L13;
    L28:
        if (this.zzg == false) goto L43;
        zzbxo r5 = this.zza;
        if (r5 == null) goto L42;
        com.google.common.util.concurrent.m r6 = r5.zza();
        if (this.zzh == false) goto L35;
    L37:
        zzccl.zza(r6, "persistFlagsClient");
        return;
    L35:
        if (((Boolean) zzbgc.zzi.zze()).booleanValue() == false) goto L37;
        r6.addListener(new zzcxc(this), this.zzf);
        goto L37
    L42:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzax r1) {
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zzf(@Nullable String r1) {
        zzd();
    }
}
