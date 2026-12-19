package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzic extends zzgv {
    private final Context zza;

    @Nullable
    private zzhh zzb;

    @Nullable
    private AssetFileDescriptor zzc;

    @Nullable
    private InputStream zzd;
    private long zze;
    private boolean zzf;

    public zzic(Context r2) {
        super(false);
        this.zza = r2.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int r2) {
        return Uri.parse("rawresource:///" + r2);
    }

    private static int zzk(String r3) throws zzib {
        return Integer.parseInt(r3);
    L5:
        throw new zzib("Resource identifier must be an integer.", null, 1004);
    }

    private static AssetFileDescriptor zzl(Context r5, zzhh r6) throws zzib {
        Uri r7 = r6.zza.normalizeScheme();
        if (TextUtils.equals("rawresource", r7.getScheme()) == false) goto L11;
        Resources r8 = r5.getResources();
        List<String> r0 = r7.getPathSegments();
        if (r0.size() != 1) goto L9;
        String r1 = r0.get(0);
    L7:
        int r2 = zzk(r1);
    L45:
        AssetFileDescriptor r9 = r8.openRawResourceFd(r2);     // Catch: Resources.NotFoundException -> L33
        if (r9 == null) goto L32;
        return r9;
    L32:
        throw new zzib("Resource is compressed: ".concat(String.valueOf(r7)), null, AdError.SERVER_ERROR_CODE);
    L33:
        e = move-exception;
        throw new zzib(null, e, 2005);
    L9:
        throw new zzib("rawresource:// URI must have exactly one path element, found " + r0.size());
    L11:
        if (TextUtils.equals("android.resource", r7.getScheme()) == false) goto L42;
        r1 = r7.getPath();
        r1.getClass();
        if (r1.startsWith("/") == false) goto L16;
        r1 = r1.substring(1);
    L16:
        if (TextUtils.isEmpty(r7.getHost()) == false) goto L18;
        String r3 = r5.getPackageName();
    L20:
        if (r3.equals(r5.getPackageName()) == false) goto L43;
        r8 = r5.getResources();
    L24:
        if (r1.matches("\\d+") == true) goto L7;
        r2 = r8.getIdentifier(r3 + ":" + r1, "raw", null);
        if (r2 != 0) goto L45;
        throw new zzib("Resource not found.", null, 2005);
    L43:
        r8 = r5.getPackageManager().getResourcesForApplication(r3);     // Catch: PackageManager.NameNotFoundException -> L38
    L38:
        e = move-exception;
        throw new zzib("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
    L18:
        r3 = r7.getHost();
        goto L20
    L42:
        throw new zzib("Unsupported URI scheme (" + r7.getScheme() + "). Only android.resource is supported.", null, 1004);
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r10, int r11, int r12) throws zzib {
        if (r12 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.zze;
        if (r0 != 0) goto L8;
        return -1;
    L8:
        if (r0 != (-1)) goto L27;
    L11:
        InputStream r1 = this.zzd;     // Catch: IOException -> L23
        int r2 = zzgd.zza;     // Catch: IOException -> L23
        int r13 = r1.read(r10, r11, r12);     // Catch: IOException -> L23
        if (r13 == (-1)) goto L14;
        long r14 = this.zze;
        if (r14 == (-1)) goto L21;
        this.zze = r14 - ((long) r13);
    L21:
        zzg(r13);
        return r13;
    L14:
        if (this.zze != (-1)) goto L17;
        return -1;
    L17:
        throw new zzib("End of stream reached having not read sufficient data.", new EOFException(), AdError.SERVER_ERROR_CODE);
    L23:
        e = move-exception;
        throw new zzib(null, e, AdError.SERVER_ERROR_CODE);
    L27:
        r12 = (int) Math.min(r0, r12);     // Catch: IOException -> L23
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r14) throws zzib {
        this.zzb = r14;
        zzi(r14);
        AssetFileDescriptor r0 = zzl(this.zza, r14);
        this.zzc = r0;
        long r1 = r0.getLength();
        FileInputStream r2 = new FileInputStream(this.zzc.getFileDescriptor());
        this.zzd = r2;
        if (r1 != (-1)) goto L45;
    L9:
        long r8 = this.zzc.getStartOffset();     // Catch: IOException -> L40 zzib -> L43
        long r10 = r2.skip(r14.zze + r8) - r8;     // Catch: IOException -> L40 zzib -> L43
        if (r10 != r14.zze) goto L39;
        if (r1 != (-1)) goto L21;
        FileChannel r3 = r2.getChannel();     // Catch: IOException -> L40 zzib -> L43
        if (r3.size() != 0) goto L16;
        this.zze = -1;     // Catch: IOException -> L40 zzib -> L43
        long r4 = -1;
    L24:
        long r6 = r14.zzf;
        if (r6 != (-1)) goto L27;
    L31:
        this.zzf = true;
        zzj(r14);
        long r5 = r14.zzf;
        if (r5 == (-1)) goto L35;
        return r5;
    L35:
        return this.zze;
    L27:
        if (r4 == (-1)) goto L30;
        r6 = Math.min(r4, r6);
    L30:
        this.zze = r6;
        goto L31
    L16:
        r4 = r3.size() - r3.position();     // Catch: IOException -> L40 zzib -> L43
        this.zze = r4;     // Catch: IOException -> L40 zzib -> L43
        if (r4 >= 0) goto L24;
        throw new zzib(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L40 zzib -> L43
    L21:
        r4 = r1 - r10;     // Catch: IOException -> L40 zzib -> L43
        this.zze = r4;     // Catch: IOException -> L40 zzib -> L43
        if (r4 >= 0) goto L24;
        throw new zzhc(AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L40 zzib -> L43
    L39:
        throw new zzib(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L40 zzib -> L43
    L45:
    L43:
        e = move-exception;
        throw e;
    L40:
        e = move-exception;
        throw new zzib(null, e, AdError.SERVER_ERROR_CODE);
    L5:
        if (r14.zze <= r1) goto L9;
        throw new zzib(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);     // Catch: IOException -> L40 zzib -> L43
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        zzhh r0 = this.zzb;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzib {
        this.zzb = null;
        InputStream r3 = this.zzd;     // Catch: Throwable -> L19 IOException -> L21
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
        throw new zzib(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
    L21:
        e = move-exception;
        throw new zzib(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L19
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
        throw new zzib(null, e, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L14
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
