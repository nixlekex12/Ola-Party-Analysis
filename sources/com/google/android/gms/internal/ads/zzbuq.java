package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbuq extends zzbiy {
    final /* synthetic */ zzbut zza;

    /* synthetic */ zzbuq(zzbut r1, zzbup r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbiz
    public final void zze(zzbip r3, String r4) {
        zzbut r0 = this.zza;
        if (zzbut.zzc(r0) != null) goto L5;
        return;
    L5:
        zzbut.zzc(r0).onCustomClick(zzbut.zze(r0, r3), r4);
    }
}
