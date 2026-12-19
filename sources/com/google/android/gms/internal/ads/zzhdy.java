package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdy extends zzhac {
    static final int[] zza = null;
    private final int zzc;
    private final zzhac zzd;
    private final zzhac zze;
    private final int zzf;
    private final int zzg;

    static {
        zza = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    private zzhdy(zzhac r3, zzhac r4) {
        this.zzd = r3;
        this.zze = r4;
        int r0 = r3.zzd();
        this.zzf = r0;
        this.zzc = r0 + r4.zzd();
        this.zzg = Math.max(r3.zzf(), r4.zzf()) + 1;
    }

    /* synthetic */ zzhdy(zzhac r1, zzhac r2, zzhdx r3) {
        this(r1, r2);
    }

    static /* bridge */ /* synthetic */ zzhac zzC(zzhdy r0) {
        return r0.zze;
    }

    static zzhac zzD(zzhac r5, zzhac r6) {
        if (r6.zzd() != 0) goto L6;
        return r5;
    L6:
        if (r5.zzd() != 0) goto L8;
        return r6;
    L8:
        int r0 = r5.zzd() + r6.zzd();
        if (r0 >= 128) goto L13;
        return zzE(r5, r6);
    L13:
        if ((r5 instanceof zzhdy) == false) goto L26;
        zzhdy r2 = (zzhdy) r5;
        if ((r2.zze.zzd() + r6.zzd()) >= 128) goto L18;
        zzhac r7 = zzE(r2.zze, r6);
        return new zzhdy(r2.zzd, r7);
    L18:
        zzhac r1 = r2.zzd;
        zzhac r3 = r2.zze;
        if (r1.zzf() <= r3.zzf()) goto L26;
        if (r2.zzg <= r6.zzf()) goto L26;
        zzhdy r4 = new zzhdy(r2.zze, r6);
        return new zzhdy(r2.zzd, r4);
    L26:
        if (r0 < zzc(Math.max(r5.zzf(), r6.zzf()) + 1)) goto L30;
        return new zzhdy(r5, r6);
    L30:
        return zzhdu.zza(new zzhdu(null), r5, r6);
    }

    private static zzhac zzE(zzhac r4, zzhac r5) {
        int r0 = r4.zzd();
        int r1 = r5.zzd();
        byte[] r2 = new byte[r0 + r1];
        r4.zzA(r2, 0, 0, r0);
        r5.zzA(r2, 0, r0, r1);
        return new zzgzy(r2);
    }

    static int zzc(int r2) {
        int[] r0 = zza;
        int r1 = r0.length;
        if (r2 < 47) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r0[r2];
    }

    static /* bridge */ /* synthetic */ zzhac zzg(zzhdy r0) {
        return r0.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final boolean equals(Object r13) {
        if (r13 != this) goto L6;
        return true;
    L6:
        if ((r13 instanceof zzhac) == true) goto L8;
        return false;
    L8:
        zzhac r14 = (zzhac) r13;
        if (this.zzc == r14.zzd()) goto L12;
        return false;
    L12:
        if (this.zzc != 0) goto L14;
        return true;
    L14:
        int r1 = zzr();
        int r3 = r14.zzr();
        if (r1 == 0) goto L20;
        if (r3 == 0) goto L20;
        if (r1 == r3) goto L20;
        return false;
    L20:
        zzhdv r4 = null;
        zzhdw r2 = new zzhdw(this, r4);
        zzgzx r5 = r2.zza();
        zzhdw r6 = new zzhdw(r14, r4);
        zzgzx r15 = r6.zza();
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L21:
        int r10 = r5.zzd() - r7;
        int r11 = r15.zzd() - r8;
        int r12 = Math.min(r10, r11);
        if (r7 != 0) goto L24;
        boolean r16 = r5.zzg(r15, r8, r12);
    L25:
        if (r16 == false) goto L26;
        r9 = r9 + r12;
        int r17 = this.zzc;
        if (r9 >= r17) goto L29;
        if (r12 != r10) goto L35;
        r5 = r2.zza();
        r7 = 0;
    L36:
        if (r12 == r11) goto L37;
        r8 = r8 + r12;
        goto L21
    L37:
        r15 = r6.zza();
        r8 = 0;
        goto L21
    L35:
        r7 = r7 + r12;
        r5 = r5;
        goto L36
    L29:
        if (r9 != r17) goto L32;
        return true;
    L32:
        throw new IllegalStateException();
    L26:
        return false;
    L24:
        r16 = r15.zzg(r5, r7, r12);
        goto L25
    }

    @Override // com.google.android.gms.internal.ads.zzhac, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzhds(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final byte zza(int r2) {
        zzhac.zzz(r2, this.zzc);
        return zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    final byte zzb(int r3) {
        int r0 = this.zzf;
        if (r3 >= r0) goto L7;
        return this.zzd.zzb(r3);
    L7:
        return this.zze.zzb(r3 - r0);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final void zze(byte[] r3, int r4, int r5, int r6) {
        int r0 = r4 + r6;
        int r1 = this.zzf;
        if (r0 > r1) goto L6;
        this.zzd.zze(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r1) goto L9;
        this.zze.zze(r3, r4 - r1, r5, r6);
        return;
    L9:
        int r2 = r1 - r4;
        this.zzd.zze(r3, r4, r5, r2);
        this.zze.zze(r3, 0, r5 + r2, r6 - r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final boolean zzh() {
        int r0 = this.zzg;
        if (this.zzc < zzc(r0)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final int zzi(int r3, int r4, int r5) {
        int r0 = r4 + r5;
        int r1 = this.zzf;
        if (r0 <= r1) goto L5;
        if (r4 >= r1) goto L8;
        int r2 = r1 - r4;
        int r6 = this.zzd.zzi(r3, r4, r2);
        return this.zze.zzi(r6, 0, r5 - r2);
    L8:
        return this.zze.zzi(r3, r4 - r1, r5);
    L5:
        return this.zzd.zzi(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final int zzj(int r3, int r4, int r5) {
        int r0 = r4 + r5;
        int r1 = this.zzf;
        if (r0 <= r1) goto L5;
        if (r4 >= r1) goto L8;
        int r2 = r1 - r4;
        int r6 = this.zzd.zzj(r3, r4, r2);
        return this.zze.zzj(r6, 0, r5 - r2);
    L8:
        return this.zze.zzj(r3, r4 - r1, r5);
    L5:
        return this.zzd.zzj(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final zzhac zzk(int r4, int r5) {
        int r0 = zzhac.zzq(r4, r5, this.zzc);
        if (r0 != 0) goto L7;
        return zzhac.zzb;
    L7:
        if (r0 != this.zzc) goto L9;
        return this;
    L9:
        int r1 = this.zzf;
        if (r5 <= r1) goto L12;
        if (r4 < r1) goto L16;
        int r6 = r4 - r1;
        return this.zze.zzk(r6, r5 - r1);
    L16:
        zzhac r2 = this.zzd;
        return new zzhdy(r2.zzk(r4, r2.zzd()), this.zze.zzk(0, r5 - this.zzf));
    L12:
        return this.zzd.zzk(r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzhac
    public final zzham zzl() {
        ArrayList r0 = new ArrayList();
        Object[] r2 = 0;
        zzhdw r1 = new zzhdw(this, null);
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.zza().zzn());
        goto L4
    L6:
        int r3 = zzham.zzd;
        Iterator r4 = r0.iterator();
        int r5 = 0;
        int r6 = 0;
    L8:
        if (r4.hasNext() == false) goto L17;
        ByteBuffer r7 = (ByteBuffer) r4.next();
        r6 = r6 + r7.remaining();
        if (r7.hasArray() == true) goto L11;
        if (r7.isDirect() == true) goto L14;
        r5 = r5 | 4;
        goto L8
    L14:
        r5 = r5 | 2;
        goto L8
    L11:
        r5 = r5 | 1;
        goto L8
    L17:
        if (r5 != 2) goto L20;
        return new zzhag(r0, r6, true, r2 == true ? 1 : 0);
    L20:
        return zzham.zzI(new zzhce(r0), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final String zzm(Charset r3) {
        return new String(zzB(), r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final ByteBuffer zzn() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    final void zzo(zzgzq r2) throws IOException {
        this.zzd.zzo(r2);
        this.zze.zzo(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final boolean zzp() {
        zzhac r0 = this.zzd;
        zzhac r1 = this.zze;
        if (r1.zzj(r0.zzj(0, 0, this.zzf), 0, r1.zzd()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final zzgzv zzs() {
        return new zzhds(this);
    }
}
