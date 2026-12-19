package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcft extends zzcfp {
    public zzcft(zzcee r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzt(String r4) {
        String r0 = com.google.android.gms.ads.internal.util.client.zzf.zzf(r4);
        zzcee r1 = (zzcee) this.zzc.get();
        if (r1 == null) goto L6;
        if (r0 == null) goto L6;
        r1.zzt(r0, this);
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("VideoStreamNoopCache is doing nothing.");
        zzg(r4, r0, "noop", "Noop cache is a noop.");
        return false;
    }
}
