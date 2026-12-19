package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzajg implements zzadu {
    public static final zzaea zza = null;
    private static final zzaho zzb = null;
    private final zzfu zzc;
    private final zzaen zzd;
    private final zzaej zze;
    private final zzael zzf;
    private final zzafa zzg;
    private zzadx zzh;
    private zzafa zzi;
    private zzafa zzj;
    private int zzk;

    @Nullable
    private zzcd zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzaji zzq;
    private boolean zzr;

    static {
        zza = new zzaje();
        zzb = new zzajf();
    }

    public zzajg() {
        throw null;
    }

    public zzajg(int r3) {
        this.zzc = new zzfu(10);
        this.zzd = new zzaen();
        this.zze = new zzaej();
        this.zzm = -9223372036854775807L;
        this.zzf = new zzael();
        zzadt r4 = new zzadt();
        this.zzg = r4;
        this.zzj = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RequiresNonNull
    private final int zzg(zzadv r18) throws IOException {
        if (this.zzk != 0) goto L8;
        zzl(r18, false);     // Catch: EOFException -> L6
    L6:
        return -1;
    L8:
        if (this.zzq != null) goto L82;
        zzfu r14 = new zzfu(this.zzd.zzc);
        ((zzadi) r18).zzm(r14.zzM(), 0, this.zzd.zzc, false);
        zzaen r2 = this.zzd;
        int r9 = r2.zza & 1;
        int r11 = 21;
        int r3 = r2.zze;
        if (r9 == 0) goto L13;
        if (r3 == 1) goto L17;
        r11 = 36;
    L17:
        if (r14.zze() < (r11 + 4)) goto L23;
        r14.zzK(r11);
        int r4 = r14.zzg();
        if (r4 == 1483304551) goto L29;
        if (r4 != 1231971951) goto L23;
        r4 = 1231971951;
    L29:
        if (r4 == 1231971951) goto L33;
        if (r4 == 1447187017) goto L34;
        if (r4 == 1483304551) goto L33;
        r18.zzj();
        long r7 = -1;
        zzaji r5 = null;
    L50:
        zzcd r10 = this.zzl;
        long r12 = r18.zzf();
        if (r10 == null) goto L67;
        int r13 = r10.zza();
        int r15 = 0;
    L53:
        if (r15 >= r13) goto L67;
        zzcc r16 = r10.zzb(r15);
        if ((r16 instanceof zzahv) == true) goto L56;
        r15 = r15 + 1;
        goto L53
    L56:
        zzahv r17 = (zzahv) r16;
        int r19 = r10.zza();
        int r110 = 0;
    L57:
        if (r110 >= r19) goto L64;
        zzcc r111 = r10.zzb(r110);
        if ((r111 instanceof zzahz) == false) goto L63;
        zzahz r112 = (zzahz) r111;
        if (r112.zzf.equals("TLEN") == false) goto L63;
        long r6 = zzgd.zzr(Long.parseLong((String) r112.zzc.get(0)));
    L65:
        zzajd r8 = zzajd.zzb(r12, r17, r6);
    L69:
        if (this.zzr == false) goto L71;
        r5 = new zzajh();
    L78:
        this.zzq = r5;
        this.zzh.zzO(r5);
        zzal r20 = new zzal();
        r20.zzX(this.zzd.zzb);
        r20.zzP(4096);
        r20.zzy(this.zzd.zze);
        r20.zzY(this.zzd.zzd);
        r20.zzF(this.zze.zza);
        r20.zzG(this.zze.zzb);
        r20.zzQ(this.zzl);
        if (this.zzq.zzc() == (-2147483647)) goto L81;
        r20.zzx(this.zzq.zzc());
    L81:
        this.zzj.zzl(r20.zzad());
        this.zzo = r18.zzf();
    L87:
        int r21 = this.zzp;
        if (r21 != 0) goto L106;
        r18.zzj();
        if (zzk(r18) == true) goto L123;
        this.zzc.zzK(0);
        int r22 = this.zzc.zzg();
        if (zzj(r22, this.zzk) == true) goto L95;
    L105:
        ((zzadi) r18).zzo(1, false);
        this.zzk = 0;
    L111:
        return 0;
    L95:
        if (zzaeo.zzb(r22) == (-1)) goto L105;
        this.zzd.zza(r22);
        if (this.zzm != (-9223372036854775807L)) goto L100;
        this.zzm = this.zzq.zze(r18.zzf());
    L100:
        zzaen r23 = this.zzd;
        int r24 = r23.zzc;
        this.zzp = r24;
        zzaji r25 = this.zzq;
        if ((r25 instanceof zzajc) == true) goto L103;
        r21 = r24;
        goto L106
    L103:
        zzajc r26 = (zzajc) r25;
        zzh(this.zzn + ((long) r23.zzg));
        throw null;
    L123:
        return -1;
    L106:
        int r1 = this.zzj.zzf(r18, r21, true);
        if (r1 == (-1)) goto L124;
        int r27 = this.zzp - r1;
        this.zzp = r27;
        if (r27 > 0) goto L111;
        this.zzj.zzs(zzh(this.zzn), 1, this.zzd.zzc, 0, null);
        this.zzn += (long) this.zzd.zzg;
        this.zzp = 0;
        return 0;
    L124:
        return -1;
    L71:
        if (r8 == null) goto L73;
        r5 = r8;
    L75:
        if (r5 == null) goto L77;
        r5.zzh();
        goto L78
    L77:
        r5 = zzi(r18, r7, false);
        goto L78
    L73:
        if (r5 != null) goto L75;
        r5 = null;
    L63:
        r110 = r110 + 1;
        goto L57
    L64:
        r6 = -9223372036854775807L;
    L67:
        r8 = null;
        goto L69
    L34:
        r7 = -1;
        r5 = zzajj.zzb(r18.zzd(), r18.zzf(), this.zzd, r14);
        ((zzadi) r18).zzo(this.zzd.zzc, false);
    L33:
        r7 = -1;
        zzajk r28 = zzajk.zza(this.zzd, r14);
        zzaej r113 = this.zze;
        if (r113.zza() == true) goto L42;
        int r114 = r28.zzd;
        if (r114 == (-1)) goto L42;
        int r115 = r28.zze;
        if (r115 == (-1)) goto L42;
        r113.zza = r114;
        r113.zzb = r115;
    L42:
        long r116 = r18.zzf();
        ((zzadi) r18).zzo(this.zzd.zzc, false);
        if (r4 != 1483304551) goto L45;
        r5 = zzajl.zzb(r18.zzd(), r28, r116);
        goto L50
    L45:
        long r117 = r28.zzc;
        if (r117 == (-1)) goto L48;
        long r29 = r116 + r117;
    L49:
        r5 = zzi(r18, r29, false);
        goto L50
    L48:
        r29 = -1;
    L23:
        if (r14.zze() < 40) goto L27;
        r14.zzK(36);
        if (r14.zzg() != 1447187017) goto L27;
        r4 = 1447187017;
    L27:
        r4 = 0;
        goto L29
    L13:
        if (r3 != 1) goto L17;
        r11 = 13;
        goto L17
    L82:
        long r30 = this.zzo;
        if (r30 == 0) goto L87;
        long r31 = r18.zzf();
        if (r31 >= r30) goto L87;
        ((zzadi) r18).zzo((int) (r30 - r31), false);
        goto L87
    }

    private final long zzh(long r8) {
        zzaen r0 = this.zzd;
        long r9 = r8 * 1000000;
        return this.zzm + (r9 / ((long) r0.zzd));
    }

    private final zzaji zzi(zzadv r9, long r10, boolean r12) throws IOException {
        zzadi r0 = (zzadi) r9;
        r0.zzm(this.zzc.zzM(), 0, 4, false);
        this.zzc.zzK(0);
        this.zzd.zza(this.zzc.zzg());
        if (r9.zzd() == (-1)) goto L6;
        r10 = r9.zzd();
    L6:
        return new zzajb(r10, r9.zzf(), this.zzd, false);
    }

    private static boolean zzj(int r4, long r5) {
        if ((r4 & (-128000)) != (r5 & (-128000))) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzk(zzadv r9) throws IOException {
        zzaji r0 = this.zzq;
        if (r0 == null) goto L15;
        long r2 = r0.zzd();
        if (r2 == (-1)) goto L15;
        if (r9.zze() <= (r2 - 4)) goto L15;
        return true;
    L15:
        if (r9.zzm(this.zzc.zzM(), 0, 4, true) == true) goto L13;
        return true;
    L13:
        return false;
    L14:
        return true;
    }

    private final boolean zzl(zzadv r11, boolean r12) throws IOException {
        r11.zzj();
        if (r11.zzf() != 0) goto L11;
        zzcd r0 = this.zzf.zza(r11, null);
        this.zzl = r0;
        if (r0 == null) goto L7;
        this.zze.zzb(r0);
    L7:
        int r1 = (int) r11.zze();
        if (r12 == true) goto L10;
        ((zzadi) r11).zzo(r1, false);
    L10:
        int r2 = 0;
    L12:
        int r4 = 0;
        int r5 = 0;
    L14:
        if (zzk(r11) == true) goto L15;
        this.zzc.zzK(0);
        int r6 = this.zzc.zzg();
        if (r2 != 0) goto L22;
    L23:
        int r8 = zzaeo.zzb(r6);
        if (r8 == (-1)) goto L25;
        r4 = r4 + 1;
        if (r4 != 1) goto L42;
        this.zzd.zza(r6);
        r2 = r6;
    L48:
        ((zzadi) r11).zzl(r8 - 4, false);
        goto L14
    L42:
        if (r4 != 4) goto L48;
    L43:
        if (r12 == false) goto L45;
        ((zzadi) r11).zzo(r1 + r5, false);
    L46:
        this.zzk = r2;
        return true;
    L45:
        r11.zzj();
    L25:
        if (true == r12) goto L27;
        int r3 = 131072;
    L28:
        int r7 = r5 + 1;
        if (r5 == r3) goto L30;
        if (r12 == false) goto L36;
        r11.zzj();
        ((zzadi) r11).zzl(r1 + r7, false);
    L37:
        r5 = r7;
        r2 = 0;
        r4 = 0;
        goto L14
    L36:
        ((zzadi) r11).zzo(1, false);
        goto L37
    L30:
        if (r12 == false) goto L33;
        return false;
    L33:
        throw zzch.zza("Searched too many bytes.", null);
    L27:
        r3 = 32768;
        goto L28
    L22:
        if (zzj(r6, r2) == false) goto L25;
    L15:
        if (r4 > 0) goto L43;
        throw new EOFException();
    L11:
        r2 = 0;
        r1 = 0;
        goto L12
    }

    public final void zza() {
        this.zzr = true;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r5, zzaeq r6) throws IOException {
        zzeq.zzb(this.zzi);
        int r7 = zzgd.zza;
        int r8 = zzg(r5);
        if (r8 == (-1)) goto L5;
    L11:
        return r8;
    L5:
        if ((this.zzq instanceof zzajc) == false) goto L11;
        long r0 = zzh(this.zzn);
        if (this.zzq.zza() == r0) goto L11;
        zzajc r9 = (zzajc) this.zzq;
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        this.zzh = r3;
        zzafa r4 = r3.zzw(0, 1);
        this.zzi = r4;
        this.zzj = r4;
        this.zzh.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r1, long r3) {
        this.zzk = 0;
        this.zzm = -9223372036854775807L;
        this.zzn = 0;
        this.zzp = 0;
        zzaji r2 = this.zzq;
        if ((r2 instanceof zzajc) == true) goto L5;
        return;
    L5:
        zzajc r4 = (zzajc) r2;
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r2) throws IOException {
        return zzl(r2, true);
    }
}
