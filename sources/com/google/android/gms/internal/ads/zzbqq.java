package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqq {
    private final zzbpt zza;
    private com.google.common.util.concurrent.m zzb;

    zzbqq(zzbpt r1) {
        this.zza = r1;
    }

    private final void zzd() {
        if (this.zzb != null) goto L6;
        final zzccn r0 = new zzccn();
        this.zzb = r0;
        this.zza.zzb(null).zzj(new zzbqn(r0), new zzbqo(r0));
        return;
    }

    public final zzbqt zza(String r3, zzbqa r4, zzbpz r5) {
        zzd();
        return new zzbqt(this.zzb, "google.afma.activeView.handleUpdate", r4, r5);
    }

    public final void zzb(final String r3, final zzblp r4) {
        zzd();
        this.zzb = zzgft.zzn(this.zzb, new zzbqp(r3, r4), zzcci.zzf);
    }

    public final void zzc(final String r3, final zzblp r4) {
        this.zzb = zzgft.zzm(this.zzb, new zzbqm(r3, r4), zzcci.zzf);
    }
}
