package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbu {
    private static final zzu zza = null;

    static {
        zza = new zzu("PhoneskyVerificationUtils");
    }

    public static boolean zza(Context r6) {
        if (r6.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled == false) goto L24;
        Signature[] r7 = r6.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L25
        if (r7 == null) goto L23;
        int r0 = r7.length;
        if (r0 == 0) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= r0) goto L24;
        String r3 = zzbt.zza(r7[r2].toByteArray());
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r3) == true) goto L33;
        if (Build.TAGS.contains("dev-keys") == true) goto L19;
        if (Build.TAGS.contains("test-keys") == true) goto L19;
    L20:
        r2 = r2 + 1;
    L19:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r3) == false) goto L20;
        return true;
    L33:
        return true;
    L23:
        zza.zze("Phonesky package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
    L24:
        return false;
    }
}
