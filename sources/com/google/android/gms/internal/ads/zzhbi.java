package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhbi;
import com.google.android.gms.internal.ads.zzhbo;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzhbi<MessageType extends zzhbo<MessageType, BuilderType>, BuilderType extends zzhbi<MessageType, BuilderType>> extends zzgzh<MessageType, BuilderType> {
    protected MessageType zza;
    private final MessageType zzb;

    protected zzhbi(MessageType r2) {
        this.zzb = r2;
        if (r2.zzce() == true) goto L7;
        this.zza = (MessageType) zza();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private MessageType zza() {
        return (MessageType) this.zzb.zzbj();
    }

    private static <MessageType> void zzb(MessageType r2, MessageType r3) {
        zzhdo.zza().zzb(r2.getClass()).zzg(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzbh();
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzgzh zzaC() {
        return zzbh();
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    protected /* bridge */ /* synthetic */ zzgzh zzaD(zzgzi r1) {
        zzbi((zzhbo) r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzgzh zzaK(zzham r1, zzhay r2) throws IOException {
        zzbk(r1, r2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzgzh zzaN(byte[] r1, int r2, int r3) throws zzhcd {
        zzbl(r1, r2, r3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzgzh zzaO(byte[] r1, int r2, int r3, zzhay r4) throws zzhcd {
        zzbm(r1, r2, r3, r4);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzhdd zzaP() {
        return zzbh();
    }

    @Override // com.google.android.gms.internal.ads.zzgzh, com.google.android.gms.internal.ads.zzhdd
    public /* bridge */ /* synthetic */ zzhdd zzaW(zzham r1, zzhay r2) throws IOException {
        zzbk(r1, r2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzhdd zzaZ(byte[] r1, int r2, int r3) throws zzhcd {
        zzbl(r1, r2, r3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public /* bridge */ /* synthetic */ zzhdd zzba(byte[] r1, int r2, int r3, zzhay r4) throws zzhcd {
        zzbm(r1, r2, r3, r4);
        return this;
    }

    public final BuilderType zzbg() {
        if (this.zzb.zzce() == true) goto L7;
        this.zza = (MessageType) zza();
        return this;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public BuilderType zzbh() {
        BuilderType r0 = (BuilderType) zzbp().zzbb();
        r0.zza = (MessageType) zzbo();
        return r0;
    }

    protected BuilderType zzbi(MessageType r1) {
        zzbj(r1);
        return this;
    }

    public BuilderType zzbj(MessageType r2) {
        if (zzbp().equals(r2) == false) goto L5;
        return this;
    L5:
        zzbu();
        zzb(this.zza, r2);
        return this;
    }

    public BuilderType zzbk(zzham r3, zzhay r4) throws IOException {
        zzbu();
        zzhdo.zza().zzb(this.zza.getClass()).zzh(this.zza, zzhan.zzq(r3), r4);     // Catch: RuntimeException -> L5
        return this;
    L5:
        e = move-exception;
        if ((e.getCause() instanceof IOException) == true) goto L9;
        throw e;
    L9:
        throw ((IOException) e.getCause());
    }

    public BuilderType zzbl(byte[] r2, int r3, int r4) throws zzhcd {
        zzbm(r2, r3, r4, zzhay.zza);
        return this;
    }

    public BuilderType zzbm(byte[] r9, int r10, int r11, zzhay r12) throws zzhcd {
        zzbu();
        zzhdo.zza().zzb(this.zza.getClass()).zzi(this.zza, r9, r10, r10 + r11, new zzgzn(r12));     // Catch: IOException -> L5 IndexOutOfBoundsException -> L8 zzhcd -> L10
        return this;
    L10:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw new RuntimeException("Reading from byte array should not throw IOException.", e);
    L9:
        throw zzhcd.zzj();
    }

    public final MessageType zzbn() {
        MessageType r0 = (MessageType) zzbo();
        if (r0.zzbw() == false) goto L6;
        return r0;
    L6:
        throw zzgzh.zzbb(r0);
    }

    public MessageType zzbo() {
        if (this.zza.zzce() == false) goto L5;
        this.zza.zzbV();
        return this.zza;
    L5:
        return this.zza;
    }

    public MessageType zzbp() {
        return this.zzb;
    }

    public /* bridge */ /* synthetic */ zzhdd zzbq() {
        zzbg();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhdd
    public /* bridge */ /* synthetic */ zzhde zzbr() {
        return zzbn();
    }

    @Override // com.google.android.gms.internal.ads.zzhdd
    public /* bridge */ /* synthetic */ zzhde zzbs() {
        return zzbo();
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public /* bridge */ /* synthetic */ zzhde zzbt() {
        return zzbp();
    }

    protected final void zzbu() {
        if (this.zza.zzce() == true) goto L6;
        zzbv();
        return;
    }

    protected void zzbv() {
        MessageType r0 = (MessageType) zza();
        zzb(r0, this.zza);
        this.zza = r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final boolean zzbw() {
        return zzhbo.zzcd(this.zza, false);
    }
}
