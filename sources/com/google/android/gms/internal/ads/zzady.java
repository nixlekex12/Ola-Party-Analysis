package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class zzady {
    public static int zza(zzadv r3, byte[] r4, int r5, int r6) throws IOException {
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L8;
        int r1 = r3.zzb(r4, r5 + r0, r6 - r0);
        if (r1 == (-1)) goto L8;
        r0 = r0 + r1;
    L8:
        return r0;
    }

    @Pure
    public static void zzb(boolean r0, @Nullable String r1) throws zzch {
        if (r0 == false) goto L5;
        return;
    L5:
        throw zzch.zza(r1, null);
    }

    public static boolean zzc(zzadv r0, byte[] r1, int r2, int r3, boolean r4) throws IOException {
        return r0.zzm(r1, 0, r3, r4);
    L5:
        e = move-exception;
        if (r4 == false) goto L8;
        return false;
    L8:
        throw e;
    }

    public static boolean zzd(zzadv r1, byte[] r2, int r3, int r4) throws IOException {
        ((zzadi) r1).zzn(r2, r3, r4, false);     // Catch: EOFException -> L6
        return true;
    L6:
        return false;
    }

    public static boolean zze(zzadv r1, int r2) throws IOException {
        ((zzadi) r1).zzo(r2, false);     // Catch: EOFException -> L6
        return true;
    L6:
        return false;
    }
}
