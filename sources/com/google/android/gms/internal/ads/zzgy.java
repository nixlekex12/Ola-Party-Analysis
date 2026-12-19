package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgy extends zzgv {
    private final ContentResolver zza;

    @Nullable
    private Uri zzb;

    @Nullable
    private AssetFileDescriptor zzc;

    @Nullable
    private FileInputStream zzd;
    private long zze;
    private boolean zzf;

    public zzgy(Context r2) {
        super(false);
        this.zza = r2.getContentResolver();
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r8, int r9, int r10) throws zzgx {
        if (r10 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.zze;
        if (r0 != 0) goto L8;
        return -1;
    L8:
        if (r0 != (-1)) goto L23;
    L11:
        FileInputStream r1 = this.zzd;     // Catch: IOException -> L19
        int r2 = zzgd.zza;     // Catch: IOException -> L19
        int r11 = r1.read(r8, r9, r10);     // Catch: IOException -> L19
        if (r11 != (-1)) goto L14;
        return -1;
    L14:
        long r12 = this.zze;
        if (r12 == (-1)) goto L17;
        this.zze = r12 - ((long) r11);
    L17:
        zzg(r11);
        return r11;
    L19:
        e = move-exception;
        throw new zzgx(e, AdError.SERVER_ERROR_CODE);
    L23:
        r10 = (int) Math.min(r0, r10);     // Catch: IOException -> L19
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r18) throws zzgx {
        Uri r4 = r18.zza.normalizeScheme();     // Catch: IOException -> L53 zzgx -> L61
        this.zzb = r4;     // Catch: IOException -> L53 zzgx -> L61
        zzi(r18);     // Catch: IOException -> L53 zzgx -> L61
        if (RemoteMessageConst.Notification.CONTENT.equals(r4.getScheme()) == false) goto L6;
        Bundle r5 = new Bundle();     // Catch: IOException -> L53 zzgx -> L61
        r5.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);     // Catch: IOException -> L53 zzgx -> L61
        AssetFileDescriptor r6 = this.zza.openTypedAssetFileDescriptor(r4, "*/*", r5);     // Catch: IOException -> L53 zzgx -> L61
    L7:
        this.zzc = r6;     // Catch: IOException -> L53 zzgx -> L61
        if (r6 == null) goto L47;
        long r7 = r6.getLength();     // Catch: IOException -> L53 zzgx -> L61
        FileInputStream r8 = new FileInputStream(r6.getFileDescriptor());     // Catch: IOException -> L53 zzgx -> L61
        this.zzd = r8;     // Catch: IOException -> L53 zzgx -> L61
        if (r7 != (-1)) goto L12;
    L16:
        long r13 = r6.getStartOffset();     // Catch: IOException -> L53 zzgx -> L61
        long r2 = r8.skip(r18.zze + r13) - r13;     // Catch: IOException -> L53 zzgx -> L61
        if (r2 != r18.zze) goto L46;
        if (r7 != (-1)) goto L28;
        FileChannel r3 = r8.getChannel();     // Catch: IOException -> L53 zzgx -> L61
        long r9 = r3.size();     // Catch: IOException -> L53 zzgx -> L61
        if (r9 != 0) goto L23;
        this.zze = -1;     // Catch: IOException -> L53 zzgx -> L61
        long r10 = -1;
    L31:
        long r11 = r18.zzf;
        if (r11 != (-1)) goto L34;
    L38:
        this.zzf = true;
        zzj(r18);
        long r12 = r18.zzf;
        if (r12 == (-1)) goto L42;
        return r12;
    L42:
        return this.zze;
    L34:
        if (r10 == (-1)) goto L37;
        r11 = Math.min(r10, r11);
    L37:
        this.zze = r11;
        goto L38
    L23:
        r10 = r9 - r3.position();     // Catch: IOException -> L53 zzgx -> L61
        this.zze = r10;     // Catch: IOException -> L53 zzgx -> L61
        if (r10 >= 0) goto L31;
        throw new zzgx(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L53 zzgx -> L61
    L28:
        r10 = r7 - r2;     // Catch: IOException -> L53 zzgx -> L61
        this.zze = r10;     // Catch: IOException -> L53 zzgx -> L61
        if (r10 >= 0) goto L31;
        throw new zzgx(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L53 zzgx -> L61
    L46:
        throw new zzgx(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L53 zzgx -> L61
    L12:
        if (r18.zze <= r7) goto L16;
        throw new zzgx(null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L53 zzgx -> L61
    L47:
        IOException r14 = new IOException("Could not open file descriptor for: " + String.valueOf(r4));     // Catch: IOException -> L53 zzgx -> L61
        int r15 = AdError.SERVER_ERROR_CODE;
    L51:
        e = e;
    L56:
        if (true != (e instanceof FileNotFoundException)) goto L60;
        r15 = 2005;
    L60:
        throw new zzgx(e, r15);
    L50:
        throw new zzgx(r14, AdError.SERVER_ERROR_CODE);     // Catch: IOException -> L51 zzgx -> L61
    L6:
        r6 = this.zza.openAssetFileDescriptor(r4, "r");     // Catch: IOException -> L53 zzgx -> L61
    L61:
        e = move-exception;
        throw e;
    L53:
        e = e;
        r15 = AdError.SERVER_ERROR_CODE;
        goto L56
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzgx {
        this.zzb = null;
        FileInputStream r3 = this.zzd;     // Catch: Throwable -> L19 IOException -> L21
        if (r3 == null) goto L6;
        r3.close();     // Catch: Throwable -> L19 IOException -> L21
    L6:
        this.zzd = null;
        AssetFileDescriptor r4 = this.zzc;     // Catch: Throwable -> L14 IOException -> L16
        if (r4 == null) goto L10;
        r4.close();     // Catch: Throwable -> L14 IOException -> L16
    L10:
        this.zzc = null;
        if (this.zzf == false) goto L46;
        this.zzf = false;
        zzh();
        return;
    L46:
        return;
    L16:
        e = move-exception;
        throw new zzgx(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
    L21:
        e = move-exception;
        throw new zzgx(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        this.zzd = null;
        AssetFileDescriptor r5 = this.zzc;     // Catch: Throwable -> L14 IOException -> L32
        if (r5 == null) goto L28;
        r5.close();     // Catch: Throwable -> L14 IOException -> L32
    L28:
        this.zzc = null;
        if (this.zzf == false) goto L31;
        this.zzf = false;
        zzh();
    L31:
        throw th;
    L32:
        e = move-exception;
        throw new zzgx(e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        this.zzc = null;
        if (this.zzf == false) goto L38;
        this.zzf = false;
        zzh();
    L38:
        throw th;
    }
}
