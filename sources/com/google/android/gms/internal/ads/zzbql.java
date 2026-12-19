package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbql implements zzbpx {
    private final zzbpz zza;
    private final zzbqa zzb;
    private final zzbpt zzc;
    private final String zzd;

    zzbql(zzbpt r1, String r2, zzbqa r3, zzbpz r4) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzb = r3;
        this.zza = r4;
    }

    static /* bridge */ /* synthetic */ zzbpz zzc(zzbql r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbql r3, zzbpn r4, zzbpu r5, Object r6, zzccn r7) {
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Exception -> L4
        String r0 = UUID.randomUUID().toString();     // Catch: Exception -> L4
        zzblo.zzo.zzc(r0, new zzbqk(r3, r4, r7));     // Catch: Exception -> L4
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L4
        r1.put("id", r0);     // Catch: Exception -> L4
        r1.put("args", r3.zzb.zzb(r6));     // Catch: Exception -> L4
        r5.zzl(r3.zzd, r1);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r7.zzd(e);     // Catch: Throwable -> L8
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to invokeJavascript", e);     // Catch: Throwable -> L8
        r4.zzb();
        return;
    L8:
        th = move-exception;
        r4.zzb();
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final com.google.common.util.concurrent.m zza(@Nullable Object r1) throws Exception {
        return zzb(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzbpx
    public final com.google.common.util.concurrent.m zzb(Object r4) {
        zzccn r0 = new zzccn();
        zzbpn r1 = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        r1.zzj(new zzbqi(this, r1, r4, r0), new zzbqj(this, r0, r1));
        return r0;
    }
}
