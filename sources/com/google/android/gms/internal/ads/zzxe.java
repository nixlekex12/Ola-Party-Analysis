package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxe implements zzafa {
    private boolean zzA;
    private boolean zzB;

    @Nullable
    private zzsu zzC;
    private final zzwy zza;
    private final zzxa zzb;
    private final zzxl zzc;

    @Nullable
    private final zzst zzd;

    @Nullable
    private final zzso zze;

    @Nullable
    private zzxd zzf;

    @Nullable
    private zzan zzg;
    private int zzh;
    private long[] zzi;
    private long[] zzj;
    private int[] zzk;
    private int[] zzl;
    private long[] zzm;
    private zzaez[] zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;

    @Nullable
    private zzan zzy;

    @Nullable
    private zzan zzz;

    protected zzxe(zzzv r1, @Nullable zzst r2, @Nullable zzso r3) {
        this.zzd = r2;
        this.zze = r3;
        this.zza = new zzwy(r1);
        this.zzb = new zzxa();
        this.zzh = 1000;
        this.zzi = new long[1000];
        this.zzj = new long[1000];
        this.zzm = new long[1000];
        this.zzl = new int[1000];
        this.zzk = new int[1000];
        this.zzn = new zzaez[1000];
        this.zzc = new zzxl(new zzwz());
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzx = true;
        this.zzw = true;
        this.zzA = true;
    }

    private final int zzA(int r7, int r8, long r9, boolean r11) {
        int r1 = -1;
        int r2 = 0;
    L3:
        if (r2 >= r8) goto L16;
        long r4 = this.zzm[r7];
        if (r4 > r9) goto L16;
        if (r11 == true) goto L8;
    L9:
        r1 = r2;
        if (r4 == r9) goto L16;
    L12:
        r7 = r7 + 1;
        if (r7 != this.zzh) goto L15;
        r7 = 0;
    L15:
        r2 = r2 + 1;
        goto L3
    L8:
        if ((this.zzl[r7] & 1) == 0) goto L12;
    L16:
        return r1;
    }

    private final int zzB(int r2) {
        int r0 = this.zzq + r2;
        int r3 = this.zzh;
        if (r0 >= r3) goto L6;
        return r0;
    L6:
        return r0 - r3;
    }

    private final synchronized int zzC(zzlj r7, zzin r8, boolean r9, boolean r10, zzxa r11) {
        monitor-enter(this);
        r8.zzd = false;     // Catch: Throwable -> L46
        if (zzK() == true) goto L24;
        if (r10 == true) goto L21;
        if (this.zzv == true) goto L21;
        zzan r12 = this.zzz;     // Catch: Throwable -> L46
        if (r12 == null) goto L18;
        if (r9 == false) goto L14;
    L15:
        zzH(r12, r7);     // Catch: Throwable -> L46
        monitor-exit(this);
        return -5;
    L14:
        if (r12 != this.zzg) goto L15;
    L18:
        monitor-exit(this);
        return -3;
    L21:
        r8.zzc(4);     // Catch: Throwable -> L46
        r8.zze = Long.MIN_VALUE;     // Catch: Throwable -> L46
        monitor-exit(this);
        return -4;
    L24:
        zzan r0 = ((zzxc) this.zzc.zza(this.zzp + this.zzr)).zza;     // Catch: Throwable -> L46
        if (r9 == false) goto L27;
    L43:
        zzH(r0, r7);     // Catch: Throwable -> L46
        monitor-exit(this);
        return -5;
    L27:
        if (r0 != this.zzg) goto L43;
        int r13 = zzB(this.zzr);     // Catch: Throwable -> L46
        if (zzL(r13) == true) goto L34;
        r8.zzd = true;     // Catch: Throwable -> L46
        monitor-exit(this);
        return -3;
    L34:
        r8.zzc(this.zzl[r13]);     // Catch: Throwable -> L46
        if (this.zzr != (this.zzo - 1)) goto L40;
        if (r10 == false) goto L38;
    L39:
        r8.zza(536870912);     // Catch: Throwable -> L46
        goto L40
    L38:
        if (this.zzv == true) goto L39;
    L40:
        r8.zze = this.zzm[r13];     // Catch: Throwable -> L46
        r11.zza = this.zzk[r13];     // Catch: Throwable -> L46
        r11.zzb = this.zzj[r13];     // Catch: Throwable -> L46
        r11.zzc = this.zzn[r13];     // Catch: Throwable -> L46
        monitor-exit(this);
        return -4;
    L46:
        th = move-exception;
        throw th;
    }

    private final synchronized long zzD(long r8, boolean r10, boolean r11) {
        monitor-enter(this);
        int r12 = this.zzo;     // Catch: Throwable -> L20
        if (r12 == 0) goto L18;
        long[] r0 = this.zzm;     // Catch: Throwable -> L20
        int r2 = this.zzq;     // Catch: Throwable -> L20
        if (r8 < r0[r2]) goto L18;
        if (r11 == false) goto L12;
        int r13 = this.zzr;     // Catch: Throwable -> L20
        if (r13 == r12) goto L12;
        r12 = r13 + 1;     // Catch: Throwable -> L20
    L12:
        int r9 = zzA(r2, r12, r8, false);     // Catch: Throwable -> L20
        if (r9 == (-1)) goto L18;
        long r14 = zzF(r9);     // Catch: Throwable -> L20
        monitor-exit(this);
        return r14;
    L18:
        monitor-exit(this);
        return -1;
    L20:
        th = move-exception;
        throw th;
    }

    private final synchronized long zzE() {
        monitor-enter(this);
        int r0 = this.zzo;     // Catch: Throwable -> L11
        if (r0 == 0) goto L6;
        long r1 = zzF(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L6:
        monitor-exit(this);
        return -1;
    L11:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    private final long zzF(int r12) {
        long r0 = this.zzt;
        long r2 = Long.MIN_VALUE;
        if (r12 == 0) goto L14;
        int r6 = zzB(r12 - 1);
        int r7 = 0;
    L6:
        if (r7 >= r12) goto L14;
        r2 = Math.max(r2, this.zzm[r6]);
        if ((this.zzl[r6] & 1) != 0) goto L14;
        r6 = r6 - 1;
        if (r6 != (-1)) goto L13;
        r6 = this.zzh - 1;
    L13:
        r7 = r7 + 1;
    L14:
        this.zzt = Math.max(r0, r2);
        this.zzo -= r12;
        int r1 = this.zzp + r12;
        this.zzp = r1;
        int r3 = this.zzq + r12;
        this.zzq = r3;
        int r4 = this.zzh;
        if (r3 < r4) goto L17;
        this.zzq = r3 - r4;
    L17:
        int r5 = this.zzr - r12;
        this.zzr = r5;
        if (r5 >= 0) goto L20;
        this.zzr = 0;
    L20:
        this.zzc.zze(r1);
        if (this.zzo != 0) goto L28;
        int r13 = this.zzq;
        if (r13 != 0) goto L25;
        r13 = this.zzh;
    L25:
        int r14 = r13 - 1;
        return this.zzj[r14] + ((long) this.zzk[r14]);
    L28:
        return this.zzj[this.zzq];
    }

    private final synchronized void zzG(long r9, int r11, long r12, int r14, @Nullable zzaez r15) {
        monitor-enter(this);
        int r0 = this.zzo;     // Catch: Throwable -> L28
        if (r0 <= 0) goto L11;
        int r1 = zzB(r0 - 1);     // Catch: Throwable -> L28
        if ((this.zzj[r1] + ((long) this.zzk[r1])) > r12) goto L8;
        boolean r2 = true;
    L9:
        zzeq.zzd(r2);     // Catch: Throwable -> L28
        goto L11
    L8:
        r2 = false;
    L11:
        if ((536870912 & r11) == 0) goto L13;
        boolean r3 = true;
    L14:
        this.zzv = r3;     // Catch: Throwable -> L28
        this.zzu = Math.max(this.zzu, r9);     // Catch: Throwable -> L28
        int r4 = zzB(this.zzo);     // Catch: Throwable -> L28
        this.zzm[r4] = r9;     // Catch: Throwable -> L28
        this.zzj[r4] = r12;     // Catch: Throwable -> L28
        this.zzk[r4] = r14;     // Catch: Throwable -> L28
        this.zzl[r4] = r11;     // Catch: Throwable -> L28
        this.zzn[r4] = r15;     // Catch: Throwable -> L28
        this.zzi[r4] = 0;     // Catch: Throwable -> L28
        if (this.zzc.zzf() == false) goto L17;
    L18:
        zzan r10 = this.zzz;     // Catch: Throwable -> L28
        r10.getClass();
        this.zzc.zzc(this.zzp + this.zzo, new zzxc(r10, zzss.zza, null));     // Catch: Throwable -> L28
    L21:
        int r13 = this.zzo + 1;     // Catch: Throwable -> L28
        this.zzo = r13;     // Catch: Throwable -> L28
        int r16 = this.zzh;     // Catch: Throwable -> L28
        if (r13 != r16) goto L26;
        int r17 = r16 + 1000;     // Catch: Throwable -> L28
        long[] r18 = new long[r17];     // Catch: Throwable -> L28
        long[] r19 = new long[r17];     // Catch: Throwable -> L28
        long[] r110 = new long[r17];     // Catch: Throwable -> L28
        int[] r111 = new int[r17];     // Catch: Throwable -> L28
        int[] r112 = new int[r17];     // Catch: Throwable -> L28
        zzaez[] r5 = new zzaez[r17];     // Catch: Throwable -> L28
        int r6 = this.zzq;     // Catch: Throwable -> L28
        int r113 = r16 - r6;     // Catch: Throwable -> L28
        System.arraycopy(this.zzj, r6, r19, 0, r113);     // Catch: Throwable -> L28
        System.arraycopy(this.zzm, this.zzq, r110, 0, r113);     // Catch: Throwable -> L28
        System.arraycopy(this.zzl, this.zzq, r111, 0, r113);     // Catch: Throwable -> L28
        System.arraycopy(this.zzk, this.zzq, r112, 0, r113);     // Catch: Throwable -> L28
        System.arraycopy(this.zzn, this.zzq, r5, 0, r113);     // Catch: Throwable -> L28
        System.arraycopy(this.zzi, this.zzq, r18, 0, r113);     // Catch: Throwable -> L28
        int r7 = this.zzq;     // Catch: Throwable -> L28
        System.arraycopy(this.zzj, 0, r19, r113, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.zzm, 0, r110, r113, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.zzl, 0, r111, r113, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.zzk, 0, r112, r113, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.zzn, 0, r5, r113, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.zzi, 0, r18, r113, r7);     // Catch: Throwable -> L28
        this.zzj = r19;     // Catch: Throwable -> L28
        this.zzm = r110;     // Catch: Throwable -> L28
        this.zzl = r111;     // Catch: Throwable -> L28
        this.zzk = r112;     // Catch: Throwable -> L28
        this.zzn = r5;     // Catch: Throwable -> L28
        this.zzi = r18;     // Catch: Throwable -> L28
        this.zzq = 0;     // Catch: Throwable -> L28
        this.zzh = r17;     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L26:
        monitor-exit(this);
        return;
    L17:
        if (((zzxc) this.zzc.zzb()).zza.equals(this.zzz) == true) goto L21;
    L13:
        r3 = false;
    L28:
        th = move-exception;
        throw th;
    }

    private final void zzH(zzan r6, zzlj r7) {
        zzan r0 = this.zzg;
        zzsu r1 = null;
        if (r0 != null) goto L5;
        zzae r2 = null;
    L6:
        this.zzg = r6;
        zzae r3 = r6.zzq;
        r7.zza = r6.zzc(this.zzd.zza(r6));
        r7.zzb = this.zzC;
        if (r0 == null) goto L13;
        if (zzgd.zzG(r2, r3) == false) goto L13;
        return;
    L13:
        if (r6.zzq == null) goto L16;
        r1 = new zzsu(new zzsm(new zzsw(1), 6001));
    L16:
        this.zzC = r1;
        r7.zzb = r1;
        return;
    L5:
        r2 = r0.zzq;
        goto L6
    }

    private final void zzI() {
        if (this.zzC == null) goto L6;
        this.zzC = null;
        this.zzg = null;
        return;
    }

    private final synchronized void zzJ() {
        monitor-enter(this);
        this.zzr = 0;     // Catch: Throwable -> L7
        this.zza.zzg();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final boolean zzK() {
        if (this.zzr == this.zzo) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzL(int r3) {
        if (this.zzC != null) goto L5;
        return true;
    L5:
        if ((this.zzl[r3] & 1073741824) != 0) goto L10;
        return false;
    L10:
        return false;
    }

    private final synchronized boolean zzM(zzan r4) {
        monitor-enter(this);
        this.zzx = false;     // Catch: Throwable -> L17
        if (zzgd.zzG(r4, this.zzz) == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.zzc.zzf() == false) goto L11;
    L13:
        this.zzz = r4;     // Catch: Throwable -> L17
        boolean r5 = this.zzA;     // Catch: Throwable -> L17
        zzan r1 = this.zzz;     // Catch: Throwable -> L17
        this.zzA = r5 & zzcg.zzf(r1.zzn, r1.zzk);     // Catch: Throwable -> L17
        this.zzB = false;     // Catch: Throwable -> L17
        monitor-exit(this);
        return true;
    L11:
        if (((zzxc) this.zzc.zzb()).zza.equals(r4) == false) goto L13;
        r4 = ((zzxc) this.zzc.zzb()).zza;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public final int zza() {
        return this.zzp;
    }

    public final int zzb() {
        return this.zzp + this.zzr;
    }

    public final synchronized int zzc(long r9, boolean r11) {
        monitor-enter(this);
        int r0 = this.zzr;     // Catch: Throwable -> L24
        int r2 = zzB(r0);     // Catch: Throwable -> L24
        if (zzK() == true) goto L6;
    L22:
        monitor-exit(this);
        return 0;
    L6:
        if (r9 < this.zzm[r2]) goto L22;
        if (r9 <= this.zzu) goto L16;
        if (r11 == false) goto L16;
        int r10 = this.zzo - r0;
        monitor-exit(this);
        return r10;
    L16:
        int r12 = zzA(r2, this.zzo - r0, r9, true);     // Catch: Throwable -> L24
        monitor-exit(this);
        if (r12 != (-1)) goto L21;
        return 0;
    L21:
        return r12;
    L24:
        th = move-exception;
        throw th;
    }

    public final int zzd() {
        return this.zzp + this.zzo;
    }

    @CallSuper
    public final int zze(zzlj r9, zzin r10, int r11, boolean r12) {
        if ((r11 & 2) == 0) goto L5;
        boolean r5 = true;
    L6:
        int r13 = zzC(r9, r10, r5, r12, this.zzb);
        if (r13 == (-4)) goto L9;
        return r13;
    L9:
        if (r10.zzf() == true) goto L19;
        int r14 = r11 & 1;
        if ((r11 & 4) != 0) goto L15;
        if (r14 == 0) goto L14;
        this.zza.zzd(r10, this.zzb);
        goto L19
    L14:
        this.zza.zze(r10, this.zzb);
    L17:
        this.zzr++;
        return -4;
    L15:
        if (r14 == 0) goto L17;
    L19:
        return -4;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ int zzf(zzu r1, int r2, boolean r3) {
        return zzaey.zza(this, r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final int zzg(zzu r1, int r2, boolean r3, int r4) throws IOException {
        return this.zza.zza(r1, r2, r3);
    }

    public final synchronized long zzh() {
        monitor-enter(this);
        long r0 = this.zzu;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized zzan zzi() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzx == true) goto L6;
        zzan r0 = this.zzz;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return null;
    }

    public final void zzj(long r2, boolean r4, boolean r5) {
        this.zza.zzc(zzD(r2, false, r5));
    }

    public final void zzk() {
        this.zza.zzc(zzE());
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzl(zzan r3) {
        this.zzy = r3;
        boolean r0 = zzM(r3);
        zzxd r1 = this.zzf;
        if (r1 == null) goto L7;
        if (r0 == false) goto L8;
        r1.zzM(r3);
        return;
    L8:
        return;
    }

    @CallSuper
    public final void zzm() throws IOException {
        zzsu r0 = this.zzC;
        if (r0 != null) goto L6;
        return;
    L6:
        throw r0.zza();
    }

    @CallSuper
    public final void zzn() {
        zzk();
        zzI();
    }

    @CallSuper
    public final void zzo() {
        zzp(true);
        zzI();
    }

    @CallSuper
    public final void zzp(boolean r5) {
        this.zza.zzf();
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzw = true;
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = false;
        this.zzc.zzd();
        if (r5 == false) goto L6;
        this.zzy = null;
        this.zzz = null;
        this.zzx = true;
        this.zzA = true;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ void zzq(zzfu r1, int r2) {
        zzaey.zzb(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzr(zzfu r1, int r2, int r3) {
        this.zza.zzh(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzs(long r9, int r11, int r12, int r13, @Nullable zzaez r14) {
        if (this.zzw == false) goto L9;
        if ((r11 & 1) == 0) goto L21;
        this.zzw = false;
        goto L9
    L21:
        return;
    L9:
        if (this.zzA == true) goto L11;
    L19:
        int r3 = r11;
        long r4 = this.zza.zzb();
        zzG(r9, r3, (r4 - ((long) r12)) - ((long) r13), r12, r14);
        return;
    L11:
        if (r9 >= this.zzs) goto L13;
        return;
    L13:
        if ((r11 & 1) != 0) goto L19;
        if (this.zzB == true) goto L17;
        zzfk.zzf("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzz)));
        this.zzB = true;
    L17:
        r11 = r11 | 1;
        goto L19
    }

    public final void zzt(long r1) {
        this.zzs = r1;
    }

    public final void zzu(@Nullable zzxd r1) {
        this.zzf = r1;
    }

    public final synchronized void zzv(int r4) {
        monitor-enter(this);
        boolean r0 = false;
        if (r4 >= 0) goto L15;
    L10:
        zzeq.zzd(r0);     // Catch: Throwable -> L8
        this.zzr += r4;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    L15:
        if ((this.zzr + r4) > this.zzo) goto L10;
        r0 = true;
        goto L10
    }

    public final synchronized boolean zzw() {
        monitor-enter(this);
        boolean r0 = this.zzv;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @CallSuper
    public final synchronized boolean zzx(boolean r4) {
        monitor-enter(this);
        boolean r1 = true;
        if (zzK() == true) goto L20;
        if (r4 == false) goto L8;
    L17:
        monitor-exit(this);
        return r1;
    L8:
        if (this.zzv == true) goto L17;
        zzan r5 = this.zzz;     // Catch: Throwable -> L26
        if (r5 != null) goto L12;
        r1 = false;
        goto L17
    L12:
        if (r5 != this.zzg) goto L17;
        monitor-exit(this);
        return false;
    L20:
        if (((zzxc) this.zzc.zza(this.zzp + this.zzr)).zza == this.zzg) goto L23;
        monitor-exit(this);
        return true;
    L23:
        boolean r6 = zzL(zzB(this.zzr));     // Catch: Throwable -> L26
        monitor-exit(this);
        return r6;
    L26:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzy(int r4) {
        monitor-enter(this);
        zzJ();     // Catch: Throwable -> L13
        int r0 = this.zzp;     // Catch: Throwable -> L13
        if (r4 >= r0) goto L6;
    L12:
        boolean r5 = false;
    L10:
        monitor-exit(this);
        return r5;
    L6:
        if (r4 > (this.zzo + r0)) goto L12;
        this.zzs = Long.MIN_VALUE;     // Catch: Throwable -> L13
        this.zzr = r4 - r0;     // Catch: Throwable -> L13
        r5 = true;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzz(long r11, boolean r13) {
        monitor-enter(this);
        zzJ();     // Catch: Throwable -> L33
        int r0 = this.zzr;     // Catch: Throwable -> L33
        int r2 = zzB(r0);     // Catch: Throwable -> L33
        if (zzK() == true) goto L6;
    L31:
        monitor-exit(this);
        return false;
    L6:
        if (r11 < this.zzm[r2]) goto L31;
        if (r11 <= this.zzu) goto L12;
        if (r13 == false) goto L31;
        r13 = true;
    L12:
        if (this.zzA == false) goto L25;
        int r1 = this.zzo - r0;     // Catch: Throwable -> L33
        int r3 = 0;
    L14:
        if (r3 >= r1) goto L22;
        if (this.zzm[r2] >= r11) goto L21;
        r2 = r2 + 1;     // Catch: Throwable -> L33
        if (r2 != this.zzh) goto L20;
        r2 = 0;
    L20:
        r3 = r3 + 1;     // Catch: Throwable -> L33
        goto L14
    L21:
        r1 = r3;
    L26:
        if (r1 == (-1)) goto L31;
        this.zzs = r11;     // Catch: Throwable -> L33
        this.zzr += r1;     // Catch: Throwable -> L33
        monitor-exit(this);
        return true;
    L22:
        if (r13 == true) goto L26;
        r1 = -1;
        goto L26
    L25:
        r1 = zzA(r2, this.zzo - r0, r11, true);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    }
}
