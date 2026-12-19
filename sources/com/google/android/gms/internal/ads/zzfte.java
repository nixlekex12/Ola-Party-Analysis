package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfte {
    private static final Object zza = null;
    private final Context zzb;
    private final SharedPreferences zzc;
    private final String zzd;
    private final zzfsl zze;
    private boolean zzf;

    static {
        zza = new Object();
    }

    public zzfte(@NonNull Context r2, @NonNull zzazw r3, @NonNull zzfsl r4, boolean r5) {
        this.zzb = r2;
        this.zzd = Integer.toString(r3.zza());
        this.zzc = r2.getSharedPreferences("pcvmspf", 0);
        this.zze = r4;
        this.zzf = r5;
    }

    private final File zze(@NonNull String r5) {
        return new File(new File(this.zzb.getDir("pccache", 0), this.zzd), r5);
    }

    private static String zzf(@NonNull zzazz r3) {
        zzbab r0 = zzbac.zze();
        r0.zze(r3.zzd().zzk());
        r0.zza(r3.zzd().zzj());
        r0.zzb(r3.zzd().zza());
        r0.zzd(r3.zzd().zzd());
        r0.zzc(r3.zzd().zzc());
        return Hex.bytesToStringLowercase(((zzbac) r0.zzbn()).zzaV());
    }

    private final String zzg() {
        return "FBAMTD".concat(String.valueOf(this.zzd));
    }

    private final String zzh() {
        return "LATMTD".concat(String.valueOf(this.zzd));
    }

    private final void zzi(int r2, long r3) {
        this.zze.zza(r2, r3);
    }

    private final void zzj(int r2, long r3, String r5) {
        this.zze.zzb(r2, r3, r5);
    }

    @Nullable
    private final zzbac zzk(int r6) {
        if (r6 != 1) goto L5;
        SharedPreferences r7 = this.zzc;
        String r1 = zzh();
    L6:
        String r8 = r7.getString(r1, null);
        if (r8 != null) goto L9;
        return null;
    L9:
        long r2 = System.currentTimeMillis();
        byte[] r9 = Hex.stringToBytes(r8);     // Catch: RuntimeException -> L16 NullPointerException -> L17 zzhcd -> L20
        zzhac r3 = zzhac.zzb;     // Catch: RuntimeException -> L16 NullPointerException -> L17 zzhcd -> L20
        zzhac r10 = zzhac.zzv(r9, 0, r9.length);     // Catch: RuntimeException -> L16 NullPointerException -> L17 zzhcd -> L20
        if (this.zzf == false) goto L13;
        zzhay r4 = zzhay.zza();     // Catch: RuntimeException -> L16 NullPointerException -> L17 zzhcd -> L20
    L14:
        return zzbac.zzi(r10, r4);
        goto L19
    L13:
        r4 = zzhay.zzb();     // Catch: RuntimeException -> L16 NullPointerException -> L17 zzhcd -> L20
    L17:
        int r11 = 2029;
    L18:
        zzi(r11, r2);
    L16:
        r11 = 2032;
    L19:
        return null;
    L5:
        r7 = this.zzc;
        r1 = zzg();
        goto L6
    }

    public final boolean zza(@NonNull zzazz r7) {
        long r0 = System.currentTimeMillis();
        Object r2 = zza;
        monitor-enter(r2);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (zzfsy.zze(new File(zze(r7.zzd().zzk()), "pcbc"), r7.zze().zzB()) == true) goto L10;
        zzi(4020, r0);     // Catch: Throwable -> L16
        monitor-exit(r2);     // Catch: Throwable -> L16
        return false;
    L10:
        String r8 = zzf(r7);     // Catch: Throwable -> L16
        SharedPreferences.Editor r3 = this.zzc.edit();     // Catch: Throwable -> L16
        r3.putString(zzh(), r8);     // Catch: Throwable -> L16
        boolean r9 = r3.commit();     // Catch: Throwable -> L16
        if (r9 == false) goto L13;
        zzi(5015, r0);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r2);     // Catch: Throwable -> L16
        return r9;
    L13:
        zzi(4021, r0);     // Catch: Throwable -> L16
        goto L14
    }

    public final boolean zzb(@NonNull zzazz r17, @Nullable zzftd r18) {
        long r2 = System.currentTimeMillis();
        Object r4 = zza;
        monitor-enter(r4);
        zzbac r6 = zzk(1);     // Catch: Throwable -> L68
        String r7 = r17.zzd().zzk();     // Catch: Throwable -> L68
        int r8 = 0;
        if (r6 != null) goto L8;
    L12:
        long r9 = System.currentTimeMillis();     // Catch: Throwable -> L68
        File r10 = zze(r7);     // Catch: Throwable -> L68
        if (r10.exists() == false) goto L22;
        String r13 = "1";
        if (true == r10.isDirectory()) goto L17;
        r13 = "0";
    L17:
        String r11 = "1";
        if (true == r10.isFile()) goto L20;
        r11 = "0";
    L20:
        zzj(4023, r9, "d:" + r13 + ",f:" + r11);     // Catch: Throwable -> L68
        zzi(4015, r9);     // Catch: Throwable -> L68
    L29:
        File r12 = zze(r7);     // Catch: Throwable -> L68
        File r14 = new File(r12, "pcam.jar");     // Catch: Throwable -> L68
        File r15 = new File(r12, "pcbc");     // Catch: Throwable -> L68
        if (zzfsy.zze(r14, r17.zzf().zzB()) == true) goto L35;
        zzi(4016, r2);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L35:
        if (zzfsy.zze(r15, r17.zze().zzB()) == true) goto L39;
        zzi(4017, r2);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L39:
        if (r18 != null) goto L41;
    L45:
        String r0 = zzf(r17);     // Catch: Throwable -> L68
        long r16 = System.currentTimeMillis();     // Catch: Throwable -> L68
        String r19 = this.zzc.getString(zzh(), null);     // Catch: Throwable -> L68
        SharedPreferences.Editor r110 = this.zzc.edit();     // Catch: Throwable -> L68
        r110.putString(zzh(), r0);     // Catch: Throwable -> L68
        if (r19 == null) goto L49;
        r110.putString(zzg(), r19);     // Catch: Throwable -> L68
    L49:
        if (r110.commit() == true) goto L53;
        zzi(4019, r16);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L53:
        HashSet r1 = new HashSet();     // Catch: Throwable -> L68
        zzbac r20 = zzk(1);     // Catch: Throwable -> L68
        if (r20 == null) goto L56;
        r1.add(r20.zzk());     // Catch: Throwable -> L68
    L56:
        zzbac r21 = zzk(2);     // Catch: Throwable -> L68
        if (r21 == null) goto L59;
        r1.add(r21.zzk());     // Catch: Throwable -> L68
    L59:
        File[] r22 = new File(this.zzb.getDir("pccache", 0), this.zzd).listFiles();     // Catch: Throwable -> L68
        int r23 = r22.length;     // Catch: Throwable -> L68
    L60:
        if (r8 >= r23) goto L65;
        File r24 = r22[r8];     // Catch: Throwable -> L68
        if (r1.contains(r24.getName()) == true) goto L64;
        zzfsy.zzd(r24);     // Catch: Throwable -> L68
    L64:
        r8 = r8 + 1;     // Catch: Throwable -> L68
        goto L60
    L65:
        zzi(5014, r2);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return true;
    L41:
        if (r18.zza(r14) == true) goto L45;
        zzi(4018, r2);     // Catch: Throwable -> L68
        zzfsy.zzd(r12);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L22:
        if (r10.mkdirs() == true) goto L29;
        String r3 = "1";
        if (true == r10.canWrite()) goto L26;
        r3 = "0";
    L26:
        zzj(4024, r9, "cw:".concat(r3));     // Catch: Throwable -> L68
        zzi(4015, r9);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L8:
        if (r6.zzk().equals(r7) == false) goto L12;
        zzi(4014, r2);     // Catch: Throwable -> L68
        monitor-exit(r4);     // Catch: Throwable -> L68
        return false;
    L68:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzfsw zzc(int r9) {
        long r0 = System.currentTimeMillis();
        Object r10 = zza;
        monitor-enter(r10);
        zzbac r2 = zzk(1);     // Catch: Throwable -> L17
        if (r2 != null) goto L11;
        zzi(4022, r0);     // Catch: Throwable -> L17
        monitor-exit(r10);     // Catch: Throwable -> L17
        return null;
    L11:
        File r3 = zze(r2.zzk());     // Catch: Throwable -> L17
        File r4 = new File(r3, "pcam.jar");     // Catch: Throwable -> L17
        if (r4.exists() == true) goto L14;
        r4 = new File(r3, "pcam");     // Catch: Throwable -> L17
    L14:
        File r5 = new File(r3, "pcbc");     // Catch: Throwable -> L17
        File r6 = new File(r3, "pcopt");     // Catch: Throwable -> L17
        zzi(5016, r0);     // Catch: Throwable -> L17
        zzfsw r1 = new zzfsw(r2, r4, r5, r6);     // Catch: Throwable -> L17
        monitor-exit(r10);     // Catch: Throwable -> L17
        return r1;
    L17:
        th = move-exception;
        throw th;
    }

    public final boolean zzd(int r8) {
        long r0 = System.currentTimeMillis();
        Object r9 = zza;
        monitor-enter(r9);
        zzbac r3 = zzk(1);     // Catch: Throwable -> L23
        if (r3 != null) goto L10;
        zzi(4025, r0);     // Catch: Throwable -> L23
        monitor-exit(r9);     // Catch: Throwable -> L23
        return false;
    L10:
        File r4 = zze(r3.zzk());     // Catch: Throwable -> L23
        if (new File(r4, "pcam.jar").exists() == true) goto L16;
        zzi(4026, r0);     // Catch: Throwable -> L23
        monitor-exit(r9);     // Catch: Throwable -> L23
        return false;
    L16:
        if (new File(r4, "pcbc").exists() == true) goto L20;
        zzi(4027, r0);     // Catch: Throwable -> L23
        monitor-exit(r9);     // Catch: Throwable -> L23
        return false;
    L20:
        zzi(5019, r0);     // Catch: Throwable -> L23
        monitor-exit(r9);     // Catch: Throwable -> L23
        return true;
    L23:
        th = move-exception;
        throw th;
    }
}
