package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqt implements zzgfa {
    private final zzbpz zza;
    private final zzbqa zzb;
    private final String zzc;
    private final com.google.common.util.concurrent.m zzd;

    zzbqt(com.google.common.util.concurrent.m r1, String r2, zzbqa r3, zzbpz r4) {
        this.zzd = r1;
        this.zzc = "google.afma.activeView.handleUpdate";
        this.zzb = r3;
        this.zza = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final com.google.common.util.concurrent.m zza(Object r1) throws Exception {
        return zzb(r1);
    }

    public final com.google.common.util.concurrent.m zzb(final Object r3) {
        zzgfa r0 = new zzbqr(this, r3);
        return zzgft.zzn(this.zzd, r0, zzcci.zzf);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(Object r5, zzbpu r6) throws Exception {
        zzccn r0 = new zzccn();
        com.google.android.gms.ads.internal.zzu.zzp();
        String r1 = UUID.randomUUID().toString();
        zzblo.zzo.zzc(r1, new zzbqs(this, r0));
        JSONObject r2 = new JSONObject();
        r2.put("id", r1);
        r2.put("args", (JSONObject) r5);
        r6.zzl(this.zzc, r2);
        return r0;
    }
}
