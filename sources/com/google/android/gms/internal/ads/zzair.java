package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
final class zzair implements zzait {
    private final byte[] zza;
    private final ArrayDeque zzb;
    private final zzaja zzc;
    private zzais zzd;
    private int zze;
    private int zzf;
    private long zzg;

    public zzair() {
        this.zza = new byte[8];
        this.zzb = new ArrayDeque();
        this.zzc = new zzaja();
    }

    private final long zzd(zzadv r7, int r8) throws IOException {
        int r1 = 0;
        ((zzadi) r7).zzn(this.zza, 0, r8, false);
        long r2 = 0;
    L3:
        if (r1 >= r8) goto L5;
        r2 = (r2 << 8) | ((long) (this.zza[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void zza(zzais r1) {
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final boolean zzc(zzadv r14) throws IOException {
        zzeq.zzb(this.zzd);
    L3:
        zzaiq r0 = (zzaiq) this.zzb.peek();
        if (r0 != null) goto L6;
    L10:
        int r1 = this.zze;
        if (r1 != 0) goto L32;
        long r4 = this.zzc.zzd(r14, true, false, 4);
        if (r4 != (-2)) goto L29;
        r14.zzj();
    L15:
        zzadi r5 = (zzadi) r14;
        r5.zzm(this.zza, 0, 4, false);
        int r2 = zzaja.zzb(this.zza[0]);
        if (r2 == (-1)) goto L27;
        if (r2 > 4) goto L27;
        int r6 = (int) zzaja.zzc(this.zza, r2, false);
        zzaiy r7 = ((zzaiw) this.zzd).zza;
        if (r6 == 357149030) goto L26;
        if (r6 == 524531317) goto L26;
        if (r6 == 475249515) goto L26;
        if (r6 != 374648427) goto L27;
        r6 = 374648427;
    L26:
        r5.zzo(r2, false);
        r4 = r6;
    L27:
        r5.zzo(1, false);
    L29:
        if (r4 == (-1)) goto L30;
        this.zzf = (int) r4;
        this.zze = 1;
    L33:
        this.zzg = this.zzc.zzd(r14, false, true, 8);
        this.zze = 2;
    L34:
        zzais r3 = this.zzd;
        int r8 = this.zzf;
        zzaiw r9 = (zzaiw) r3;
        zzaiy r10 = r9.zza;
        switch(r8) {
            case 131: goto L69;
            case 134: goto L54;
            case 136: goto L69;
            case 155: goto L69;
            case 159: goto L69;
            case 160: goto L52;
            case 161: goto L50;
            case 163: goto L50;
            case 165: goto L50;
            case 166: goto L52;
            case 174: goto L52;
            case 176: goto L69;
            case 179: goto L69;
            case 181: goto L37;
            case 183: goto L52;
            case 186: goto L69;
            case 187: goto L52;
            case 215: goto L69;
            case 224: goto L52;
            case 225: goto L52;
            case 231: goto L69;
            case 238: goto L69;
            case 241: goto L69;
            case 251: goto L69;
            case 16868: goto L52;
            case 16871: goto L69;
            case 16877: goto L50;
            case 16980: goto L69;
            case 16981: goto L50;
            case 17026: goto L54;
            case 17029: goto L69;
            case 17143: goto L69;
            case 17545: goto L37;
            case 18401: goto L69;
            case 18402: goto L50;
            case 18407: goto L52;
            case 18408: goto L69;
            case 19899: goto L52;
            case 20529: goto L69;
            case 20530: goto L69;
            case 20532: goto L52;
            case 20533: goto L52;
            case 21358: goto L54;
            case 21419: goto L50;
            case 21420: goto L69;
            case 21432: goto L69;
            case 21680: goto L69;
            case 21682: goto L69;
            case 21690: goto L69;
            case 21930: goto L69;
            case 21936: goto L52;
            case 21938: goto L69;
            case 21945: goto L69;
            case 21946: goto L69;
            case 21947: goto L69;
            case 21948: goto L69;
            case 21949: goto L69;
            case 21968: goto L52;
            case 21969: goto L37;
            case 21970: goto L37;
            case 21971: goto L37;
            case 21972: goto L37;
            case 21973: goto L37;
            case 21974: goto L37;
            case 21975: goto L37;
            case 21976: goto L37;
            case 21977: goto L37;
            case 21978: goto L37;
            case 21998: goto L69;
            case 22186: goto L69;
            case 22203: goto L69;
            case 25152: goto L52;
            case 25188: goto L69;
            case 25506: goto L50;
            case 28032: goto L52;
            case 30113: goto L52;
            case 30114: goto L69;
            case 30320: goto L52;
            case 30321: goto L69;
            case 30322: goto L50;
            case 30323: goto L37;
            case 30324: goto L37;
            case 30325: goto L37;
            case 2274716: goto L54;
            case 2352003: goto L69;
            case 2807729: goto L69;
            case 290298740: goto L52;
            case 357149030: goto L52;
            case 374648427: goto L52;
            case 408125543: goto L52;
            case 440786851: goto L52;
            case 475249515: goto L52;
            case 524531317: goto L52;
            default: goto L36;
        };
    L36:
        ((zzadi) r14).zzo((int) this.zzg, false);
        this.zze = 0;
        goto L3
    L37:
        long r11 = this.zzg;
        if (r11 != 4) goto L40;
    L44:
        int r12 = (int) r11;
        long r13 = zzd(r14, r12);
        if (r12 != 4) goto L47;
        double r15 = Float.intBitsToFloat((int) r13);
    L48:
        r9.zza.zzj(r8, r15);
        this.zze = 0;
        return true;
    L47:
        r15 = Double.longBitsToDouble(r13);
        goto L48
    L40:
        if (r11 == 8) goto L44;
        throw zzch.zza("Invalid float size: " + r11, null);
    L50:
        r10.zzh(r8, (int) this.zzg, r14);
        this.zze = 0;
        return true;
    L52:
        long r16 = r14.zzf();
        this.zzb.push(new zzaiq(r8, this.zzg + r16, null));
        zzais r17 = this.zzd;
        ((zzaiw) r17).zza.zzl(this.zzf, r16, this.zzg);
        this.zze = 0;
        return true;
    L54:
        long r18 = this.zzg;
        if (r18 > 2147483647L) goto L68;
        int r19 = (int) r18;
        if (r19 != 0) goto L59;
        String r110 = "";
    L65:
        r9.zza.zzm(r8, r110);
        this.zze = 0;
        return true;
    L59:
        byte[] r20 = new byte[r19];
        ((zzadi) r14).zzn(r20, 0, r19, false);
    L60:
        if (r19 <= 0) goto L64;
        int r111 = r19 - 1;
        if (r20[r111] != 0) goto L64;
        r19 = r111;
    L64:
        r110 = new String(r20, 0, r19);
        goto L65
    L68:
        throw zzch.zza("String element size: " + r18, null);
    L69:
        long r21 = this.zzg;
        if (r21 > 8) goto L74;
        r9.zza.zzk(r8, zzd(r14, (int) r21));
        this.zze = 0;
        return true;
    L74:
        throw zzch.zza("Invalid integer size: " + r21, null);
    L30:
        return false;
    L32:
        if (r1 != 1) goto L34;
    L6:
        if (r14.zzf() < zzaiq.zzb(r0)) goto L10;
        zzais r112 = this.zzd;
        ((zzaiw) r112).zza.zzi(zzaiq.zza((zzaiq) this.zzb.pop()));
        return true;
    }
}
