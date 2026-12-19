package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzafw;
import com.google.android.libraries.places.internal.zzafz;

/* JADX INFO: loaded from: classes3.dex */
public class zzafw<MessageType extends zzafz<MessageType, BuilderType>, BuilderType extends zzafw<MessageType, BuilderType>> extends zzaeq<MessageType, BuilderType> {
    protected zzafz zza;
    private final zzafz zzb;

    protected zzafw(MessageType r2) {
        this.zzb = r2;
        if (r2.zzL() == true) goto L7;
        this.zza = r2.zzy();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // com.google.android.libraries.places.internal.zzaeq
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzp();
    }

    @Override // com.google.android.libraries.places.internal.zzaeq
    public final /* bridge */ /* synthetic */ zzaeq zzo() {
        return zzp();
    }

    public final zzafw zzp() {
        zzafw r0 = (zzafw) this.zzb.zzb(5, null, null);
        r0.zza = zzr();
        return r0;
    }

    public final MessageType zzq() {
        MessageType r0 = (MessageType) zzr();
        byte r3 = ((Byte) r0.zzb(1, null, null)).byteValue();
        if (r3 == 1) goto L12;
        if (r3 == 0) goto L14;
        boolean r4 = zzahp.zza().zzb(r0.getClass()).zzh(r0);
        if (true == r4) goto L9;
        MessageType r1 = null;
    L10:
        r0.zzb(2, r1, null);
        if (r4 == false) goto L14;
    L9:
        r1 = r0;
    L14:
        throw new zzaii(r0);
    L12:
        return r0;
    }

    public MessageType zzr() {
        if (this.zza.zzL() == false) goto L5;
        this.zza.zzG();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzahg
    public /* bridge */ /* synthetic */ zzahh zzs() {
        return zzr();
    }

    @Override // com.google.android.libraries.places.internal.zzahi
    public final /* bridge */ /* synthetic */ zzahh zzt() {
        throw null;
    }

    protected final void zzu() {
        if (this.zza.zzL() == true) goto L6;
        zzv();
        return;
    }

    protected void zzv() {
        zzafz r0 = this.zzb.zzy();
        zzafz r1 = this.zza;
        zzahp.zza().zzb(r0.getClass()).zze(r0, r1);
        this.zza = r0;
    }
}
