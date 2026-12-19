package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzlt {
    private final zzcz zza;
    private final zzdb zzb;
    private final zzmx zzc;
    private final zzfb zzd;
    private long zze;
    private int zzf;
    private boolean zzg;

    @Nullable
    private zzlq zzh;

    @Nullable
    private zzlq zzi;

    @Nullable
    private zzlq zzj;
    private int zzk;

    @Nullable
    private Object zzl;
    private long zzm;
    private final zzkz zzn;

    public zzlt(zzmx r1, zzfb r2, zzkz r3) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzn = r3;
        this.zza = new zzcz();
        this.zzb = new zzdb();
    }

    private final boolean zzA(zzdc r6, zzvo r7) {
        if (zzC(r7) == true) goto L5;
        return false;
    L5:
        int r0 = r6.zzn(r7.zza, this.zza).zzd;
        int r8 = r6.zza(r7.zza);
        if (r6.zze(r0, this.zzb, 0).zzq != r8) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean zzB(zzdc r9) {
        zzlq r0 = this.zzh;
        if (r0 != null) goto L5;
        return true;
    L5:
        int r3 = r9.zza(r0.zzb);
    L6:
        r3 = r9.zzi(r3, this.zza, this.zzb, this.zzf, this.zzg);
    L7:
        r0.getClass();
        if (r0.zzg() == null) goto L12;
        if (r0.zzf.zzg == true) goto L12;
        r0 = r0.zzg();
    L12:
        zzlq r2 = r0.zzg();
        if (r3 == (-1)) goto L20;
        if (r2 == null) goto L20;
        if (r9.zza(r2.zzb) != r3) goto L20;
        r0 = r2;
    L20:
        boolean r4 = zzn(r0);
        r0.zzf = zzh(r9, r0.zzf);
        if (r4 == true) goto L23;
        return true;
    L23:
        return false;
    }

    private static final boolean zzC(zzvo r1) {
        if (r1.zzb() == false) goto L5;
        return false;
    L5:
        if (r1.zze != (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    private final long zzs(zzdc r2, Object r3, int r4) {
        r2.zzn(r3, this.zza);
        this.zza.zzi(r4);
        this.zza.zzk(r4);
        return 0;
    }

    @Nullable
    private final zzlr zzt(zzdc r18, zzlq r19, long r20) {
        zzlr r11 = r19.zzf;
        long r6 = (r19.zze() + r11.zze) - r20;
        if (r11.zzg == false) goto L26;
        int r1 = r18.zza(r11.zza.zza);
        int r3 = this.zzf;
        boolean r2 = this.zzg;
        long r13 = 0;
        int r0 = r18.zzi(r1, this.zza, this.zzb, r3, r2);
        if (r0 != (-1)) goto L7;
    L6:
        return null;
    L7:
        int r4 = r18.zzd(r0, this.zza, true).zzd;
        Object r5 = this.zza.zzc;
        r5.getClass();
        long r7 = r11.zza.zzd;
        if (r18.zze(r4, this.zzb, 0).zzp != r0) goto L19;
        Pair r8 = r18.zzm(this.zzb, this.zza, r4, -9223372036854775807L, Math.max(0, r6));
        if (r8 == null) goto L6;
        r5 = r8.first;
        long r9 = ((Long) r8.second).longValue();
        zzlq r10 = r19.zzg();
        if (r10 != null) goto L15;
    L17:
        r7 = this.zze;
        this.zze = 1 + r7;
    L18:
        long r15 = r9;
        r13 = -9223372036854775807L;
    L20:
        zzvo r12 = zzx(r18, r5, r15, r7, this.zzb, this.zza);
        if (r13 == (-9223372036854775807L)) goto L52;
        if (r11.zzc == (-9223372036854775807L)) goto L52;
        r18.zzn(r11.zza.zza, this.zza).zzb();
        this.zza.zzg();
    L52:
        return zzu(r18, r12, r13, r15);
    L15:
        if (r10.zzb.equals(r5) == false) goto L17;
        r7 = r10.zzf.zza.zzd;
        goto L18
    L19:
        r15 = 0;
        goto L20
    L26:
        zzvo r14 = r11.zza;
        r18.zzn(r14.zza, this.zza);
        if (r14.zzb() == false) goto L41;
        int r16 = r14.zzb;
        if (this.zza.zza(r16) == (-1)) goto L6;
        int r17 = this.zza.zzf(r16, r14.zzc);
        if (r17 >= 0) goto L34;
        Object r21 = r14.zza;
        long r22 = r11.zzc;
    L53:
        return zzv(r18, r21, r16, r17, r22, r14.zzd);
    L34:
        long r23 = r11.zzc;
        if (r23 != (-9223372036854775807L)) goto L40;
        zzdb r24 = this.zzb;
        zzcz r25 = this.zza;
        Pair r26 = r18.zzm(r24, r25, r25.zzd, -9223372036854775807L, Math.max(0, r6));
        if (r26 == null) goto L6;
        r23 = ((Long) r26.second).longValue();
    L40:
        zzs(r18, r14.zza, r14.zzb);
        Object r27 = r14.zza;
        long r28 = Math.max(0, r23);
        long r29 = r11.zzc;
    L50:
        return zzw(r18, r27, r28, r29, r14.zzd);
    L41:
        int r30 = r14.zze;
        if (r30 == (-1)) goto L44;
        this.zza.zzm(r30);
    L44:
        zzcz r31 = this.zza;
        int r32 = r14.zze;
        r17 = r31.zze(r32);
        r31.zzn(r32);
        if (r17 == this.zza.zza(r14.zze)) goto L48;
        r21 = r14.zza;
        r16 = r14.zze;
        r22 = r11.zze;
        goto L53
    L48:
        zzs(r18, r14.zza, r14.zze);
        r27 = r14.zza;
        r28 = 0;
        r29 = r11.zze;
        goto L50
    }

    @Nullable
    private final zzlr zzu(zzdc r13, zzvo r14, long r15, long r17) {
        r13.zzn(r14.zza, this.zza);
        boolean r1 = r14.zzb();
        Object r4 = r14.zza;
        if (r1 == false) goto L7;
        return zzv(r13, r4, r14.zzb, r14.zzc, r15, r14.zzd);
    L7:
        return zzw(r13, r4, r17, r15, r14.zzd);
    }

    private final zzlr zzv(zzdc r19, Object r20, int r21, int r22, long r23, long r25) {
        zzvo r7 = new zzvo(r20, r21, r22, r25);
        Object r1 = r7.zza;
        int r2 = r7.zzb;
        int r3 = r7.zzc;
        long r9 = r19.zzn(r1, this.zza).zzh(r2, r3);
        if (r22 != this.zza.zze(r21)) goto L5;
        this.zza.zzj();
    L5:
        this.zza.zzn(r7.zzb);
        long r4 = 0;
        if (r9 == (-9223372036854775807L)) goto L11;
        if (r9 > 0) goto L11;
        r4 = Math.max(0, (-1) + r9);
    L11:
        return new zzlr(r7, r4, r23, -9223372036854775807L, r9, false, false, false, false);
    }

    private final zzlr zzw(zzdc r23, Object r24, long r25, long r27, long r29) {
        long r3 = r25;
        r23.zzn(r24, this.zza);
        int r5 = this.zza.zzc(r3);
        if (r5 == (-1)) goto L5;
        this.zza.zzm(r5);
    L5:
        zzcz r7 = this.zza;
        if (r5 != (-1)) goto L8;
        r7.zzb();
    L9:
        zzvo r9 = new zzvo(r24, r29, r5);
        boolean r2 = zzC(r9);
        boolean r20 = zzA(r23, r9);
        boolean r21 = zzz(r23, r9, r2);
        if (r5 == (-1)) goto L13;
        this.zza.zzn(r5);
    L13:
        if (r5 == (-1)) goto L15;
        this.zza.zzi(r5);
        long r6 = 0;
    L17:
        if (r6 == (-9223372036854775807L)) goto L19;
        long r14 = 0;
        long r16 = 0;
    L21:
        if (r16 == (-9223372036854775807L)) goto L26;
        if (r3 < r16) goto L26;
        r3 = Math.max(0, r16 - 1);
    L26:
        return new zzlr(r9, r3, r27, r14, r16, false, r2, r20, r21);
    L19:
        r14 = r6;
        r16 = this.zza.zze;
        goto L21
    L15:
        r6 = -9223372036854775807L;
        goto L17
    L8:
        r7.zzn(r5);
        goto L9
    }

    private static zzvo zzx(zzdc r9, Object r10, long r11, long r13, zzdb r15, zzcz r16) {
        r9.zzn(r10, r16);
        r9.zze(r16.zzd, r15, 0);
        r9.zza(r10);
        r16.zzb();
        r9.zzn(r10, r16);
        int r5 = r16.zzd(r11);
        if (r5 != (-1)) goto L7;
        return new zzvo(r10, r13, r16.zzc(r11));
    L7:
        return new zzvo(r10, r5, r16.zze(r5), r13);
    }

    private final void zzy() {
        final zzgaz r0 = new zzgaz();
        zzlq r1 = this.zzh;
    L3:
        if (r1 == null) goto L5;
        r0.zzf(r1.zzf.zza);
        r1 = r1.zzg();
        goto L3
    L5:
        zzlq r2 = this.zzi;
        if (r2 != null) goto L8;
        final zzvo r3 = null;
    L9:
        this.zzd.zzh(new zzls(this, r0, r3));
        return;
    L8:
        r3 = r2.zzf.zza;
        goto L9
    }

    private final boolean zzz(zzdc r8, zzvo r9, boolean r10) {
        int r1 = r8.zza(r9.zza);
        if (r8.zze(r8.zzd(r1, this.zza, false).zzd, this.zzb, 0).zzj == false) goto L5;
    L9:
        return false;
    L5:
        if (r8.zzi(r1, this.zza, this.zzb, this.zzf, this.zzg) != (-1)) goto L9;
        if (r10 == false) goto L9;
        return true;
    }

    @Nullable
    public final zzlq zza() {
        zzlq r0 = this.zzh;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0 != this.zzi) goto L8;
        this.zzi = r0.zzg();
    L8:
        r0.zzn();
        int r1 = this.zzk - 1;
        this.zzk = r1;
        if (r1 != 0) goto L11;
        this.zzj = null;
        zzlq r2 = this.zzh;
        this.zzl = r2.zzb;
        this.zzm = r2.zzf.zza.zzd;
    L11:
        this.zzh = this.zzh.zzg();
        zzy();
        return this.zzh;
    }

    public final zzlq zzb() {
        zzlq r0 = this.zzi;
        zzeq.zzb(r0);
        this.zzi = r0.zzg();
        zzy();
        zzlq r1 = this.zzi;
        zzeq.zzb(r1);
        return r1;
    }

    public final zzlq zzc(zzlr r6) {
        zzlq r0 = this.zzj;
        if (r0 != null) goto L5;
        long r1 = 1000000000000L;
    L6:
        zzlq r7 = zzlh.zzd(this.zzn.zza, r6, r1);
        zzlq r2 = this.zzj;
        if (r2 == null) goto L9;
        r2.zzo(r7);
    L10:
        this.zzl = null;
        this.zzj = r7;
        this.zzk++;
        zzy();
        return r7;
    L9:
        this.zzh = r7;
        this.zzi = r7;
        goto L10
    L5:
        r1 = (r0.zze() + r0.zzf.zze) - r6.zzb;
        goto L6
    }

    @Nullable
    public final zzlq zzd() {
        return this.zzj;
    }

    @Nullable
    public final zzlq zze() {
        return this.zzh;
    }

    @Nullable
    public final zzlq zzf() {
        return this.zzi;
    }

    @Nullable
    public final zzlr zzg(long r9, zzmg r11) {
        zzlq r0 = this.zzj;
        if (r0 != null) goto L6;
        return zzu(r11.zza, r11.zzb, r11.zzc, r11.zzr);
    L6:
        return zzt(r11.zza, r0, r9);
    }

    public final zzlr zzh(zzdc r19, zzlr r20) {
        zzvo r3 = r20.zza;
        boolean r12 = zzC(r3);
        boolean r13 = zzA(r19, r3);
        boolean r14 = zzz(r19, r3, r12);
        r19.zzn(r20.zza.zza, this.zza);
        if (r3.zzb() == true) goto L8;
        int r1 = r3.zze;
        if (r1 == (-1)) goto L8;
        this.zza.zzi(r1);
        long r9 = 0;
    L10:
        if (r3.zzb() == false) goto L14;
        long r5 = this.zza.zzh(r3.zzb, r3.zzc);
    L12:
        long r7 = r9;
        long r10 = r5;
    L18:
        if (r3.zzb() == false) goto L20;
        this.zza.zzn(r3.zzb);
    L24:
        return new zzlr(r3, r20.zzb, r20.zzc, r7, r10, false, r12, r13, r14);
    L20:
        int r2 = r3.zze;
        if (r2 == (-1)) goto L24;
        this.zza.zzn(r2);
        goto L24
    L14:
        if (r9 == (-9223372036854775807L)) goto L16;
        r7 = 0;
        r10 = 0;
        goto L18
    L16:
        r5 = this.zza.zze;
    L8:
        r9 = -9223372036854775807L;
        goto L10
    }

    public final zzvo zzi(zzdc r11, Object r12, long r13) {
        int r2 = r11.zzn(r12, this.zza).zzd;
        Object r3 = this.zzl;
        if (r3 == null) goto L10;
        int r4 = r11.zza(r3);
        if (r4 == (-1)) goto L10;
        if (r11.zzd(r4, this.zza, false).zzd != r2) goto L10;
        long r5 = this.zzm;
    L9:
        long r6 = r5;
        r11.zzn(r12, this.zza);
        zzcz r7 = this.zza;
        r11.zze(r7.zzd, this.zzb, 0);
        int r8 = r11.zza(r12);
        Object r1 = r12;
    L28:
        zzdb r9 = this.zzb;
        if (r8 < r9.zzp) goto L35;
        r11.zzd(r8, this.zza, true);
        this.zza.zzb();
        zzcz r10 = this.zza;
        if (r10.zzd(r10.zze) == (-1)) goto L33;
        r1 = this.zza.zzc;
        r1.getClass();
    L33:
        r8 = r8 - 1;
        goto L28
    L35:
        return zzx(r11, r1, r13, r6, r9, this.zza);
    L10:
        zzlq r14 = this.zzh;
    L11:
        if (r14 == null) goto L16;
        if (r14.zzb.equals(r12) == true) goto L14;
        r14 = r14.zzg();
    L14:
        r5 = r14.zzf.zza.zzd;
        goto L9
    L16:
        r14 = this.zzh;
    L17:
        if (r14 == null) goto L24;
        int r15 = r11.zza(r14.zzb);
        if (r15 == (-1)) goto L23;
        if (r11.zzd(r15, this.zza, false).zzd == r2) goto L14;
    L23:
        r14 = r14.zzg();
        goto L17
    L24:
        r5 = this.zze;
        this.zze = 1 + r5;
        if (this.zzh != null) goto L9;
        this.zzl = r12;
        this.zzm = r5;
        goto L9
    }

    public final void zzj() {
        if (this.zzk != 0) goto L5;
        return;
    L5:
        zzlq r0 = this.zzh;
        zzeq.zzb(r0);
        this.zzl = r0.zzb;
        this.zzm = r0.zzf.zza.zzd;
    L6:
        if (r0 == null) goto L8;
        r0.zzn();
        r0 = r0.zzg();
        goto L6
    L8:
        this.zzh = null;
        this.zzj = null;
        this.zzi = null;
        this.zzk = 0;
        zzy();
    }

    final /* synthetic */ void zzk(zzgaz r2, zzvo r3) {
        this.zzc.zzS(r2.zzi(), r3);
    }

    public final void zzl(long r2) {
        zzlq r0 = this.zzj;
        if (r0 == null) goto L6;
        r0.zzm(r2);
        return;
    }

    public final boolean zzm(zzvm r2) {
        zzlq r0 = this.zzj;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zza != r2) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean zzn(zzlq r3) {
        zzeq.zzb(r3);
        boolean r1 = false;
        if (r3.equals(this.zzj) == false) goto L5;
        return false;
    L5:
        this.zzj = r3;
    L7:
        if (r3.zzg() == null) goto L12;
        r3 = r3.zzg();
        r3.getClass();
        if (r3 != this.zzi) goto L11;
        this.zzi = this.zzh;
        r1 = true;
    L11:
        r3.zzn();
        this.zzk--;
        goto L7
    L12:
        zzlq r4 = this.zzj;
        r4.getClass();
        r4.zzo(null);
        zzy();
        return r1;
    }

    public final boolean zzo() {
        zzlq r0 = this.zzj;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.zzf.zzi == false) goto L7;
    L14:
        return false;
    L7:
        if (r0.zzr() == false) goto L14;
        if (this.zzj.zzf.zze == (-9223372036854775807L)) goto L14;
        if (this.zzk < 100) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean zzp(zzdc r17, long r18, long r20) {
        zzlq r2 = this.zzh;
        zzlq r3 = null;
    L4:
        if (r2 == null) goto L46;
        zzlr r5 = r2.zzf;
        if (r3 != null) goto L8;
        zzlr r4 = zzh(r17, r5);
    L19:
        r2.zzf = r4.zza(r5.zzc);
        long r9 = r5.zze;
        long r13 = r4.zze;
        if (r9 == (-9223372036854775807L)) goto L41;
        if (r9 == r13) goto L41;
        r2.zzq();
        long r7 = r4.zze;
        if (r7 != (-9223372036854775807L)) goto L27;
        long r8 = Long.MAX_VALUE;
    L29:
        if (r2 != this.zzi) goto L35;
        boolean r1 = r2.zzf.zzf;
        if (r20 != Long.MIN_VALUE) goto L33;
    L34:
        boolean r6 = true;
    L37:
        if (zzn(r2) == true) goto L40;
        if (r6 == true) goto L40;
        return true;
    L40:
        return false;
    L33:
        if (r20 >= r8) goto L34;
    L35:
        r6 = false;
        goto L37
    L27:
        r8 = r7 + r2.zze();
    L41:
        r3 = r2;
        r2 = r2.zzg();
        goto L4
    L8:
        zzlr r10 = zzt(r17, r3, r18);
        if (r10 == null) goto L11;
        if (r5.zzb != r10.zzb) goto L43;
        if (r5.zza.equals(r10.zza) == false) goto L43;
        r4 = r10;
    L43:
        if (zzn(r3) == true) goto L45;
        return true;
    L45:
        return false;
    L11:
        if (zzn(r3) == true) goto L13;
        return true;
    L13:
        return false;
    L46:
        return true;
    }

    public final boolean zzq(zzdc r1, int r2) {
        this.zzf = r2;
        return zzB(r1);
    }

    public final boolean zzr(zzdc r1, boolean r2) {
        this.zzg = r2;
        return zzB(r1);
    }
}
