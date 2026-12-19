package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsw {
    private final zzbac zza;
    private final File zzb;
    private final File zzc;
    private final File zzd;
    private byte[] zze;

    public zzfsw(@NonNull zzbac r1, @NonNull File r2, @NonNull File r3, @NonNull File r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r3;
    }

    public final zzbac zza() {
        return this.zza;
    }

    public final File zzb() {
        return this.zzc;
    }

    public final File zzc() {
        return this.zzb;
    }

    public final boolean zzd(long r5) {
        if ((this.zza.zzc() - (System.currentTimeMillis() / 1000)) >= 3600) goto L6;
        return true;
    L6:
        return false;
    }

    public final byte[] zze() {
        FileInputStream r1 = null;
        if (this.zze == null) goto L37;
    L29:
        byte[] r0 = this.zze;
        if (r0 != null) goto L33;
        return null;
    L33:
        return Arrays.copyOf(r0, r0.length);
    L37:
        FileInputStream r2 = new FileInputStream(this.zzd);     // Catch: Throwable -> L23 IOException -> L26
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L21 IOException -> L34
        int r4 = 256;
    L7:
        byte[] r5 = new byte[r4];     // Catch: Throwable -> L21 IOException -> L34
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L13;
        int r7 = r2.read(r5, r6, r4 - r6);     // Catch: Throwable -> L21 IOException -> L34
        if (r7 == (-1)) goto L13;
        r6 = r6 + r7;     // Catch: Throwable -> L21 IOException -> L34
    L13:
        if (r6 != 0) goto L15;
        zzhac r8 = null;
    L16:
        if (r8 == null) goto L17;
        r3.add(r8);     // Catch: Throwable -> L21 IOException -> L34
        r4 = Math.min(r4 + r4, Segment.SIZE);     // Catch: Throwable -> L21 IOException -> L34
        goto L7
    L17:
        byte[] r9 = zzhac.zzu(r3).zzB();     // Catch: Throwable -> L21 IOException -> L34
        IOUtils.closeQuietly(r2);
    L28:
        this.zze = r9;
        goto L29
        goto L27
    L15:
        r8 = zzhac.zzv(r5, 0, r6);     // Catch: Throwable -> L21 IOException -> L34
    L21:
        th = th;
        r1 = r2;
    L24:
        IOUtils.closeQuietly(r1);
        throw th;
    L27:
        IOUtils.closeQuietly(r2);
        r9 = null;
        goto L28
    L26:
        r2 = null;
    L23:
        th = th;
        goto L24
    }
}
