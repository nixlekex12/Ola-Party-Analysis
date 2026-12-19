package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.os.Trace;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zztj implements zztl {

    @Nullable
    private final Context zzb;

    @Deprecated
    public zztj() {
    }

    public zztj(Context r1) {
        this.zzb = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.zzuk] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // com.google.android.gms.internal.ads.zztl
    public final zztm zzd(zztk r5) throws IOException {
        int r0 = zzgd.zza;
        if (r0 >= 23) goto L5;
    L16:
        MediaCodec r1 = 0;
        r1 = 0;
        String r2 = r5.zza.zza;     // Catch: RuntimeException -> L24 IOException -> L26
        Trace.beginSection("createCodec:".concat(r2));     // Catch: RuntimeException -> L24 IOException -> L26
        MediaCodec r3 = MediaCodec.createByCodecName(r2);     // Catch: RuntimeException -> L24 IOException -> L26
        Trace.endSection();     // Catch: RuntimeException -> L24 IOException -> L26
    L32:
        Trace.beginSection("configureCodec");     // Catch: RuntimeException -> L20 Throwable -> L22
        r3.configure(r5.zzb, r5.zzd, null, 0);     // Catch: RuntimeException -> L20 Throwable -> L22
        Trace.endSection();     // Catch: RuntimeException -> L20 Throwable -> L22
        Trace.beginSection("startCodec");     // Catch: RuntimeException -> L20 Throwable -> L22
        r3.start();     // Catch: RuntimeException -> L20 Throwable -> L22
        Trace.endSection();     // Catch: RuntimeException -> L20 Throwable -> L22
        return new zzul(r3, r1);
    L22:
        e = e;
        r1 = r3;
    L27:
        if (r1 == 0) goto L29;
        r1.release();
    L29:
        throw e;
    L26:
        e = e;
    L24:
        e = e;
        goto L27
    L5:
        if (r0 >= 31) goto L14;
        Context r4 = this.zzb;
        if (r4 == null) goto L16;
        if (r0 < 28) goto L16;
        if (r4.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen") == false) goto L16;
    L14:
        int r6 = zzcg.zzb(r5.zzc.zzn);
        zzfk.zze("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzgd.zzC(r6)));
        zzsz r7 = new zzsz(r6);
        r7.zze(true);
        return r7.zzc(r5);
    }
}
