package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zziw implements zzmn, zzmp {
    private final Object zza;
    private final int zzb;
    private final zzlj zzc;

    @Nullable
    private zzmq zzd;
    private int zze;
    private zzpj zzf;
    private zzer zzg;
    private int zzh;

    @Nullable
    private zzxf zzi;

    @Nullable
    private zzan[] zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private boolean zzo;
    private zzdc zzp;

    @Nullable
    @GuardedBy
    private zzmo zzq;

    public zziw(int r3) {
        this.zza = new Object();
        this.zzb = r3;
        this.zzc = new zzlj();
        this.zzm = Long.MIN_VALUE;
        this.zzp = zzdc.zza;
    }

    private final void zzZ(long r2, boolean r4) throws zzjh {
        this.zzn = false;
        this.zzl = r2;
        this.zzm = r2;
        zzz(r2, r4);
    }

    protected void zzA() {
    }

    protected final void zzB() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzmo r1 = this.zzq;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.zza(this);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected void zzC() {
    }

    protected void zzD() throws zzjh {
    }

    protected void zzE() {
    }

    protected void zzF(zzan[] r1, long r2, long r4, zzvo r6) throws zzjh {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzG() {
        if (this.zzh != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        zzA();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzH(zzan[] r8, zzxf r9, long r10, long r12, zzvo r14) throws zzjh {
        zzeq.zzf(!this.zzn);
        this.zzi = r9;
        if (this.zzm != Long.MIN_VALUE) goto L5;
        this.zzm = r10;
    L5:
        this.zzj = r8;
        this.zzk = r12;
        zzF(r8, r10, r12, r14);
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzI() {
        if (this.zzh != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        zzlj r1 = this.zzc;
        r1.zzb = null;
        r1.zza = null;
        zzC();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzJ(long r2) throws zzjh {
        zzZ(r2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzK() {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzmp
    public final void zzL(zzmo r2) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzq = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public /* synthetic */ void zzM(float r1, float r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzN(zzdc r2) {
        if (zzgd.zzG(this.zzp, r2) == true) goto L6;
        this.zzp = r2;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzO() throws zzjh {
        boolean r1 = true;
        if (this.zzh == 1) goto L6;
        r1 = false;
    L6:
        zzeq.zzf(r1);
        this.zzh = 2;
        zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzP() {
        if (this.zzh != 2) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        this.zzh = 1;
        zzE();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final boolean zzQ() {
        if (this.zzm != Long.MIN_VALUE) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final boolean zzR() {
        return this.zzn;
    }

    protected final boolean zzS() {
        if (zzQ() == true) goto L7;
        zzxf r0 = this.zzi;
        r0.getClass();
        return r0.zze();
    L7:
        return this.zzn;
    }

    protected final zzan[] zzT() {
        zzan[] r0 = this.zzj;
        r0.getClass();
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzmn, com.google.android.gms.internal.ads.zzmp
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final int zzcU() {
        return this.zzh;
    }

    protected final int zzcV(zzlj r7, zzin r8, int r9) {
        zzxf r0 = this.zzi;
        r0.getClass();
        int r10 = r0.zza(r7, r8, r9);
        if (r10 != (-4)) goto L13;
        if (r8.zzf() == false) goto L11;
        this.zzm = Long.MIN_VALUE;
        if (this.zzn == false) goto L9;
        return -4;
    L9:
        return -3;
    L11:
        long r1 = r8.zze + this.zzk;
        r8.zze = r1;
        this.zzm = Math.max(this.zzm, r1);
    L18:
        return r10;
    L13:
        if (r10 != (-5)) goto L18;
        zzan r2 = r7.zza;
        r2.getClass();
        long r3 = r2.zzr;
        if (r3 == Long.MAX_VALUE) goto L18;
        zzal r11 = r2.zzb();
        r11.zzab(r3 + this.zzk);
        r7.zza = r11.zzad();
        return -5;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final long zzcW() {
        return this.zzm;
    }

    protected final zzlj zzcX() {
        zzlj r0 = this.zzc;
        r0.zzb = null;
        r0.zza = null;
        return r0;
    }

    protected final int zzd(long r4) {
        zzxf r0 = this.zzi;
        r0.getClass();
        return r0.zzb(r4 - this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzmp
    public int zze() throws zzjh {
        return 0;
    }

    protected final long zzf() {
        return this.zzl;
    }

    protected final zzer zzh() {
        zzer r0 = this.zzg;
        r0.getClass();
        return r0;
    }

    protected final zzjh zzi(Throwable r10, @Nullable zzan r11, boolean r12, int r13) {
        if (r11 != null) goto L5;
    L13:
        int r6 = 4;
    L15:
        return zzjh.zzb(r10, zzU(), this.zze, r11, r6, r12, r13);
    L5:
        if (this.zzo == true) goto L13;
        this.zzo = true;
        int r0 = zzY(r11) & 7;
        this.zzo = false;
        r6 = r0;
        goto L15
    L12:
        this.zzo = false;
    L9:
        th = move-exception;
        this.zzo = false;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    @Nullable
    public zzlp zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final zzmp zzl() {
        return this;
    }

    protected final zzmq zzm() {
        zzmq r0 = this.zzd;
        r0.getClass();
        return r0;
    }

    protected final zzpj zzn() {
        zzpj r0 = this.zzf;
        r0.getClass();
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    @Nullable
    public final zzxf zzo() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzmp
    public final void zzp() {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzq = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzq() {
        boolean r1 = true;
        if (this.zzh == 1) goto L6;
        r1 = false;
    L6:
        zzeq.zzf(r1);
        zzlj r0 = this.zzc;
        r0.zzb = null;
        r0.zza = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzr(zzmq r11, zzan[] r12, zzxf r13, long r14, boolean r16, boolean r17, long r18, long r20, zzvo r22) throws zzjh {
        if (this.zzh != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        this.zzd = r11;
        this.zzh = 1;
        zzx(r16, r17);
        zzH(r12, r13, r18, r20, r22);
        zzZ(r18, r16);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public /* synthetic */ void zzs() {
    }

    @Override // com.google.android.gms.internal.ads.zzmi
    public void zzt(int r1, @Nullable Object r2) throws zzjh {
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzu(int r1, zzpj r2, zzer r3) {
        this.zze = r1;
        this.zzf = r2;
        this.zzg = r3;
        zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final void zzv() throws IOException {
        zzxf r0 = this.zzi;
        r0.getClass();
        r0.zzd();
    }

    protected void zzw() {
        throw null;
    }

    protected void zzx(boolean r1, boolean r2) throws zzjh {
    }

    protected void zzy() {
    }

    protected void zzz(long r1, boolean r3) throws zzjh {
        throw null;
    }
}
