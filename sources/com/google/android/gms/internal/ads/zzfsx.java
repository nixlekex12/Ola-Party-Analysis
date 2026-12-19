package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsx {

    @VisibleForTesting
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzazw zzd;

    public zzfsx(@NonNull Context r3, zzazw r4) {
        this.zzc = r3.getSharedPreferences("pcvmspf", 0);
        File r0 = r3.getDir("pccache", 0);
        zzfsy.zza(r0, false);
        this.zzb = r0;
        File r5 = r3.getDir("tmppccache", 0);
        zzfsy.zza(r5, true);
        this.zza = r5;
        this.zzd = r4;
    }

    private final File zzd() {
        String r0 = Integer.toString(this.zzd.zza());
        File r1 = new File(this.zzb, r0);
        if (r1.exists() == true) goto L5;
        r1.mkdir();
    L5:
        return r1;
    }

    private final String zze() {
        return "FBAMTD" + this.zzd.zza();
    }

    private final String zzf() {
        return "LATMTD" + this.zzd.zza();
    }

    public final boolean zza(@NonNull zzazz r8, @Nullable zzftd r9) {
        String r0 = r8.zzd().zzk();
        byte[] r1 = r8.zzf().zzB();
        byte[] r2 = r8.zze().zzB();
        int r4 = 0;
        if (TextUtils.isEmpty(r0) == true) goto L56;
        if (r2 == null) goto L56;
        if (r2.length == 0) goto L56;
        zzfsy.zzd(this.zza);
        this.zza.mkdirs();
        zzfsy.zzc(r0, this.zza).mkdirs();
        File r3 = zzfsy.zzb(r0, "pcam.jar", this.zza);
        if (r1 == null) goto L15;
        if (r1.length <= 0) goto L15;
        if (zzfsy.zze(r3, r1) == false) goto L56;
    L15:
        if (zzfsy.zze(zzfsy.zzb(r0, "pcbc", this.zza), r2) == false) goto L56;
        File r5 = zzfsy.zzb(r8.zzd().zzk(), "pcam.jar", this.zza);
        if (r5.exists() == false) goto L23;
        if (r9 == null) goto L23;
        if (r9.zza(r5) == true) goto L23;
        return false;
    L23:
        String r10 = r8.zzd().zzk();
        if (TextUtils.isEmpty(r10) == false) goto L26;
    L25:
        boolean r11 = false;
    L43:
        HashSet r12 = new HashSet();
        zzbac r6 = zzb(1);
        if (r6 == null) goto L46;
        r12.add(r6.zzk());
    L46:
        zzbac r7 = zzb(2);
        if (r7 == null) goto L49;
        r12.add(r7.zzk());
    L49:
        File[] r13 = zzd().listFiles();
        int r14 = r13.length;
    L50:
        if (r4 >= r14) goto L55;
        String r15 = r13[r4].getName();
        if (r12.contains(r15) == true) goto L54;
        zzfsy.zzd(zzfsy.zzc(r15, zzd()));
    L54:
        r4 = r4 + 1;
        goto L50
    L55:
        return r11;
    L26:
        File r16 = zzfsy.zzb(r10, "pcam.jar", this.zza);
        File r17 = zzfsy.zzb(r10, "pcbc", this.zza);
        File r18 = zzfsy.zzb(r10, "pcam.jar", zzd());
        File r19 = zzfsy.zzb(r10, "pcbc", zzd());
        if (r16.exists() == false) goto L32;
        if (r16.renameTo(r18) == false) goto L25;
    L32:
        if (r17.exists() == false) goto L25;
        if (r17.renameTo(r19) == false) goto L25;
        zzbab r20 = zzbac.zze();
        r20.zze(r8.zzd().zzk());
        r20.zza(r8.zzd().zzj());
        r20.zzb(r8.zzd().zza());
        r20.zzd(r8.zzd().zzd());
        r20.zzc(r8.zzd().zzc());
        zzbac r21 = (zzbac) r20.zzbn();
        zzbac r22 = zzb(1);
        SharedPreferences.Editor r23 = this.zzc.edit();
        if (r22 != null) goto L38;
    L40:
        r23.putString(zzf(), Hex.bytesToStringLowercase(r21.zzaV()));
        if (r23.commit() == false) goto L25;
        r11 = true;
        goto L43
    L38:
        if (r21.zzk().equals(r22.zzk()) == true) goto L40;
        r23.putString(zze(), Hex.bytesToStringLowercase(r22.zzaV()));
    L56:
        return false;
    }

    @Nullable
    @VisibleForTesting
    final zzbac zzb(int r6) {
        if (r6 != 1) goto L5;
        SharedPreferences r7 = this.zzc;
        String r1 = zzf();
    L6:
        String r8 = r7.getString(r1, null);
        if (TextUtils.isEmpty(r8) == false) goto L19;
        return null;
    L19:
        byte[] r9 = Hex.stringToBytes(r8);     // Catch: zzhcd -> L18
        zzhac r2 = zzhac.zzb;     // Catch: zzhcd -> L18
        zzbac r10 = zzbac.zzh(zzhac.zzv(r9, 0, r9.length));     // Catch: zzhcd -> L18
        String r3 = r10.zzk();     // Catch: zzhcd -> L18
        File r4 = zzfsy.zzb(r3, "pcam.jar", zzd());     // Catch: zzhcd -> L18
        if (r4.exists() == true) goto L12;
        r4 = zzfsy.zzb(r3, "pcam", zzd());     // Catch: zzhcd -> L18
    L12:
        File r5 = zzfsy.zzb(r3, "pcbc", zzd());     // Catch: zzhcd -> L18
        if (r4.exists() == false) goto L17;
        if (r5.exists() == false) goto L17;
        return r10;
    L17:
        return null;
    L5:
        r7 = this.zzc;
        r1 = zze();
        goto L6
    }

    @Nullable
    public final zzfsw zzc(int r6) {
        zzbac r7 = zzb(1);
        if (r7 != null) goto L6;
        return null;
    L6:
        String r0 = r7.zzk();
        File r1 = zzfsy.zzb(r0, "pcam.jar", zzd());
        if (r1.exists() == true) goto L9;
        r1 = zzfsy.zzb(r0, "pcam", zzd());
    L9:
        File r2 = zzfsy.zzb(r0, "pcopt", zzd());
        return new zzfsw(r7, r1, zzfsy.zzb(r0, "pcbc", zzd()), r2);
    }
}
