package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagu {
    private final ByteArrayOutputStream zza;
    private final DataOutputStream zzb;

    public zzagu() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(512);
        this.zza = r0;
        this.zzb = new DataOutputStream(r0);
    }

    private static void zzb(DataOutputStream r0, String r1) throws IOException {
        r0.writeBytes(r1);
        r0.writeByte(0);
    }

    public final byte[] zza(zzagt r4) {
        this.zza.reset();
        zzb(this.zzb, r4.zza);     // Catch: IOException -> L8
        String r0 = r4.zzb;     // Catch: IOException -> L8
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        zzb(this.zzb, r0);     // Catch: IOException -> L8
        this.zzb.writeLong(r4.zzc);     // Catch: IOException -> L8
        this.zzb.writeLong(r4.zzd);     // Catch: IOException -> L8
        this.zzb.write(r4.zze);     // Catch: IOException -> L8
        this.zzb.flush();     // Catch: IOException -> L8
        return this.zza.toByteArray();
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
