package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzg {
    private long zzA;
    private long zzB;

    @Nullable
    private String zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private final zzgi zza;
    private final String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;

    @Nullable
    private String zze;

    @Nullable
    private String zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    @Nullable
    private String zzj;
    private long zzk;

    @Nullable
    private String zzl;
    private long zzm;
    private long zzn;
    private boolean zzo;
    private long zzp;
    private boolean zzq;

    @Nullable
    private String zzr;

    @Nullable
    private Boolean zzs;
    private long zzt;

    @Nullable
    private List zzu;

    @Nullable
    private String zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    @WorkerThread
    zzg(zzgi r1, String r2) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotEmpty(r2);
        this.zza = r1;
        this.zzb = r2;
        r1.zzaA().zzg();
    }

    @Nullable
    @WorkerThread
    public final String zzA() {
        this.zza.zzaA().zzg();
        return this.zze;
    }

    @Nullable
    @WorkerThread
    public final String zzB() {
        this.zza.zzaA().zzg();
        return this.zzv;
    }

    @Nullable
    @WorkerThread
    public final List zzC() {
        this.zza.zzaA().zzg();
        return this.zzu;
    }

    @WorkerThread
    public final void zzD() {
        this.zza.zzaA().zzg();
        this.zzD = false;
    }

    @WorkerThread
    public final void zzE() {
        this.zza.zzaA().zzg();
        long r0 = this.zzg + 1;
        if (r0 <= 2147483647L) goto L5;
        this.zza.zzaz().zzk().zzb("Bundle index overflow. appId", zzey.zzn(this.zzb));
        r0 = 0;
    L5:
        this.zzD = true;
        this.zzg = r0;
    }

    @WorkerThread
    public final void zzF(@Nullable String r4) {
        this.zza.zzaA().zzg();
        if (true != TextUtils.isEmpty(r4)) goto L5;
        r4 = null;
    L5:
        this.zzD |= true ^ zzlp.zzal(this.zzr, r4);
        this.zzr = r4;
    }

    @WorkerThread
    public final void zzG(boolean r3) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzq == r3) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzq = r3;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzH(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzp == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzp = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzI(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzc, r3);
        this.zzc = r3;
    }

    @WorkerThread
    public final void zzJ(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzl, r3);
        this.zzl = r3;
    }

    @WorkerThread
    public final void zzK(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzj, r3);
        this.zzj = r3;
    }

    @WorkerThread
    public final void zzL(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzk == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzk = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzM(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzE == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzE = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzN(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzz == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzz = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzO(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzA == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzA = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzP(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzy == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzy = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzQ(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzx == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzx = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzR(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzB == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzB = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzS(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzw == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzw = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzT(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzn == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzn = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzU(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzt == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzt = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzV(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzF == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzF = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzW(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzf, r3);
        this.zzf = r3;
    }

    @WorkerThread
    public final void zzX(@Nullable String r4) {
        this.zza.zzaA().zzg();
        if (true != TextUtils.isEmpty(r4)) goto L5;
        r4 = null;
    L5:
        this.zzD |= true ^ zzlp.zzal(this.zzd, r4);
        this.zzd = r4;
    }

    @WorkerThread
    public final void zzY(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzm == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzm = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzZ(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzC, r3);
        this.zzC = r3;
    }

    @WorkerThread
    public final long zza() {
        this.zza.zzaA().zzg();
        return this.zzp;
    }

    @WorkerThread
    public final void zzaa(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzi == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzi = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzab(long r7) {
        boolean r0 = true;
        if (r7 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2);
        this.zza.zzaA().zzg();
        boolean r3 = this.zzD;
        if (this.zzg != r7) goto L10;
        r0 = false;
    L10:
        this.zzD = r0 | r3;
        this.zzg = r7;
        return;
    L5:
        r2 = false;
        goto L6
    }

    @WorkerThread
    public final void zzac(long r5) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzh == r5) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzh = r5;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzad(boolean r3) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        if (this.zzo == r3) goto L5;
        boolean r1 = true;
    L6:
        this.zzD = r0 | r1;
        this.zzo = r3;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @WorkerThread
    public final void zzae(@Nullable Boolean r4) {
        this.zza.zzaA().zzg();
        boolean r0 = this.zzD;
        Boolean r1 = this.zzs;
        int r2 = zzlp.zza;
        if (r1 != null) goto L6;
        if (r4 != null) goto L6;
        boolean r3 = true;
    L9:
        this.zzD = r0 | (!r3);
        this.zzs = r4;
        return;
    L6:
        if (r1 != null) goto L8;
        r3 = false;
        goto L9
    L8:
        r3 = r1.equals(r4);
        goto L9
    }

    @WorkerThread
    public final void zzaf(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zze, r3);
        this.zze = r3;
    }

    @WorkerThread
    public final void zzag(@Nullable List r3) {
        this.zza.zzaA().zzg();
        List r0 = this.zzu;
        int r1 = zzlp.zza;
        if (r0 != null) goto L5;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r0 != null) goto L8;
    L10:
        this.zzD = true;
        if (r3 == null) goto L13;
        ArrayList r2 = new ArrayList(r3);
    L14:
        this.zzu = r2;
        return;
    L13:
        r2 = null;
        goto L14
    L8:
        if (r0.equals(r3) == false) goto L10;
    }

    @WorkerThread
    public final void zzah(@Nullable String r3) {
        this.zza.zzaA().zzg();
        this.zzD |= !zzlp.zzal(this.zzv, r3);
        this.zzv = r3;
    }

    @WorkerThread
    public final boolean zzai() {
        this.zza.zzaA().zzg();
        return this.zzq;
    }

    @WorkerThread
    public final boolean zzaj() {
        this.zza.zzaA().zzg();
        return this.zzo;
    }

    @WorkerThread
    public final boolean zzak() {
        this.zza.zzaA().zzg();
        return this.zzD;
    }

    @WorkerThread
    public final long zzb() {
        this.zza.zzaA().zzg();
        return this.zzk;
    }

    @WorkerThread
    public final long zzc() {
        this.zza.zzaA().zzg();
        return this.zzE;
    }

    @WorkerThread
    public final long zzd() {
        this.zza.zzaA().zzg();
        return this.zzz;
    }

    @WorkerThread
    public final long zze() {
        this.zza.zzaA().zzg();
        return this.zzA;
    }

    @WorkerThread
    public final long zzf() {
        this.zza.zzaA().zzg();
        return this.zzy;
    }

    @WorkerThread
    public final long zzg() {
        this.zza.zzaA().zzg();
        return this.zzx;
    }

    @WorkerThread
    public final long zzh() {
        this.zza.zzaA().zzg();
        return this.zzB;
    }

    @WorkerThread
    public final long zzi() {
        this.zza.zzaA().zzg();
        return this.zzw;
    }

    @WorkerThread
    public final long zzj() {
        this.zza.zzaA().zzg();
        return this.zzn;
    }

    @WorkerThread
    public final long zzk() {
        this.zza.zzaA().zzg();
        return this.zzt;
    }

    @WorkerThread
    public final long zzl() {
        this.zza.zzaA().zzg();
        return this.zzF;
    }

    @WorkerThread
    public final long zzm() {
        this.zza.zzaA().zzg();
        return this.zzm;
    }

    @WorkerThread
    public final long zzn() {
        this.zza.zzaA().zzg();
        return this.zzi;
    }

    @WorkerThread
    public final long zzo() {
        this.zza.zzaA().zzg();
        return this.zzg;
    }

    @WorkerThread
    public final long zzp() {
        this.zza.zzaA().zzg();
        return this.zzh;
    }

    @Nullable
    @WorkerThread
    public final Boolean zzq() {
        this.zza.zzaA().zzg();
        return this.zzs;
    }

    @Nullable
    @WorkerThread
    public final String zzr() {
        this.zza.zzaA().zzg();
        return this.zzr;
    }

    @Nullable
    @WorkerThread
    public final String zzs() {
        this.zza.zzaA().zzg();
        String r0 = this.zzC;
        zzZ(null);
        return r0;
    }

    @WorkerThread
    public final String zzt() {
        this.zza.zzaA().zzg();
        return this.zzb;
    }

    @Nullable
    @WorkerThread
    public final String zzu() {
        this.zza.zzaA().zzg();
        return this.zzc;
    }

    @Nullable
    @WorkerThread
    public final String zzv() {
        this.zza.zzaA().zzg();
        return this.zzl;
    }

    @Nullable
    @WorkerThread
    public final String zzw() {
        this.zza.zzaA().zzg();
        return this.zzj;
    }

    @Nullable
    @WorkerThread
    public final String zzx() {
        this.zza.zzaA().zzg();
        return this.zzf;
    }

    @Nullable
    @WorkerThread
    public final String zzy() {
        this.zza.zzaA().zzg();
        return this.zzd;
    }

    @Nullable
    @WorkerThread
    public final String zzz() {
        this.zza.zzaA().zzg();
        return this.zzC;
    }
}
