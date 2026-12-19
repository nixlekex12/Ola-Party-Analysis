package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsk {
    public static boolean zza(zzazw r2) {
        zzazw r0 = zzazw.zza;
        int r3 = r2.ordinal();
        if (r3 != 1) goto L5;
    L14:
        return true;
    L5:
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L14;
        if (r3 == 4) goto L14;
        if (r3 == 5) goto L14;
        return false;
    }

    public static final zzazw zzb(Context r8, zzfre r9) {
        File r0 = new File(new File(r8.getApplicationInfo().dataDir), "lib");
        if (r0.exists() == true) goto L6;
        String r1 = "No lib/";
    L5:
        r9.zzb(5017, r1);
        zzazw r2 = zzazw.zzg;
    L51:
        if (r2 != zzazw.zzg) goto L77;
        String r3 = zzc(r8, r9);
        if (TextUtils.isEmpty(r3) == false) goto L57;
        r3 = "Empty dev arch";
    L55:
        zzd(null, r3, r8, r9);
        r2 = zzazw.zza;
        goto L77
    L57:
        if (r3.equalsIgnoreCase("i686") == false) goto L59;
    L76:
        r2 = zzazw.zzc;
        goto L77
    L59:
        if (r3.equalsIgnoreCase("x86") == true) goto L76;
        if (r3.equalsIgnoreCase("x86_64") == false) goto L65;
        r2 = zzazw.zze;
        goto L77
    L65:
        if (r3.equalsIgnoreCase("arm64-v8a") == false) goto L68;
        r2 = zzazw.zzd;
        goto L77
    L68:
        if (r3.equalsIgnoreCase("armeabi-v7a") == false) goto L70;
    L75:
        r2 = zzazw.zzb;
        goto L77
    L70:
        if (r3.equalsIgnoreCase("armv71") == true) goto L75;
        if (r3.equalsIgnoreCase("riscv64") == false) goto L55;
        r2 = zzazw.zzf;
    L77:
        r9.zzb(5018, r2.name());
        return r2;
    L6:
        File[] r4 = r0.listFiles(new zzgdn(Pattern.compile(".*\\.so$", 2)));
        if (r4 != null) goto L9;
    L49:
        r1 = "No .so";
        goto L5
    L9:
        if (r4.length == 0) goto L49;
        FileInputStream r5 = new FileInputStream(r4[0]);     // Catch: IOException -> L46
        byte[] r6 = new byte[20];     // Catch: Throwable -> L40
        if (r5.read(r6) != 20) goto L38;
        byte[] r7 = {0, 0};     // Catch: Throwable -> L40
        if (r6[5] != 2) goto L21;
        zzd(r6, null, r8, r9);     // Catch: Throwable -> L40
        r2 = zzazw.zza;     // Catch: Throwable -> L40
    L18:
        r5.close();     // Catch: IOException -> L46
        goto L51
    L21:
        r7[0] = r6[19];     // Catch: Throwable -> L40
        r7[1] = r6[18];     // Catch: Throwable -> L40
        short r10 = ByteBuffer.wrap(r7).getShort();     // Catch: Throwable -> L40
        if (r10 != 3) goto L24;
        r2 = zzazw.zzc;     // Catch: Throwable -> L40
        goto L18
    L24:
        if (r10 != 40) goto L26;
        r2 = zzazw.zzb;     // Catch: Throwable -> L40
        goto L18
    L26:
        if (r10 != 62) goto L28;
        r2 = zzazw.zze;     // Catch: Throwable -> L40
        goto L18
    L28:
        if (r10 != 183) goto L30;
        r2 = zzazw.zzd;     // Catch: Throwable -> L40
        goto L18
    L30:
        if (r10 == 243) goto L32;
        zzd(r6, null, r8, r9);     // Catch: Throwable -> L40
        r2 = zzazw.zza;     // Catch: Throwable -> L40
        goto L18
    L32:
        r2 = zzazw.zzf;     // Catch: Throwable -> L40
        goto L18
    L38:
        r5.close();     // Catch: IOException -> L46
    L48:
        r2 = zzazw.zza;
    L40:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L43
    L45:
        throw th;     // Catch: IOException -> L46
    L43:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L46
    L46:
        e = move-exception;
        zzd(null, e.toString(), r8, r9);
        goto L48
    }

    private static final String zzc(Context r4, zzfre r5) {
        HashSet r6 = new HashSet(Arrays.asList(new String[]{"i686", "armv71"}));
        String r0 = zzfyu.zzu.zza();
        if (TextUtils.isEmpty(r0) == true) goto L24;
        if (r6.contains(r0) == false) goto L24;
        return r0;
    L24:
        String[] r2 = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);     // Catch: Throwable -> L15 NoSuchFieldException -> L17
        if (r2 != null) goto L12;
    L19:
        String r7 = Build.CPU_ABI;
        if (r7 == null) goto L23;
        return r7;
    L23:
        return Build.CPU_ABI2;
    L12:
        if (r2.length <= 0) goto L19;
        return r2[0];
    L15:
        e = move-exception;
        r5.zzc(2024, 0, e);
        goto L19
    }

    private static final void zzd(byte[] r3, String r4, Context r5, zzfre r6) {
        StringBuilder r7 = new StringBuilder();
        r7.append("os.arch:");
        r7.append(zzfyu.zzu.zza());
        r7.append(";");
        String[] r1 = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);     // Catch: Throwable -> L7
        if (r1 == null) goto L8;
        r7.append("supported_abis:");     // Catch: Throwable -> L7
        r7.append(Arrays.toString(r1));     // Catch: Throwable -> L7
        r7.append(";");     // Catch: Throwable -> L7
    L8:
        r7.append("CPU_ABI:");
        r7.append(Build.CPU_ABI);
        r7.append(";CPU_ABI2:");
        r7.append(Build.CPU_ABI2);
        r7.append(";");
        if (r3 == null) goto L11;
        r7.append("ELF:");
        r7.append(Arrays.toString(r3));
        r7.append(";");
    L11:
        if (r4 == null) goto L13;
        r7.append("dbg:");
        r7.append(r4);
        r7.append(";");
    L13:
        r6.zzb(4007, r7.toString());
    }
}
