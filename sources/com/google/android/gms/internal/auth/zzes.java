package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;

/* JADX INFO: loaded from: classes3.dex */
public class zzes<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdo<MessageType, BuilderType> {
    protected zzeu zza;
    protected boolean zzb;
    private final zzeu zzc;

    protected zzes(MessageType r3) {
        this.zzc = r3;
        this.zza = (zzeu) r3.zzi(4, null, null);
        this.zzb = false;
    }

    private static final void zzj(zzeu r2, zzeu r3) {
        zzge.zza().zzb(r2.getClass()).zzf(r2, r3);
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    public final /* bridge */ /* synthetic */ zzdo zza() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    protected final /* synthetic */ zzdo zzb(zzdp r1) {
        zze((zzeu) r1);
        return this;
    }

    public final zzes zzd() {
        zzes r0 = (zzes) this.zzc.zzi(5, null, null);
        r0.zze(zzf());
        return r0;
    }

    public final zzes zze(zzeu r2) {
        if (this.zzb == false) goto L5;
        zzi();
        this.zzb = false;
    L5:
        zzj(this.zza, r2);
        return this;
    }

    public MessageType zzf() {
        if (this.zzb == true) goto L5;
        zzeu r0 = this.zza;
        zzge.zza().zzb(r0.getClass()).zze(r0);
        this.zzb = true;
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public /* bridge */ /* synthetic */ zzfw zzg() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* synthetic */ zzfw zzh() {
        return this.zzc;
    }

    protected void zzi() {
        zzeu r0 = (zzeu) this.zza.zzi(4, null, null);
        zzj(r0, this.zza);
        this.zza = r0;
    }
}
