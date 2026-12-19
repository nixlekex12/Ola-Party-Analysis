package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjy;
import com.google.android.gms.internal.measurement.zzkc;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzjy<MessageType extends zzkc<MessageType, BuilderType>, BuilderType extends zzjy<MessageType, BuilderType>> extends zzik<MessageType, BuilderType> {
    protected zzkc zza;
    protected boolean zzb;
    private final zzkc zzc;

    protected zzjy(MessageType r3) {
        this.zzc = r3;
        this.zza = (zzkc) r3.zzl(4, null, null);
        this.zzb = false;
    }

    private static final void zza(zzkc r2, zzkc r3) {
        zzlr.zza().zzb(r2.getClass()).zzg(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzaB();
    }

    public final zzjy zzaB() {
        zzjy r0 = (zzjy) this.zzc.zzl(5, null, null);
        r0.zzaC(zzaF());
        return r0;
    }

    public final zzjy zzaC(zzkc r2) {
        if (this.zzb == false) goto L5;
        zzaI();
        this.zzb = false;
    L5:
        zza(this.zza, r2);
        return this;
    }

    public final zzjy zzaD(byte[] r8, int r9, int r10, zzjo r11) throws zzkm {
        if (this.zzb == false) goto L14;
        zzaI();
        this.zzb = false;
    L14:
        zzlr.zza().zzb(this.zza.getClass()).zzh(this.zza, r8, 0, r10, new zzio(r11));     // Catch: IOException -> L7 IndexOutOfBoundsException -> L10 zzkm -> L12
        return this;
    L12:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        throw new RuntimeException("Reading from byte array should not throw IOException.", e);
    L11:
        throw zzkm.zzf();
    }

    public final MessageType zzaE() {
        MessageType r0 = (MessageType) zzaF();
        byte r3 = ((Byte) r0.zzl(1, null, null)).byteValue();
        if (r3 == 1) goto L12;
        if (r3 == 0) goto L14;
        boolean r4 = zzlr.zza().zzb(r0.getClass()).zzk(r0);
        if (true == r4) goto L9;
        MessageType r1 = null;
    L10:
        r0.zzl(2, r1, null);
        if (r4 == false) goto L14;
    L9:
        r1 = r0;
    L14:
        throw new zzmk(r0);
    L12:
        return r0;
    }

    public MessageType zzaF() {
        if (this.zzb == true) goto L5;
        zzkc r0 = this.zza;
        zzlr.zza().zzb(r0.getClass()).zzf(r0);
        this.zzb = true;
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public /* bridge */ /* synthetic */ zzlj zzaG() {
        return zzaF();
    }

    protected void zzaI() {
        zzkc r0 = (zzkc) this.zza.zzl(4, null, null);
        zza(r0, this.zza);
        this.zza = r0;
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final /* bridge */ /* synthetic */ zzik zzau() {
        return zzaB();
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    protected final /* synthetic */ zzik zzav(zzil r1) {
        zzaC((zzkc) r1);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final /* bridge */ /* synthetic */ zzik zzaw(byte[] r2, int r3, int r4) throws zzkm {
        zzaD(r2, 0, r4, zzjo.zza());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final /* bridge */ /* synthetic */ zzik zzax(byte[] r1, int r2, int r3, zzjo r4) throws zzkm {
        zzaD(r1, 0, r3, r4);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final /* synthetic */ zzlj zzbR() {
        return this.zzc;
    }
}
