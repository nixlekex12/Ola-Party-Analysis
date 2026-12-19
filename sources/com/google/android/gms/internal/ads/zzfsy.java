package com.google.android.gms.internal.ads;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsy {
    public static File zza(@NonNull File r0, boolean r1) {
        if (r1 == false) goto L9;
        if (r0.exists() == false) goto L9;
        if (r0.isDirectory() == true) goto L9;
        r0.delete();
    L9:
        if (r0.exists() == true) goto L11;
        r0.mkdirs();
    L11:
        return r0;
    }

    public static File zzb(String r1, String r2, @NonNull File r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return null;
    L8:
        return new File(zzc(r1, r3), r2);
    }

    public static File zzc(String r1, @NonNull File r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return null;
    L6:
        File r0 = new File(r2, r1);
        zza(r0, false);
        return r0;
    }

    public static boolean zzd(@NonNull File r6) {
        if (r6.exists() == true) goto L5;
        return true;
    L5:
        File[] r0 = r6.listFiles();
        if (r0 == null) goto L18;
        int r3 = 0;
        boolean r4 = true;
    L9:
        if (r3 >= r0.length) goto L20;
        File r5 = r0[r3];
        if (r5 != null) goto L13;
    L16:
        r4 = false;
    L17:
        r3 = r3 + 1;
        goto L9
    L13:
        if (zzd(r5) == false) goto L16;
        if (r4 == false) goto L16;
        r4 = true;
    L20:
        if (r6.delete() == false) goto L23;
        if (r4 == false) goto L23;
        return true;
    L23:
        return false;
    L18:
        r4 = true;
        goto L20
    }

    public static boolean zze(@NonNull File r3, @NonNull byte[] r4) {
        FileOutputStream r0 = null;
        FileOutputStream r1 = new FileOutputStream(r3);     // Catch: Throwable -> L13 IOException -> L18
        goto L16
    L21:
    L12:
        r0 = r1;
    L10:
        th = th;
        r0 = r1;
    L14:
        IOUtils.closeQuietly(r0);
        throw th;
    L5:
        if (Build.VERSION.SDK_INT < 34) goto L7;
        r3.setReadOnly();     // Catch: Throwable -> L10 IOException -> L12
    L7:
        r1.write(r4);     // Catch: Throwable -> L10 IOException -> L12
        r1.flush();     // Catch: Throwable -> L10 IOException -> L12
        IOUtils.closeQuietly(r1);
        return true;
    L13:
        th = th;
    L16:
        IOUtils.closeQuietly(r0);
        return false;
    }
}
