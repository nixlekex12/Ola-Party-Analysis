package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzenj implements zzehl {

    @Nullable
    private final zzbfk zza;
    private final zzgge zzb;
    private final zzflt zzc;
    private final zzens zzd;

    public zzenj(zzflt r1, zzgge r2, @Nullable zzbfk r3, zzens r4) {
        this.zzc = r1;
        this.zzb = r2;
        this.zza = r3;
        this.zzd = r4;
    }

    static /* bridge */ /* synthetic */ zzens zzd(zzenj r0) {
        return r0.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(zzfhf r10, zzfgt r11) {
        zzccn r6 = new zzccn();
        zzeno r7 = new zzeno();
        r7.zzd(new zzeni(this, r6, r10, r11, r7));
        zzfgy r12 = r11.zzt;
        final zzbff r13 = new zzbff(r7, r12.zzb, r12.zza);
        zzfln r14 = zzfln.zzt;
        zzfkx r0 = new zzenh(this, r13);
        zzflt r15 = this.zzc;
        return zzfld.zzd(r0, this.zzb, r14, r15).zzb(zzfln.zzu).zzd(r6).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r1, zzfgt r2) {
        if (this.zza == null) goto L10;
        zzfgy r3 = r2.zzt;
        if (r3 != null) goto L7;
        return false;
    L7:
        if (r3.zza == null) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    final /* synthetic */ void zzc(zzbff r2) throws Exception {
        this.zza.zze(r2);
    }
}
