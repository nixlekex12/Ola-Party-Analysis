package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzby {

    @Nullable
    private CharSequence zza;

    @Nullable
    private CharSequence zzb;

    @Nullable
    private CharSequence zzc;

    @Nullable
    private CharSequence zzd;

    @Nullable
    private CharSequence zze;

    @Nullable
    private byte[] zzf;

    @Nullable
    private Integer zzg;

    @Nullable
    private Integer zzh;

    @Nullable
    private Integer zzi;

    @Nullable
    private Integer zzj;

    @Nullable
    private Boolean zzk;

    @Nullable
    private Integer zzl;

    @Nullable
    private Integer zzm;

    @Nullable
    private Integer zzn;

    @Nullable
    private Integer zzo;

    @Nullable
    private Integer zzp;

    @Nullable
    private Integer zzq;

    @Nullable
    private CharSequence zzr;

    @Nullable
    private CharSequence zzs;

    @Nullable
    private CharSequence zzt;

    @Nullable
    private CharSequence zzu;

    @Nullable
    private CharSequence zzv;

    @Nullable
    private Integer zzw;

    public zzby() {
    }

    /* synthetic */ zzby(zzca r1, zzbx r2) {
        this.zza = r1.zzc;
        this.zzb = r1.zzd;
        this.zzc = r1.zze;
        this.zzd = r1.zzf;
        this.zze = r1.zzg;
        this.zzf = r1.zzh;
        this.zzg = r1.zzi;
        this.zzh = r1.zzj;
        this.zzi = r1.zzk;
        this.zzj = r1.zzl;
        this.zzk = r1.zzm;
        this.zzl = r1.zzo;
        this.zzm = r1.zzp;
        this.zzn = r1.zzq;
        this.zzo = r1.zzr;
        this.zzp = r1.zzs;
        this.zzq = r1.zzt;
        this.zzr = r1.zzu;
        this.zzs = r1.zzv;
        this.zzt = r1.zzw;
        this.zzu = r1.zzx;
        this.zzv = r1.zzy;
        this.zzw = r1.zzz;
    }

    static /* bridge */ /* synthetic */ CharSequence zzA(zzby r0) {
        return r0.zzt;
    }

    static /* bridge */ /* synthetic */ CharSequence zzB(zzby r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ CharSequence zzC(zzby r0) {
        return r0.zzu;
    }

    static /* bridge */ /* synthetic */ CharSequence zzD(zzby r0) {
        return r0.zzv;
    }

    static /* bridge */ /* synthetic */ CharSequence zzE(zzby r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ CharSequence zzF(zzby r0) {
        return r0.zzr;
    }

    static /* bridge */ /* synthetic */ Integer zzG(zzby r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ Integer zzH(zzby r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ Integer zzI(zzby r0) {
        return r0.zzw;
    }

    static /* bridge */ /* synthetic */ Integer zzJ(zzby r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ Integer zzK(zzby r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ Integer zzL(zzby r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ Integer zzM(zzby r0) {
        return r0.zzq;
    }

    static /* bridge */ /* synthetic */ Integer zzN(zzby r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ Integer zzO(zzby r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ Integer zzP(zzby r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ Integer zzQ(zzby r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ byte[] zzR(zzby r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ Boolean zzv(zzby r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ CharSequence zzw(zzby r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ CharSequence zzx(zzby r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ CharSequence zzy(zzby r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ CharSequence zzz(zzby r0) {
        return r0.zzs;
    }

    public final zzby zza(byte[] r3, int r4) {
        if (this.zzf != null) goto L5;
    L8:
        this.zzf = (byte[]) r3.clone();
        this.zzg = Integer.valueOf(r4);
    L9:
        return this;
    L5:
        if (zzgd.zzG(Integer.valueOf(r4), 3) == true) goto L8;
        if (zzgd.zzG(this.zzg, 3) == true) goto L9;
        goto L8
    }

    public final zzby zzb(@Nullable zzca r3) {
        if (r3 == null) goto L73;
        CharSequence r0 = r3.zzc;
        if (r0 == null) goto L7;
        this.zza = r0;
    L7:
        CharSequence r1 = r3.zzd;
        if (r1 == null) goto L10;
        this.zzb = r1;
    L10:
        CharSequence r2 = r3.zze;
        if (r2 == null) goto L13;
        this.zzc = r2;
    L13:
        CharSequence r4 = r3.zzf;
        if (r4 == null) goto L16;
        this.zzd = r4;
    L16:
        CharSequence r5 = r3.zzg;
        if (r5 == null) goto L19;
        this.zze = r5;
    L19:
        byte[] r6 = r3.zzh;
        if (r6 == null) goto L22;
        Integer r7 = r3.zzi;
        this.zzf = (byte[]) r6.clone();
        this.zzg = r7;
    L22:
        Integer r8 = r3.zzj;
        if (r8 == null) goto L25;
        this.zzh = r8;
    L25:
        Integer r9 = r3.zzk;
        if (r9 == null) goto L28;
        this.zzi = r9;
    L28:
        Integer r10 = r3.zzl;
        if (r10 == null) goto L31;
        this.zzj = r10;
    L31:
        Boolean r11 = r3.zzm;
        if (r11 == null) goto L34;
        this.zzk = r11;
    L34:
        Integer r12 = r3.zzn;
        if (r12 == null) goto L37;
        this.zzl = r12;
    L37:
        Integer r13 = r3.zzo;
        if (r13 == null) goto L40;
        this.zzl = r13;
    L40:
        Integer r14 = r3.zzp;
        if (r14 == null) goto L43;
        this.zzm = r14;
    L43:
        Integer r15 = r3.zzq;
        if (r15 == null) goto L46;
        this.zzn = r15;
    L46:
        Integer r16 = r3.zzr;
        if (r16 == null) goto L49;
        this.zzo = r16;
    L49:
        Integer r17 = r3.zzs;
        if (r17 == null) goto L52;
        this.zzp = r17;
    L52:
        Integer r18 = r3.zzt;
        if (r18 == null) goto L55;
        this.zzq = r18;
    L55:
        CharSequence r19 = r3.zzu;
        if (r19 == null) goto L58;
        this.zzr = r19;
    L58:
        CharSequence r20 = r3.zzv;
        if (r20 == null) goto L61;
        this.zzs = r20;
    L61:
        CharSequence r21 = r3.zzw;
        if (r21 == null) goto L64;
        this.zzt = r21;
    L64:
        CharSequence r22 = r3.zzx;
        if (r22 == null) goto L67;
        this.zzu = r22;
    L67:
        CharSequence r23 = r3.zzy;
        if (r23 == null) goto L70;
        this.zzv = r23;
    L70:
        Integer r24 = r3.zzz;
        if (r24 == null) goto L73;
        this.zzw = r24;
    L73:
        return this;
    }

    public final zzby zzc(@Nullable CharSequence r1) {
        this.zzd = r1;
        return this;
    }

    public final zzby zzd(@Nullable CharSequence r1) {
        this.zzc = r1;
        return this;
    }

    public final zzby zze(@Nullable CharSequence r1) {
        this.zzb = r1;
        return this;
    }

    public final zzby zzf(@Nullable CharSequence r1) {
        this.zzs = r1;
        return this;
    }

    public final zzby zzg(@Nullable CharSequence r1) {
        this.zzt = r1;
        return this;
    }

    public final zzby zzh(@Nullable CharSequence r1) {
        this.zze = r1;
        return this;
    }

    public final zzby zzi(@Nullable CharSequence r1) {
        this.zzu = r1;
        return this;
    }

    public final zzby zzj(@IntRange @Nullable Integer r1) {
        this.zzn = r1;
        return this;
    }

    public final zzby zzk(@IntRange @Nullable Integer r1) {
        this.zzm = r1;
        return this;
    }

    public final zzby zzl(@Nullable Integer r1) {
        this.zzl = r1;
        return this;
    }

    public final zzby zzm(@IntRange @Nullable Integer r1) {
        this.zzq = r1;
        return this;
    }

    public final zzby zzn(@IntRange @Nullable Integer r1) {
        this.zzp = r1;
        return this;
    }

    public final zzby zzo(@Nullable Integer r1) {
        this.zzo = r1;
        return this;
    }

    public final zzby zzp(@Nullable CharSequence r1) {
        this.zzv = r1;
        return this;
    }

    public final zzby zzq(@Nullable CharSequence r1) {
        this.zza = r1;
        return this;
    }

    public final zzby zzr(@Nullable Integer r1) {
        this.zzi = r1;
        return this;
    }

    public final zzby zzs(@Nullable Integer r1) {
        this.zzh = r1;
        return this;
    }

    public final zzby zzt(@Nullable CharSequence r1) {
        this.zzr = r1;
        return this;
    }

    public final zzca zzu() {
        return new zzca(this, null);
    }
}
