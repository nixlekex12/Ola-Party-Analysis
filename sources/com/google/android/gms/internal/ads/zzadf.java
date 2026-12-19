package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadf {
    public static void zza(long r10, zzfu r12, zzafa[] r13) {
    L2:
        boolean r1 = true;
        if (r12.zzb() <= 1) goto L38;
        int r0 = zzc(r12);
        int r2 = zzc(r12);
        int r3 = r12.zzd() + r2;
        if (r2 != (-1)) goto L7;
    L36:
        zzfk.zzf("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
        r3 = r12.zze();
    L37:
        r12.zzK(r3);
        goto L2
    L7:
        if (r2 > r12.zzb()) goto L36;
        if (r0 != 4) goto L37;
        if (r2 < 8) goto L37;
        int r4 = r12.zzm();
        int r5 = r12.zzq();
        if (r5 != 49) goto L16;
        int r6 = r12.zzg();
        r5 = 49;
    L17:
        int r7 = r12.zzm();
        if (r5 != 47) goto L21;
        r12.zzL(1);
        r5 = 47;
    L21:
        if (r4 != 181) goto L27;
        if (r5 == 49) goto L25;
        if (r5 != 47) goto L27;
    L25:
        if (r7 != 3) goto L27;
        boolean r8 = true;
    L28:
        if (r5 == 49) goto L30;
    L34:
        if (r8 == false) goto L37;
        zzb(r10, r12, r13);
        goto L37
    L30:
        if (r6 == 1195456820) goto L33;
        r1 = false;
    L33:
        r8 = r8 & r1;
    L27:
        r8 = false;
        goto L28
    L16:
        r6 = 0;
        goto L17
    }

    public static void zzb(long r15, zzfu r17, zzafa[] r18) {
        int r2 = r17.zzm();
        if ((r2 & 64) == 0) goto L11;
        int r3 = r2 & 31;
        r17.zzL(1);
        int r4 = r17.zzd();
        int r5 = r18.length;
        int r7 = 0;
    L5:
        if (r7 >= r5) goto L15;
        int r12 = r3 * 3;
        zzafa r8 = r18[r7];
        r17.zzK(r4);
        r8.zzq(r17, r12);
        if (r15 == (-9223372036854775807L)) goto L9;
        boolean r9 = true;
    L10:
        zzeq.zzf(r9);
        r8.zzs(r15, 1, r12, 0, null);
        r7 = r7 + 1;
        goto L5
    L9:
        r9 = false;
        goto L10
    L15:
        return;
    }

    private static int zzc(zzfu r3) {
        int r0 = 0;
    L4:
        if (r3.zzb() == 0) goto L5;
        int r1 = r3.zzm();
        r0 = r0 + r1;
        if (r1 == 255) goto L4;
        return r0;
    L5:
        return -1;
    }
}
