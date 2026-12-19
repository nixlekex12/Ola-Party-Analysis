package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafn implements zzadu {
    private final zzfu zza;
    private final zzafm zzb;
    private final zzalt zzc;
    private int zzd;
    private zzadx zze;
    private zzafo zzf;
    private long zzg;
    private zzafq[] zzh;
    private long zzi;

    @Nullable
    private zzafq zzj;
    private int zzk;
    private long zzl;
    private long zzm;
    private int zzn;
    private boolean zzo;

    @Deprecated
    public zzafn() {
        this(1, zzalt.zza);
    }

    public zzafn(int r1, zzalt r2) {
        this.zzc = r2;
        this.zza = new zzfu(12);
        this.zzb = new zzafm(null);
        this.zze = new zzads();
        this.zzh = new zzafq[0];
        this.zzl = -1;
        this.zzm = -1;
        this.zzk = -1;
        this.zzg = -9223372036854775807L;
    }

    static /* bridge */ /* synthetic */ zzafq[] zza(zzafn r0) {
        return r0.zzh;
    }

    @Nullable
    private final zzafq zzg(int r6) {
        zzafq[] r0 = this.zzh;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        zzafq r3 = r0[r2];
        if (r3.zzg(r6) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r29, zzaeq r30) throws IOException {
        long r2 = this.zzi;
        if (r2 == (-1)) goto L11;
        long r8 = r29.zzf();
        if (r2 >= r8) goto L7;
    L10:
        r30.zza = r2;
        boolean r3 = true;
    L12:
        this.zzi = -1;
        if (r3 == false) goto L15;
        return 1;
    L15:
        int r4 = this.zzd;
        int r5 = 12;
        zzafq r9 = null;
        if (r4 == 0) goto L156;
        if (r4 != 1) goto L20;
        ((zzadi) r29).zzn(this.zza.zzM(), 0, 12, false);
        this.zza.zzK(0);
        zzafm r1 = this.zzb;
        zzfu r6 = this.zza;
        r1.zza(r6);
        int r7 = r1.zza;
        if (r7 != 1414744396) goto L154;
        r1.zzc = r6.zzi();
        zzafm r10 = this.zzb;
        int r11 = r10.zzc;
        if (r11 != 1819436136) goto L152;
        this.zzk = r10.zzb;
        this.zzd = 2;
        return 0;
    L152:
        throw zzch.zza("hdrl expected, found: " + r11, null);
    L154:
        throw zzch.zza("LIST expected, found: " + r7, null);
    L20:
        if (r4 != 2) goto L22;
        int r12 = this.zzk - 4;
        zzfu r13 = new zzfu(r12);
        ((zzadi) r29).zzn(r13.zzM(), 0, r12, false);
        zzafr r14 = zzafr.zzc(1819436136, r13);
        if (r14.zza() != 1819436136) goto L144;
        zzafo r15 = (zzafo) r14.zzb(zzafo.class);
        if (r15 == null) goto L142;
        this.zzf = r15;
        this.zzg = ((long) r15.zzc) * ((long) r15.zza);
        ArrayList r16 = new ArrayList();
        zzgbc r17 = r14.zza;
        int r18 = r17.size();
        int r19 = 0;
        int r110 = 0;
    L111:
        if (r19 >= r18) goto L139;
        zzafj r20 = (zzafj) r17.get(r19);
        if (r20.zza() != 1819440243) goto L137;
        zzafr r21 = (zzafr) r20;
        int r22 = r110 + 1;
        zzafp r111 = (zzafp) r21.zzb(zzafp.class);
        zzafs r112 = (zzafs) r21.zzb(zzafs.class);
        if (r111 != null) goto L118;
        String r23 = "Missing Stream Header";
    L117:
        zzfk.zzf("AviExtractor", r23);
        int r210 = r18;
        int r27 = r19;
    L134:
        if (r9 == null) goto L136;
        r16.add(r9);
    L136:
        r110 = r22;
    L138:
        r19 = r27 + 1;
        r18 = r210;
        r9 = null;
        goto L111
    L118:
        if (r112 != null) goto L120;
        r23 = "Missing Stream Format";
        goto L117
    L120:
        int r113 = r111.zzd;
        r210 = r18;
        r27 = r19;
        long r24 = zzgd.zzt(r113, ((long) r111.zzb) * 1000000, r111.zzc, RoundingMode.FLOOR);
        zzan r25 = r112.zza;
        zzal r26 = r25.zzb();
        r26.zzJ(r110);
        int r114 = r111.zze;
        if (r114 == 0) goto L123;
        r26.zzP(r114);
    L123:
        zzaft r28 = (zzaft) r21.zzb(zzaft.class);
        if (r28 == null) goto L126;
        r26.zzM(r28.zza);
    L126:
        int r31 = zzcg.zzb(r25.zzn);
        if (r31 != 1) goto L129;
        int r115 = r31;
    L133:
        zzafa r32 = this.zze.zzw(r110, r115);
        r32.zzl(r26.zzad());
        r9 = new zzafq(r110, r115, r24, r111.zzd, r32);
        this.zzg = r24;
        goto L134
    L129:
        if (r31 != 2) goto L131;
        r115 = 2;
        goto L133
    L131:
        r9 = null;
        goto L134
    L137:
        r210 = r18;
        r27 = r19;
        goto L138
    L139:
        this.zzh = (zzafq[]) r16.toArray(new zzafq[0]);
        this.zze.zzD();
        this.zzd = 3;
        return 0;
    L142:
        throw zzch.zza("AviHeader not found", null);
    L144:
        throw zzch.zza("Unexpected header list type " + r14.zza(), null);
    L22:
        if (r4 != 3) goto L24;
        long r116 = this.zzl;
        if (r116 != (-1)) goto L84;
    L88:
        ((zzadi) r29).zzm(this.zza.zzM(), 0, 12, false);
        r29.zzj();
        this.zza.zzK(0);
        this.zzb.zza(this.zza);
        zzfu r33 = this.zza;
        zzafm r34 = this.zzb;
        int r35 = r33.zzi();
        int r36 = r34.zza;
        if (r36 != 1179011410) goto L92;
        ((zzadi) r29).zzo(12, false);
        return 0;
    L92:
        if (r36 != 1414744396) goto L104;
        if (r35 != 1769369453) goto L104;
        long r37 = r29.zzf();
        this.zzl = r37;
        long r38 = (r37 + ((long) r34.zzb)) + 8;
        this.zzm = r38;
        if (this.zzo == true) goto L102;
        zzafo r39 = this.zzf;
        r39.getClass();
        if ((r39.zzb & 16) == 16) goto L100;
        this.zze.zzO(new zzaes(this.zzg, 0));
        this.zzo = true;
        goto L102
    L100:
        this.zzd = 4;
        this.zzi = r38;
        return 0;
    L102:
        this.zzi = r29.zzf() + 12;
        this.zzd = 6;
        return 0;
    L104:
        this.zzi = (r29.zzf() + ((long) r34.zzb)) + 8;
        return 0;
    L84:
        if (r29.zzf() == r116) goto L88;
        this.zzi = r116;
        return 0;
    L24:
        if (r4 == 4) goto L76;
        if (r4 != 5) goto L27;
        zzfu r40 = new zzfu(this.zzn);
        ((zzadi) r29).zzn(r40.zzM(), 0, this.zzn, false);
        if (r40.zzb() >= 16) goto L58;
        long r117 = 0;
    L64:
        if (r40.zzb() < 16) goto L71;
        int r41 = r40.zzi();
        int r42 = r40.zzi();
        long r43 = ((long) r40.zzi()) + r117;
        r40.zzi();
        zzafq r44 = zzg(r41);
        if (r44 == null) goto L64;
        if ((r42 & 16) != 16) goto L70;
        r44.zzb(r43);
    L70:
        r44.zzd();
        goto L64
    L71:
        zzafq[] r45 = this.zzh;
        int r46 = r45.length;
        int r47 = 0;
    L72:
        if (r47 >= r46) goto L74;
        r45[r47].zzc();
        r47 = r47 + 1;
        goto L72
    L74:
        this.zzo = true;
        this.zze.zzO(new zzafk(this, this.zzg));
        this.zzd = 6;
        this.zzi = this.zzl;
        return 0;
    L58:
        int r48 = r40.zzd();
        r40.zzL(8);
        long r49 = r40.zzi();
        long r118 = this.zzl;
        if (r49 <= r118) goto L61;
        r117 = 0;
    L62:
        r40.zzK(r48);
        goto L64
    L61:
        r117 = r118 + 8;
        goto L62
    L27:
        if (r29.zzf() < this.zzm) goto L29;
        return -1;
    L29:
        zzafq r50 = this.zzj;
        if (r50 == null) goto L37;
        if (r50.zzh(r29) == false) goto L174;
        this.zzj = null;
        return 0;
    L174:
        return 0;
    L37:
        if ((r29.zzf() & 1) != 1) goto L39;
        ((zzadi) r29).zzo(1, false);
    L39:
        zzadi r51 = (zzadi) r29;
        r51.zzm(this.zza.zzM(), 0, 12, false);
        this.zza.zzK(0);
        int r52 = this.zza.zzi();
        if (r52 != 1414744396) goto L46;
        this.zza.zzK(8);
        if (this.zza.zzi() == 1769369453) goto L45;
        r5 = 8;
    L45:
        r51.zzo(r5, false);
        r29.zzj();
        return 0;
    L46:
        int r53 = this.zza.zzi();
        if (r52 != 1263424842) goto L50;
        long r54 = (r29.zzf() + ((long) r53)) + 8;
    L49:
        this.zzi = r54;
        return 0;
    L50:
        r51.zzo(8, false);
        r29.zzj();
        zzafq r55 = zzg(r52);
        if (r55 != null) goto L53;
        r54 = r29.zzf() + ((long) r53);
        goto L49
    L53:
        r55.zze(r53);
        this.zzj = r55;
        return 0;
    L76:
        ((zzadi) r29).zzn(this.zza.zzM(), 0, 8, false);
        this.zza.zzK(0);
        zzfu r56 = this.zza;
        int r57 = r56.zzi();
        int r58 = r56.zzi();
        if (r57 != 829973609) goto L79;
        this.zzd = 5;
        this.zzn = r58;
    L80:
        return 0;
    L79:
        this.zzi = r29.zzf() + ((long) r58);
        goto L80
    L156:
        if (zzf(r29) == false) goto L160;
        ((zzadi) r29).zzo(12, false);
        this.zzd = 1;
        return 0;
    L160:
        throw zzch.zza("AVI Header List not found", null);
    L7:
        if (r2 > (262144 + r8)) goto L10;
        ((zzadi) r29).zzo((int) (r2 - r8), false);
    L11:
        r3 = false;
        goto L12
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        this.zzd = 0;
        this.zze = r3;
        this.zzi = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r4, long r6) {
        this.zzi = -1;
        this.zzj = null;
        zzafq[] r7 = this.zzh;
        int r8 = r7.length;
        int r0 = 0;
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L6;
        r7[r1].zzf(r4);
        r1 = r1 + 1;
        goto L3
    L6:
        if (r4 == 0) goto L8;
        this.zzd = 6;
        return;
    L8:
        if (this.zzh.length == 0) goto L11;
        r0 = 3;
    L11:
        this.zzd = r0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r4) throws IOException {
        zzadi r5 = (zzadi) r4;
        r5.zzm(this.zza.zzM(), 0, 12, false);
        this.zza.zzK(0);
        if (this.zza.zzi() == 1179011410) goto L5;
        return false;
    L5:
        this.zza.zzL(4);
        if (this.zza.zzi() != 541677121) goto L9;
        return true;
    L9:
        return false;
    }
}
