package com.google.android.gms.internal.ads;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.db0;

/* JADX INFO: loaded from: classes3.dex */
final class zzyl extends zzza implements Comparable {
    private final int zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final zzys zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;

    /* JADX WARN: Multi-variable type inference failed */
    public zzyl(int r5, zzde r6, int r7, zzys r8, int r9, boolean r10, zzfyh r11, int r12) {
        super(r5, r6, r7);
        this.zzh = r8;
        int r13 = 1;
        if (true == r8.zzR) goto L5;
        int r14 = 16;
    L6:
        this.zzg = zzze.zzh(this.zzd.zze);
        this.zzi = zzze.zzo(r9, false);
        int r0 = 0;
    L7:
        int r2 = Integer.MAX_VALUE;
        if (r0 >= r8.zzq.size()) goto L13;
        int r1 = zzze.zzc(this.zzd, (String) r8.zzq.get(r0), false);
        if (r1 > 0) goto L14;
        r0 = r0 + 1;
    L14:
        this.zzk = r0;
        this.zzj = r1;
        this.zzl = zzze.zzb(this.zzd.zzg, 0);
        zzan r3 = this.zzd;
        int r4 = r3.zzg;
        if (r4 != 0) goto L17;
    L20:
        boolean r15 = true;
    L21:
        this.zzm = r15;
        if (1 == (r3.zzf & 1)) goto L24;
        boolean r16 = false;
    L25:
        this.zzp = r16;
        this.zzq = r3.zzA;
        this.zzr = r3.zzB;
        this.zzs = r3.zzj;
        this.zzf = r11.zza(r3);
        Configuration r17 = Resources.getSystem().getConfiguration();
        if (zzgd.zza < 24) goto L28;
        String[] r18 = db0.a(androidx.appcompat.app.d.a(r17)).split(",", -1);
    L29:
        int r19 = 0;
    L31:
        if (r19 >= r18.length) goto L33;
        r18[r19] = zzgd.zzD(r18[r19]);
        r19 = r19 + 1;
        goto L31
    L33:
        int r110 = 0;
    L35:
        if (r110 >= r18.length) goto L40;
        int r20 = zzze.zzc(this.zzd, r18[r110], false);
        if (r20 > 0) goto L41;
        r110 = r110 + 1;
    L41:
        this.zzn = r110;
        this.zzo = r20;
        int r21 = 0;
    L43:
        if (r21 >= r8.zzu.size()) goto L50;
        String r111 = this.zzd.zzn;
        if (r111 == null) goto L49;
        if (r111.equals(r8.zzu.get(r21)) == false) goto L49;
        r2 = r21;
    L49:
        r21 = r21 + 1;
    L50:
        this.zzt = r2;
        if ((r9 & 384) != 128) goto L53;
        boolean r22 = true;
    L54:
        this.zzu = r22;
        if ((r9 & 64) != 64) goto L57;
        boolean r23 = true;
    L58:
        this.zzv = r23;
        zzys r24 = this.zzh;
        if (zzze.zzo(r9, r24.zzT) == true) goto L61;
    L60:
        r13 = 0;
    L77:
        this.zze = r13;
        return;
    L61:
        boolean r25 = this.zzf;
        if (r25 == true) goto L67;
        if (r24.zzM == false) goto L60;
    L67:
        if (zzze.zzo(r9, false) == false) goto L77;
        if (r25 == false) goto L77;
        if (this.zzd.zzj == (-1)) goto L77;
        if (r24.zzV == true) goto L75;
        if (r10 == true) goto L77;
    L75:
        if ((r14 & r9) == 0) goto L77;
        r13 = 2;
        goto L77
    L57:
        r23 = false;
        goto L58
    L53:
        r22 = false;
        goto L54
    L40:
        r110 = Integer.MAX_VALUE;
        r20 = 0;
        goto L41
    L28:
        r18 = new String[]{r17.locale.toLanguageTag()};
        goto L29
    L24:
        r16 = true;
        goto L25
    L17:
        if ((r4 & 1) != 0) goto L20;
        r15 = false;
        goto L21
    L13:
        r0 = Integer.MAX_VALUE;
        r1 = 0;
        goto L14
    L5:
        r14 = 24;
        goto L6
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzyl) r1);
    }

    public final int zza(zzyl r6) {
        if (this.zzf == true) goto L5;
    L7:
        zzgcn r0 = zzze.zzg().zza();
    L8:
        boolean r1 = this.zzi;
        zzgar r2 = zzgar.zzk().zze(r1, r6.zzi).zzd(Integer.valueOf(this.zzk), Integer.valueOf(r6.zzk), zzgcn.zzc().zza()).zzb(this.zzj, r6.zzj).zzb(this.zzl, r6.zzl).zze(this.zzp, r6.zzp).zze(this.zzm, r6.zzm).zzd(Integer.valueOf(this.zzn), Integer.valueOf(r6.zzn), zzgcn.zzc().zza()).zzb(this.zzo, r6.zzo).zze(this.zzf, r6.zzf).zzd(Integer.valueOf(this.zzt), Integer.valueOf(r6.zzt), zzgcn.zzc().zza());
        boolean r3 = this.zzh.zzB;
        zzgar r4 = r2.zze(this.zzu, r6.zzu).zze(this.zzv, r6.zzv).zzd(Integer.valueOf(this.zzq), Integer.valueOf(r6.zzq), r0).zzd(Integer.valueOf(this.zzr), Integer.valueOf(r6.zzr), r0);
        if (zzgd.zzG(this.zzg, r6.zzg) == false) goto L12;
        r4 = r4.zzd(Integer.valueOf(this.zzs), Integer.valueOf(r6.zzs), r0);
    L12:
        return r4.zza();
    L5:
        if (this.zzi == false) goto L7;
        r0 = zzze.zzg();
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final /* bridge */ /* synthetic */ boolean zzc(zzza r6) {
        zzyl r7 = (zzyl) r6;
        boolean r0 = this.zzh.zzP;
        zzan r1 = this.zzd;
        int r2 = r1.zzA;
        if (r2 == (-1)) goto L20;
        zzan r3 = r7.zzd;
        if (r2 != r3.zzA) goto L22;
        String r4 = r1.zzn;
        if (r4 != null) goto L9;
        return false;
    L9:
        if (TextUtils.equals(r4, r3.zzn) == false) goto L24;
        boolean r5 = this.zzh.zzO;
        int r8 = this.zzd.zzB;
        if (r8 != (-1)) goto L13;
        return false;
    L13:
        if (r8 == r7.zzd.zzB) goto L15;
        return false;
    L15:
        if (this.zzu == r7.zzu) goto L17;
        return false;
    L17:
        if (this.zzv != r7.zzv) goto L28;
        return true;
    L28:
        return false;
    L24:
        return false;
    L22:
        return false;
    L20:
        return false;
    }
}
