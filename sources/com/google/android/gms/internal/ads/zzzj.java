package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzzj extends zzzm {

    @Nullable
    private zzzi zza;

    public zzzj() {
    }

    protected abstract Pair zzd(zzzi r1, int[][][] r2, int[] r3, zzvo r4, zzdc r5) throws zzjh;

    @Override // com.google.android.gms.internal.ads.zzzm
    public final zzzn zzp(zzmp[] r17, zzxr r18, zzvo r19, zzdc r20) throws zzjh {
        int[] r2 = new int[3];
        zzde[][] r3 = new zzde[3][];
        int[][][] r11 = new int[3][][];
        int r4 = 0;
    L3:
        if (r4 >= 3) goto L5;
        int r5 = r18.zzc;
        r3[r4] = new zzde[r5];
        r11[r4] = new int[r5][];
        r4 = r4 + 1;
        goto L3
    L5:
        int r1 = 2;
        int[] r13 = new int[2];
        int r6 = 0;
    L6:
        if (r6 >= 2) goto L8;
        r13[r6] = r17[r6].zze();
        r6 = r6 + 1;
        goto L6
    L8:
        int r7 = 0;
    L10:
        if (r7 >= r18.zzc) goto L38;
        zzde r8 = r18.zzb(r7);
        int r9 = r8.zzd;
        int r10 = 0;
        int r12 = 2;
        int r14 = 0;
        boolean r15 = true;
    L12:
        if (r10 >= r1) goto L30;
        zzmp r16 = r17[r10];
        int r110 = 0;
        int r111 = 0;
    L15:
        if (r110 >= r8.zzb) goto L18;
        r111 = Math.max(r111, r16.zzY(r8.zzb(r110)) & 7);
        r110 = r110 + 1;
        goto L15
    L18:
        if (r2[r10] != 0) goto L20;
        boolean r21 = true;
    L21:
        if (r111 > r14) goto L28;
        if (r111 != r14) goto L29;
        if (r9 != 5) goto L29;
        if (r15 == true) goto L29;
        if (r21 == false) goto L29;
        r12 = r10;
        r14 = r111;
        r15 = true;
    L29:
        r10 = r10 + 1;
        r1 = 2;
        goto L12
    L28:
        r15 = r21;
        r12 = r10;
        r14 = r111;
        goto L29
    L20:
        r21 = false;
        goto L21
    L30:
        if (r12 != r1) goto L32;
        int[] r22 = new int[r8.zzb];
    L37:
        int r23 = r2[r12];
        r3[r12][r23] = r8;
        r11[r12][r23] = r22;
        r2[r12] = r23 + 1;
        r7 = r7 + 1;
        r1 = 2;
        goto L10
    L32:
        zzmp r24 = r17[r12];
        int[] r25 = new int[r8.zzb];
        int r26 = 0;
    L34:
        if (r26 >= r8.zzb) goto L36;
        r25[r26] = r24.zzY(r8.zzb(r26));
        r26 = r26 + 1;
        goto L34
    L36:
        r22 = r25;
        goto L37
    L38:
        int r27 = 2;
        zzxr[] r28 = new zzxr[2];
        String[] r29 = new String[2];
        int[] r30 = new int[2];
        int r0 = 0;
    L39:
        if (r0 >= r27) goto L41;
        int r31 = r2[r0];
        r28[r0] = new zzxr((zzde[]) zzgd.zzP(r3[r0], r31));
        r11[r0] = (int[][]) zzgd.zzP(r11[r0], r31);
        r29[r0] = r17[r0].zzU();
        r30[r0] = r17[r0].zzb();
        r0 = r0 + 1;
        r27 = 2;
        goto L39
    L41:
        int r32 = r2[2];
        zzzi r33 = new zzzi(r29, r30, r28, r13, r11, new zzxr((zzde[]) zzgd.zzP(r3[2], r32)));
        Pair r34 = zzd(r33, r11, r13, r19, r20);
        zzzk[] r35 = (zzzk[]) r34.second;
        List[] r36 = new List[r35.length];
        int r37 = 0;
    L43:
        if (r37 >= r35.length) goto L49;
        zzzk r38 = r35[r37];
        if (r38 == null) goto L47;
        zzgbc r39 = zzgbc.zzn(r38);
    L48:
        r36[r37] = r39;
        r37 = r37 + 1;
        goto L43
    L47:
        r39 = zzgbc.zzm();
        goto L48
    L49:
        zzgaz r40 = new zzgaz();
        int r41 = 0;
    L51:
        if (r41 >= 2) goto L75;
        zzxr r42 = r33.zzd(r41);
        List r43 = r36[r41];
        int r44 = 0;
    L54:
        if (r44 >= r42.zzc) goto L74;
        zzde r112 = r42.zzb(r44);
        if (r33.zza(r41, r44, false) == 0) goto L58;
        boolean r113 = true;
    L59:
        int r114 = r112.zzb;
        int[] r115 = new int[r114];
        boolean[] r116 = new boolean[r114];
        int r117 = 0;
    L61:
        if (r117 >= r112.zzb) goto L73;
        r115[r117] = r33.zzb(r41, r44, r117) & 7;
        int r118 = 0;
    L64:
        if (r118 >= r43.size()) goto L71;
        zzzk r45 = (zzzk) r43.get(r118);
        if (r45.zze().equals(r112) == false) goto L70;
        if (r45.zzb(r117) == (-1)) goto L70;
        boolean r46 = true;
    L72:
        r116[r117] = r46;
        r117 = r117 + 1;
    L70:
        r118 = r118 + 1;
        goto L64
    L71:
        r46 = false;
        goto L72
    L73:
        r40.zzf(new zzdo(r112, r113, r115, r116));
        r44 = r44 + 1;
        goto L54
    L58:
        r113 = false;
        goto L59
    L74:
        r41 = r41 + 1;
        goto L51
    L75:
        zzxr r47 = r33.zze();
        int r119 = 0;
    L77:
        if (r119 >= r47.zzc) goto L79;
        zzde r48 = r47.zzb(r119);
        int[] r49 = new int[r48.zzb];
        Arrays.fill(r49, 0);
        r40.zzf(new zzdo(r48, false, r49, new boolean[r48.zzb]));
        r119 = r119 + 1;
        goto L77
    L79:
        zzdp r50 = new zzdp(r40.zzi());
        return new zzzn((zzmq[]) r34.first, (zzzg[]) r34.second, r50, r33);
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzq(@Nullable Object r1) {
        this.zza = (zzzi) r1;
    }
}
