package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
final class zzj implements zzl {
    final /* synthetic */ Set zza;
    final /* synthetic */ zzt zzb;
    final /* synthetic */ ZipFile zzc;

    zzj(zzn r1, Set r2, zzt r3, ZipFile r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.play.core.splitcompat.zzl
    public final void zza(zzm r4, File r5, boolean r6) throws IOException {
        this.zza.add(r5);
        if (r6 == true) goto L30;
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", new Object[]{this.zzb.zzb(), r4.zza, this.zzb.zza().getAbsolutePath(), r4.zzb.getName(), r5.getAbsolutePath()}));
        ZipFile r7 = this.zzc;
        ZipEntry r8 = r4.zzb;
        byte[] r0 = new byte[4096];
        if (r5.exists() == false) goto L7;
        r5.delete();
    L7:
        InputStream r9 = r7.getInputStream(r8);
        FileOutputStream r10 = new FileOutputStream(r5);     // Catch: Throwable -> L23
        zze.zzm(r5);     // Catch: Throwable -> L17
    L10:
        int r11 = r9.read(r0);     // Catch: Throwable -> L17
        if (r11 <= 0) goto L14;
        r10.write(r0, 0, r11);     // Catch: Throwable -> L17
    L14:
        r10.close();     // Catch: Throwable -> L23
        r9.close();
        return;
    L17:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L20
    L22:
        throw th;     // Catch: Throwable -> L23
    L20:
        th = move-exception;
        zzf.zza(th, th);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        if (r9 != null) goto L36;
    L29:
        throw th;
    L36:
        r9.close();     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        zzf.zza(th, th);
        goto L29
    }
}
