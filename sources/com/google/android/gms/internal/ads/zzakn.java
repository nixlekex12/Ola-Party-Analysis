package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzakn {
    private static final zzfyt zza = null;
    private static final zzfyt zzb = null;
    private final List zzc;
    private int zzd;
    private int zze;

    static {
        zza = zzfyt.zzc(zzfxr.zzc(':'));
        zzb = zzfyt.zzc(zzfxr.zzc('*'));
    }

    public zzakn() {
        this.zzc = new ArrayList();
        this.zzd = 0;
    }

    public final int zza(zzadv r31, zzaeq r32, List r33) throws IOException {
        int r3 = this.zzd;
        if (r3 == 0) goto L95;
        int r8 = 2;
        if (r3 == 1) goto L89;
        short r12 = 2817;
        short r13 = 2816;
        short r14 = 2192;
        if (r3 == 2) goto L71;
        long r16 = r31.zzf();
        int r5 = (int) ((r31.zzd() - r31.zzf()) - ((long) this.zze));
        zzfu r4 = new zzfu(r5);
        r31.zzi(r4.zzM(), 0, r5);
        int r0 = 0;
    L10:
        if (r0 >= this.zzc.size()) goto L70;
        zzakm r6 = (zzakm) this.zzc.get(r0);
        r4.zzK((int) (r6.zza - r16));
        r4.zzL(4);
        int r9 = r4.zzi();
        Charset r10 = zzfxs.zzc;
        String r7 = r4.zzA(r9, r10);
        switch(r7.hashCode()) {
            case -1711564334: goto L27;
            case -1332107749: goto L24;
            case -1251387154: goto L21;
            case -830665521: goto L18;
            case 1760745220: goto L15;
            default: goto L29;
        };
    L29:
        byte r11 = -1;
    L31:
        if (r11 == 0) goto L42;
        if (r11 == 1) goto L41;
        if (r11 == 2) goto L40;
        if (r11 == 3) goto L39;
        if (r11 != 4) goto L38;
        char r15 = 2820;
    L43:
        int r17 = r6.zzb - (r9 + 8);
        if (r15 == 2192) goto L55;
        if (r15 == 2816) goto L69;
        if (r15 == 2817) goto L69;
        if (r15 == 2819) goto L69;
        if (r15 == 2820) goto L69;
        throw new IllegalStateException();
    L69:
        r0 = r0 + 1;
        goto L10
    L55:
        ArrayList r18 = new ArrayList();
        List r19 = zzb.zzf(r4.zzA(r17, r10));
        int r20 = 0;
    L57:
        if (r20 >= r19.size()) goto L68;
        List r110 = zza.zzf((CharSequence) r19.get(r20));
        if (r110.size() != 3) goto L67;
        r18.add(new zzaii(Long.parseLong((String) r110.get(0)), Long.parseLong((String) r110.get(1)), 1 << (Integer.parseInt((String) r110.get(2)) - 1)));     // Catch: NumberFormatException -> L63
        r20 = r20 + 1;
    L63:
        e = move-exception;
        throw zzch.zza(null, e);
    L67:
        throw zzch.zza(null, null);
    L68:
        r33.add(new zzaij(r18));
        goto L69
    L38:
        throw zzch.zza("Invalid SEF name", null);
    L39:
        r15 = 2819;
        goto L43
    L40:
        r15 = 2817;
        goto L43
    L41:
        r15 = 2816;
        goto L43
    L42:
        r15 = 2192;
        goto L43
    L15:
        if (r7.equals("Super_SlowMotion_BGM") == false) goto L29;
        r11 = 2;
        goto L31
    L18:
        if (r7.equals("Super_SlowMotion_Deflickering_On") == false) goto L29;
        r11 = 4;
        goto L31
    L21:
        if (r7.equals("Super_SlowMotion_Data") == false) goto L29;
        r11 = 1;
        goto L31
    L24:
        if (r7.equals("Super_SlowMotion_Edit_Data") == false) goto L29;
        r11 = 3;
        goto L31
    L27:
        if (r7.equals("SlowMotion_Data") == false) goto L29;
        r11 = 0;
        goto L31
    L70:
        r32.zza = 0;
    L94:
        return 1;
    L71:
        long r21 = r31.zzd();
        int r22 = this.zze - 20;
        zzfu r111 = new zzfu(r22);
        r31.zzi(r111.zzM(), 0, r22);
        int r1 = 0;
    L73:
        if (r1 >= (r22 / 12)) goto L86;
        r111.zzL(r8);
        short r112 = r111.zzC();
        if (r112 == r14) goto L83;
        if (r112 == r13) goto L83;
        if (r112 == r12) goto L83;
        if (r112 == 2819) goto L83;
        if (r112 == 2820) goto L83;
        r111.zzL(8);
    L84:
        r1 = r1 + 1;
        r22 = r22;
        r8 = 2;
        r12 = 2817;
        r13 = 2816;
        r14 = 2192;
    L83:
        long r113 = r21 - ((long) this.zze);
        long r23 = r111.zzi();
        this.zzc.add(new zzakm(r112, r113 - r23, r111.zzi()));
        goto L84
    L86:
        if (this.zzc.isEmpty() == true) goto L91;
        this.zzd = 3;
        long r24 = ((zzakm) this.zzc.get(0)).zza;
    L92:
        r32.zza = r24;
    L91:
        r24 = 0;
        goto L92
    L89:
        zzfu r25 = new zzfu(8);
        r31.zzi(r25.zzM(), 0, 8);
        this.zze = r25.zzi() + 8;
        if (r25.zzg() != 1397048916) goto L91;
        r32.zza = r31.zzf() - ((long) (this.zze - 12));
        this.zzd = 2;
        goto L94
    L95:
        long r26 = r31.zzd();
        if (r26 != (-1)) goto L98;
    L101:
        long r27 = 0;
    L102:
        r32.zza = r27;
        this.zzd = 1;
        return 1;
    L98:
        if (r26 < 8) goto L101;
        r27 = r26 - 8;
        goto L102
    }

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }
}
