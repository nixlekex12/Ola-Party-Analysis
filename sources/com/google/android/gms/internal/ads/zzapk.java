package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapk implements zzadu {

    @Deprecated
    public static final zzaea zza = null;
    private final List zzb;
    private final zzfu zzc;
    private final SparseIntArray zzd;
    private final zzapn zze;
    private final zzalt zzf;
    private final SparseArray zzg;
    private final SparseBooleanArray zzh;
    private final SparseBooleanArray zzi;
    private final zzapg zzj;
    private zzapf zzk;
    private zzadx zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;

    static {
        zza = new zzaph();
    }

    @Deprecated
    public zzapk() {
        this(1, 1, zzalt.zza, new zzgb(0), new zzanz(0), 112800);
    }

    public zzapk(int r2, int r3, zzalt r4, zzgb r5, zzapn r6, int r7) {
        this.zze = r6;
        this.zzf = r4;
        this.zzb = Collections.singletonList(r5);
        this.zzc = new zzfu(new byte[9400], 0);
        SparseBooleanArray r8 = new SparseBooleanArray();
        this.zzh = r8;
        this.zzi = new SparseBooleanArray();
        SparseArray r9 = new SparseArray();
        this.zzg = r9;
        this.zzd = new SparseIntArray();
        this.zzj = new zzapg(112800);
        this.zzl = zzadx.zza;
        this.zzr = -1;
        r8.clear();
        r9.clear();
        SparseArray r10 = new SparseArray();
        int r11 = r10.size();
        int r12 = 0;
    L3:
        if (r12 >= r11) goto L5;
        this.zzg.put(r10.keyAt(r12), (zzapp) r10.valueAt(r12));
        r12 = r12 + 1;
        goto L3
    L5:
        this.zzg.put(0, new zzapc(new zzapi(this)));
    }

    static /* bridge */ /* synthetic */ int zza(zzapk r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ SparseArray zzg(zzapk r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ SparseBooleanArray zzh(zzapk r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ SparseBooleanArray zzi(zzapk r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzadx zzj(zzapk r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ zzapn zzk(zzapk r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ List zzl(zzapk r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzm(zzapk r0, int r1) {
        r0.zzr = r1;
    }

    static /* bridge */ /* synthetic */ void zzn(zzapk r0, int r1) {
        r0.zzm = r1;
    }

    static /* bridge */ /* synthetic */ void zzo(zzapk r0, boolean r1) {
        r0.zzn = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r19, zzaeq r20) throws IOException {
        long r11 = r19.zzd();
        if (this.zzn == true) goto L5;
        ?? r3 = 0;
    L34:
        zzfu r2 = this.zzc;
        byte[] r4 = r2.zzM();
        if ((9400 - r2.zzd()) >= 188) goto L41;
        int r5 = r2.zzb();
        if (r5 <= 0) goto L40;
        System.arraycopy(r4, r2.zzd(), r4, r3, r5);
    L40:
        this.zzc.zzI(r4, r5);
    L41:
        zzfu r6 = this.zzc;
        if (r6.zzb() >= 188) goto L47;
        int r7 = r6.zze();
        int r8 = r19.zza(r4, r7, 9400 - r7);
        if (r8 == (-1)) goto L45;
        this.zzc.zzJ(r7 + r8);
        goto L41
    L45:
        return -1;
    L47:
        int r1 = r6.zzd();
        int r9 = r6.zze();
        int r10 = zzapq.zza(r6.zzM(), r1, r9);
        this.zzc.zzK(r10);
        int r12 = r10 + 188;
        if (r12 <= r9) goto L50;
        this.zzq += r10 - r1;
    L51:
        zzfu r13 = this.zzc;
        int r14 = r13.zze();
        if (r12 <= r14) goto L54;
        return r3;
    L54:
        int r15 = r13.zzg();
        if ((8388608 & r15) == 0) goto L59;
    L56:
        this.zzc.zzK(r12);
        return r3;
    L59:
        if ((4194304 & r15) == 0) goto L61;
        int r16 = 1;
    L62:
        int r17 = r15 & 32;
        int r18 = (r15 >> 8) & 8191;
        if ((r15 & 16) == 0) goto L65;
        zzapp r21 = (zzapp) this.zzg.get(r18);
    L66:
        if (r21 == null) goto L56;
        int r22 = r15 & 15;
        int r23 = this.zzd.get(r18, r22 - 1);
        this.zzd.put(r18, r22);
        if (r23 == r22) goto L56;
        if (r22 == ((r23 + 1) & 15)) goto L74;
        r21.zzc();
    L74:
        if (r17 == 0) goto L80;
        zzfu r24 = this.zzc;
        int r25 = r24.zzm();
        if ((r24.zzm() & 64) == 0) goto L78;
        int r26 = 2;
    L79:
        r16 = r16 | r26;
        this.zzc.zzL(r25 - 1);
        goto L80
    L78:
        r26 = 0;
    L80:
        boolean r27 = this.zzn;
        if (r27 == false) goto L83;
    L84:
        this.zzc.zzJ(r12);
        r21.zza(this.zzc, r16);
        this.zzc.zzJ(r14);
        if (r27 == true) goto L56;
    L87:
        if (this.zzn == false) goto L56;
        if (r11 == (-1)) goto L56;
        this.zzp = true;
        goto L56
    L83:
        if (this.zzi.get(r18, r3) == true) goto L87;
    L65:
        r21 = null;
        goto L66
    L61:
        r16 = 0;
        goto L62
    L50:
        this.zzq = r3;
        goto L51
    L5:
        if (r11 == (-1)) goto L12;
        zzapg r28 = this.zzj;
        if (r28.zzd() == true) goto L12;
        return r28.zza(r19, r20, this.zzr);
    L12:
        if (this.zzo == true) goto L17;
        this.zzo = true;
        zzapg r29 = this.zzj;
        if (r29.zzb() == (-9223372036854775807L)) goto L16;
        long r110 = 0;
        zzapf r30 = new zzapf(r29.zzc(), r29.zzb(), r11, this.zzr, 112800);
        this.zzk = r30;
        this.zzl.zzO(r30.zzb());
    L19:
        if (this.zzp == false) goto L25;
        boolean r31 = false;
        this.zzp = false;
        zze(r110, r110);
        if (r19.zzf() == r110) goto L26;
        r20.zza = r110;
        return 1;
    L26:
        zzapf r32 = this.zzk;
        r3 = r31;
        if (r32 == null) goto L34;
        r3 = r31;
        if (r32.zze() == false) goto L34;
        return r32.zza(r19, r20);
    L25:
        r31 = false;
        goto L26
    L16:
        r110 = 0;
        this.zzl.zzO(new zzaes(r29.zzb(), 0));
        goto L19
    L17:
        r110 = 0;
        goto L19
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzl = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r10, long r12) {
        int r11 = this.zzb.size();
        int r0 = 0;
    L4:
        if (r0 >= r11) goto L16;
        zzgb r3 = (zzgb) this.zzb.get(r0);
        if (r3.zzf() == (-9223372036854775807L)) goto L13;
        long r4 = r3.zzd();
        if (r4 == (-9223372036854775807L)) goto L14;
        if (r4 == 0) goto L14;
        if (r4 != r12) goto L13;
    L14:
        r0 = r0 + 1;
    L13:
        r3.zzi(r12);
        goto L14
    L16:
        if (r12 == 0) goto L20;
        zzapf r13 = this.zzk;
        if (r13 == null) goto L20;
        r13.zzd(r12);
    L20:
        this.zzc.zzH(0);
        this.zzd.clear();
        int r14 = 0;
    L22:
        if (r14 >= this.zzg.size()) goto L24;
        ((zzapp) this.zzg.valueAt(r14)).zzc();
        r14 = r14 + 1;
        goto L22
    L24:
        this.zzq = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r7) throws IOException {
        byte[] r0 = this.zzc.zzM();
        zzadi r8 = (zzadi) r7;
        r8.zzm(r0, 0, 940, false);
        int r2 = 0;
    L4:
        if (r2 >= 188) goto L14;
        int r3 = 0;
    L7:
        if (r3 >= 5) goto L12;
        if (r0[(r3 * 188) + r2] != 71) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        r2 = r2 + 1;
        goto L4
    L12:
        r8.zzo(r2, false);
        return true;
    L14:
        return false;
    }
}
