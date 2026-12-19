package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhan implements zzhdr {
    private final zzham zza;
    private int zzb;
    private int zzc;
    private int zzd;

    private zzhan(zzham r2) {
        zzhcb.zzc(r2, "input");
        this.zza = r2;
        r2.zzc = this;
    }

    private final Object zzR(zzhdz r2, zzhay r3) throws IOException {
        Object r0 = r2.zze();
        zzT(r0, r2, r3);
        r2.zzf(r0);
        return r0;
    }

    private final Object zzS(zzhdz r2, zzhay r3) throws IOException {
        Object r0 = r2.zze();
        zzU(r0, r2, r3);
        r2.zzf(r0);
        return r0;
    }

    private final void zzT(Object r3, zzhdz r4, zzhay r5) throws IOException {
        int r0 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        r4.zzh(r3, this, r5);     // Catch: Throwable -> L9
        if (this.zzb != this.zzc) goto L8;
        this.zzc = r0;
        return;
    L8:
        throw zzhcd.zzg();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.zzc = r0;
        throw th;
    }

    private final void zzU(Object r4, zzhdz r5, zzhay r6) throws IOException {
        zzham r0 = this.zza;
        int r1 = r0.zzn();
        if (r0.zza >= r0.zzb) goto L7;
        int r2 = this.zza.zze(r1);
        this.zza.zza++;
        r5.zzh(r4, this, r6);
        this.zza.zzz(0);
        zzham r7 = this.zza;
        r7.zza--;
        r7.zzA(r2);
        return;
    L7:
        throw new zzhcd("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    private final void zzV(int r2) throws IOException {
        if (this.zza.zzd() != r2) goto L6;
        return;
    L6:
        throw zzhcd.zzj();
    }

    private final void zzW(int r2) throws IOException {
        if ((this.zzb & 7) != r2) goto L6;
        return;
    L6:
        throw zzhcd.zza();
    }

    private static final void zzX(int r0) throws IOException {
        if ((r0 & 3) != 0) goto L6;
        return;
    L6:
        throw zzhcd.zzg();
    }

    private static final void zzY(int r0) throws IOException {
        if ((r0 & 7) != 0) goto L6;
        return;
    L6:
        throw zzhcd.zzg();
    }

    public static zzhan zzq(zzham r1) {
        zzhan r0 = r1.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zzhan(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzA(List r3) throws IOException {
        if ((r3 instanceof zzhbp) == false) goto L20;
        zzhbp r0 = (zzhbp) r3;
        int r4 = this.zzb & 7;
        if (r4 == 0) goto L14;
        if (r4 != 2) goto L13;
        zzham r5 = this.zza;
        int r1 = r5.zzn();
        int r6 = r5.zzd() + r1;
    L8:
        r0.zzi(this.zza.zzf());
        if (this.zza.zzd() < r6) goto L8;
        zzV(r6);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzi(this.zza.zzf());
        if (this.zza.zzC() == true) goto L47;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L14;
    L35:
        this.zzd = r7;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r8 = this.zza;
        int r9 = r8.zzn();
        int r10 = r8.zzd() + r9;
    L24:
        r3.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r3.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r7 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzB(List r5) throws IOException {
        if ((r5 instanceof zzhbp) == false) goto L19;
        zzhbp r0 = (zzhbp) r5;
        int r6 = this.zzb & 7;
        if (r6 == 2) goto L15;
        if (r6 != 5) goto L14;
    L7:
        r0.zzi(this.zza.zzg());
        if (this.zza.zzC() == true) goto L34;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L7;
    L27:
        this.zzd = r7;
        return;
    L34:
        return;
    L14:
        throw zzhcd.zza();
    L15:
        int r8 = this.zza.zzn();
        zzX(r8);
        int r3 = this.zza.zzd() + r8;
    L16:
        r0.zzi(this.zza.zzg());
        if (this.zza.zzd() < r3) goto L16;
        return;
    L19:
        int r1 = this.zzb & 7;
        if (r1 == 2) goto L31;
        if (r1 != 5) goto L30;
    L22:
        r5.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzC() == true) goto L46;
        int r2 = this.zza.zzm();
        if (r2 == this.zzb) goto L22;
        r7 = r2;
        goto L27
    L46:
        return;
    L30:
        throw zzhcd.zza();
    L31:
        int r4 = this.zza.zzn();
        zzX(r4);
        int r9 = this.zza.zzd() + r4;
    L32:
        r5.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzd() < r9) goto L32;
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzC(List r5) throws IOException {
        if ((r5 instanceof zzhct) == false) goto L19;
        zzhct r0 = (zzhct) r5;
        int r6 = this.zzb & 7;
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.zza.zzn();
        zzY(r7);
        int r1 = this.zza.zzd() + r7;
    L8:
        r0.zzg(this.zza.zzo());
        if (this.zza.zzd() < r1) goto L8;
        return;
    L12:
        throw zzhcd.zza();
    L13:
        r0.zzg(this.zza.zzo());
        if (this.zza.zzC() == true) goto L46;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L13;
    L33:
        this.zzd = r8;
        return;
    L46:
        return;
    L19:
        int r2 = this.zzb & 7;
        if (r2 == 1) goto L28;
        if (r2 != 2) goto L27;
        int r3 = this.zza.zzn();
        zzY(r3);
        int r4 = this.zza.zzd() + r3;
    L23:
        r5.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzd() < r4) goto L23;
        return;
    L27:
        throw zzhcd.zza();
    L28:
        r5.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzC() == true) goto L48;
        int r9 = this.zza.zzm();
        if (r9 == this.zzb) goto L28;
        r8 = r9;
        goto L33
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzD(List r5) throws IOException {
        if ((r5 instanceof zzhbf) == false) goto L19;
        zzhbf r0 = (zzhbf) r5;
        int r6 = this.zzb & 7;
        if (r6 == 2) goto L15;
        if (r6 != 5) goto L14;
    L7:
        r0.zzh(this.zza.zzc());
        if (this.zza.zzC() == true) goto L34;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L7;
    L27:
        this.zzd = r7;
        return;
    L34:
        return;
    L14:
        throw zzhcd.zza();
    L15:
        int r8 = this.zza.zzn();
        zzX(r8);
        int r3 = this.zza.zzd() + r8;
    L16:
        r0.zzh(this.zza.zzc());
        if (this.zza.zzd() < r3) goto L16;
        return;
    L19:
        int r1 = this.zzb & 7;
        if (r1 == 2) goto L31;
        if (r1 != 5) goto L30;
    L22:
        r5.add(Float.valueOf(this.zza.zzc()));
        if (this.zza.zzC() == true) goto L46;
        int r2 = this.zza.zzm();
        if (r2 == this.zzb) goto L22;
        r7 = r2;
        goto L27
    L46:
        return;
    L30:
        throw zzhcd.zza();
    L31:
        int r4 = this.zza.zzn();
        zzX(r4);
        int r9 = this.zza.zzd() + r4;
    L32:
        r5.add(Float.valueOf(this.zza.zzc()));
        if (this.zza.zzd() < r9) goto L32;
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    @Deprecated
    public final void zzE(List r4, zzhdz r5, zzhay r6) throws IOException {
        int r0 = this.zzb;
        if ((r0 & 7) != 3) goto L14;
    L4:
        r4.add(zzR(r5, r6));
        if (this.zza.zzC() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r1 = this.zza.zzm();
        if (r1 == r0) goto L4;
        this.zzd = r1;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw zzhcd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzF(List r3) throws IOException {
        if ((r3 instanceof zzhbp) == false) goto L20;
        zzhbp r0 = (zzhbp) r3;
        int r4 = this.zzb & 7;
        if (r4 == 0) goto L14;
        if (r4 != 2) goto L13;
        zzham r5 = this.zza;
        int r1 = r5.zzn();
        int r6 = r5.zzd() + r1;
    L8:
        r0.zzi(this.zza.zzh());
        if (this.zza.zzd() < r6) goto L8;
        zzV(r6);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzi(this.zza.zzh());
        if (this.zza.zzC() == true) goto L47;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L14;
    L35:
        this.zzd = r7;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r8 = this.zza;
        int r9 = r8.zzn();
        int r10 = r8.zzd() + r9;
    L24:
        r3.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r3.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r7 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzG(List r4) throws IOException {
        if ((r4 instanceof zzhct) == false) goto L20;
        zzhct r0 = (zzhct) r4;
        int r5 = this.zzb & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzham r6 = this.zza;
        int r1 = r6.zzn();
        int r7 = r6.zzd() + r1;
    L8:
        r0.zzg(this.zza.zzp());
        if (this.zza.zzd() < r7) goto L8;
        zzV(r7);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzg(this.zza.zzp());
        if (this.zza.zzC() == true) goto L47;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L14;
    L35:
        this.zzd = r8;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r3 = this.zza;
        int r9 = r3.zzn();
        int r10 = r3.zzd() + r9;
    L24:
        r4.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r4.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r8 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzH(List r4, zzhdz r5, zzhay r6) throws IOException {
        int r0 = this.zzb;
        if ((r0 & 7) != 2) goto L14;
    L4:
        r4.add(zzS(r5, r6));
        if (this.zza.zzC() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r1 = this.zza.zzm();
        if (r1 == r0) goto L4;
        this.zzd = r1;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw zzhcd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzI(List r5) throws IOException {
        if ((r5 instanceof zzhbp) == false) goto L19;
        zzhbp r0 = (zzhbp) r5;
        int r6 = this.zzb & 7;
        if (r6 == 2) goto L15;
        if (r6 != 5) goto L14;
    L7:
        r0.zzi(this.zza.zzk());
        if (this.zza.zzC() == true) goto L34;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L7;
    L27:
        this.zzd = r7;
        return;
    L34:
        return;
    L14:
        throw zzhcd.zza();
    L15:
        int r8 = this.zza.zzn();
        zzX(r8);
        int r3 = this.zza.zzd() + r8;
    L16:
        r0.zzi(this.zza.zzk());
        if (this.zza.zzd() < r3) goto L16;
        return;
    L19:
        int r1 = this.zzb & 7;
        if (r1 == 2) goto L31;
        if (r1 != 5) goto L30;
    L22:
        r5.add(Integer.valueOf(this.zza.zzk()));
        if (this.zza.zzC() == true) goto L46;
        int r2 = this.zza.zzm();
        if (r2 == this.zzb) goto L22;
        r7 = r2;
        goto L27
    L46:
        return;
    L30:
        throw zzhcd.zza();
    L31:
        int r4 = this.zza.zzn();
        zzX(r4);
        int r9 = this.zza.zzd() + r4;
    L32:
        r5.add(Integer.valueOf(this.zza.zzk()));
        if (this.zza.zzd() < r9) goto L32;
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzJ(List r5) throws IOException {
        if ((r5 instanceof zzhct) == false) goto L19;
        zzhct r0 = (zzhct) r5;
        int r6 = this.zzb & 7;
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.zza.zzn();
        zzY(r7);
        int r1 = this.zza.zzd() + r7;
    L8:
        r0.zzg(this.zza.zzt());
        if (this.zza.zzd() < r1) goto L8;
        return;
    L12:
        throw zzhcd.zza();
    L13:
        r0.zzg(this.zza.zzt());
        if (this.zza.zzC() == true) goto L46;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L13;
    L33:
        this.zzd = r8;
        return;
    L46:
        return;
    L19:
        int r2 = this.zzb & 7;
        if (r2 == 1) goto L28;
        if (r2 != 2) goto L27;
        int r3 = this.zza.zzn();
        zzY(r3);
        int r4 = this.zza.zzd() + r3;
    L23:
        r5.add(Long.valueOf(this.zza.zzt()));
        if (this.zza.zzd() < r4) goto L23;
        return;
    L27:
        throw zzhcd.zza();
    L28:
        r5.add(Long.valueOf(this.zza.zzt()));
        if (this.zza.zzC() == true) goto L48;
        int r9 = this.zza.zzm();
        if (r9 == this.zzb) goto L28;
        r8 = r9;
        goto L33
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzK(List r3) throws IOException {
        if ((r3 instanceof zzhbp) == false) goto L20;
        zzhbp r0 = (zzhbp) r3;
        int r4 = this.zzb & 7;
        if (r4 == 0) goto L14;
        if (r4 != 2) goto L13;
        zzham r5 = this.zza;
        int r1 = r5.zzn();
        int r6 = r5.zzd() + r1;
    L8:
        r0.zzi(this.zza.zzl());
        if (this.zza.zzd() < r6) goto L8;
        zzV(r6);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzi(this.zza.zzl());
        if (this.zza.zzC() == true) goto L47;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L14;
    L35:
        this.zzd = r7;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r8 = this.zza;
        int r9 = r8.zzn();
        int r10 = r8.zzd() + r9;
    L24:
        r3.add(Integer.valueOf(this.zza.zzl()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r3.add(Integer.valueOf(this.zza.zzl()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r7 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzL(List r4) throws IOException {
        if ((r4 instanceof zzhct) == false) goto L20;
        zzhct r0 = (zzhct) r4;
        int r5 = this.zzb & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzham r6 = this.zza;
        int r1 = r6.zzn();
        int r7 = r6.zzd() + r1;
    L8:
        r0.zzg(this.zza.zzu());
        if (this.zza.zzd() < r7) goto L8;
        zzV(r7);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzg(this.zza.zzu());
        if (this.zza.zzC() == true) goto L47;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L14;
    L35:
        this.zzd = r8;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r3 = this.zza;
        int r9 = r3.zzn();
        int r10 = r3.zzd() + r9;
    L24:
        r4.add(Long.valueOf(this.zza.zzu()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r4.add(Long.valueOf(this.zza.zzu()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r8 = r11;
        goto L35
    }

    public final void zzM(List r3, boolean r4) throws IOException {
        if ((this.zzb & 7) != 2) goto L26;
        if ((r3 instanceof zzhcm) == false) goto L14;
        if (r4 == true) goto L14;
        zzhcm r5 = (zzhcm) r3;
    L9:
        r5.zzi(zzp());
        if (this.zza.zzC() == true) goto L19;
        int r6 = this.zza.zzm();
        if (r6 == this.zzb) goto L9;
    L23:
        this.zzd = r6;
        return;
    L19:
        return;
    L14:
        if (r4 == false) goto L16;
        String r0 = zzu();
    L17:
        r3.add(r0);
        if (this.zza.zzC() == true) goto L34;
        int r1 = this.zza.zzm();
        if (r1 == this.zzb) goto L14;
        r6 = r1;
        goto L23
    L34:
        return;
    L16:
        r0 = zzt();
        goto L17
    L26:
        throw zzhcd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzN(List r3) throws IOException {
        if ((r3 instanceof zzhbp) == false) goto L20;
        zzhbp r0 = (zzhbp) r3;
        int r4 = this.zzb & 7;
        if (r4 == 0) goto L14;
        if (r4 != 2) goto L13;
        zzham r5 = this.zza;
        int r1 = r5.zzn();
        int r6 = r5.zzd() + r1;
    L8:
        r0.zzi(this.zza.zzn());
        if (this.zza.zzd() < r6) goto L8;
        zzV(r6);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzi(this.zza.zzn());
        if (this.zza.zzC() == true) goto L47;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L14;
    L35:
        this.zzd = r7;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r8 = this.zza;
        int r9 = r8.zzn();
        int r10 = r8.zzd() + r9;
    L24:
        r3.add(Integer.valueOf(this.zza.zzn()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r3.add(Integer.valueOf(this.zza.zzn()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r7 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzO(List r4) throws IOException {
        if ((r4 instanceof zzhct) == false) goto L20;
        zzhct r0 = (zzhct) r4;
        int r5 = this.zzb & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzham r6 = this.zza;
        int r1 = r6.zzn();
        int r7 = r6.zzd() + r1;
    L8:
        r0.zzg(this.zza.zzv());
        if (this.zza.zzd() < r7) goto L8;
        zzV(r7);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzg(this.zza.zzv());
        if (this.zza.zzC() == true) goto L47;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L14;
    L35:
        this.zzd = r8;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r3 = this.zza;
        int r9 = r3.zzn();
        int r10 = r3.zzd() + r9;
    L24:
        r4.add(Long.valueOf(this.zza.zzv()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r4.add(Long.valueOf(this.zza.zzv()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r8 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final boolean zzP() throws IOException {
        zzW(0);
        return this.zza.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final boolean zzQ() throws IOException {
        if (this.zza.zzC() == true) goto L9;
        int r0 = this.zzb;
        if (r0 != this.zzc) goto L8;
        return false;
    L8:
        return this.zza.zzE(r0);
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final double zza() throws IOException {
        zzW(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final float zzb() throws IOException {
        zzW(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzc() throws IOException {
        int r0 = this.zzd;
        if (r0 == 0) goto L5;
        this.zzb = r0;
        this.zzd = 0;
    L6:
        if (r0 != 0) goto L8;
        return Integer.MAX_VALUE;
    L8:
        if (r0 != this.zzc) goto L11;
        return Integer.MAX_VALUE;
    L11:
        return r0 >>> 3;
    L5:
        r0 = this.zza.zzm();
        this.zzb = r0;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zze() throws IOException {
        zzW(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzf() throws IOException {
        zzW(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzg() throws IOException {
        zzW(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzh() throws IOException {
        zzW(5);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzi() throws IOException {
        zzW(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final int zzj() throws IOException {
        zzW(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final long zzk() throws IOException {
        zzW(1);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final long zzl() throws IOException {
        zzW(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final long zzm() throws IOException {
        zzW(1);
        return this.zza.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final long zzn() throws IOException {
        zzW(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final long zzo() throws IOException {
        zzW(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final zzhac zzp() throws IOException {
        zzW(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    @Deprecated
    public final Object zzr(Class r2, zzhay r3) throws IOException {
        zzW(3);
        return zzR(zzhdo.zza().zzb(r2), r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final Object zzs(Class r2, zzhay r3) throws IOException {
        zzW(2);
        return zzS(zzhdo.zza().zzb(r2), r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final String zzt() throws IOException {
        zzW(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final String zzu() throws IOException {
        zzW(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzv(Object r2, zzhdz r3, zzhay r4) throws IOException {
        zzW(3);
        zzT(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzw(Object r2, zzhdz r3, zzhay r4) throws IOException {
        zzW(2);
        zzU(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzx(List r3) throws IOException {
        if ((r3 instanceof zzgzp) == false) goto L20;
        zzgzp r0 = (zzgzp) r3;
        int r4 = this.zzb & 7;
        if (r4 == 0) goto L14;
        if (r4 != 2) goto L13;
        zzham r5 = this.zza;
        int r1 = r5.zzn();
        int r6 = r5.zzd() + r1;
    L8:
        r0.zzg(this.zza.zzD());
        if (this.zza.zzd() < r6) goto L8;
        zzV(r6);
        return;
    L13:
        throw zzhcd.zza();
    L14:
        r0.zzg(this.zza.zzD());
        if (this.zza.zzC() == true) goto L47;
        int r7 = this.zza.zzm();
        if (r7 == this.zzb) goto L14;
    L35:
        this.zzd = r7;
        return;
    L47:
        return;
    L20:
        int r2 = this.zzb & 7;
        if (r2 == 0) goto L30;
        if (r2 != 2) goto L29;
        zzham r8 = this.zza;
        int r9 = r8.zzn();
        int r10 = r8.zzd() + r9;
    L24:
        r3.add(Boolean.valueOf(this.zza.zzD()));
        if (this.zza.zzd() < r10) goto L24;
        zzV(r10);
        return;
    L29:
        throw zzhcd.zza();
    L30:
        r3.add(Boolean.valueOf(this.zza.zzD()));
        if (this.zza.zzC() == true) goto L48;
        int r11 = this.zza.zzm();
        if (r11 == this.zzb) goto L30;
        r7 = r11;
        goto L35
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzy(List r3) throws IOException {
        if ((this.zzb & 7) != 2) goto L12;
    L4:
        r3.add(zzp());
        if (this.zza.zzC() == true) goto L6;
        int r0 = this.zza.zzm();
        if (r0 == this.zzb) goto L4;
        this.zzd = r0;
        return;
    L6:
        return;
    L12:
        throw zzhcd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhdr
    public final void zzz(List r5) throws IOException {
        if ((r5 instanceof zzhav) == false) goto L19;
        zzhav r0 = (zzhav) r5;
        int r6 = this.zzb & 7;
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L12;
        int r7 = this.zza.zzn();
        zzY(r7);
        int r1 = this.zza.zzd() + r7;
    L8:
        r0.zzh(this.zza.zzb());
        if (this.zza.zzd() < r1) goto L8;
        return;
    L12:
        throw zzhcd.zza();
    L13:
        r0.zzh(this.zza.zzb());
        if (this.zza.zzC() == true) goto L46;
        int r8 = this.zza.zzm();
        if (r8 == this.zzb) goto L13;
    L33:
        this.zzd = r8;
        return;
    L46:
        return;
    L19:
        int r2 = this.zzb & 7;
        if (r2 == 1) goto L28;
        if (r2 != 2) goto L27;
        int r3 = this.zza.zzn();
        zzY(r3);
        int r4 = this.zza.zzd() + r3;
    L23:
        r5.add(Double.valueOf(this.zza.zzb()));
        if (this.zza.zzd() < r4) goto L23;
        return;
    L27:
        throw zzhcd.zza();
    L28:
        r5.add(Double.valueOf(this.zza.zzb()));
        if (this.zza.zzC() == true) goto L48;
        int r9 = this.zza.zzm();
        if (r9 == this.zzb) goto L28;
        r8 = r9;
        goto L33
    }
}
