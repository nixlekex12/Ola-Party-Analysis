package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzzd extends zzza {
    private final boolean zze;
    private final zzys zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final boolean zzp;
    private final boolean zzq;
    private final int zzr;

    public zzzd(int r5, zzde r6, int r7, zzys r8, int r9, int r10, boolean r11) {
        super(r5, r6, r7);
        this.zzf = r8;
        int r12 = 1;
        if (true == r8.zzK) goto L5;
        int r13 = 16;
    L7:
        if (r11 == false) goto L13;
        zzan r0 = this.zzd;
        int r1 = r0.zzs;
        float r2 = r0.zzu;
        if (r2 != (-1.0f)) goto L11;
    L12:
        boolean r3 = true;
    L14:
        this.zze = r3;
        if (r11 == false) goto L30;
        zzan r14 = this.zzd;
        int r4 = r14.zzs;
        if (r4 == (-1)) goto L19;
        if (r4 < 0) goto L30;
    L19:
        int r15 = r14.zzt;
        if (r15 == (-1)) goto L22;
        if (r15 < 0) goto L30;
    L22:
        float r16 = r14.zzu;
        if (r16 != (-1.0f)) goto L25;
    L26:
        int r17 = r14.zzj;
        if (r17 == (-1)) goto L29;
        if (r17 < 0) goto L30;
    L29:
        boolean r18 = true;
    L31:
        this.zzg = r18;
        this.zzh = zzze.zzo(r9, false);
        zzan r19 = this.zzd;
        float r20 = r19.zzu;
        if (r20 != (-1.0f)) goto L34;
    L36:
        boolean r21 = false;
    L37:
        this.zzi = r21;
        this.zzj = r19.zzj;
        this.zzk = r19.zza();
        this.zzm = zzze.zzb(this.zzd.zzg, 0);
        int r22 = this.zzd.zzg;
        if (r22 != 0) goto L40;
    L43:
        boolean r23 = true;
    L44:
        this.zzn = r23;
        int r24 = 0;
    L46:
        if (r24 >= r8.zzo.size()) goto L53;
        String r110 = this.zzd.zzn;
        if (r110 == null) goto L52;
        if (r110.equals(r8.zzo.get(r24)) == false) goto L52;
    L54:
        this.zzl = r24;
        if ((r9 & 384) != 128) goto L57;
        boolean r25 = true;
    L58:
        this.zzp = r25;
        if ((r9 & 64) != 64) goto L61;
        boolean r26 = true;
    L62:
        this.zzq = r26;
        zzan r27 = this.zzd;
        String r28 = r27.zzn;
        int r111 = 4;
        if (r28 != null) goto L66;
    L64:
        r111 = 0;
    L94:
        this.zzr = r111;
        if ((r27.zzg & 16384) == 0) goto L97;
    L96:
        r12 = 0;
    L115:
        this.zzo = r12;
        return;
    L97:
        zzys r29 = this.zzf;
        if (zzze.zzo(r9, r29.zzT) == false) goto L96;
        boolean r112 = this.zze;
        if (r112 == true) goto L106;
        if (r29.zzI == false) goto L96;
    L106:
        if (zzze.zzo(r9, false) == false) goto L115;
        if (this.zzg == false) goto L115;
        if (r112 == false) goto L115;
        if (r27.zzj == (-1)) goto L115;
        if ((r13 & r9) == 0) goto L115;
        r12 = 2;
        goto L115
    L66:
        switch(r28.hashCode()) {
            case -1851077871: goto L81;
            case -1662735862: goto L78;
            case -1662541442: goto L75;
            case 1331836730: goto L72;
            case 1599127257: goto L69;
            default: goto L83;
        };
    L83:
        byte r30 = -1;
    L84:
        if (r30 == 0) goto L93;
        if (r30 == 1) goto L94;
        if (r30 == 2) goto L92;
        if (r30 == 3) goto L91;
        if (r30 != 4) goto L64;
        r111 = 1;
        goto L94
    L91:
        r111 = 2;
        goto L94
    L92:
        r111 = 3;
        goto L94
    L93:
        r111 = 5;
        goto L94
    L69:
        if (r28.equals("video/x-vnd.on2.vp9") == false) goto L83;
        r30 = 3;
        goto L84
    L72:
        if (r28.equals("video/avc") == false) goto L83;
        r30 = 4;
        goto L84
    L75:
        if (r28.equals("video/hevc") == false) goto L83;
        r30 = 2;
        goto L84
    L78:
        if (r28.equals("video/av01") == false) goto L83;
        r30 = 1;
        goto L84
    L81:
        if (r28.equals("video/dolby-vision") == false) goto L83;
        r30 = 0;
        goto L84
    L61:
        r26 = false;
        goto L62
    L57:
        r25 = false;
    L52:
        r24 = r24 + 1;
        goto L46
    L53:
        r24 = Integer.MAX_VALUE;
        goto L54
    L40:
        if ((r22 & 1) != 0) goto L43;
        r23 = false;
        goto L44
    L34:
        if (r20 < 10.0f) goto L36;
        r21 = true;
        goto L37
    L25:
        if (r16 >= 0.0f) goto L26;
    L30:
        r18 = false;
        goto L31
    L11:
        if (r2 <= 2.1474836E9f) goto L12;
    L13:
        r3 = false;
        goto L14
    L5:
        r13 = 24;
        goto L7
    }

    public static /* synthetic */ int zza(zzzd r4, zzzd r5) {
        if (r4.zze == true) goto L5;
    L7:
        zzgcn r0 = zzze.zzg().zza();
    L8:
        zzgar r1 = zzgar.zzk();
        boolean r2 = r4.zzf.zzB;
        return r1.zzd(Integer.valueOf(r4.zzk), Integer.valueOf(r5.zzk), r0).zzd(Integer.valueOf(r4.zzj), Integer.valueOf(r5.zzj), r0).zza();
    L5:
        if (r4.zzh == false) goto L7;
        r0 = zzze.zzg();
        goto L8
    }

    public static /* synthetic */ int zzd(zzzd r4, zzzd r5) {
        zzgar r0 = zzgar.zzk().zze(r4.zzh, r5.zzh).zzb(r4.zzm, r5.zzm).zze(r4.zzn, r5.zzn).zze(r4.zzi, r5.zzi).zze(r4.zze, r5.zze).zze(r4.zzg, r5.zzg).zzd(Integer.valueOf(r4.zzl), Integer.valueOf(r5.zzl), zzgcn.zzc().zza());
        boolean r1 = r4.zzp;
        zzgar r2 = r0.zze(r1, r5.zzp);
        boolean r3 = r4.zzq;
        zzgar r6 = r2.zze(r3, r5.zzq);
        if (r1 == false) goto L7;
        if (r3 == false) goto L7;
        r6 = r6.zzb(r4.zzr, r5.zzr);
    L7:
        return r6.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final int zzb() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final /* bridge */ /* synthetic */ boolean zzc(zzza r3) {
        zzzd r4 = (zzzd) r3;
        if (zzgd.zzG(this.zzd.zzn, r4.zzd.zzn) == false) goto L10;
        boolean r0 = this.zzf.zzL;
        if (this.zzp == r4.zzp) goto L7;
        return false;
    L7:
        if (this.zzq != r4.zzq) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }
}
