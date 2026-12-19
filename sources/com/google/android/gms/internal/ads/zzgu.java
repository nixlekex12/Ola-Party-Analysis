package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgu extends zzgv {
    private final AssetManager zza;

    @Nullable
    private Uri zzb;

    @Nullable
    private InputStream zzc;
    private long zzd;
    private boolean zze;

    public zzgu(Context r2) {
        super(false);
        this.zza = r2.getAssets();
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r8, int r9, int r10) throws zzgt {
        if (r10 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.zzd;
        if (r0 != 0) goto L8;
        return -1;
    L8:
        if (r0 != (-1)) goto L23;
    L11:
        InputStream r1 = this.zzc;     // Catch: IOException -> L19
        int r2 = zzgd.zza;     // Catch: IOException -> L19
        int r11 = r1.read(r8, r9, r10);     // Catch: IOException -> L19
        if (r11 != (-1)) goto L14;
        return -1;
    L14:
        long r12 = this.zzd;
        if (r12 == (-1)) goto L17;
        this.zzd = r12 - ((long) r11);
    L17:
        zzg(r11);
        return r11;
    L19:
        e = move-exception;
        throw new zzgt(e, AdError.SERVER_ERROR_CODE);
    L23:
        r10 = (int) Math.min(r0, r10);     // Catch: IOException -> L19
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r9) throws zzgt {
        Uri r1 = r9.zza;     // Catch: IOException -> L23 zzgt -> L30
        this.zzb = r1;     // Catch: IOException -> L23 zzgt -> L30
        String r2 = r1.getPath();     // Catch: IOException -> L23 zzgt -> L30
        r2.getClass();
        if (r2.startsWith("/android_asset/") == false) goto L9;
        r2 = r2.substring(15);     // Catch: IOException -> L23 zzgt -> L30
    L11:
        zzi(r9);     // Catch: IOException -> L23 zzgt -> L30
        InputStream r3 = this.zza.open(r2, 1);     // Catch: IOException -> L23 zzgt -> L30
        this.zzc = r3;     // Catch: IOException -> L23 zzgt -> L30
        if (r3.skip(r9.zze) < r9.zze) goto L22;
        long r4 = r9.zzf;     // Catch: IOException -> L23 zzgt -> L30
        if (r4 == (-1)) goto L16;
        this.zzd = r4;     // Catch: IOException -> L23 zzgt -> L30
    L19:
        this.zze = true;
        zzj(r9);
        return this.zzd;
    L16:
        long r5 = this.zzc.available();     // Catch: IOException -> L23 zzgt -> L30
        this.zzd = r5;     // Catch: IOException -> L23 zzgt -> L30
        if (r5 != 2147483647L) goto L19;
        this.zzd = -1;     // Catch: IOException -> L23 zzgt -> L30
        goto L19
    L22:
        throw new zzgt(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L23 zzgt -> L30
    L9:
        if (r2.startsWith("/") == false) goto L11;
        r2 = r2.substring(1);     // Catch: IOException -> L23 zzgt -> L30
    L30:
        e = move-exception;
        throw e;
    L23:
        e = move-exception;
        if (true == (e instanceof FileNotFoundException)) goto L27;
        int r0 = AdError.SERVER_ERROR_CODE;
    L29:
        throw new zzgt(e, r0);
    L27:
        r0 = 2005;
        goto L29
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzgt {
        this.zzb = null;
        InputStream r2 = this.zzc;     // Catch: Throwable -> L10 IOException -> L12
        if (r2 == null) goto L6;
        r2.close();     // Catch: Throwable -> L10 IOException -> L12
    L6:
        this.zzc = null;
        if (this.zze == false) goto L23;
        this.zze = false;
        zzh();
        return;
    L23:
        return;
    L12:
        e = move-exception;
        throw new zzgt(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.zzc = null;
        if (this.zze == false) goto L19;
        this.zze = false;
        zzh();
    L19:
        throw th;
    }
}
