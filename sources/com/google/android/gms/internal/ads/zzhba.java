package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzhba extends zzhaz {
    zzhba() {
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final int zza(Map.Entry r1) {
        return ((zzhbl) r1.getKey()).zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final zzhbd zzb(Object r1) {
        return ((zzhbk) r1).zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final zzhbd zzc(Object r1) {
        zzhbk r2 = (zzhbk) r1;
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final Object zzd(zzhay r1, zzhde r2, int r3) {
        return r1.zzc(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final Object zze(Object r7, zzhdr r8, Object r9, zzhay r10, zzhbd r11, Object r12, zzheq r13) throws IOException {
        zzhbm r14 = (zzhbm) r9;
        zzhbl r0 = r14.zzd;
        boolean r1 = r0.zzd;
        int r2 = r0.zzb;
        if (r1 == true) goto L5;
    L38:
        zzhfg r3 = r0.zzc;
        if (r3 != zzhfg.zzn) goto L46;
        int r15 = r8.zzg();
        if (r14.zzd.zza.zza(r15) == null) goto L43;
        Object r16 = Integer.valueOf(r15);
    L87:
        zzhbl r17 = r14.zzd;
        if (r17.zzd == false) goto L90;
        r11.zzh(r17, r16);
    L98:
        return r12;
    L90:
        int r18 = r17.zzc.ordinal();
        if (r18 == 9) goto L95;
        Object r19 = r16;
        if (r18 == 10) goto L95;
    L37:
        r11.zzk(r14.zzd, r19);
    L95:
        Object r20 = r11.zzf(r14.zzd);
        r19 = r16;
        if (r20 == null) goto L37;
        byte[] r110 = zzhcb.zzd;
        r19 = ((zzhde) r20).zzcZ().zzaS((zzhde) r16).zzbs();
        goto L37
    L43:
        return zzheb.zzp(r7, r2, r15, r12, r13);
    L46:
        switch(r3.ordinal()) {
            case 0: goto L86;
            case 1: goto L85;
            case 2: goto L83;
            case 3: goto L82;
            case 4: goto L80;
            case 5: goto L79;
            case 6: goto L78;
            case 7: goto L77;
            case 8: goto L76;
            case 9: goto L66;
            case 10: goto L56;
            case 11: goto L55;
            case 12: goto L54;
            case 13: goto L53;
            case 14: goto L51;
            case 15: goto L50;
            case 16: goto L49;
            case 17: goto L48;
            default: goto L47;
        };
    L47:
        r16 = null;
        goto L87
    L48:
        long r21 = r8.zzn();
    L84:
        r16 = Long.valueOf(r21);
        goto L87
    L49:
        int r22 = r8.zzi();
    L81:
        r16 = Integer.valueOf(r22);
        goto L87
    L50:
        r21 = r8.zzm();
        goto L84
    L51:
        r22 = r8.zzh();
        goto L81
    L54:
        r22 = r8.zzj();
        goto L81
    L55:
        r16 = r8.zzp();
        goto L87
    L56:
        zzhbl r23 = r14.zzd;
        if (r23.zzd == true) goto L65;
        Object r24 = r11.zzf(r23);
        if ((r24 instanceof zzhbo) == false) goto L65;
        zzhdz r111 = zzhdo.zza().zzb(r24.getClass());
        if (((zzhbo) r24).zzce() == true) goto L63;
        Object r4 = r111.zze();
        r111.zzg(r4, r24);
        r11.zzk(r14.zzd, r4);
        r24 = r4;
    L63:
        r8.zzw(r24, r111, r10);
        return r12;
    L65:
        r16 = r8.zzs(r14.zzc.getClass(), r10);
        goto L87
    L66:
        zzhbl r25 = r14.zzd;
        if (r25.zzd == true) goto L75;
        Object r26 = r11.zzf(r25);
        if ((r26 instanceof zzhbo) == false) goto L75;
        zzhdz r112 = zzhdo.zza().zzb(r26.getClass());
        if (((zzhbo) r26).zzce() == true) goto L73;
        Object r5 = r112.zze();
        r112.zzg(r5, r26);
        r11.zzk(r14.zzd, r5);
        r26 = r5;
    L73:
        r8.zzv(r26, r112, r10);
        return r12;
    L75:
        r16 = r8.zzr(r14.zzc.getClass(), r10);
        goto L87
    L76:
        r16 = r8.zzt();
        goto L87
    L77:
        r16 = Boolean.valueOf(r8.zzP());
        goto L87
    L78:
        r22 = r8.zzf();
        goto L81
    L79:
        r21 = r8.zzk();
        goto L84
    L80:
        r22 = r8.zzg();
        goto L81
    L82:
        r21 = r8.zzo();
        goto L84
    L83:
        r21 = r8.zzl();
        goto L84
    L85:
        r16 = Float.valueOf(r8.zzb());
        goto L87
    L86:
        r16 = Double.valueOf(r8.zza());
        goto L87
    L53:
        throw new IllegalStateException("Shouldn't reach here.");
    L5:
        if (r0.zze == false) goto L38;
        zzhfg r113 = zzhfg.zza;
        switch(r0.zzc.ordinal()) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L30;
            case 7: goto L29;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            case 11: goto L9;
            case 12: goto L28;
            case 13: goto L14;
            case 14: goto L13;
            case 15: goto L12;
            case 16: goto L11;
            case 17: goto L10;
            default: goto L9;
        };
    L10:
        ArrayList r27 = new ArrayList();
        r8.zzL(r27);
        r19 = r27;
        goto L37
    L11:
        ArrayList r28 = new ArrayList();
        r8.zzK(r28);
        r19 = r28;
        goto L37
    L12:
        ArrayList r29 = new ArrayList();
        r8.zzJ(r29);
        r19 = r29;
        goto L37
    L13:
        ArrayList r30 = new ArrayList();
        r8.zzI(r30);
        r19 = r30;
        goto L37
    L14:
        ArrayList r114 = new ArrayList();
        r8.zzA(r114);
        zzhbl r31 = r14.zzd;
        int r6 = zzheb.zza;
        zzhbt r32 = r31.zza;
        if (r32 == null) goto L27;
        int r33 = r114.size();
        int r34 = 0;
        int r35 = 0;
    L17:
        if (r34 >= r33) goto L25;
        int r36 = ((Integer) r114.get(r34)).intValue();
        if (r32.zza(r36) == null) goto L23;
        if (r34 == r35) goto L22;
        r114.set(r35, Integer.valueOf(r36));
    L22:
        r35 = r35 + 1;
    L24:
        r34 = r34 + 1;
        goto L17
    L23:
        r12 = zzheb.zzp(r7, r2, r36, r12, r13);
        goto L24
    L25:
        if (r35 == r33) goto L27;
        r114.subList(r35, r33).clear();
    L27:
        r19 = r114;
        goto L37
    L28:
        ArrayList r37 = new ArrayList();
        r8.zzN(r37);
        r19 = r37;
        goto L37
    L29:
        ArrayList r38 = new ArrayList();
        r8.zzx(r38);
        r19 = r38;
        goto L37
    L30:
        ArrayList r39 = new ArrayList();
        r8.zzB(r39);
        r19 = r39;
        goto L37
    L31:
        ArrayList r40 = new ArrayList();
        r8.zzC(r40);
        r19 = r40;
        goto L37
    L32:
        ArrayList r41 = new ArrayList();
        r8.zzF(r41);
        r19 = r41;
        goto L37
    L33:
        ArrayList r42 = new ArrayList();
        r8.zzO(r42);
        r19 = r42;
        goto L37
    L34:
        ArrayList r43 = new ArrayList();
        r8.zzG(r43);
        r19 = r43;
        goto L37
    L35:
        ArrayList r44 = new ArrayList();
        r8.zzD(r44);
        r19 = r44;
        goto L37
    L36:
        ArrayList r45 = new ArrayList();
        r8.zzz(r45);
        r19 = r45;
        goto L37
    L9:
        throw new IllegalStateException("Type cannot be packed: ".concat(String.valueOf(r14.zzd.zzc)));
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final void zzf(Object r1) {
        ((zzhbk) r1).zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final void zzg(zzhdr r2, Object r3, zzhay r4, zzhbd r5) throws IOException {
        zzhbm r6 = (zzhbm) r3;
        Object r7 = r2.zzs(r6.zzc.getClass(), r4);
        r5.zzk(r6.zzd, r7);
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final void zzh(zzhac r2, Object r3, zzhay r4, zzhbd r5) throws IOException {
        zzhbm r6 = (zzhbm) r3;
        zzhdd r0 = r6.zzc.zzcY();
        zzham r7 = r2.zzl();
        r0.zzaW(r7, r4);
        zzhde r8 = r0.zzbs();
        r5.zzk(r6.zzd, r8);
        r7.zzz(0);
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final void zzi(zzhfi r5, Map.Entry r6) throws IOException {
        zzhbl r0 = (zzhbl) r6.getKey();
        if (r0.zzd == false) goto L51;
        zzhfg r1 = zzhfg.zza;
        switch(r0.zzc.ordinal()) {
            case 0: goto L49;
            case 1: goto L47;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            case 8: goto L33;
            case 9: goto L27;
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L94;
        };
    L7:
        zzheb.zzH(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L9:
        zzheb.zzG(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L11:
        zzheb.zzF(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L13:
        zzheb.zzE(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L15:
        zzheb.zzB(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L17:
        zzheb.zzJ(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L19:
        zzheb.zzu(r0.zzb, (List) r6.getValue(), r5);
        return;
    L21:
        List r2 = (List) r6.getValue();
        if (r2 != null) goto L24;
        return;
    L24:
        if (r2.isEmpty() == true) goto L91;
        zzheb.zzD(r0.zzb, (List) r6.getValue(), r5, zzhdo.zza().zzb(r2.get(0).getClass()));
        return;
    L91:
        return;
    L27:
        List r3 = (List) r6.getValue();
        if (r3 != null) goto L30;
        return;
    L30:
        if (r3.isEmpty() == true) goto L93;
        zzheb.zzA(r0.zzb, (List) r6.getValue(), r5, zzhdo.zza().zzb(r3.get(0).getClass()));
        return;
    L93:
        return;
    L33:
        zzheb.zzI(r0.zzb, (List) r6.getValue(), r5);
        return;
    L35:
        zzheb.zzt(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L37:
        zzheb.zzx(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L39:
        zzheb.zzy(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L41:
        zzheb.zzB(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L43:
        zzheb.zzK(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L45:
        zzheb.zzC(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L47:
        zzheb.zzz(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L49:
        zzheb.zzv(r0.zzb, (List) r6.getValue(), r5, r0.zze);
        return;
    L94:
        return;
    L51:
        zzhfg r4 = zzhfg.zza;
        switch(r0.zzc.ordinal()) {
            case 0: goto L88;
            case 1: goto L86;
            case 2: goto L84;
            case 3: goto L82;
            case 4: goto L80;
            case 5: goto L78;
            case 6: goto L76;
            case 7: goto L74;
            case 8: goto L72;
            case 9: goto L70;
            case 10: goto L68;
            case 11: goto L66;
            case 12: goto L64;
            case 13: goto L62;
            case 14: goto L60;
            case 15: goto L58;
            case 16: goto L56;
            case 17: goto L54;
            default: goto L95;
        };
    L54:
        r5.zzD(r0.zzb, ((Long) r6.getValue()).longValue());
        return;
    L56:
        r5.zzB(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L58:
        r5.zzz(r0.zzb, ((Long) r6.getValue()).longValue());
        return;
    L60:
        r5.zzx(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L62:
        r5.zzr(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L64:
        r5.zzI(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L66:
        r5.zzd(r0.zzb, (zzhac) r6.getValue());
        return;
    L68:
        r5.zzv(r0.zzb, r6.getValue(), zzhdo.zza().zzb(r6.getValue().getClass()));
        return;
    L70:
        r5.zzq(r0.zzb, r6.getValue(), zzhdo.zza().zzb(r6.getValue().getClass()));
        return;
    L72:
        r5.zzG(r0.zzb, (String) r6.getValue());
        return;
    L74:
        r5.zzb(r0.zzb, ((Boolean) r6.getValue()).booleanValue());
        return;
    L76:
        r5.zzk(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L78:
        r5.zzm(r0.zzb, ((Long) r6.getValue()).longValue());
        return;
    L80:
        r5.zzr(r0.zzb, ((Integer) r6.getValue()).intValue());
        return;
    L82:
        r5.zzK(r0.zzb, ((Long) r6.getValue()).longValue());
        return;
    L84:
        r5.zzt(r0.zzb, ((Long) r6.getValue()).longValue());
        return;
    L86:
        r5.zzo(r0.zzb, ((Float) r6.getValue()).floatValue());
        return;
    L88:
        r5.zzf(r0.zzb, ((Double) r6.getValue()).doubleValue());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    final boolean zzj(zzhde r1) {
        return r1 instanceof zzhbk;
    }
}
