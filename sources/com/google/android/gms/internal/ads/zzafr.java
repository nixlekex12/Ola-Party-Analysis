package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzafr implements zzafj {
    public final zzgbc zza;
    private final int zzb;

    private zzafr(int r1, zzgbc r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    public static zzafr zzc(int r16, zzfu r17) {
        zzgaz r1 = new zzgaz();
        int r2 = r17.zze();
        int r3 = -2;
    L4:
        if (r17.zzb() <= 8) goto L73;
        int r4 = r17.zzi();
        int r6 = r17.zzd() + r17.zzi();
        r17.zzJ(r6);
        zzafj r9 = null;
        if (r4 != 1414744396) goto L8;
        r9 = zzc(r17.zzi(), r17);
    L57:
        if (r9 == null) goto L71;
        if (r9.zza() != 1752331379) goto L70;
        int r5 = ((zzafp) r9).zza;
        if (r5 != 1935960438) goto L63;
        r3 = 2;
        goto L70
    L63:
        if (r5 != 1935963489) goto L65;
        r3 = 1;
        goto L70
    L65:
        if (r5 == 1937012852) goto L67;
        zzfk.zzf("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(r5))));
        r3 = -1;
        goto L70
    L67:
        r3 = 3;
    L70:
        r1.zzf(r9);
    L71:
        r17.zzK(r6);
        r17.zzJ(r2);
        goto L4
    L8:
        switch(r4) {
            case 1718776947: goto L14;
            case 1751742049: goto L12;
            case 1752331379: goto L11;
            case 1852994675: goto L10;
            default: goto L57;
        };
    L10:
        r9 = zzaft.zzb(r17);
        goto L57
    L11:
        r9 = zzafp.zzb(r17);
        goto L57
    L12:
        r9 = zzafo.zzb(r17);
        goto L57
    L14:
        if (r3 != 2) goto L27;
        r17.zzL(4);
        int r10 = r17.zzi();
        int r11 = r17.zzi();
        r17.zzL(4);
        int r7 = r17.zzi();
        switch(r7) {
            case 808802372: goto L22;
            case 826496577: goto L21;
            case 828601953: goto L21;
            case 842289229: goto L20;
            case 859066445: goto L19;
            case 875967048: goto L21;
            case 877677894: goto L22;
            case 1145656883: goto L22;
            case 1145656920: goto L22;
            case 1196444237: goto L18;
            case 1482049860: goto L22;
            case 1684633208: goto L22;
            case 1735420525: goto L18;
            case 2021026148: goto L22;
            default: goto L17;
        };
    L17:
        String r12 = null;
    L23:
        if (r12 != null) goto L26;
        StringBuilder r13 = new StringBuilder();
        String r14 = "Ignoring track with unsupported compression ";
    L25:
        r13.append(r14);
        r13.append(r7);
        String r8 = r13.toString();
    L56:
        zzfk.zzf("StreamFormatChunk", r8);
        goto L57
    L26:
        zzal r15 = new zzal();
        r15.zzac(r10);
        r15.zzI(r11);
        r15.zzX(r12);
        r9 = new zzafs(r15.zzad());
        goto L57
    L18:
        r12 = "video/mjpeg";
        goto L23
    L19:
        r12 = "video/mp43";
        goto L23
    L20:
        r12 = "video/mp42";
        goto L23
    L21:
        r12 = "video/avc";
        goto L23
    L22:
        r12 = "video/mp4v-es";
        goto L23
    L27:
        if (r3 != 1) goto L55;
        r7 = r17.zzk();
        if (r7 != 1) goto L31;
        String r18 = "audio/raw";
    L44:
        if (r18 != null) goto L46;
        r13 = new StringBuilder();
        r14 = "Ignoring track with unsupported format tag ";
        goto L25
    L46:
        int r19 = r17.zzk();
        int r20 = r17.zzi();
        r17.zzL(6);
        int r21 = zzgd.zzl(r17.zzq());
        int r110 = r17.zzk();
        byte[] r111 = new byte[r110];
        r17.zzG(r111, 0, r110);
        zzal r112 = new zzal();
        r112.zzX(r18);
        r112.zzy(r19);
        r112.zzY(r20);
        if ("audio/raw".equals(r18) == false) goto L51;
        if (r21 == 0) goto L51;
        r112.zzR(r21);
    L51:
        if ("audio/mp4a-latm".equals(r18) == false) goto L54;
        if (r110 <= 0) goto L54;
        r112.zzL(zzgbc.zzn(r111));
    L54:
        r9 = new zzafs(r112.zzad());
        goto L57
    L31:
        if (r7 != 85) goto L33;
        r18 = "audio/mpeg";
        goto L44
    L33:
        if (r7 != 255) goto L35;
        r18 = "audio/mp4a-latm";
        goto L44
    L35:
        if (r7 != 8192) goto L37;
        r18 = "audio/ac3";
        goto L44
    L37:
        if (r7 == 8193) goto L39;
        r18 = null;
        goto L44
    L39:
        r18 = "audio/vnd.dts";
        goto L44
    L55:
        r8 = "Ignoring strf box for unsupported track type: ".concat(zzgd.zzC(r3));
        goto L56
    L73:
        return new zzafr(r16, r1.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return this.zzb;
    }

    @Nullable
    public final zzafj zzb(Class r6) {
        zzgbc r0 = this.zza;
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L7;
        zzafj r3 = (zzafj) r0.get(r2);
        r2 = r2 + 1;
        if (r3.getClass() != r6) goto L3;
        return r3;
    L7:
        return null;
    }
}
