package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzapz {
    public static Pair zza(zzadv r4) throws IOException {
        r4.zzj();
        zzapy r0 = zzd(1684108385, r4, new zzfu(8));
        ((zzadi) r4).zzo(8, false);
        return Pair.create(Long.valueOf(r4.zzf()), Long.valueOf(r0.zzb));
    }

    public static zzapx zzb(zzadv r14) throws IOException {
        zzfu r0 = new zzfu(16);
        zzapy r2 = zzd(1718449184, r14, r0);
        if (r2.zzb < 16) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzf(r3);
        zzadi r4 = (zzadi) r14;
        r4.zzm(r0.zzM(), 0, 16, false);
        r0.zzK(0);
        int r7 = r0.zzk();
        int r8 = r0.zzk();
        int r9 = r0.zzj();
        int r10 = r0.zzj();
        int r11 = r0.zzk();
        int r12 = r0.zzk();
        int r1 = ((int) r2.zzb) - 16;
        if (r1 <= 0) goto L9;
        byte[] r5 = new byte[r1];
        r4.zzm(r5, 0, r1, false);
    L10:
        byte[] r13 = r5;
        ((zzadi) r14).zzo((int) (r14.zze() - r14.zzf()), false);
        return new zzapx(r7, r8, r9, r10, r11, r12, r13);
    L9:
        r5 = zzgd.zzf;
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    public static boolean zzc(zzadv r4) throws IOException {
        zzfu r0 = new zzfu(8);
        int r1 = zzapy.zza(r4, r0).zza;
        if (r1 != 1380533830) goto L5;
    L8:
        ((zzadi) r4).zzm(r0.zzM(), 0, 4, false);
        r0.zzK(0);
        int r5 = r0.zzg();
        if (r5 == 1463899717) goto L12;
        zzfk.zzc("WavHeaderReader", "Unsupported form type: " + r5);
        return false;
    L12:
        return true;
    L5:
        if (r1 == 1380333108) goto L8;
        return false;
    }

    private static zzapy zzd(int r10, zzadv r11, zzfu r12) throws IOException {
    L2:
        zzapy r0 = zzapy.zza(r11, r12);
        int r1 = r0.zza;
        if (r1 == r10) goto L12;
        zzfk.zzf("WavHeaderReader", "Ignoring unknown WAV chunk: " + r1);
        long r2 = r0.zzb;
        long r5 = r2 & 1;
        long r3 = r2 + 8;
        if (r5 == 0) goto L8;
        r3 = r3 + 1;
    L8:
        if (r3 > 2147483647L) goto L11;
        ((zzadi) r11).zzo((int) r3, false);
        goto L2
    L11:
        throw zzch.zzc("Chunk is too large (~2GB+) to skip; id: " + r0.zza);
    L12:
        return r0;
    }
}
