package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzwd implements zzvm, zzvl {
    private final zzvm[] zza;
    private final IdentityHashMap zzb;
    private final ArrayList zzc;
    private final HashMap zzd;

    @Nullable
    private zzvl zze;

    @Nullable
    private zzxr zzf;
    private zzvm[] zzg;
    private zzxh zzh;
    private final zzuz zzi;

    public zzwd(zzuz r6, long[] r7, zzvm... r8) {
        this.zzi = r6;
        this.zza = r8;
        this.zzc = new ArrayList();
        this.zzd = new HashMap();
        this.zzh = new zzuy(zzgbc.zzm(), zzgbc.zzm());
        this.zzb = new IdentityHashMap();
        int r9 = 0;
        this.zzg = new zzvm[0];
    L4:
        if (r9 >= r8.length) goto L9;
        long r0 = r7[r9];
        if (r0 == 0) goto L8;
        this.zza[r9] = new zzxn(r8[r9], r0);
    L8:
        r9 = r9 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zza(long r4, zzmr r6) {
        zzvm[] r0 = this.zzg;
        if (r0.length <= 0) goto L5;
        zzvm r1 = r0[0];
    L7:
        return r1.zza(r4, r6);
    L5:
        r1 = this.zza[0];
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        return this.zzh.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzd() {
        zzvm[] r1 = this.zzg;
        int r2 = r1.length;
        long r7 = -9223372036854775807L;
        int r6 = 0;
    L3:
        if (r6 >= r2) goto L32;
        zzvm r9 = r1[r6];
        long r10 = r9.zzd();
        if (r10 == (-9223372036854775807L)) goto L25;
        if (r7 != (-9223372036854775807L)) goto L20;
        zzvm[] r8 = this.zzg;
        int r11 = r8.length;
        int r13 = 0;
    L9:
        if (r13 >= r11) goto L18;
        zzvm r14 = r8[r13];
        if (r14 == r9) goto L18;
        if (r14.zze(r10) != r10) goto L17;
        r13 = r13 + 1;
        goto L9
    L17:
        throw new IllegalStateException("Unexpected child seekToUs result.");
    L18:
        r7 = r10;
    L31:
        r6 = r6 + 1;
        goto L3
    L20:
        if (r10 == r7) goto L31;
        throw new IllegalStateException("Conflicting discontinuities.");
    L25:
        if (r7 == (-9223372036854775807L)) goto L31;
        if (r9.zze(r7) == r7) goto L31;
        throw new IllegalStateException("Unexpected child seekToUs result.");
    L32:
        return r7;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zze(long r5) {
        long r6 = this.zzg[0].zze(r5);
        int r0 = 1;
    L3:
        zzvm[] r1 = this.zzg;
        if (r0 >= r1.length) goto L10;
        if (r1[r0].zze(r6) != r6) goto L9;
        r0 = r0 + 1;
        goto L3
    L9:
        throw new IllegalStateException("Unexpected child seekToUs result.");
    L10:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final long zzf(zzzg[] r22, boolean[] r23, zzxf[] r24, boolean[] r25, long r26) {
        int r3 = r22.length;
        int[] r4 = new int[r3];
        int[] r5 = new int[r3];
        int r6 = 0;
    L3:
        int r7 = r22.length;
        Integer r8 = null;
        if (r6 >= r7) goto L18;
        zzxf r9 = r24[r6];
        if (r9 == null) goto L10;
        r8 = (Integer) this.zzb.get(r9);
    L10:
        if (r8 != null) goto L12;
        int r10 = -1;
    L13:
        r4[r6] = r10;
        zzzg r11 = r22[r6];
        if (r11 == null) goto L16;
        String r12 = r11.zze().zzc;
        r5[r6] = Integer.parseInt(r12.substring(0, r12.indexOf(":")));
    L17:
        r6 = r6 + 1;
        goto L3
    L16:
        r5[r6] = -1;
        goto L17
    L12:
        r10 = r8.intValue();
        goto L13
    L18:
        this.zzb.clear();
        zzxf[] r13 = new zzxf[r7];
        zzxf[] r15 = new zzxf[r7];
        zzzg[] r14 = new zzzg[r7];
        ArrayList r16 = new ArrayList(this.zza.length);
        long r17 = r26;
        int r18 = 0;
    L20:
        if (r18 >= this.zza.length) goto L57;
        int r19 = 0;
    L23:
        if (r19 >= r22.length) goto L33;
        if (r4[r19] != r18) goto L27;
        zzxf r110 = r24[r19];
    L28:
        r15[r19] = r110;
        if (r5[r19] != r18) goto L31;
        zzzg r111 = r22[r19];
        r111.getClass();
        zzde r20 = (zzde) this.zzd.get(r111.zze());
        r20.getClass();
        r14[r19] = new zzwc(r111, r20);
    L32:
        r19 = r19 + 1;
        goto L23
    L31:
        r14[r19] = null;
        goto L32
    L27:
        r110 = null;
        goto L28
    L33:
        ArrayList r21 = r16;
        zzzg[] r112 = r14;
        zzxf[] r27 = r15;
        long r113 = this.zza[r18].zzf(r14, r23, r15, r25, r17);
        if (r18 != 0) goto L37;
        r17 = r113;
    L38:
        int r114 = 0;
        boolean r115 = false;
    L40:
        if (r114 >= r22.length) goto L52;
        boolean r116 = true;
        if (r5[r114] != r18) goto L45;
        zzxf r117 = r27[r114];
        r117.getClass();
        r13[r114] = r117;
        this.zzb.put(r117, Integer.valueOf(r18));
        r115 = true;
    L51:
        r114 = r114 + 1;
        goto L40
    L45:
        if (r4[r114] != r18) goto L51;
        if (r27[r114] == null) goto L50;
        r116 = false;
    L50:
        zzeq.zzf(r116);
        goto L51
    L52:
        if (r115 == false) goto L54;
        r21.add(this.zza[r18]);
    L54:
        r18 = r18 + 1;
        r16 = r21;
        r14 = r112;
        r15 = r27;
        goto L20
    L37:
        if (r113 == r17) goto L38;
        throw new IllegalStateException("Children enabled at different positions.");
    L57:
        ArrayList r28 = r16;
        System.arraycopy(r13, 0, r24, 0, r7);
        this.zzg = (zzvm[]) r28.toArray(new zzvm[0]);
        this.zzh = new zzuy(r28, zzgbs.zzb(r28, new zzwb()));
        return r17;
    }

    @Override // com.google.android.gms.internal.ads.zzxg
    public final /* bridge */ /* synthetic */ void zzg(zzxh r1) {
        zzvm r2 = (zzvm) r1;
        zzvl r3 = this.zze;
        r3.getClass();
        r3.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final zzxr zzh() {
        zzxr r0 = this.zzf;
        r0.getClass();
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzvl
    public final void zzi(zzvm r14) {
        this.zzc.remove(r14);
        if (this.zzc.isEmpty() == true) goto L5;
        return;
    L5:
        zzvm[] r15 = this.zza;
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r15.length) goto L9;
        r2 = r2 + r15[r1].zzh().zzc;
        r1 = r1 + 1;
        goto L7
    L9:
        zzde[] r16 = new zzde[r2];
        int r3 = 0;
        int r4 = 0;
    L10:
        zzvm[] r5 = this.zza;
        if (r3 >= r5.length) goto L23;
        zzxr r6 = r5[r3].zzh();
        int r7 = r6.zzc;
        int r8 = 0;
    L13:
        if (r8 >= r7) goto L22;
        zzde r9 = r6.zzb(r8);
        zzan[] r10 = new zzan[r9.zzb];
        int r11 = 0;
    L16:
        if (r11 >= r9.zzb) goto L21;
        zzan r12 = r9.zzb(r11);
        zzal r13 = r12.zzb();
        String r17 = r12.zzb;
        if (r17 != null) goto L20;
        r17 = "";
    L20:
        r13.zzK(r3 + ":" + r17);
        r10[r11] = r13.zzad();
        r11 = r11 + 1;
        goto L16
    L21:
        zzde r18 = new zzde(r3 + ":" + r9.zzc, r10);
        this.zzd.put(r18, r9);
        r16[r4] = r18;
        r8 = r8 + 1;
        r4 = r4 + 1;
        goto L13
    L22:
        r3 = r3 + 1;
        goto L10
    L23:
        this.zzf = new zzxr(r16);
        zzvl r19 = this.zze;
        r19.getClass();
        r19.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzj(long r5, boolean r7) {
        zzvm[] r8 = this.zzg;
        int r0 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r8[r2].zzj(r5, false);
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzk() throws IOException {
        int r0 = 0;
    L3:
        zzvm[] r1 = this.zza;
        if (r0 >= r1.length) goto L6;
        r1[r0].zzk();
        r0 = r0 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzvm
    public final void zzl(zzvl r3, long r4) {
        this.zze = r3;
        Collections.addAll(this.zzc, this.zza);
        int r5 = 0;
    L3:
        zzvm[] r0 = this.zza;
        if (r5 >= r0.length) goto L6;
        r0[r5].zzl(this, r4);
        r5 = r5 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r2) {
        this.zzh.zzm(r2);
    }

    public final zzvm zzn(int r2) {
        zzvm r3 = this.zza[r2];
        if ((r3 instanceof zzxn) == true) goto L5;
        return r3;
    L5:
        return ((zzxn) r3).zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r5) {
        if (this.zzc.isEmpty() == true) goto L9;
        int r0 = this.zzc.size();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L7;
        ((zzvm) this.zzc.get(r2)).zzo(r5);
        r2 = r2 + 1;
        goto L5
    L7:
        return false;
    L9:
        return this.zzh.zzo(r5);
    }

    @Override // com.google.android.gms.internal.ads.zzvm, com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        return this.zzh.zzp();
    }
}
