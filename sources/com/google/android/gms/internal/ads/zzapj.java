package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzapj implements zzapb {
    final /* synthetic */ zzapk zza;
    private final zzft zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzapj(zzapk r3, int r4) {
        this.zza = r3;
        this.zzb = new zzft(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zza(zzfu r30) {
        if (r30.zzm() != 2) goto L106;
        zzgb r2 = (zzgb) zzapk.zzl(this.zza).get(0);
        if ((r30.zzm() & TJ.FLAG_FORCESSE3) == 0) goto L104;
        r30.zzL(1);
        int r6 = r30.zzq();
        int r7 = 3;
        r30.zzL(3);
        r30.zzF(this.zzb, 2);
        this.zzb.zzm(3);
        int r10 = 13;
        zzapk.zzm(this.zza, this.zzb.zzd(13));
        r30.zzF(this.zzb, 2);
        this.zzb.zzm(4);
        int r9 = 12;
        r30.zzL(this.zzb.zzd(12));
        this.zzc.clear();
        this.zzd.clear();
        int r3 = r30.zzb();
    L8:
        if (r3 <= 0) goto L72;
        int r12 = 5;
        r30.zzF(this.zzb, 5);
        zzft r11 = this.zzb;
        int r13 = r11.zzd(8);
        r11.zzm(r7);
        int r14 = this.zzb.zzd(r10);
        this.zzb.zzm(4);
        int r15 = this.zzb.zzd(r9);
        int r16 = r30.zzd();
        int r17 = r16 + r15;
        String r20 = null;
        ArrayList r22 = null;
        int r19 = -1;
        int r21 = 0;
    L11:
        if (r30.zzd() >= r17) goto L63;
        int r18 = r30.zzm();
        int r5 = r30.zzd() + r30.zzm();
        if (r5 > r17) goto L63;
        if (r18 != r12) goto L31;
        long r25 = r30.zzu();
        if (r25 != 1094921523) goto L21;
    L32:
        zzgb r26 = r2;
        r19 = 129;
    L62:
        r30.zzL(r5 - r30.zzd());
        r2 = r26;
        r7 = 3;
        r12 = 5;
        goto L11
    L21:
        if (r25 != 1161904947) goto L24;
    L35:
        r26 = r2;
        r19 = 135;
        goto L62
    L24:
        if (r25 != 1094921524) goto L27;
    L25:
        r26 = r2;
        r19 = 172;
        goto L62
    L27:
        if (r25 != 1212503619) goto L29;
        r26 = r2;
        r19 = 36;
    L29:
        r26 = r2;
        goto L62
    L31:
        if (r18 == 106) goto L32;
        if (r18 == 122) goto L35;
        if (r18 != 127) goto L48;
        int r4 = r30.zzm();
        if (r4 == 21) goto L25;
        if (r4 != 14) goto L45;
        r26 = r2;
        r19 = 136;
        goto L62
    L45:
        if (r4 != 33) goto L29;
        r26 = r2;
        r19 = 139;
        goto L62
    L48:
        if (r18 != 123) goto L51;
        r26 = r2;
        r19 = 138;
        goto L62
    L51:
        if (r18 != 10) goto L53;
        String r8 = r30.zzA(r7, zzfxs.zzc).trim();
        r21 = r30.zzm();
        r26 = r2;
        r20 = r8;
        goto L62
    L53:
        if (r18 != 89) goto L59;
        ArrayList r110 = new ArrayList();
    L56:
        if (r30.zzd() >= r5) goto L58;
        String r111 = r30.zzA(r7, zzfxs.zzc).trim();
        int r23 = r30.zzm();
        byte[] r24 = new byte[4];
        r30.zzG(r24, 0, 4);
        r110.add(new zzapl(r111, r23, r24));
        r2 = r2;
        r7 = 3;
        goto L56
    L58:
        r26 = r2;
        r22 = r110;
        r19 = 89;
        goto L62
    L59:
        r26 = r2;
        if (r18 != 111) goto L62;
        r19 = 257;
    L63:
        zzgb r27 = r2;
        r30.zzK(r17);
        zzapm r28 = new zzapm(r19, r20, r21, r22, Arrays.copyOfRange(r30.zzM(), r16, r17));
        if (r13 != 6) goto L66;
    L67:
        r13 = r28.zza;
    L68:
        r3 = r3 - (r15 + 5);
        if (zzapk.zzh(this.zza).get(r14) == true) goto L71;
        zzapp r29 = zzapk.zzk(this.zza).zza(r13, r28);
        this.zzd.put(r14, r14);
        this.zzc.put(r14, r29);
    L71:
        r2 = r27;
        r7 = 3;
        r9 = 12;
        r10 = 13;
        goto L8
    L66:
        if (r13 != 5) goto L68;
    L72:
        zzgb r210 = r2;
        int r1 = this.zzd.size();
        int r31 = 0;
    L73:
        if (r31 >= r1) goto L79;
        SparseIntArray r32 = this.zzd;
        zzapk r33 = this.zza;
        int r34 = r32.keyAt(r31);
        int r35 = r32.valueAt(r31);
        zzapk.zzh(r33).put(r34, true);
        zzapk.zzi(this.zza).put(r35, true);
        zzapp r36 = (zzapp) this.zzc.valueAt(r31);
        if (r36 == null) goto L77;
        zzadx r37 = zzapk.zzj(this.zza);
        zzapo r38 = new zzapo(r6, r34, Segment.SIZE);
        zzgb r39 = r210;
        r36.zzb(r39, r37, r38);
        zzapk.zzg(this.zza).put(r35, r36);
    L78:
        r31 = r31 + 1;
        r210 = r39;
        goto L73
    L77:
        r39 = r210;
        goto L78
    L79:
        zzapk r40 = this.zza;
        zzapk.zzg(r40).remove(this.zze);
        zzapk.zzn(this.zza, 0);
        zzapk r41 = this.zza;
        if (zzapk.zza(r41) != 0) goto L105;
        zzapk.zzj(r41).zzD();
        zzapk.zzo(this.zza, true);
        return;
    L105:
        return;
    L104:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zzb(zzgb r1, zzadx r2, zzapo r3) {
    }
}
