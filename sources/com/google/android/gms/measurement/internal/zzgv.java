package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzpp;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgv implements Callable {
    final /* synthetic */ zzav zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzha zzc;

    zzgv(zzha r1, zzav r2, String r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzha.zzc(this.zzc).zzA();
        zzis r2 = zzha.zzc(this.zzc).zzr();
        zzav r3 = this.zza;
        String r13 = this.zzb;
        r2.zzg();
        zzgi.zzO();
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotEmpty(r13);
        if (r2.zzs.zzf().zzs(r13, zzel.zzT) == true) goto L6;
        r2.zzs.zzaz().zzc().zzb("Generating ScionPayload disabled. packageName", r13);
        return new byte[0];
    L6:
        if ("_iap".equals(r3.zza) == false) goto L8;
    L10:
        com.google.android.gms.internal.measurement.zzfz r6 = com.google.android.gms.internal.measurement.zzga.zza();
        r2.zzf.zzi().zzw();
        zzg r4 = r2.zzf.zzi().zzj(r13);     // Catch: Throwable -> L135
        if (r4 != null) goto L17;
        r2.zzs.zzaz().zzc().zzb("Log and bundle not available. package_name", r13);     // Catch: Throwable -> L135
    L14:
        byte[] r14 = new byte[0];     // Catch: Throwable -> L135
    L15:
        r2.zzf.zzi().zzx();
        return r14;
    L17:
        if (r4.zzaj() == true) goto L19;
        r2.zzs.zzaz().zzc().zzb("Log and bundle disabled. package_name", r13);     // Catch: Throwable -> L135
        goto L14
    L19:
        com.google.android.gms.internal.measurement.zzgb r15 = com.google.android.gms.internal.measurement.zzgc.zzu();     // Catch: Throwable -> L135
        r15.zzae(1);     // Catch: Throwable -> L135
        r15.zzaa("android");     // Catch: Throwable -> L135
        if (TextUtils.isEmpty(r4.zzt()) == true) goto L23;
        r15.zzE(r4.zzt());     // Catch: Throwable -> L135
    L23:
        if (TextUtils.isEmpty(r4.zzv()) == true) goto L26;
        r15.zzG((String) Preconditions.checkNotNull(r4.zzv()));     // Catch: Throwable -> L135
    L26:
        if (TextUtils.isEmpty(r4.zzw()) == true) goto L29;
        r15.zzH((String) Preconditions.checkNotNull(r4.zzw()));     // Catch: Throwable -> L135
    L29:
        if (r4.zzb() == (-2147483648L)) goto L31;
        r15.zzI((int) r4.zzb());     // Catch: Throwable -> L135
    L31:
        r15.zzW(r4.zzm());     // Catch: Throwable -> L135
        r15.zzQ(r4.zzk());     // Catch: Throwable -> L135
        String r7 = r4.zzy();     // Catch: Throwable -> L135
        String r8 = r4.zzr();     // Catch: Throwable -> L135
        if (TextUtils.isEmpty(r7) == true) goto L35;
        r15.zzV(r7);     // Catch: Throwable -> L135
    L37:
        zzah r9 = r2.zzf.zzh(r13);     // Catch: Throwable -> L135
        r15.zzN(r4.zzj());     // Catch: Throwable -> L135
        if (r2.zzs.zzJ() == true) goto L40;
    L46:
        r15.zzM(r9.zzh());     // Catch: Throwable -> L135
        if (r9.zzi(zzag.zza) == false) goto L58;
        Pair r10 = r2.zzf.zzs().zzd(r4.zzt(), r9);     // Catch: Throwable -> L135
        if (r4.zzai() == false) goto L58;
        if (TextUtils.isEmpty((CharSequence) r10.first) == true) goto L58;
        r15.zzaf(zzis.zza((String) r10.first, Long.toString(r3.zzd)));     // Catch: SecurityException -> L56 Throwable -> L135
        Object r11 = r10.second;     // Catch: Throwable -> L135
        if (r11 == null) goto L58;
        r15.zzY(((Boolean) r11).booleanValue());     // Catch: Throwable -> L135
        goto L58
    L56:
        e = move-exception;
        r2.zzs.zzaz().zzc().zzb("Resettable device id encryption failed", e.getMessage());     // Catch: Throwable -> L135
    L58:
        r2.zzs.zzg().zzu();     // Catch: Throwable -> L135
        r15.zzO(Build.MODEL);     // Catch: Throwable -> L135
        r2.zzs.zzg().zzu();     // Catch: Throwable -> L135
        r15.zzZ(Build.VERSION.RELEASE);     // Catch: Throwable -> L135
        r15.zzak((int) r2.zzs.zzg().zzb());     // Catch: Throwable -> L135
        r15.zzao(r2.zzs.zzg().zzc());     // Catch: Throwable -> L135
    L131:
        e = move-exception;
        r2.zzs.zzaz().zzc().zzb("app instance id encryption failed", e.getMessage());     // Catch: Throwable -> L135
        r14 = new byte[0];     // Catch: Throwable -> L135
        goto L15
    L60:
        if (r9.zzi(zzag.zzb) == false) goto L65;
        if (r4.zzu() == null) goto L65;
        r15.zzF(zzis.zza((String) Preconditions.checkNotNull(r4.zzu()), Long.toString(r3.zzd)));     // Catch: SecurityException -> L131 Throwable -> L135
    L65:
        if (TextUtils.isEmpty(r4.zzx()) == true) goto L67;
        r15.zzU((String) Preconditions.checkNotNull(r4.zzx()));     // Catch: Throwable -> L135
    L67:
        String r12 = r4.zzt();     // Catch: Throwable -> L135
        List r16 = r2.zzf.zzi().zzu(r12);     // Catch: Throwable -> L135
        Iterator r17 = r16.iterator();     // Catch: Throwable -> L135
    L69:
        if (r17.hasNext() == false) goto L73;
        zzln r18 = (zzln) r17.next();     // Catch: Throwable -> L135
        if ("_lte".equals(r18.zzc) == false) goto L69;
    L75:
        if (r18 != null) goto L77;
    L78:
        zzln r19 = new zzln(r12, "auto", "_lte", r2.zzs.zzaw().currentTimeMillis(), 0L);     // Catch: Throwable -> L135
        r16.add(r19);     // Catch: Throwable -> L135
        r2.zzf.zzi().zzL(r19);     // Catch: Throwable -> L135
    L79:
        zzlk r20 = r2.zzf.zzu();     // Catch: Throwable -> L135
        r20.zzs.zzaz().zzj().zza("Checking account type status for ad personalization signals");     // Catch: Throwable -> L135
        if (r20.zzs.zzg().zze() == false) goto L93;
        String r21 = r4.zzt();     // Catch: Throwable -> L135
        Preconditions.checkNotNull(r21);     // Catch: Throwable -> L135
        if (r4.zzai() == false) goto L93;
        if (r20.zzf.zzo().zzn(r21) == false) goto L93;
        r20.zzs.zzaz().zzc().zza("Turning off ad personalization due to account type");     // Catch: Throwable -> L135
        Iterator r110 = r16.iterator();     // Catch: Throwable -> L135
    L87:
        if (r110.hasNext() == false) goto L92;
        if ("_npa".equals(((zzln) r110.next()).zzc) == false) goto L87;
        r110.remove();     // Catch: Throwable -> L135
    L92:
        r16.add(new zzln(r21, "auto", "_npa", r20.zzs.zzaw().currentTimeMillis(), 1L));     // Catch: Throwable -> L135
    L93:
        com.google.android.gms.internal.measurement.zzgl[] r5 = new com.google.android.gms.internal.measurement.zzgl[r16.size()];     // Catch: Throwable -> L135
        int r22 = 0;
    L95:
        if (r22 >= r16.size()) goto L97;
        com.google.android.gms.internal.measurement.zzgk r23 = com.google.android.gms.internal.measurement.zzgl.zzd();     // Catch: Throwable -> L135
        r23.zzf(((zzln) r16.get(r22)).zzc);     // Catch: Throwable -> L135
        r23.zzg(((zzln) r16.get(r22)).zzd);     // Catch: Throwable -> L135
        r2.zzf.zzu().zzu(r23, ((zzln) r16.get(r22)).zze);     // Catch: Throwable -> L135
        r5[r22] = (com.google.android.gms.internal.measurement.zzgl) r23.zzaE();     // Catch: Throwable -> L135
        r22 = r22 + 1;     // Catch: Throwable -> L135
        goto L95
    L97:
        r15.zzj(Arrays.asList(r5));     // Catch: Throwable -> L135
        zzez r24 = zzez.zzb(r3);     // Catch: Throwable -> L135
        r2.zzs.zzv().zzL(r24.zzd, r2.zzf.zzi().zzi(r13));     // Catch: Throwable -> L135
        r2.zzs.zzv().zzM(r24, r2.zzs.zzf().zzd(r13));     // Catch: Throwable -> L135
        Bundle r111 = r24.zzd;     // Catch: Throwable -> L135
        r111.putLong("_c", 1);     // Catch: Throwable -> L135
        r2.zzs.zzaz().zzc().zza("Marking in-app purchase as real-time");     // Catch: Throwable -> L135
        r111.putLong("_r", 1);     // Catch: Throwable -> L135
        r111.putString("_o", r3.zzc);     // Catch: Throwable -> L135
        if (r2.zzs.zzv().zzae(r15.zzaq()) == false) goto L100;
        r2.zzs.zzv().zzO(r111, "_dbg", 1L);     // Catch: Throwable -> L135
        r2.zzs.zzv().zzO(r111, "_r", 1L);     // Catch: Throwable -> L135
    L100:
        zzar r0 = r2.zzf.zzi().zzn(r13, r3.zza);     // Catch: Throwable -> L135
        if (r0 != null) goto L103;
        String r1 = null;
        zzar r25 = new zzar(r13, r3.zza, 0, 0, 0, r3.zzd, 0, null, null, null, null);     // Catch: Throwable -> L135
        long r112 = 0;
    L104:
        r2.zzf.zzi().zzE(r25);     // Catch: Throwable -> L135
        zzaq r113 = new zzaq(r2.zzs, r3.zzc, r13, r3.zza, r3.zzd, r112, r111);     // Catch: Throwable -> L135
        com.google.android.gms.internal.measurement.zzfr r26 = com.google.android.gms.internal.measurement.zzfs.zze();     // Catch: Throwable -> L135
        r26.zzm(r113.zzd);     // Catch: Throwable -> L135
        r26.zzi(r113.zzb);     // Catch: Throwable -> L135
        r26.zzl(r113.zze);     // Catch: Throwable -> L135
        zzas r27 = new zzas(r113.zzf);     // Catch: Throwable -> L135
    L106:
        if (r27.hasNext() == false) goto L110;
        String r28 = r27.zza();     // Catch: Throwable -> L135
        com.google.android.gms.internal.measurement.zzfv r29 = com.google.android.gms.internal.measurement.zzfw.zze();     // Catch: Throwable -> L135
        r29.zzj(r28);     // Catch: Throwable -> L135
        Object r30 = r113.zzf.zzf(r28);     // Catch: Throwable -> L135
        if (r30 == null) goto L106;
        r2.zzf.zzu().zzt(r29, r30);     // Catch: Throwable -> L135
        r26.zze(r29);     // Catch: Throwable -> L135
        goto L106
    L110:
        r15.zzk(r26);     // Catch: Throwable -> L135
        com.google.android.gms.internal.measurement.zzgd r31 = com.google.android.gms.internal.measurement.zzgf.zza();     // Catch: Throwable -> L135
        com.google.android.gms.internal.measurement.zzft r32 = com.google.android.gms.internal.measurement.zzfu.zza();     // Catch: Throwable -> L135
        r32.zza(r25.zzc);     // Catch: Throwable -> L135
        r32.zzb(r3.zza);     // Catch: Throwable -> L135
        r31.zza(r32);     // Catch: Throwable -> L135
        r15.zzab(r31);     // Catch: Throwable -> L135
        r15.zzf(r2.zzf.zzf().zza(r4.zzt(), Collections.emptyList(), r15.zzat(), Long.valueOf(r26.zzc()), Long.valueOf(r26.zzc())));     // Catch: Throwable -> L135
        if (r26.zzq() == false) goto L113;
        r15.zzaj(r26.zzc());     // Catch: Throwable -> L135
        r15.zzR(r26.zzc());     // Catch: Throwable -> L135
    L113:
        long r33 = r4.zzn();     // Catch: Throwable -> L135
        if (r33 == 0) goto L116;
        r15.zzac(r33);     // Catch: Throwable -> L135
    L116:
        long r34 = r4.zzp();     // Catch: Throwable -> L135
        if (r34 == 0) goto L119;
        r15.zzad(r34);     // Catch: Throwable -> L135
    L121:
        String r35 = r4.zzB();     // Catch: Throwable -> L135
        zzpp.zzc();     // Catch: Throwable -> L135
        if (r2.zzs.zzf().zzs(r1, zzel.zzaH) == false) goto L125;
        if (r35 == null) goto L125;
        r15.zzai(r35);     // Catch: Throwable -> L135
    L125:
        r4.zzE();     // Catch: Throwable -> L135
        r15.zzJ((int) r4.zzo());     // Catch: Throwable -> L135
        r2.zzs.zzf().zzh();     // Catch: Throwable -> L135
        r15.zzam(61000);     // Catch: Throwable -> L135
        r15.zzal(r2.zzs.zzaw().currentTimeMillis());     // Catch: Throwable -> L135
        r15.zzah(true);     // Catch: Throwable -> L135
        r6.zza(r15);     // Catch: Throwable -> L135
        r4.zzac(r15.zzd());     // Catch: Throwable -> L135
        r4.zzaa(r15.zzc());     // Catch: Throwable -> L135
        r2.zzf.zzi().zzD(r4);     // Catch: Throwable -> L135
        r2.zzf.zzi().zzC();     // Catch: Throwable -> L135
        r2.zzf.zzi().zzx();
        return r2.zzf.zzu().zzy(((com.google.android.gms.internal.measurement.zzga) r6.zzaE()).zzby());
    L129:
        e = move-exception;
        r2.zzs.zzaz().zzd().zzc("Data loss. Failed to bundle and serialize. appId", zzey.zzn(r13), e);
        return r1;
    L119:
        if (r33 == 0) goto L121;
        r15.zzad(r33);     // Catch: Throwable -> L135
        goto L121
    L103:
        r1 = null;
        long r36 = r0.zzf;     // Catch: Throwable -> L135
        r25 = r0.zzc(r3.zzd);     // Catch: Throwable -> L135
        r112 = r36;
        goto L104
    L77:
        if (r18.zze != null) goto L79;
    L73:
        r18 = null;
        goto L75
    L40:
        if (r2.zzs.zzf().zzt(r15.zzaq()) == false) goto L46;
        if (r9.zzi(zzag.zza) == false) goto L46;
        if (TextUtils.isEmpty(null) == true) goto L46;
        r15.zzP(null);     // Catch: Throwable -> L135
        goto L46
    L35:
        if (TextUtils.isEmpty(r8) == true) goto L37;
        r15.zzC(r8);     // Catch: Throwable -> L135
    L135:
        th = move-exception;
        r2.zzf.zzi().zzx();
        throw th;
    L8:
        if ("_iapx".equals(r3.zza) == true) goto L10;
        r2.zzs.zzaz().zzc().zzc("Generating a payload for this event is not available. package_name, event_name", r13, r3.zza);
        return null;
    }
}
