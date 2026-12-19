package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvx extends zzfwq {
    private int zza;
    private String zzb;
    private byte zzc;

    zzfvx() {
    }

    @Override // com.google.android.gms.internal.ads.zzfwq
    public final zzfwq zza(String r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwq
    public final zzfwq zzb(int r1) {
        this.zza = r1;
        this.zzc = 1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwq
    public final zzfwr zzc() {
        if (this.zzc != 1) goto L7;
        return new zzfvz(this.zza, this.zzb, null);
    L7:
        throw new IllegalStateException("Missing required properties: statusCode");
    }
}
