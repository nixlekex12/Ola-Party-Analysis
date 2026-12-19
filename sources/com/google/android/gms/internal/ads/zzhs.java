package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhs extends zzgv {

    @Nullable
    private RandomAccessFile zza;

    @Nullable
    private Uri zzb;
    private long zzc;
    private boolean zzd;

    public zzhs() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r6, int r7, int r8) throws zzhr {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.zzc;
        if (r0 != 0) goto L16;
        return -1;
    L16:
        RandomAccessFile r2 = this.zza;     // Catch: IOException -> L13
        int r3 = zzgd.zza;     // Catch: IOException -> L13
        int r9 = r2.read(r6, r7, (int) Math.min(r0, r8));     // Catch: IOException -> L13
        if (r9 <= 0) goto L12;
        this.zzc -= (long) r9;
        zzg(r9);
    L12:
        return r9;
    L13:
        e = move-exception;
        throw new zzhr(e, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r9) throws zzhr {
        Uri r0 = r9.zza;
        this.zzb = r0;
        zzi(r9);
        int r2 = AdError.INTERNAL_ERROR_2006;
        String r5 = r0.getPath();     // Catch: RuntimeException -> L20 SecurityException -> L23 FileNotFoundException -> L26
        r5.getClass();
        RandomAccessFile r4 = new RandomAccessFile(r5, "r");     // Catch: RuntimeException -> L20 SecurityException -> L23 FileNotFoundException -> L26
        this.zza = r4;
        r4.seek(r9.zze);     // Catch: IOException -> L17
        long r6 = r9.zzf;     // Catch: IOException -> L17
        if (r6 != (-1)) goto L10;
        r6 = this.zza.length() - r9.zze;     // Catch: IOException -> L17
    L10:
        this.zzc = r6;     // Catch: IOException -> L17
        if (r6 < 0) goto L16;
        this.zzd = true;
        zzj(r9);
        return this.zzc;
    L16:
        throw new zzhr(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
    L17:
        e = move-exception;
        throw new zzhr(e, AdError.SERVER_ERROR_CODE);
    L26:
        e = move-exception;
        if (TextUtils.isEmpty(r0.getQuery()) == false) goto L37;
        if (TextUtils.isEmpty(r0.getFragment()) == false) goto L37;
        int r1 = zzgd.zza;
        if (true == zzhq.zza(e.getCause())) goto L35;
        r2 = 2005;
    L35:
        throw new zzhr(e, r2);
    L37:
        throw new zzhr(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", new Object[]{r0.getPath(), r0.getQuery(), r0.getFragment()}), e, 1004);
    L23:
        e = move-exception;
        throw new zzhr(e, AdError.INTERNAL_ERROR_2006);
    L20:
        e = move-exception;
        throw new zzhr(e, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzhr {
        this.zzb = null;
        RandomAccessFile r2 = this.zza;     // Catch: Throwable -> L10 IOException -> L12
        if (r2 == null) goto L6;
        r2.close();     // Catch: Throwable -> L10 IOException -> L12
    L6:
        this.zza = null;
        if (this.zzd == false) goto L23;
        this.zzd = false;
        zzh();
        return;
    L23:
        return;
    L12:
        e = move-exception;
        throw new zzhr(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.zza = null;
        if (this.zzd == false) goto L19;
        this.zzd = false;
        zzh();
    L19:
        throw th;
    }
}
