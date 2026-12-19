package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzbx;
import com.google.android.gms.internal.play_billing.zzcb;

/* JADX INFO: loaded from: classes3.dex */
public class zzbx<MessageType extends zzcb<MessageType, BuilderType>, BuilderType extends zzbx<MessageType, BuilderType>> extends zzaj<MessageType, BuilderType> {
    protected zzcb zza;
    private final zzcb zzb;

    protected zzbx(MessageType r2) {
        this.zzb = r2;
        if (r2.zzt() == true) goto L7;
        this.zza = r2.zzi();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // com.google.android.gms.internal.play_billing.zzaj
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzaj
    public final /* bridge */ /* synthetic */ zzaj zza() {
        return zzb();
    }

    public final zzbx zzb() {
        zzbx r0 = (zzbx) this.zzb.zzu(5, null, null);
        r0.zza = zzd();
        return r0;
    }

    public final MessageType zzc() {
        MessageType r0 = (MessageType) zzd();
        if (r0.zzs() == false) goto L6;
        return r0;
    L6:
        throw new zzef(r0);
    }

    public MessageType zzd() {
        if (this.zza.zzt() == false) goto L5;
        this.zza.zzn();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzde
    public /* bridge */ /* synthetic */ zzdf zze() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.play_billing.zzdg
    public final /* bridge */ /* synthetic */ zzdf zzf() {
        throw null;
    }

    protected final void zzg() {
        if (this.zza.zzt() == true) goto L6;
        zzh();
        return;
    }

    protected void zzh() {
        zzcb r0 = this.zzb.zzi();
        zzcb r1 = this.zza;
        zzdn.zza().zzb(r0.getClass()).zzg(r0, r1);
        this.zza = r0;
    }
}
